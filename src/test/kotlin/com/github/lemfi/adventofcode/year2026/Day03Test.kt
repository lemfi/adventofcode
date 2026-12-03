package com.github.lemfi.adventofcode.year2026

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class Day03Test {

    @Test
    fun star1() {
        Assertions.assertEquals(
            1, Day03.star1(
                """#...#
.....
.....
.....
#...#"""
            )
        )

        Assertions.assertEquals(
            1, Day03.star1(
                """.#..#
.....
.....
.#..#
....."""
            )
        )

        Assertions.assertEquals(
            1, Day03.star1(
                """.....
.....
.##..
.##..
....."""
            )
        )

        Assertions.assertEquals(
            1, Day03.star1(
                """#.###
.##.#
##.##
.#.#.
.##.#"""
            )
        )

        Assertions.assertEquals(
            2, Day03.star1(
                """#..#
.##.
.##.
#..#"""
            )
        )

        Assertions.assertEquals(
            2, Day03.star1(
                """#...#
.....
..#.#
.....
#.#.#"""
            )
        )

        Assertions.assertEquals(
            2, Day03.star1(
                """#...#..
.......
..#...#
.......
#...#..
.......
..#...#"""
            )
        )

        Assertions.assertEquals(
            2, Day03.star1(
                """.##..
.##.#
.....
#.##.
..##."""
            )
        )

        Assertions.assertEquals(
            5, Day03.star1(
                """#.#.#
.....
#.#.#
.....
#.#.#"""
            )
        )

        Assertions.assertEquals(
            30, Day03.star1(
                """#####
#####
#####
#####
#####"""
            )
        )
    }

    @Test
    fun star2() {
        Assertions.assertEquals(1, Day03.star2("""#...#
.....
.....
.....
#...#"""))

        Assertions.assertEquals(1, Day03.star2(""".#...
....#
.....
#....
...#."""))

        Assertions.assertEquals(1, Day03.star2("""..#..
.....
#...#
.....
..#.."""))

        Assertions.assertEquals(1, Day03.star2("""....#..
.......
#......
.......
......#
.......
..#...."""))

        Assertions.assertEquals(6, Day03.star2("""#..#..#
.......
.......
#..#..#
.......
.......
#..#..#"""))

        Assertions.assertEquals(6, Day03.star2("""..#....
....#..
.#....#
...#...
#....#.
..#....
....#.."""))

        Assertions.assertEquals(5, Day03.star2("""#.###
.##.#
##.##
.#.#.
.##.#"""))

        Assertions.assertEquals(196, Day03.star2("""#######
#######
#######
#######
#######
#######
#######"""))

    }
}