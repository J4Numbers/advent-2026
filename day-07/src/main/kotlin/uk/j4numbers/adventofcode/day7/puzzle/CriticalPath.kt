package uk.j4numbers.adventofcode.day7.puzzle

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day7.pojo.AbstractCoordinate
import uk.j4numbers.adventofcode.day7.pojo.DirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.IndirectCoordinate
import uk.j4numbers.adventofcode.day7.pojo.RelationalCoordinate

class CriticalPath {
    val log = KotlinLogging.logger {}

    fun discoverCriticalPathToNodeCoordinates(startNode: String, allNodes: Map<String, AbstractCoordinate>): List<AbstractCoordinate> {
        val criticalPath = mutableListOf<AbstractCoordinate>();
        val nodesToSearch = mutableListOf(startNode);
        while (nodesToSearch.isNotEmpty()) {
            val nextNode = allNodes[nodesToSearch.removeFirst()]!!;
            log.debug { "Inspecting branches from node ${nextNode.nodeId}..." }
            criticalPath.add(nextNode);
            if (nextNode is IndirectCoordinate) {
                nodesToSearch.add(nextNode.offsetNodeId);
                log.debug { "Node ${nextNode.nodeId} was an offset coordinate. Node ${nextNode.offsetNodeId} has been added to the critical path search" }
            }
            if (nextNode is RelationalCoordinate) {
                nodesToSearch.add(nextNode.betweenNodeAId);
                nodesToSearch.add(nextNode.betweenNodeBId);
                log.debug { "Node ${nextNode.nodeId} was a relational coordinate. Nodes ${nextNode.betweenNodeAId} and ${nextNode.betweenNodeBId} have been added to the critical path search" }
            }
            if (nextNode is DirectCoordinate) {
                log.debug { "Node ${nextNode.nodeId} was a direct coordinate. End of this branch" }
            }
        }
        return criticalPath.reversed();
    }

    fun backtraceNodeCoordinates(criticalPathNodes: List<AbstractCoordinate>, nodeMap: Map<String, AbstractCoordinate>): DirectCoordinate {
        criticalPathNodes.forEach { node ->
            log.debug { "Inspecting node ${node.nodeId} in critical path..." }
            if (node is IndirectCoordinate) {
                nodeMap[node.nodeId]!!.x = nodeMap[node.offsetNodeId]!!.x + node.offsetX;
                nodeMap[node.nodeId]!!.y = nodeMap[node.offsetNodeId]!!.y + node.offsetY;
                log.debug { "Node ${node.nodeId} was an indirect node. Set location to ${nodeMap[node.nodeId]!!.x},${nodeMap[node.nodeId]!!.y}" };
            }
            if (node is RelationalCoordinate) {
                nodeMap[node.nodeId]!!.x = (nodeMap[node.betweenNodeAId]!!.x + nodeMap[node.betweenNodeBId]!!.x) / 2
                nodeMap[node.nodeId]!!.y = (nodeMap[node.betweenNodeAId]!!.y + nodeMap[node.betweenNodeBId]!!.y) / 2
                log.debug { "Node ${node.nodeId} was an relational node. Set location to ${nodeMap[node.nodeId]!!.x},${nodeMap[node.nodeId]!!.y}" };
            }
            if (node is DirectCoordinate) {
                log.debug { "Node ${node.nodeId} was a direct coordinate. The coordinates were ${node.x},${node.y}" };
            }
        }
        val targetNode = nodeMap[criticalPathNodes.last().nodeId]!!;
        return DirectCoordinate(targetNode.nodeId, targetNode.x, targetNode.y)
    }

    fun investigateNodeWithinNodeMap(nodeMap: Map<String, AbstractCoordinate>, seekNode: String): DirectCoordinate {
        val criticalPath = discoverCriticalPathToNodeCoordinates(seekNode, nodeMap);
        return backtraceNodeCoordinates(criticalPath, nodeMap)
    }
}
