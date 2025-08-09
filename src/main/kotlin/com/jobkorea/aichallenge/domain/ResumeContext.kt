package com.jobkorea.aichallenge.domain

/**
 * @property careerSummary 경력 요약
 * @property role 수행 직무
 * @property skills 보유 기술 스킬 리스트
 */
class ResumeContext(
    val careerSummary: String,
    val role: String,
    val skills: List<String>
) {
}
