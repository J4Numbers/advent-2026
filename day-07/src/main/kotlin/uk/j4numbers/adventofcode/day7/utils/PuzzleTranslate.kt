package uk.j4numbers.adventofcode.day7.utils

import uk.j4numbers.adventofcode.day7.pojo.AbstractCoordinate
import uk.j4numbers.adventofcode.day7.pojo.DirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.IndirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.RelationalCoordinate

/**
 * Utility class to allow for the translation of input puzzle files to some
 * data structures we're using to actually solve the puzzle
 */
class PuzzleTranslate {
    fun translatePuzzleInputsToAbstractCoordinates(inputLines: List<String>): Map<String, AbstractCoordinate> {
        val discoveredCoordinates: MutableMap<String, AbstractCoordinate> = HashMap();
        val directRegex = Regex("^([a-z]+) is at (\\d+),(\\d+)$", RegexOption.IGNORE_CASE)
        val indirectRegex = Regex("^([a-z]+) is ([+-]\\d+),([+-]\\d+) from ([a-z]+)$", RegexOption.IGNORE_CASE)
        val relationalRegex = Regex("^([a-z]+) is between ([a-z]+) and ([a-z]+)$", RegexOption.IGNORE_CASE)

        inputLines.forEach { inputLine ->
            if (inputLine.matches(directRegex)) {
                val (nodeId, xCoord, yCoord) = directRegex.find(inputLine)!!.destructured;
                discoveredCoordinates[nodeId] = DirectCoordinate(nodeId, xCoord.toLong(10), yCoord.toLong(10))
            } else if (inputLine.matches(indirectRegex)) {
                val (nodeId, offsetX, offsetY, offsetNodeId) = indirectRegex.find(inputLine)!!.destructured;
                discoveredCoordinates[nodeId] = IndirectCoordinate(nodeId, offsetNodeId, offsetX.toLong(), offsetY.toLong())
            } else if (inputLine.matches(relationalRegex)) {
                val (nodeId, betweenANodeId, betweenBNodeId) = relationalRegex.find(inputLine)!!.destructured;
                discoveredCoordinates[nodeId] = RelationalCoordinate(nodeId, betweenANodeId, betweenBNodeId)
            }
        }

        return discoveredCoordinates
    }

}
