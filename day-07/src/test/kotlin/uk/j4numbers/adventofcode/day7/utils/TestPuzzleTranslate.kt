package uk.j4numbers.adventofcode.day7.utils

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import uk.j4numbers.adventofcode.day7.pojo.AbstractCoordinate
import uk.j4numbers.adventofcode.day7.pojo.DirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.IndirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.RelationalCoordinate

class TestPuzzleTranslate: FunSpec ({
    val classUnderTest = PuzzleTranslate();

    test("Confirm running translation of puzzle input generates coordinate list") {
        val inboundLines = listOf(
            "A is at 123,456",
            "B is +111,-122 from A",
            "C is between B and A",
        );
        val expectedCoordinateList = mapOf<String, AbstractCoordinate>(
            Pair("A", DirectCoordinate("A", 123L, 456L)),
            Pair("B", IndirectCoordinate("B", "A", 111L, -122L)),
            Pair("C", RelationalCoordinate("C", "B", "A")),
        )

        val discoveredCoordinates = classUnderTest.translatePuzzleInputsToAbstractCoordinates(inboundLines)

        discoveredCoordinates shouldBeEqual expectedCoordinateList
    }

    test("Confirm running translation of long-named puzzle input generates coordinate list") {
        val inboundLines = listOf(
            "ABCDEF is at 123456,987654",
            "DEFGHI is +0,-50 from ABCDEF",
            "SHOVEL is between ABCDEF and DEFGHI",
        );
        val expectedCoordinateList = mapOf<String, AbstractCoordinate>(
            Pair("ABCDEF", DirectCoordinate("ABCDEF", 123456L, 987654L)),
            Pair("DEFGHI", IndirectCoordinate("DEFGHI", "ABCDEF", 0L, -50L)),
            Pair("SHOVEL", RelationalCoordinate("SHOVEL", "ABCDEF", "DEFGHI")),
        )

        val discoveredCoordinates = classUnderTest.translatePuzzleInputsToAbstractCoordinates(inboundLines)

        discoveredCoordinates shouldBeEqual expectedCoordinateList
    }
})
