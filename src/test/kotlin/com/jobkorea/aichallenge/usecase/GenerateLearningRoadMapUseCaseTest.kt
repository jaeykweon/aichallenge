package com.jobkorea.aichallenge.usecase

import com.jobkorea.aichallenge.domain.LearningRoadMap
import com.jobkorea.aichallenge.domain.ResumeContext
import io.kotest.core.spec.style.FeatureSpec
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class GenerateLearningRoadMapUseCaseTest(
    private val generateLearningRoadMapUseCase: GenerateLearningRoadMapUseCase
) : FeatureSpec({

    /**
     * @see GenerateLearningRoadMapUseCase.ofStringStream
     */
    feature("ofStringStream 메서드") {
        scenario("호출 시 ResumeContext에 맞는 학습 로드맵을 만들어 string 형태로 스트리밍 응답") {
            val resumeContext = ResumeContext(
                careerSummary = "5년차 백엔드 개발자",
                role = "spring boot 기반 백엔드 개발",
                skills = listOf("kotlin", "spring", "aws ec2"),
            )
            val answer: List<String> =
                generateLearningRoadMapUseCase
                    .ofStringStream(resumeContext)
                    .collectList()
                    .awaitSingleOrNull()
                    ?: throw IllegalStateException()

            println(answer.joinToString(""))
        }
    }

    /**
     * @see GenerateLearningRoadMapUseCase.ofJson
     */
    feature("ofJson 메서드") {
        scenario("호출 시 ResumeContext에 맞는 학습 로드맵을 만들어 json list 형태로 응답") {
            val resumeContext = ResumeContext(
                careerSummary = "5년차 백엔드 개발자",
                role = "spring boot 기반 백엔드 개발",
                skills = listOf("kotlin", "spring", "aws ec2"),
            )
            val answer: List<LearningRoadMap> =
                generateLearningRoadMapUseCase
                    .ofJson(resumeContext)

            println(answer.joinToString(""))
        }
    }
})
