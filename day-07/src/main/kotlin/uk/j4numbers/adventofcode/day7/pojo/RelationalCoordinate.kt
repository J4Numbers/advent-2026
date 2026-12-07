package uk.j4numbers.adventofcode.day7.pojo

data class RelationalCoordinate(
    override val nodeId: String,
    val betweenNodeAId: String,
    val betweenNodeBId: String,
) : AbstractCoordinate()
