package uk.j4numbers.adventofcode.day5.pojos

/**
 * The different types of instruction we have available for use
 */
enum class InstructionType {
    APPEND("append"),
    MULT("multiply"),
    DIV("divide"),
    TRANSLATE("translate"),
    OCTAL("octal"),
    DELETE("backspace");

    val instructionName: String

    constructor(instructionName: String) {
        this.instructionName = instructionName
    }
}
