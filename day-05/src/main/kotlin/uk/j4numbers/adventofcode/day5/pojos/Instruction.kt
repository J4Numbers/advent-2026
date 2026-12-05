package uk.j4numbers.adventofcode.day5.pojos

/**
 * Data class representation of an instruction, which is made up of a type and
 * up to two additional values to associate with the instruction.
 */
data class Instruction(val instructionType: InstructionType, val aVal: Int? = 0, val bVal: Int? = 0)
