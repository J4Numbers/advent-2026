package uk.j4numbers.adventofcode.day7.pojo

abstract class AbstractCoordinate {
    abstract val nodeId: String
    open var x: Long = -1
    open var y: Long = -1
}
