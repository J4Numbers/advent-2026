package uk.j4numbers.adventofcode.day7.utils

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import uk.j4numbers.adventofcode.day7.pojo.IndirectRelation
import uk.j4numbers.adventofcode.day7.pojo.NodeInformation
import uk.j4numbers.adventofcode.day7.pojo.SpacialRelation

class TestPuzzleTranslate: FunSpec ({
    val classUnderTest = PuzzleTranslate()

    test("Confirm running translation of puzzle input generates coordinate list") {
        val inboundLines = listOf(
            "A is at 123,456",
            "B is +111,-122 from A",
            "C is between B and A",
        )
        val expectedCoordinateList = mapOf(
            Pair("A", NodeInformation("A", true, 123L, 456L, relations = mutableListOf(
                IndirectRelation("A", "B", -111L, 122L),
                SpacialRelation("A", "B", "C", "A"),
            ))),
            Pair("B", NodeInformation("B", relations=mutableListOf(
                IndirectRelation("B", "A", 111L, -122L),
                SpacialRelation("B", "B", "C", "A"),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                SpacialRelation("C", "B", "C", "A")
            ))),
        )

        val discoveredCoordinates = classUnderTest.translatePuzzleInputsToAbstractCoordinates(inboundLines)

        discoveredCoordinates shouldBeEqual expectedCoordinateList
    }

    test("Confirm running translation of long-named puzzle input generates coordinate list") {
        val inboundLines = listOf(
            "ABCDEF is at 123456,987654",
            "DEFGHI is +0,-50 from ABCDEF",
            "SHOVEL is between ABCDEF and DEFGHI",
        )
        val expectedCoordinateList = mapOf(
            Pair("ABCDEF", NodeInformation("ABCDEF", true, 123456L, 987654L, relations = mutableListOf(
                IndirectRelation("ABCDEF", "DEFGHI", 0L, 50L),
                SpacialRelation("ABCDEF", "ABCDEF", "SHOVEL", "DEFGHI"),
            ))),
            Pair("DEFGHI", NodeInformation("DEFGHI", relations = mutableListOf(
                IndirectRelation("DEFGHI", "ABCDEF", 0L, -50L),
                SpacialRelation("DEFGHI", "ABCDEF", "SHOVEL", "DEFGHI"),
            ))),
            Pair("SHOVEL", NodeInformation("SHOVEL", relations = mutableListOf(
                SpacialRelation("SHOVEL", "ABCDEF", "SHOVEL", "DEFGHI"),
            ))),
        )

        val discoveredCoordinates = classUnderTest.translatePuzzleInputsToAbstractCoordinates(inboundLines)

        discoveredCoordinates shouldBeEqual expectedCoordinateList
    }

    test("Confirm running translation of puzzle input with many relations of a single node generates many relations for node") {
        val inboundLines = listOf(
            "ABCDEF is at 123456,987654",
            "ABCDEF is +0,-50 from DEFGHI",
            "ABCDEF is between DEFGHI and JKLMNO",
            "SHOVEL is +50,-10 from JKLMNO",
        )
        val expectedCoordinateList = mapOf(
            Pair("ABCDEF", NodeInformation("ABCDEF", true, 123456L, 987654L, relations = mutableListOf(
                IndirectRelation("ABCDEF", "DEFGHI", 0, -50),
                SpacialRelation("ABCDEF", "DEFGHI", "ABCDEF", "JKLMNO"),
            ))),
            Pair("DEFGHI", NodeInformation("DEFGHI", relations = mutableListOf(
                IndirectRelation("DEFGHI", "ABCDEF", 0L, 50L),
                SpacialRelation("DEFGHI", "DEFGHI", "ABCDEF", "JKLMNO"),
            ))),
            Pair("JKLMNO", NodeInformation("JKLMNO", relations = mutableListOf(
                SpacialRelation("JKLMNO", "DEFGHI", "ABCDEF", "JKLMNO"),
                IndirectRelation("JKLMNO", "SHOVEL", -50, 10),
            ))),
            Pair("SHOVEL", NodeInformation("SHOVEL", relations = mutableListOf(
                IndirectRelation("SHOVEL", "JKLMNO", 50, -10),
            ))),
        )

        val discoveredCoordinates = classUnderTest.translatePuzzleInputsToAbstractCoordinates(inboundLines)

        discoveredCoordinates shouldBeEqual expectedCoordinateList
    }
})
