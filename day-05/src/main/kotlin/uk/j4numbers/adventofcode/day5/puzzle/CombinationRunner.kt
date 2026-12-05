package uk.j4numbers.adventofcode.day5.puzzle

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day5.pojos.Instruction
import uk.j4numbers.adventofcode.day5.pojos.InstructionType

class CombinationRunner {
    val instructionValueCache: MutableMap<Pair<Int, Int>, List<Int>> = HashMap()
    val log = KotlinLogging.logger {}

    fun executeInstruction(startVal: Int, instruction: Instruction): Int {
        return when (instruction.instructionType) {
            InstructionType.APPEND -> (startVal.toString() + instruction.aVal.toString()).toInt()
            InstructionType.MULT -> startVal * (instruction.aVal ?: 1)
            InstructionType.DIV -> startVal / (instruction.aVal ?: 1)
            InstructionType.TRANSLATE -> (startVal.toString().replace(instruction.aVal.toString(), instruction.bVal.toString())).toInt()
            InstructionType.OCTAL -> startVal.toString(8).toInt()
            InstructionType.DELETE -> {
                if (startVal > 9) {
                    startVal.toString().substring(0, startVal.toString().length - 1).toInt()
                } else {
                    0
                }
            }
        }
    }

    fun recurseInstructionTargets(startVal: Int, remainingInstructions: Int, availableInstructions: List<Instruction>): List<Int> {
        if (remainingInstructions < 1) {
            return listOf(startVal)
        }
        if (instructionValueCache.containsKey(Pair(startVal, remainingInstructions))) {
            log.debug {"Cache HIT for start val of $startVal with $remainingInstructions remaining instructions - ${instructionValueCache[Pair(startVal, remainingInstructions)]}"}
            return instructionValueCache[Pair(startVal, remainingInstructions)] ?: listOf(1)
        }
        val discoveredTargets = mutableListOf<Int>()
        availableInstructions.forEach { instr ->
            val newVal = executeInstruction(startVal, instr)
            log.debug {"Executing instruction $instr on start val $startVal gave new val of $newVal"}
            val availableTargets = recurseInstructionTargets(newVal, remainingInstructions - 1, availableInstructions)
            log.debug {"Saving to cache ($newVal, ${remainingInstructions-1}) -> $availableTargets"}
            instructionValueCache[Pair(newVal, remainingInstructions-1)] = availableTargets
            discoveredTargets.addAll(availableTargets)
        }
        log.debug {"Target list discovered from start val of $startVal with $remainingInstructions remaining instructions - $discoveredTargets"}
        return discoveredTargets
    }

    fun generateAllPossibleTargets(availableInstructions: List<Instruction>, availableSteps: Int): Set<Int> {
        val discoveredTargets = mutableSetOf<Int>()
        IntRange(0, availableSteps).forEach { steps ->
            log.debug {"Running recursion from 0 for $steps steps - $availableInstructions"}
            discoveredTargets
                .addAll(recurseInstructionTargets(0, steps, availableInstructions))
        }
        return discoveredTargets;
    }
}
