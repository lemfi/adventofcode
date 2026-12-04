package com.github.lemfi.adventofcode.year2026

import com.github.lemfi.adventofcode.processStars
import kotlin.collections.windowed

object Day04 {

    private fun String?.toData() = this ?: data(4)

    fun star1(input: String?) = input.toData()
        .lines()
        .sumOf { it.findSmallestPattern() }

    fun star2(input: String?) = input.toData()
        .replace("\n", "")
        .findSmallestPattern()

    fun String.findSmallestPattern() =
        toList().run {
            (1..length).first {
                windowed(it, it, true).isValid()
            }
        }

    fun List<List<Char>>.isValid(): Boolean =
        foldIndexed(true) { index, valid, pattern ->
            if (!valid) false
            else filterIndexed { i, _ -> i != index }.all { it isEquivalentTo pattern }
        }

    private infix fun List<Char>.isEquivalentTo(other: List<Char>) = foldIndexed(true) { index, equiv, c ->
        equiv && (c == '?' || other.size <= index || other[index] == c || other[index] == '?')
    }
}

fun main() {
    processStars(Day04::star1, Day04::star2)
}
