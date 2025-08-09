package com.jobkorea.aichallenge.usecase

import com.jobkorea.aichallenge.domain.ResumeContext
import io.kotest.core.spec.style.FeatureSpec
import kotlinx.coroutines.reactor.awaitSingleOrNull
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class LearningRoadMapUseCaseTest(
    private val learningRoadMapUseCase: LearningRoadMapUseCase
) : FeatureSpec({

    feature("generateLearningRoadMap") {
        scenario("호출 시 ResumeContext에 맞는 학습 로드맵을 만들어 준다") {
            val resumeContext = ResumeContext(
                careerSummary = "5년차 백엔드 개발자",
                role = "spring boot 기반 백엔드 개발",
                skills = listOf("kotlin", "spring", "aws ec2"),
            )
            val answer: List<String> =
                learningRoadMapUseCase
                    .generateLearningRoadMap(resumeContext)
                    .collectList()
                    .awaitSingleOrNull()
                    ?: throw IllegalStateException()

            println(answer.joinToString(""))
        }
    }
})
