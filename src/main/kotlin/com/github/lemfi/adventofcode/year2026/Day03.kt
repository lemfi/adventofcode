package com.github.lemfi.adventofcode.year2026

import com.github.lemfi.adventofcode.processStars
import com.github.lemfi.adventofcode.stuff.Coordinate

object Day03 {

    private fun String?.toData() = this ?: data(3)

    fun star1(input: String?) = input
        .toData()
        .toCoordinates()
        .countSquares(::countSquares1)

    fun star2(input: String?) = input
        .toData()
        .toCoordinates()
        .countSquares(::countSquares2)

    private fun countSquares1(grid: Collection<Coordinate>, p1: Coordinate): Long =
        grid.sumOf { p2 ->
            if (p2.x > p1.x && p2.y == p1.y) {
                val distance = p2.x - p1.x
                val p3 = Coordinate(p1.x, p1.y + distance)
                val p4 = Coordinate(p2.x, p2.y + distance)

                if (grid.contains(p3) && grid.contains(p4)) 1L else 0L
            } else 0L
        }

    private fun countSquares2(grid: Collection<Coordinate>, p1: Coordinate): Long =
        grid.sumOf { p2 ->
            if (p2.x > p1.x && p2.y >= p1.y) {
                val p3 = Coordinate(p2.x - (p2.y - p1.y), p2.y - (p1.x - p2.x))
                val p4 = Coordinate(p3.x - (p3.y - p2.y), p3.y - (p2.x - p3.x))
                if (grid.contains(p3) && grid.contains(p4)) 1L
                else 0L
            } else 0L
        }

    private fun String.toCoordinates() = lines().flatMapIndexed { y, line ->
        line.mapIndexedNotNull { x, c ->
            if (c == '.') null else Coordinate(x, y)
        }
    }

    private fun Collection<Coordinate>.countSquares(method: (Collection<Coordinate>, Coordinate) -> Long) =
        sumOf { point -> method(this, point) }

}

fun main() {
    processStars(Day03::star1, Day03::star2)
}
