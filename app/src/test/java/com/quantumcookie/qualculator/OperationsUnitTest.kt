package com.quantumcookie.qualculator

import com.quantumcookie.qualculator.model.ADD
import com.quantumcookie.qualculator.model.Expression
import com.quantumcookie.qualculator.model.Literal
import org.junit.Assert.assertEquals
import org.junit.Test

class OperationsUnitTest
{
    @Test
    fun addition_isCorrect()
    {
        val a = Literal(1)
        val b = Literal(2)
        val c = Literal("-1")

        val op1 = ADD()

        assertEquals(op1.apply(listOf(a, b)), Literal(3))
        assertEquals(op1.apply(listOf(b, c)), Literal(1))

        val x = op1.apply(listOf(a, b))
        val y = Literal(5)

        assertEquals(op1.apply(listOf(x, y)), Literal(8))
    }
}