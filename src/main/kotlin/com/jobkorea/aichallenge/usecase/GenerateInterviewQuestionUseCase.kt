package com.jobkorea.aichallenge.usecase

import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import com.jobkorea.aichallenge.aiclient.AiClient
import com.jobkorea.aichallenge.domain.InterviewQuestion
import com.jobkorea.aichallenge.domain.ResumeContext
import kotlinx.coroutines.reactor.awaitSingle
import reactor.core.publisher.Flux

/**
 * 사용자 경력, 수행 직무 등을 받아서 면접 질문 생성
 */
@UseCase
class GenerateInterviewQuestionUseCase(
    private val aiClient: AiClient
) {
    fun ofStringStream(
        resumeContext: ResumeContext,
    ): Flux<String> {
        var prompt = """
            당신은 개발 전문가입니다
            다음 내용을 참고하여 면접 질문을 5개 생성해주세요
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
    ): List<InterviewQuestion> {
        var prompt = """
            당신은 개발 전문가입니다
            다음 내용을 참고하여 면접 질문을 5개 생성해주세요
            면접 질문 내용(content)을 가진 가진 json list로 응답해주세요
            json list에 필요한 내용 이외에는 어떠한 것도 출력에 넣지 마세요
            출력 예시:
            [{"content": "면접 질문"},{"content": "면접 질문"}]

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

        val responseJson: List<InterviewQuestion> =
            jacksonObjectMapper().readValue(responseString)

        return responseJson
    }
}
