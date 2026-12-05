package uk.j4numbers.adventofcode.day5.puzzle

import io.github.oshai.kotlinlogging.KotlinLogging
import uk.j4numbers.adventofcode.day5.pojos.Instruction
import uk.j4numbers.adventofcode.day5.pojos.InstructionType

/**
 * Puzzle worker class
 */
class CombinationRunner {
    val log = KotlinLogging.logger {}

    /**
     * Cache store for mapping start value and remaining instructions against the
     * targets they map to
     */
    val instructionValueCache: MutableMap<Pair<Int, Int>, Set<Int>> = HashMap()

    /**
     * Execute a given instruction on a start value to transform it. If that
     * instruction made the value exceed 10,000, then ignore the instruction
     *
     * @param startVal The start value to be changed
     * @param instruction The instruction to run against the start value
     * @return The new value after the instruction has been applied to the
     * start value
     */
    fun executeInstruction(startVal: Int, instruction: Instruction): Int {
        val newVal =  when (instruction.instructionType) {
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
        return if (newVal < 10_000) newVal else startVal
    }

    /**
     * Discover a list of possible end targets when given a set of instructions and
     * a number of remaining instructions that can be run against them
     *
     * @param startVal The value that we're starting from when researching additional
     * targets
     * @param remainingInstructions The number of instructions that we have left to
     * run against the start val
     * @param availableInstructions A list of instructions that _can_ be run against
     * the start val to transform it
     * @return The set of all possible targets that can be reached by running
     * remainingInstructions availableInstructions
     */
    fun recurseInstructionTargets(startVal: Int, remainingInstructions: Int, availableInstructions: List<Instruction>): Set<Int> {
        // Fallback case where we have no more remaining instructions to run. Return the
        // current start value as the only possible resolution
        if (remainingInstructions < 1) {
            return setOf(startVal)
        }
        // Cache case where we find something in the cache for startVal and the remaining
        // instructions that we can run and can skip the computation
        if (instructionValueCache.containsKey(Pair(startVal, remainingInstructions))) {
            log.debug {"Cache HIT for start val of $startVal with $remainingInstructions remaining instructions - ${instructionValueCache[Pair(startVal, remainingInstructions)]}"}
            return instructionValueCache[Pair(startVal, remainingInstructions)] ?: setOf(1)
        }

        val discoveredTargets = mutableSetOf<Int>()
        // We have to do the work now and iterate through all available instructions that can be
        // run against the start value
        availableInstructions.forEach { instr ->
            val newVal = executeInstruction(startVal, instr)
            log.debug {"Executing instruction $instr on start val $startVal gave new val of $newVal"}
            // RECURSE!
            val availableTargets = recurseInstructionTargets(newVal, remainingInstructions - 1, availableInstructions)
            log.debug {"Saving to cache ($newVal, ${remainingInstructions-1}) -> $availableTargets"}
            instructionValueCache[Pair(newVal, remainingInstructions-1)] = availableTargets
            discoveredTargets.addAll(availableTargets)
        }
        log.debug {"Target list discovered from start val of $startVal with $remainingInstructions remaining instructions - $discoveredTargets"}
        return discoveredTargets
    }

    /**
     * Generate the set of possible targets that can be reached within x steps, where x
     * is the available steps provided
     *
     * @param availableInstructions The available instructions we can perform
     * @param availableSteps The maximum number of steps we can use to find a target
     * @return The list of all possible targets within x steps
     */
    fun generateAllPossibleTargets(availableInstructions: List<Instruction>, availableSteps: Int): Set<Int> {
        val discoveredTargets = mutableSetOf<Int>()
        // For each maximum number of steps between 0 and the available steps we can take...
        IntRange(0, availableSteps).forEach { steps ->
            log.debug {"Running recursion from 0 for $steps steps - $availableInstructions"}
            discoveredTargets
                // Add all discovered targets into our final list
                .addAll(recurseInstructionTargets(0, steps, availableInstructions))
        }
        return discoveredTargets;
    }

    /**
     * Generate all possible targets that can be reached by following instructions, all
     * starting from 0.
     *
     * @param availableInstructions The list of available instructions we can perform on a
     * given number
     * @return The set of all possible targets reachable by following instructions
     */
    fun calculateExhaustiveTargets(availableInstructions: List<Instruction>): Set<Int> {
        // Set up a seen and input set to add into, starting with an input of 0
        val explodeFoldSeenSet: MutableSet<Int> = HashSet()
        val explodeFoldInSet: MutableSet<Int> = mutableSetOf(0)

        // While we still have somewhere to explore...
        while (explodeFoldInSet.isNotEmpty()) {
            // Get the next element from the input set
            val currInspect = explodeFoldInSet.elementAt(0)
            log.debug {"Inspecting new element $currInspect for exhaustive possibilities"}

            //Iterate through all the instructions...
            availableInstructions.forEach { instr ->
                val newVal = executeInstruction(currInspect, instr)
                log.debug {"Possibility $newVal found after applying $instr to $currInspect"}
                // If we've not already seen the new value we get (either in the lookup or the
                // inbound set), then add it to the inbound set
                if (!explodeFoldSeenSet.contains(newVal) && !explodeFoldInSet.contains(newVal)) {
                    log.debug {"Detected new point of searching - $newVal"}
                    explodeFoldInSet.add(newVal)
                }
            }

            // Remove the current element from the inbound set and add it to the seen set
            explodeFoldInSet.remove(currInspect)
            explodeFoldSeenSet.add(currInspect)
            log.debug { "${explodeFoldInSet.size}/${explodeFoldSeenSet.size} possibilities remaining to search" }
        }
        return explodeFoldSeenSet
    }
}
