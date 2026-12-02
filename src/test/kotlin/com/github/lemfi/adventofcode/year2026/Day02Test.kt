package com.github.lemfi.adventofcode.year2026

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day02Test {

    @Test
    fun star1() {
        Assertions.assertEquals(16, Day02.star1("""obbvb""".trimIndent()))
        Assertions.assertEquals(11, Day02.star1("""roygbv""".trimIndent()))
        Assertions.assertEquals(30, Day02.star1("""vbgyor""".trimIndent()))
        Assertions.assertEquals(35, Day02.star1("""vvvvvv""".trimIndent()))
    }

    @Test
    fun star2() {
        Assertions.assertEquals(32, Day02.star2("rybryb"))
        Assertions.assertEquals(33, Day02.star2("vrvbvg"))
        Assertions.assertEquals(55, Day02.star2("groovyyoyo"))
        Assertions.assertEquals(103, Day02.star2("roygbvroygbvroygbv"))
    }
}