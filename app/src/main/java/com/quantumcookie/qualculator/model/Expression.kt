package com.quantumcookie.qualculator.model

import com.quantumcookie.qualculator.util.EvaluationException
import com.quantumcookie.qualculator.util.QualculatorException

/*
* An Expression is a string of tokens consisting of operations and their respective operands (parameters).
* The operands can be Expressions themselves, allowing recursive evaluation
*
* e.g.
*
* E = sin^2(x) + cos^2(x)
*
* where:
* E is an Expression
* ADD (+) is the highest level operation
* sin^2(x) and cos^2(x) are the operands (which are themselves expressions)
* */

sealed class Expression
{
    //abstract val type: DataType
    abstract fun evaluate() : Double?
}

data class Literal(
    val value: String,
    //override val type: DataType
) : Expression()
{
    constructor(number: Number) : this(
        value = number.toDouble().toString(),
        /*type = when(number)
        {
            is Int -> DataType.INTEGER
            is Double -> DataType.REAL
            else -> DataType.TEXT
        }*/
    )

    companion object
    {
        val Blank = Literal("")
        val Zero = Literal("0")
        val Unit = Literal("1")
        val Error = Literal("ERROR")
        val Infinity = Literal("INFINITY")
        val NaN = Literal("NAN")
        /*val Blank = Literal("", DataType.TEXT)
        val Zero = Literal("0", DataType.INTEGER)
        val Unit = Literal("1", DataType.INTEGER)
        val Error = Literal("ERROR", DataType.TEXT)
        val Infinity = Literal("INFINITY", DataType.TEXT)
        val NaN = Literal("NAN", DataType.TEXT)*/
    }

    override fun evaluate(): Double?
    {
        return value.toDoubleOrNull()
        /*if(type == DataType.INTEGER) return value.toInt()
        else if(type == DataType.REAL) return value.toDouble()
        else throw EvaluationException("Cannot evaluate a non-number Literal")*/
    }
}

data class Variable(
    val value: String,
    //override val type: DataType
) : Expression()
{
    override fun evaluate(): Double?
    {
        TODO("Need to look-up a variables and constants map")
        return 0.0
    }
}

data class Composite(
    val operation: Operation,
    val operands: List<Expression>
) : Expression()
{
    /*override val type: DataType
        get() = operation.getReturnType(operands)*/

    override fun evaluate(): Double?
    {
        return operation.apply(operands).evaluate()
    }
}

/*
data class Expression(
    val operations: List<Operation>? = null,
    val operands: List<Expression>? = null,
    val value: String,
    val type: DataType// = ValueType.TEXT
)
{
    constructor(x: Number) : this(value = x.toString(), type = decideNumberType(x))

    companion object
    {
        val Blank = Expression(null, null, "", DataType.TEXT)
        val Zero = Expression(null, null, "0", DataType.INTEGER)
        val Unit = Expression(null, null, "1", DataType.INTEGER)
        val Error = Expression(null, null, "ERROR", DataType.TEXT)
        val Infinity = Expression(null, null, "INFINITY", DataType.TEXT)
        val NaN = Expression(null, null, "NAN", DataType.TEXT)

        private fun decideNumberType(n: Number) : DataType = when(n)
        {
            is Int -> DataType.INTEGER
            is Double -> DataType.REAL
            else -> DataType.TEXT
        }
    }

    override fun equals(other: Any?): Boolean
    {
        if(other !is Expression) return false

        return this.value == other.value
    }

    override fun hashCode(): Int
    {
        var result = operations?.hashCode() ?: 0
        result = 31 * result + (operands?.hashCode() ?: 0)
        result = 31 * result + value.hashCode()
        result = 31 * result + type.hashCode()
        return result
    }
}*/
