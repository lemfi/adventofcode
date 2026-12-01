package com.github.lemfi.adventofcode.year2026

import com.github.lemfi.adventofcode.processStars

object Day01 {

    private fun String?.toData() = this ?: data(1)

    fun star1(input: String?) = input
        .toSortedList()
        .takeLast(3)
        .toResult()

    fun star2(input: String?) =  input
        .toSortedList()
        .take(3)
        .toResult()

    private fun String?.toSortedList(): List<Long> = toData().lines()
            .map { it.toLong() }
            .groupBy { it }.values
            .sortedBy { it.size }
            .map { it.first() }

    private fun List<Long>.toResult(): Long = reduce { a, b -> a * b }
}

fun main() {
    processStars(Day01::star1, Day01::star2)
}
