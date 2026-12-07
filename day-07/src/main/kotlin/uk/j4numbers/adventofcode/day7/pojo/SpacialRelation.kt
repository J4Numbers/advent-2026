package uk.j4numbers.adventofcode.day7.pojo

data class SpacialRelation(
    override val sourceNode: String,
    val leftNodeId: String,
    val centreNodeId: String,
    val rightNodeId: String,
) : AbstractRelation()
