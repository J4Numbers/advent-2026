package uk.j4numbers.adventofcode.day5.puzzle

import io.kotest.core.Tuple3
import io.kotest.core.Tuple4
import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.collections.shouldContainAll
import io.kotest.matchers.collections.shouldContainAllInAnyOrder
import io.kotest.matchers.equals.shouldBeEqual
import uk.j4numbers.adventofcode.day5.pojos.Instruction
import uk.j4numbers.adventofcode.day5.pojos.InstructionType
import kotlin.test.assertContentEquals

class TestCombinationRunner: FunSpec ({
    val classUnderTest = CombinationRunner()

    context("Executing an instruction should provide accurate results") {
        withTests(
            Triple(0, Instruction(InstructionType.APPEND, 5), 5),
            Triple(1, Instruction(InstructionType.APPEND, 5), 15),
            Triple(0, Instruction(InstructionType.MULT, 6), 0),
            Triple(2, Instruction(InstructionType.MULT, 6), 12),
            Triple(0, Instruction(InstructionType.DIV, 6), 0),
            Triple(7, Instruction(InstructionType.DIV, 6), 1),
            Triple(12, Instruction(InstructionType.DIV, 6), 2),
            Triple(12, Instruction(InstructionType.TRANSLATE, 1, 5), 52),
            Triple(11, Instruction(InstructionType.TRANSLATE, 1, 5), 55),
            Triple(0, Instruction(InstructionType.OCTAL), 0),
            Triple(60, Instruction(InstructionType.OCTAL), 74),
            Triple(60, Instruction(InstructionType.DELETE), 6),
            Triple(6, Instruction(InstructionType.DELETE), 0),
            Triple(0, Instruction(InstructionType.DELETE), 0),
        ) { (startVal, instrToRun, endVal) ->
            classUnderTest.executeInstruction(startVal, instrToRun) shouldBeEqual endVal
        }
    }

    context("Investigating possible instruction outputs should iterate instructions to generate combinations") {
        beforeTest {
            classUnderTest.instructionValueCache.clear()
        }

        withTests(
            Tuple4(0, 0, listOf(Instruction(InstructionType.APPEND, 9)), listOf(0)),
            Tuple4(0, 1, listOf(Instruction(InstructionType.APPEND, 9)), listOf(9)),
            Tuple4(0, 2, listOf(Instruction(InstructionType.APPEND, 9)), listOf(99)),
            Tuple4(0, 2, listOf(Instruction(InstructionType.APPEND, 9), Instruction(InstructionType.MULT, 2)), listOf(0, 9, 18, 99)),
            Tuple4(0, 3, listOf(Instruction(InstructionType.APPEND, 1)), listOf(111)),
        ) { (startVal, remInstr, instrList, endVal) ->
            classUnderTest.recurseInstructionTargets(startVal, remInstr, instrList) shouldContainAllInAnyOrder endVal
        }
    }

    context("Generating all possible targets from a series of instructions should return distinct combinations") {
        beforeTest {
            classUnderTest.instructionValueCache.clear()
        }

        withTests(
            Triple(3, listOf(Instruction(InstructionType.APPEND, 1)), setOf(0, 1, 11, 111)),
            Triple(3, listOf(Instruction(InstructionType.APPEND, 1), Instruction(InstructionType.TRANSLATE, 1, 2)), setOf(0, 1, 2, 11, 21, 22, 111)),
        ) { (totalSteps, instructionList, endValues) ->
            classUnderTest.generateAllPossibleTargets(instructionList, totalSteps) shouldContainAll endValues
        }
    }
})
