package com.quantumcookie.qualculator.model

import android.util.Log
import com.quantumcookie.qualculator.model.Expression
import com.quantumcookie.qualculator.util.EvaluationException
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.sin
import kotlin.math.tan

interface Operation
{
    //Returns the final numerical result of the expression contained within the operation
    fun apply(operands: List<Expression>) : Expression

    //Returns the dynamic return type of the operation
    //fun getReturnType(operands: List<Expression>) : DataType
}

class ADD() : Operation
{
    override fun apply(operands: List<Expression>): Expression
    {
        if(operands.count() != 2) return Literal.Error
        operands.forEach { e ->
            if(e == Literal.NaN || e == Literal.Error || e == Literal.Infinity) return e
        }

        var result = Literal.Error

        var a = operands[0].evaluate()
        var b = operands[1].evaluate()

        if(a != null && b != null)
        {
            val sum = a + b
            result = Literal(sum)
        }

        /*try
        {
            var a = operands[0].evaluate().toDouble()
            var b = operands[1].evaluate().toDouble()
            val sum = a + b
            result = Literal(sum)
        }
        catch (e: NumberFormatException)
        {
            Log.e("NUMBER_FORMAT_EXCEPTION", "Function \"ADD\" received an unparsable Expression")
        }*/

        return result
    }

    /*override fun getReturnType(operands: List<Expression>): DataType
    {
        if(operands[0].type == DataType.INTEGER && operands[1].type == DataType.INTEGER)
            return DataType.INTEGER
        return DataType.REAL
    }*/
}

/*class ADD(a: Expression, b: Expression) : Operation(2, listOf(a, b))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            //Output is integer only if both inputs are integers
            if(parameters[0].type == DataType.INTEGER && parameters[1].type == DataType.INTEGER)
            {
                val sum = parameters[0].value.toInt() + parameters[1].value.toInt()
                result = Expression(value = sum.toString(), type = DataType.INTEGER)
            }
            else
            {
                val sum = parameters[0].value.toDouble() + parameters[1].value.toDouble()
                result = Expression(value = sum.toString(), type = DataType.REAL)
            }

        }
        catch (e: NumberFormatException)
        {
            Log.e("NUMBER_FORMAT_EXCEPTION", "Function \"ADD\" received an unparsable Expression")
        }

        return result
    }
}

class SUBTRACT(a: Expression, b: Expression) : Operation(2, listOf(a, b))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            //Output is integer only if both inputs are integers
            if(parameters[0].type == DataType.INTEGER && parameters[1].type == DataType.INTEGER)
            {
                val diff = parameters[0].value.toInt() - parameters[1].value.toInt()
                result = Expression(value = diff.toString(), type = DataType.INTEGER)
            }
            else
            {
                val diff = parameters[0].value.toDouble() - parameters[1].value.toDouble()
                result = Expression(value = diff.toString(), type = DataType.REAL)
            }
        }
        catch (e: NumberFormatException)
        {
            Log.e("NUMBER_FORMAT_EXCEPTION", "Function \"SUBTRACT\" received an unparsable Expression")
        }

        return result
    }
}

class DIVIDE(a: Expression, b: Expression) : Operation(2, listOf(a, b))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            //Output is INTEGER only if both inputs are INTEGER and are perfectly divisible (no remainders)
            if(parameters[0].type == DataType.INTEGER && parameters[1].type == DataType.INTEGER
                && )


            var ratio = parameters[0].value.toDouble() / parameters[1].value.toDouble()
            result = Expression(value = ratio.toString())
        }
        catch (e: NumberFormatException)
        {
            Log.e("NUMBER_FORMAT_EXCEPTION", "Function \"DIVIDE\" received an unparsable Expression")
        }
        catch (e: Exception)
        {
            Log.e("Exception", "Error applying operation")
        }

        return result
    }
}

class MULTIPLY(a: Expression, b: Expression) : Operation(2, listOf(a, b))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            var product = parameters[0].value.toDouble() * parameters[1].value.toDouble()
            result = Expression(value = product.toString())
        }
        catch (e: NumberFormatException)
        {
            Log.e("NUMBER_FORMAT_EXCEPTION", "Function \"MULTIPLY\" received an unparsable Expression")
        }

        return result
    }
}

class SIN(x: Expression) : Operation(1, listOf(x))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            var sine = sin(parameters[0].value.toDouble())
            result = Expression(value = sine.toString())
        }
        catch (e: Exception)
        {
            Log.e("Exception", "Error applying operation")
        }

        return result
    }
}

class COS(x: Expression) : Operation(1, listOf(x))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            var cosine = cos(parameters[0].value.toDouble())
            result = Expression(value = cosine.toString())
        }
        catch (e: Exception)
        {
            Log.e("Exception", "Error applying operation")
        }

        return result
    }
}

class TAN(x: Expression) : Operation(1, listOf(x))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            var tan = tan(parameters[0].value.toDouble())

            if(tan.isNaN()) result = Expression.NaN
            else if(tan.isInfinite()) result = Expression.Infinity
            else result = Expression(value = tan.toString())
        }
        catch (e: Exception)
        {
            Log.e("Exception", "Error applying operation")
        }

        return result
    }
}

open class POW(x: Expression, y: Expression) : Operation(2, listOf(x, y))
{
    override fun apply(): Expression
    {
        parameters.forEach { e ->
            when(e)
            {
                Expression.NaN, Expression.Error, Expression.Infinity -> return e
            }
        }

        var result = Expression.Error

        try
        {
            TODO("pow(-2, 0.12) gives complex result")

            var c = parameters[0].value.toDouble().pow(parameters[1].value.toDouble())

            if(c.isNaN()) result = Expression.NaN
            else if(c.isInfinite()) result = Expression.Infinity
            else result = Expression(value = c.toString())
        }
        catch (e: Exception)
        {
            Log.e("Exception", "Error applying operation")
        }

        return result
    }
}

class SQR(x: Expression) : POW(x = x, y = Expression(2))
class CUBE(x: Expression) : POW(x = x, y = Expression(3))*/
