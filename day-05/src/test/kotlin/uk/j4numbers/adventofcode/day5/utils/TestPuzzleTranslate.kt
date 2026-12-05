package uk.j4numbers.adventofcode.day5.utils

import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.equals.shouldBeEqual
import io.kotest.matchers.booleans.shouldBeFalse
import io.kotest.matchers.booleans.shouldBeTrue
import uk.j4numbers.adventofcode.day5.pojos.Instruction
import uk.j4numbers.adventofcode.day5.pojos.InstructionType

class TestPuzzleTranslate: FunSpec ({
    val classUnderTest = PuzzleTranslate();

    context("Test to instruction translation should return an accurate instruction for each case") {
        withTests(
            Pair("9", Instruction(InstructionType.APPEND, 9)),
            Pair("*8", Instruction(InstructionType.MULT, 8)),
            Pair("/7", Instruction(InstructionType.DIV, 7)),
            Pair("6->5", Instruction(InstructionType.TRANSLATE, 6, 5)),
            Pair("oct", Instruction(InstructionType.OCTAL)),
            Pair("bksp", Instruction(InstructionType.DELETE)),
        ) { (inStr, outInstr) ->
            classUnderTest.convertTextToInstruction(inStr) shouldBeEqual outInstr
        }
    }
    test("Text to instruction translation should return an accurate instruction for each case")

    test("Checking translating an empty list returns no instructions") {
        val inputList = listOf<String>()
        val expectedContents = listOf<Instruction>()

        val discoveredList = classUnderTest.convertInputToInstructionSet(inputList)

        discoveredList shouldBeEqual expectedContents
    }

    test("Checking translating a single item in a list returns single instruction") {
        val inputList = listOf("[9]")
        val expectedContents = listOf(Instruction(InstructionType.APPEND, 9))

        val discoveredList = classUnderTest.convertInputToInstructionSet(inputList)

        discoveredList shouldBeEqual expectedContents
    }

    test("Checking translating multiple items in a list returns multiple instructions") {
        val inputList = listOf("[9] [1] [5]")
        val expectedContents = listOf(
            Instruction(InstructionType.APPEND, 9),
            Instruction(InstructionType.APPEND, 1),
            Instruction(InstructionType.APPEND, 5)
        )

        val discoveredList = classUnderTest.convertInputToInstructionSet(inputList)

        discoveredList shouldBeEqual expectedContents
    }

    test("Checking translating all known patterns returns a list with all available patterns") {
        val inputList = listOf("[9] [*8] [/7] [6->5] [oct] [bksp]")
        val expectedContents = listOf(
            Instruction(InstructionType.APPEND, 9),
            Instruction(InstructionType.MULT, 8),
            Instruction(InstructionType.DIV, 7),
            Instruction(InstructionType.TRANSLATE, 6, 5),
            Instruction(InstructionType.OCTAL, 0),
            Instruction(InstructionType.DELETE, 0)
        )

        val discoveredList = classUnderTest.convertInputToInstructionSet(inputList)

        discoveredList shouldBeEqual expectedContents
    }
})
