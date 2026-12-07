package uk.j4numbers.adventofcode.day7.puzzle

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day7.pojo.IndirectRelation
import uk.j4numbers.adventofcode.day7.pojo.NodeInformation
import uk.j4numbers.adventofcode.day7.pojo.SpacialRelation

class CriticalPath {
    val log = KotlinLogging.logger {}

    fun discoverCriticalPathToNodeCoordinates(startNode: String, allNodes: Map<String, NodeInformation>): List<String> {
        val criticalPath = mutableListOf<String>()
        val nodesToSearch = mutableListOf(startNode)
        while (nodesToSearch.isNotEmpty()) {
            val nextNode = allNodes[nodesToSearch.removeFirst()]!!
            log.debug { "Inspecting branches from node ${nextNode.nodeId}..." }
            criticalPath.add(nextNode.nodeId)
            nextNode.relations.forEach { relation ->
                if (relation is IndirectRelation) {
                    if (!criticalPath.contains(relation.offsetNodeId) && !nodesToSearch.contains(relation.offsetNodeId)) {
                        nodesToSearch.add(relation.offsetNodeId)
                        log.debug { "Node ${nextNode.nodeId} was an offset coordinate. Node ${relation.offsetNodeId} has been added to the critical path search" }
                    }
                }
                if (relation is SpacialRelation) {
                    if (!criticalPath.contains(relation.leftNodeId) && !nodesToSearch.contains(relation.leftNodeId)) {
                        nodesToSearch.add(relation.leftNodeId)
                        log.debug { "Node ${nextNode.nodeId} has a spacial relationship with node ${relation.leftNodeId} as the left node" }
                    }
                    if (!criticalPath.contains(relation.centreNodeId) && !nodesToSearch.contains(relation.centreNodeId)) {
                        nodesToSearch.add(relation.centreNodeId)
                        log.debug { "Node ${nextNode.nodeId} has a spacial relationship with node ${relation.centreNodeId} as the centre node" }
                    }
                    if (!criticalPath.contains(relation.rightNodeId) && !nodesToSearch.contains(relation.rightNodeId)) {
                        nodesToSearch.add(relation.rightNodeId)
                        log.debug { "Node ${nextNode.nodeId} has a spacial relationship with node ${relation.rightNodeId} as the right node" }
                    }
                }
            }
        }
        return criticalPath.reversed()
    }

