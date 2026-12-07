package uk.j4numbers.adventofcode.day7.pojo

data class NodeInformation(
    val nodeId: String,
    var located: Boolean = false,
    var x: Long = -1,
    var y: Long = -1,
    var relations: MutableList<AbstractRelation> = mutableListOf(),
)
