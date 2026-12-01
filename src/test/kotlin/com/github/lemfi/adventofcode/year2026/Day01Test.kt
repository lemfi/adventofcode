package com.github.lemfi.adventofcode.year2026

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day01Test {

    @Test
    fun star1() {
        Assertions.assertEquals(186276, Day01.star1("""57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""))
    }

    @Test
    fun star2() {
        Assertions.assertEquals(193050, Day01.star2("""57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""))
    }
}