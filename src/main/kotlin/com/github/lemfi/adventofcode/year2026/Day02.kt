package com.github.lemfi.adventofcode.year2026

import com.github.lemfi.adventofcode.processStars
import kotlin.collections.fold

object Day02 {

    private fun String?.toData() = this ?: data(2)

    fun star1(input: String?) = input.toData()
        .map { Color.fromChar(it) }
        .compute()

    fun star2(input: String?) = input.toData()
        .map { Color.fromChar(it) }
        .let { program ->
            Color.entries.associateWith { color -> program.count { it == color } }
        }
        .sortMaxDistanceColors()
        .compute()

    private fun Map<Color, Int>.sortMaxDistanceColors() =
        generateSequence((null as Color?) to this) { (last, remaining) ->
            remaining
                .filterValues { it > 0 }.keys
                .takeIf { it.isNotEmpty() }
                ?.let { availableColors ->
                    (last ?: Color.R).preferred(availableColors).let { next ->
                        next to remaining + (next to remaining.getValue(next) - 1)
                    }
                }
        }
            .mapNotNull { it.first }
            .toList()

    private fun Collection<Color>.compute() = fold(Color.R to 0) { acc, color ->
        val (last, score) = acc
        (color to score + last.distanceTo(color))
    }.second

    private enum class Color(val value: Int) {
        R(0), O(1), Y(2), G(3), B(4), V(5);

        fun distanceTo(other: Color): Int = ((other.value - value - 1).mod(6)) + 1

        fun preferred(available: Collection<Color>) = available.maxBy { color -> distanceTo(color) }

        companion object {

            fun fromChar(c: Char) = when (c) {
                'r' -> R
                'o' -> O
                'y' -> Y
                'g' -> G
                'b' -> B
                'v' -> V
                else -> error("Unknown color: $c")
            }
        }
    }
}

fun main() {
    processStars(Day02::star1, Day02::star2)
}
