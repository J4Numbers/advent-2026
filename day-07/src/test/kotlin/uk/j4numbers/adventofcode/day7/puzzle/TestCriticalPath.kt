package uk.j4numbers.adventofcode.day7.puzzle

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.equals.shouldBeEqual
import uk.j4numbers.adventofcode.day7.pojo.IndirectRelation
import uk.j4numbers.adventofcode.day7.pojo.NodeInformation
import uk.j4numbers.adventofcode.day7.pojo.SpacialRelation

class TestCriticalPath: FunSpec ({
    val classUnderTest = CriticalPath()

    test("Looking up the critical path of a direct coordinate returns itself") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L)),
            Pair("B", NodeInformation("B", true, 50L, 20L)),
        )
        val nodeToSeek = "A"
        val expectedCriticalPath = listOf("A")

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Looking up the critical path of an indirect coordinate returns the coordinate chain") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L, relations = mutableListOf(
                IndirectRelation("A", "B", -50L, -20L),
            ))),
            Pair("B", NodeInformation("B", relations = mutableListOf(
                IndirectRelation("B", "A", 50L, 20L),
                IndirectRelation("C", "B", -100L, 50L),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                IndirectRelation("C", "B", 100L, -50L),
            ))),
        )
        val nodeToSeek = "C"
        val expectedCriticalPath = listOf("A", "B", "C")

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Looking up the critical path of a relational coordinate returns all discovered coordinates in the chain") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L, relations = mutableListOf(
                SpacialRelation("A", "B", "C", "A"),
            ))),
            Pair("B", NodeInformation("B", true, 50L, 20L, relations = mutableListOf(
                SpacialRelation("B", "B", "C", "A"),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                SpacialRelation("C", "B", "C", "A"),
                SpacialRelation("C", "C", "G", "F"),
            ))),
            Pair("D", NodeInformation("D", true, 100L, 40L, relations = mutableListOf(
                SpacialRelation("D", "E", "F", "D"),
            ))),
            Pair("E", NodeInformation("E", true, 5L, 90L, relations = mutableListOf(
                SpacialRelation("E", "E", "F", "D"),
            ))),
            Pair("F", NodeInformation("F", relations = mutableListOf(
                SpacialRelation("F", "E", "F", "D"),
                SpacialRelation("F", "C", "G", "F"),
            ))),
            Pair("G", NodeInformation("G", relations = mutableListOf(
                SpacialRelation("G", "C", "G", "F")
            ))),
        )
        val nodeToSeek = "G"
        val expectedCriticalPath = listOf("D", "E", "A", "B", "F", "C", "G")

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Looking up the critical path of a reversed lookup still returns the critical path") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", relations = mutableListOf(
                IndirectRelation("A", "B", -50, 10),
                IndirectRelation("A", "X", -10, -20),
            ))),
            Pair("B", NodeInformation("B", true, 100, 100, relations = mutableListOf(
                IndirectRelation("B", "A", 50, -10),
            ))),
            Pair("X", NodeInformation("X", relations = mutableListOf(
                IndirectRelation("X", "A", 10,20),
            ))),
        )
        val nodeToSeek = "X"
        val expectedCriticalPath = listOf("B", "A", "X")

        val discoveredPath = classUnderTest.discoverCriticalPathToNodeCoordinates(nodeToSeek, inboundNodes)

        discoveredPath shouldBeEqual expectedCriticalPath
    }

    test("Backtracking local direct coordinate simply returns the coordinates") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L)),
            Pair("B", NodeInformation("B", true, 50L, 20L)),
        )
        val inboundCriticalPath = listOf("A")
        val expectedNode = NodeInformation("A", true, 10L, 10L)

        val discoveredNode = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredNode shouldBeEqual expectedNode
    }

    test("Backtracking indirect coordinate builds on a known direct coordinate") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L, relations = mutableListOf(
                IndirectRelation("A", "B", -50L, -20L),
            ))),
            Pair("B", NodeInformation("B", relations = mutableListOf(
                IndirectRelation("B", "A", 50L, 20L),
                IndirectRelation("B", "C", -100L, 50L),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                IndirectRelation("C", "B", 100L, -50L),
            ))),
        )
        val inboundCriticalPath = listOf("A", "B", "C")
        // B = 60 / 30
        // C = 160 / -20
        val expectedNode = NodeInformation("C", true, 160L, -20L, mutableListOf(
            IndirectRelation("C", "B", 100L, -50L),
        ))

        val discoveredNode = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredNode shouldBeEqual expectedNode
    }

    test("Backtracking single relational coordinates returns an accurate midpoint") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L, relations = mutableListOf(
                SpacialRelation("A", "B", "C", "A"),
            ))),
            Pair("B", NodeInformation("B", true, 50L, 30L, relations = mutableListOf(
                SpacialRelation("B", "B", "C", "A"),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                SpacialRelation("C", "B", "C", "A"),
            ))),
        )
        val inboundCriticalPath = listOf("A", "B", "C")
        val expectedNode = NodeInformation("C", true, 30L, 20L, mutableListOf(
            SpacialRelation("C", "B", "C", "A"),
        ))

        val discoveredNode = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredNode shouldBeEqual expectedNode
    }

    test("Backtracking relational coordinates returns a final accurate coordinate") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10L, 10L, relations = mutableListOf(
                SpacialRelation("A", "B", "C", "A"),
            ))),
            Pair("B", NodeInformation("B", true, 50L, 30L, relations = mutableListOf(
                SpacialRelation("B", "B", "C", "A"),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                SpacialRelation("C", "B", "C", "A"),
                SpacialRelation("C", "C", "G", "F"),
            ))),
            Pair("D", NodeInformation("D", true, 100L, 40L, relations = mutableListOf(
                SpacialRelation("D", "E", "F", "D"),
            ))),
            Pair("E", NodeInformation("E", true, 20L, 100L, relations = mutableListOf(
                SpacialRelation("E", "E", "F", "D"),
            ))),
            Pair("F", NodeInformation("F", relations = mutableListOf(
                SpacialRelation("F", "E", "F", "D"),
                SpacialRelation("F", "C", "G", "F"),
            ))),
            Pair("G", NodeInformation("G", relations = mutableListOf(
                SpacialRelation("G", "C", "G", "F")
            ))),
        )
        val inboundCriticalPath = listOf("D", "E", "A", "B", "F", "C", "G")
        // E / D bisect = 60 / 70
        // A / B bisect = 30 / 20
        // C / F bisect = 45 / 45
        val expectedNode = NodeInformation("G", true, 45L, 45L, mutableListOf(
            SpacialRelation("G", "C", "G", "F")
        ))

        val discoveredNode = classUnderTest.backtraceNodeCoordinates(inboundCriticalPath, inboundNodes)

        discoveredNode shouldBeEqual expectedNode
    }


    test("Looking up the coordinates of a specific node within a tree gives the returned coordinates") {
        val inboundNodes = mapOf(
            Pair("A", NodeInformation("A", true, 10606, 13707, relations = mutableListOf(
                IndirectRelation("A", "B", -17, 161)
            ))),
            Pair("B", NodeInformation("B", relations = mutableListOf(
                IndirectRelation("B", "A", 17, -161),
                SpacialRelation("B", "E", "D", "B"),
            ))),
            Pair("C", NodeInformation("C", relations = mutableListOf(
                IndirectRelation("C", "D", -91, 60),
                SpacialRelation("C", "F", "SHOVEL", "C"),
            ))),
            Pair("E", NodeInformation("E", true, 10379, 13888, relations = mutableListOf(
                SpacialRelation("E", "E", "D", "B"),
            ))),
            Pair("G", NodeInformation("G", relations = mutableListOf(
                IndirectRelation("G", "H", 0, 0),
            ))),
            Pair("SHOVEL", NodeInformation("SHOVEL", relations = mutableListOf(
                SpacialRelation("SHOVEL", "F", "SHOVEL", "C"),
            ))),
            Pair("F", NodeInformation("F", true, 9960, 13817, relations = mutableListOf(
                SpacialRelation("F", "F", "SHOVEL", "C"),
            ))),
            Pair("D", NodeInformation("D", relations = mutableListOf(
                SpacialRelation("D", "E", "D", "B"),
                IndirectRelation("D", "C", 91, -60),
            ))),
        )
        val seekNode = "SHOVEL"
        val expectedNode = NodeInformation("SHOVEL", true, 10185, 13797, mutableListOf(
            SpacialRelation("SHOVEL", "F", "SHOVEL", "C"),
        ))

        val discoveredNode = classUnderTest.investigateNodeWithinNodeMap(inboundNodes, seekNode)

        discoveredNode shouldBeEqual expectedNode
    }
})