    fun backtraceNodeCoordinates(criticalPathNodes: List<String>, nodeMap: Map<String, NodeInformation>): NodeInformation {
        var iterationCount = 0
        var undiscoveredCount = criticalPathNodes.filter { nodeId -> !nodeMap[nodeId]!!.located }.size
        do {
            criticalPathNodes.forEach { node ->
                log.debug { "Inspecting node $node in critical path..." }
                val inspectNode = nodeMap[node]!!
                inspectNode.relations.forEach { relation ->
                    if (relation is IndirectRelation) {
                        if (nodeMap[node]!!.located && nodeMap[relation.offsetNodeId]!!.located) {
                            log.debug { "Node $node has already been used to calculate the neighbour node: ${relation.offsetNodeId}'s offset" }
                        } else if (!nodeMap[node]!!.located && nodeMap[relation.offsetNodeId]!!.located) {
                            nodeMap[node]!!.x =
                                nodeMap[relation.offsetNodeId]!!.x + relation.offsetX
                            nodeMap[node]!!.y =
                                nodeMap[relation.offsetNodeId]!!.y + relation.offsetY
                            nodeMap[node]!!.located = true
                            log.debug { "Node $node was an indirect node. Set location to ${nodeMap[node]!!.x},${nodeMap[node]!!.y}" }
                        } else if (nodeMap[node]!!.located && !nodeMap[relation.offsetNodeId]!!.located) {
                            nodeMap[relation.offsetNodeId]!!.x =
                                nodeMap[node]!!.x - relation.offsetX
                            nodeMap[relation.offsetNodeId]!!.y =
                                nodeMap[node]!!.y - relation.offsetY
                            nodeMap[relation.offsetNodeId]!!.located = true
                            log.debug { "Node $node was an indirect node for an unset node (${relation.offsetNodeId}). Set location of that node to ${nodeMap[node]!!.x},${nodeMap[node]!!.y}" }
                        } else {
                            log.debug { "Could not infer offset from uninstantiated nodes $node and ${relation.offsetNodeId}" }
                        }
                    }
                    if (relation is SpacialRelation) {
                        val centreAvailable = nodeMap[relation.centreNodeId]!!.located
                        val leftAvailable = nodeMap[relation.leftNodeId]!!.located
                        val rightAvailable = nodeMap[relation.rightNodeId]!!.located

                        if (centreAvailable && leftAvailable && rightAvailable) {
                            log.debug { "Node $node has already filled out all spacial coordinates for ${relation.leftNodeId}, ${relation.centreNodeId}, ${relation.rightNodeId}" }
                        } else if (centreAvailable && leftAvailable) {
                            nodeMap[relation.rightNodeId]!!.x =
                                nodeMap[relation.centreNodeId]!!.x + (nodeMap[relation.centreNodeId]!!.x - nodeMap[relation.leftNodeId]!!.x)
                            nodeMap[relation.rightNodeId]!!.y =
                                nodeMap[relation.centreNodeId]!!.y + (nodeMap[relation.centreNodeId]!!.y - nodeMap[relation.leftNodeId]!!.y)
                            nodeMap[relation.rightNodeId]!!.located = true
                            log.debug { "Node $node - inferred location of node ${relation.rightNodeId} extended after ${relation.leftNodeId} and ${relation.centreNodeId}. Set location to ${nodeMap[relation.rightNodeId]!!.x},${nodeMap[relation.rightNodeId]!!.y}" }
                        } else if (rightAvailable && centreAvailable) {
                            nodeMap[relation.leftNodeId]!!.x =
                                nodeMap[relation.centreNodeId]!!.x + (nodeMap[relation.centreNodeId]!!.x - nodeMap[relation.rightNodeId]!!.x)
                            nodeMap[relation.leftNodeId]!!.y =
                                nodeMap[relation.centreNodeId]!!.y + (nodeMap[relation.centreNodeId]!!.y - nodeMap[relation.rightNodeId]!!.y)
                            nodeMap[relation.leftNodeId]!!.located = true
                            log.debug { "Node $node - inferred location of node ${relation.leftNodeId} extended after ${relation.rightNodeId} and ${relation.centreNodeId}. Set location to ${nodeMap[relation.leftNodeId]!!.x},${nodeMap[relation.leftNodeId]!!.y}" }
                        } else if (leftAvailable && rightAvailable) {
                            nodeMap[relation.centreNodeId]!!.x =
                                (nodeMap[relation.leftNodeId]!!.x + nodeMap[relation.rightNodeId]!!.x) / 2
                            nodeMap[relation.centreNodeId]!!.y =
                                (nodeMap[relation.leftNodeId]!!.y + nodeMap[relation.rightNodeId]!!.y) / 2
                            nodeMap[relation.centreNodeId]!!.located = true
                            log.debug { "Node $node - inferred location of node ${relation.centreNodeId} between ${relation.leftNodeId} and ${relation.rightNodeId}. Set location to ${nodeMap[relation.centreNodeId]!!.x},${nodeMap[relation.centreNodeId]!!.y}" }
                        } else {
                            log.debug { "Not enough nodes with data to infer spacial coordinates between ${relation.leftNodeId} - ${relation.centreNodeId} - ${relation.rightNodeId}" }
                        }
                    }
                }
            }
            val newUndiscoveredCount = criticalPathNodes.filter { nodeId -> !nodeMap[nodeId]!!.located }.size
            if (newUndiscoveredCount == undiscoveredCount) {
                log.warn { "No additional information was discovered as part of the critical path exploration - abandoning search" }
                break
            }
            undiscoveredCount = newUndiscoveredCount
            iterationCount += 1
            log.info { "$undiscoveredCount undiscovered coordinates (out of ${criticalPathNodes.size}) remaining after $iterationCount iterations" }
        } while(!nodeMap[criticalPathNodes.last()]!!.located)
        return nodeMap[criticalPathNodes.last()]!!
    }

    fun investigateNodeWithinNodeMap(nodeMap: Map<String, NodeInformation>, seekNode: String): NodeInformation {
        val criticalPath = discoverCriticalPathToNodeCoordinates(seekNode, nodeMap)
        return backtraceNodeCoordinates(criticalPath, nodeMap)
    }
}
