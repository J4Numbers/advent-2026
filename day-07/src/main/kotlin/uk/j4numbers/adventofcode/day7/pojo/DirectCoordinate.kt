package uk.j4numbers.adventofcode.day7.pojo

data class DirectCoordinate(
    override val nodeId: String,
    override var x: Long,
    override var y: Long
) : AbstractCoordinate()
