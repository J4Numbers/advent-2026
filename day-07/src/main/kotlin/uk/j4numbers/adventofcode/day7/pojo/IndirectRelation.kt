package uk.j4numbers.adventofcode.day7.pojo

data class IndirectRelation(
    override val sourceNode: String,
    val offsetNodeId: String,
    val offsetX: Long,
    val offsetY: Long
) : AbstractRelation()
