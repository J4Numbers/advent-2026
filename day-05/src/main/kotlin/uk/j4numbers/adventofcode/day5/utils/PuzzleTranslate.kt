package uk.j4numbers.adventofcode.day5.utils

import uk.j4numbers.adventofcode.day5.pojos.Instruction
import uk.j4numbers.adventofcode.day5.pojos.InstructionType

/**
 * Utility class to allow for the translation of input puzzle files to some
 * data structures we're using to actually solve the puzzle
 */
class PuzzleTranslate {
    /**
     * Convert some base text from an input into an instruction.
     *
     * @param inputText The text we're converting - usually passed from the other
     * convertToInstructionSet function
     * @return An object representation of what the instruction has translated into
     */
    fun convertTextToInstruction(inputText: String): Instruction {
        return when {
            inputText.equals("bksp", ignoreCase = true) -> Instruction(InstructionType.DELETE)
            inputText.equals("oct", ignoreCase = true) -> Instruction(InstructionType.OCTAL)
            inputText.startsWith("/") -> Instruction(InstructionType.DIV, inputText.substring(1).toInt())
            inputText.startsWith("*") -> Instruction(InstructionType.MULT, inputText.substring(1).toInt())
            inputText.contains("->") -> Instruction(InstructionType.TRANSLATE, inputText.substring(0, 1).toInt(), inputText.substring(3, 4).toInt())
            else -> Instruction(InstructionType.APPEND, inputText.toInt())
        }
    }

    /**
     * When given a set of input lines from a file, convert them into the list of
     * possible instructions we're going to be following later
     *
     * @param inputLines The lines we've read from an input file somewhere
     * @return A list of instructions which we're going to operate with later
     */
    fun convertInputToInstructionSet(inputLines: List<String>): List<Instruction> {
        // An instruction is always enclosed with `[]`, so look for those and strip them
        // when translating the instruction down
        val instructionPattern = Regex("\\[([^]]+)]")
        val allInstructions = inputLines.map {
            line -> instructionPattern.findAll(line)
                .map { instr -> convertTextToInstruction(instr.groupValues[1]) }
                .toList()
        }

        return allInstructions.flatten()
    }
}
