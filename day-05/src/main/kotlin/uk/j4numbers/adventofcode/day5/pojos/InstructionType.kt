package uk.j4numbers.adventofcode.day5.pojos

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
