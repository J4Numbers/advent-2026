package uk.j4numbers.adventofcode.day7.utils

import uk.j4numbers.adventofcode.day7.pojo.IndirectRelation
import uk.j4numbers.adventofcode.day7.pojo.NodeInformation
import uk.j4numbers.adventofcode.day7.pojo.SpacialRelation

/**
 * Utility class to allow for the translation of input puzzle files to some
 * data structures we're using to actually solve the puzzle
 */
class PuzzleTranslate {
    fun translatePuzzleInputsToAbstractCoordinates(inputLines: List<String>): Map<String, NodeInformation> {
        val discoveredCoordinates: MutableMap<String, NodeInformation> = HashMap()
        val directRegex = Regex("^([a-z]+) is at (\\d+),(\\d+)$", RegexOption.IGNORE_CASE)
        val indirectRegex = Regex("^([a-z]+) is ([+-]\\d+),([+-]\\d+) from ([a-z]+)$", RegexOption.IGNORE_CASE)
        val relationalRegex = Regex("^([a-z]+) is between ([a-z]+) and ([a-z]+)$", RegexOption.IGNORE_CASE)

        inputLines.forEach { inputLine ->
            if (inputLine.matches(directRegex)) {
                val (nodeId, xCoord, yCoord) = directRegex.find(inputLine)!!.destructured
                if (!discoveredCoordinates.containsKey(nodeId)) {
                    discoveredCoordinates[nodeId] = NodeInformation(nodeId)
                }
                discoveredCoordinates[nodeId]!!.located = true
                discoveredCoordinates[nodeId]!!.x = xCoord.toLong(10)
                discoveredCoordinates[nodeId]!!.y = yCoord.toLong(10)
            } else if (inputLine.matches(indirectRegex)) {
                val (nodeId, offsetX, offsetY, offsetNodeId) = indirectRegex.find(inputLine)!!.destructured
                if (!discoveredCoordinates.containsKey(nodeId)) {
                    discoveredCoordinates[nodeId] = NodeInformation(nodeId)
                }
                if (!discoveredCoordinates.containsKey(offsetNodeId)) {
                    discoveredCoordinates[offsetNodeId] = NodeInformation(offsetNodeId)
                }
                discoveredCoordinates[nodeId]!!.relations.add(
                    IndirectRelation(nodeId, offsetNodeId, offsetX.toLong(10), offsetY.toLong(10)))
                discoveredCoordinates[offsetNodeId]!!.relations.add(
                    IndirectRelation(offsetNodeId, nodeId, offsetX.toLong(10) * -1, offsetY.toLong(10) * -1))
            } else if (inputLine.matches(relationalRegex)) {
                val (nodeId, leftNodeId, rightNodeId) = relationalRegex.find(inputLine)!!.destructured
                if (!discoveredCoordinates.containsKey(nodeId)) {
                    discoveredCoordinates[nodeId] = NodeInformation(nodeId)
                }
                if (!discoveredCoordinates.containsKey(leftNodeId)) {
                    discoveredCoordinates[leftNodeId] = NodeInformation(leftNodeId)
                }
                if (!discoveredCoordinates.containsKey(rightNodeId)) {
                    discoveredCoordinates[rightNodeId] = NodeInformation(rightNodeId)
                }
                discoveredCoordinates[nodeId]!!.relations.add(
                    SpacialRelation(nodeId, leftNodeId, nodeId, rightNodeId))
                discoveredCoordinates[leftNodeId]!!.relations.add(
                    SpacialRelation(leftNodeId, leftNodeId, nodeId, rightNodeId))
                discoveredCoordinates[rightNodeId]!!.relations.add(
                    SpacialRelation(rightNodeId, leftNodeId, nodeId, rightNodeId))
            }
        }

        return discoveredCoordinates
    }

}
