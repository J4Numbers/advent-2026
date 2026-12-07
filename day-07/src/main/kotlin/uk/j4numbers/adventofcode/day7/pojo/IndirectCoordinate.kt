package uk.j4numbers.adventofcode.day7.pojo

data class IndirectCoordinate(
    override val nodeId: String,
    val offsetNodeId: String,
    val offsetX: Long,
    val offsetY: Long
) : AbstractCoordinate()
