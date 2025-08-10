package com.jobkorea.aichallenge.usecase

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.jobkorea.aichallenge.aiclient.AiClient
import com.jobkorea.aichallenge.domain.LearningRoadMap
import com.jobkorea.aichallenge.domain.ResumeContext
import kotlinx.coroutines.reactor.awaitSingle
import reactor.core.publisher.Flux

/**
 * 사용자 경력, 수행 직무 등을 받아서 로드맵 생성
 */
@UseCase
class GenerateLearningRoadMapUseCase(
    private val aiClient: AiClient
) {
    fun ofStringStream(
        resumeContext: ResumeContext,
    ): Flux<String> {
        var prompt = """
            당신은 개발 전문가입니다
            다음 내용을 참고하여 개발 학습 로드맵을 만들어주세요
        """.trimIndent()

        if (resumeContext.careerSummary.isNotEmpty()) {
            prompt += """
                
                경력 요약: ${resumeContext.careerSummary}
                """.trimIndent()
        }

        if (resumeContext.role.isNotEmpty()) {
            prompt += """
                
                수행 직무: ${resumeContext.role}
                """.trimIndent()
        }

        if (resumeContext.skills.isNotEmpty()) {
            prompt += """
                
                스킬셋: ${resumeContext.skills.joinToString(", ")}
                """.trimIndent()
        }

        return aiClient
            .answerWithStream(prompt)
    }

    suspend fun ofJson(
        resumeContext: ResumeContext,
    ): List<LearningRoadMap> {
        var prompt = """
            당신은 개발 전문가입니다
            다음 내용을 참고하여 개발 학습 로드맵을 만들어주세요
            로드맵 내용(content)을 가진 가진 json list로 응답해주세요
            json list에 필요한 내용 이외에는 어떠한 것도 출력에 넣지 마세요
            출력 예시:
            [{"content": "개발 학습 로드맵1"},{"content": "개발 학습 로드맵2"}]
        """.trimIndent()

        if (resumeContext.careerSummary.isNotEmpty()) {
            prompt += """
                
                경력 요약: ${resumeContext.careerSummary}
                """.trimIndent()
        }

        if (resumeContext.role.isNotEmpty()) {
            prompt += """
                
                수행 직무: ${resumeContext.role}
                """.trimIndent()
        }

        if (resumeContext.skills.isNotEmpty()) {
            prompt += """
                
                스킬셋: ${resumeContext.skills.joinToString(", ")}
                """.trimIndent()
        }

        val responseChunks: List<String> =
            aiClient
                .answerWithStream(prompt)
                .collectList()
                .awaitSingle()

        val responseString: String =
            responseChunks.joinToString("")

        println(responseString)

        val responseJson: List<LearningRoadMap> =
            jacksonObjectMapper().readValue(responseString)

        return responseJson
    }
}
