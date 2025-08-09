package com.jobkorea.aichallenge.common

import io.kotest.core.spec.style.FeatureSpec
import io.kotest.matchers.shouldBe

class StringTest : FeatureSpec({

    feature("삼중 따옴표 문자열 더하기") {
        val a = """
                aaa
            """.trimIndent()

        val b = """
                bbb
            """.trimIndent()

        // 위에 한 줄 띄어쓰기
        val c = """
            
            ccc
        """.trimIndent()

        scenario("단순히 더하면 그대로 붙어서 나옴") {
            a + b shouldBe """
                aaabbb
            """.trimIndent()
        }

        scenario("한줄 띄어쓰는 방법 1: 중간에 \n을 넣으면 됨") {
            a + "\n" + b shouldBe """
                aaa
                bbb
            """.trimIndent()
        }

        scenario("한줄 띄어쓰는 방법 2: 앞 문자열이나 뒷 문자열에 줄바꿈을 넣고 더하면 됨") {
            a + c shouldBe """
                aaa
                ccc
            """.trimIndent()
        }
    }
})
