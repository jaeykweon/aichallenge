package com.jobkorea.aichallenge.usecase

import com.jobkorea.aichallenge.aiclient.AiClient
import com.jobkorea.aichallenge.domain.ResumeContext
import reactor.core.publisher.Flux

@UseCase
class LearningRoadMapUseCase(
    private val aiClient: AiClient
) {
    /**
     * 사용자 경력, 수행 직무 등을 받아서 로드맵 생성
     */
    fun generateLearningRoadMap(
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
}
