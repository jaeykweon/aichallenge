package com.jobkorea.aichallenge.usecase

import com.jobkorea.aichallenge.domain.ResumeContext
import io.kotest.core.spec.style.FeatureSpec
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class InterviewQuestionUseCaseTest(
    private val interviewQuestionUseCase: InterviewQuestionUseCase
) : FeatureSpec({

    feature("generateQuestions 메서드") {
        scenario("호출 시 ResumeContext에 맞는 면접 질문을 만들어준다") {
            val resumeContext = ResumeContext(
                careerSummary = "5년차 백엔드 개발자",
                role = "spring boot 기반 백엔드 개발",
                skills = listOf("kotlin", "spring", "aws ec2"),
            )
            val answer: List<String> =
                interviewQuestionUseCase
                    .generateQuestions(resumeContext)
                    .collectList()
                    .awaitSingleOrNull()
                    ?: throw IllegalStateException()

            println(answer.joinToString(""))
        }
    }
})
