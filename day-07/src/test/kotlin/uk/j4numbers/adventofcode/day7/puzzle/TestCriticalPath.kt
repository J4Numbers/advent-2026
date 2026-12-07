package uk.j4numbers.adventofcode.day7.puzzle

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import uk.j4numbers.adventofcode.day7.pojo.AbstractCoordinate
import uk.j4numbers.adventofcode.day7.pojo.DirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.IndirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.RelationalCoordinate
import uk.j4numbers.adventofcode.day7.utils.PuzzleTranslate

class TestCriticalPath: FunSpec ({
    val classUnderTest = CriticalPath();

    test("Looking up the critical path of a direct coordinate returns itself") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10L, 10L)),
            Pair("B", DirectCoordinate("B", 50L, 20L)),
        );
        val nodeToSeek = "A"
        val expectedCriticalPath = listOf(DirectCoordinate("A", 10L, 10L))

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Looking up the critical path of an indirect coordinate returns the coordinate chain") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10L, 10L)),
            Pair("B", IndirectCoordinate("B", "A", 50L, 20L)),
            Pair("C", IndirectCoordinate("C", "B", 100L, -50L)),
        );
        val nodeToSeek = "C"
        val expectedCriticalPath = listOf(
            DirectCoordinate("A", 10L, 10L),
            IndirectCoordinate("B", "A", 50L, 20L),
            IndirectCoordinate("C", "B", 100L, -50L),
        )

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Looking up the critical path of a relational coordinate returns all discovered coordinates in the chain") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10L, 10L)),
            Pair("B", DirectCoordinate("B", 50L, 20L)),
            Pair("C", RelationalCoordinate("C", "B", "A")),
            Pair("D", DirectCoordinate("D", 100L, 40L)),
            Pair("E", DirectCoordinate("E", 5L, 90L)),
            Pair("F", RelationalCoordinate("F", "E", "D")),
            Pair("G", RelationalCoordinate("G", "C", "F")),
        );
        val nodeToSeek = "G"
        val expectedCriticalPath = listOf(
            DirectCoordinate("D", 100L, 40L),
            DirectCoordinate("E", 5L, 90L),
            DirectCoordinate("A", 10L, 10L),
            DirectCoordinate("B", 50L, 20L),
            RelationalCoordinate("F", "E", "D"),
            RelationalCoordinate("C", "B", "A"),
            RelationalCoordinate("G", "C", "F"),
        )

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Looking up the critical path of a reversed lookup still returns the critical path") {
        val inboundNodes = mapOf(
            Pair("B", DirectCoordinate("B", 100, 100)),
            Pair("B", IndirectCoordinate("B", "A", 50,-10)),
            Pair("X", IndirectCoordinate("X", "A", 10,20)),
        );
    }

    test("Backtracking local direct coordinate simply returns the coordinates") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10L, 10L)),
            Pair("B", DirectCoordinate("B", 50L, 20L)),
        );
        val inboundCriticalPath = listOf(
            DirectCoordinate("A", 10L, 10L),
        )
        val expectedCoords = DirectCoordinate("A", 10L, 10L)

        val discoveredCoords = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredCoords shouldBeEqual expectedCoords
    }

    test("Backtracking indirect coordinate builds on a known direct coordinate") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10L, 10L)),
            Pair("B", IndirectCoordinate("B", "A", 50L, 20L)),
            Pair("C", IndirectCoordinate("C", "B", 100L, -50L)),
        );
        val inboundCriticalPath = listOf(
            DirectCoordinate("A", 10L, 10L),
            IndirectCoordinate("B", "A", 50L, 20L),
            IndirectCoordinate("C", "B", 100L, -50L),
        )
        // B = 60 / 30
        // C = 160 / -20
        val expectedCoords = DirectCoordinate("C", 160L, -20L)

        val discoveredCoords = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredCoords shouldBeEqual expectedCoords
    }

    test("Backtracking relational coordinates returns a final accurate coordinate") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10L, 10L)),
            Pair("B", DirectCoordinate("B", 50L, 30L)),
            Pair("C", RelationalCoordinate("C", "B", "A")),
            Pair("D", DirectCoordinate("D", 100L, 40L)),
            Pair("E", DirectCoordinate("E", 20L, 100L)),
            Pair("F", RelationalCoordinate("F", "E", "D")),
            Pair("G", RelationalCoordinate("G", "C", "F")),
        );
        val inboundCriticalPath = listOf(
            DirectCoordinate("D", 100L, 40L),
            DirectCoordinate("E", 20L, 100L),
            DirectCoordinate("A", 10L, 10L),
            DirectCoordinate("B", 50L, 30L),
            RelationalCoordinate("F", "E", "D"),
            RelationalCoordinate("C", "B", "A"),
            RelationalCoordinate("G", "C", "F"),
        )
        // E / D bisect = 60 / 70
        // A / B bisect = 30 / 20
        // C / F bisect = 45 / 45
        val expectedCoords = DirectCoordinate("G", 45L, 45L)

        val discoveredCoords = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredCoords shouldBeEqual expectedCoords
    }

    test("Looking up the coordinates of a specific node within a tree gives the returned coordinates") {
        val inboundNodes = mapOf(
            Pair("A", DirectCoordinate("A", 10606, 13707)),
            Pair("B", IndirectCoordinate("B", "A", 17, -161)),
            Pair("C", IndirectCoordinate("C", "D", -91, 60)),
            Pair("E", DirectCoordinate("E", 10379, 13888)),
            Pair("G", IndirectCoordinate("G", "H", 0, 0)),
            Pair("SHOVEL", RelationalCoordinate("SHOVEL", "F", "C")),
            Pair("F", DirectCoordinate("F", 9960, 13817)),
            Pair("D", RelationalCoordinate("D", "E", "B")),
        )
        val seekNode = "SHOVEL"
        val expectedCoords = DirectCoordinate("SHOVEL", 10185, 13797)

        val discoveredCoords = classUnderTest.investigateNodeWithinNodeMap(inboundNodes, seekNode)

        discoveredCoords shouldBeEqual expectedCoords
    }
})
