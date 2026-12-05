package uk.j4numbers.adventofcode.day5.utils

import uk.j4numbers.adventofcode.day5.pojos.Instruction
import uk.j4numbers.adventofcode.day5.pojos.InstructionType

class PuzzleTranslate {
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

    fun convertInputToInstructionSet(inputLines: List<String>): List<Instruction> {
        val instructionPattern = Regex("\\[([^]]+)]")
        val allInstructions = inputLines.map {
            line -> instructionPattern.findAll(line)
                .map { instr -> convertTextToInstruction(instr.groupValues[1]) }
                .toList()
        }

        return allInstructions.flatten()
    }
}
