package com.quantumcookie.qualculator.util

abstract class QualculatorException(message: String? = null, cause: Throwable? = null) : Exception(message, cause)

class EvaluationException(message: String? = null, cause: Throwable? = null) : QualculatorException(message, cause)

class InputFormatException(input: String, expected: String, message: String? = null, cause: Throwable? = null)
    : QualculatorException(format(input, expected, message), cause)
{
    companion object
    {
        private fun format(input: String, expected: String, message: String?) : String
        {
            var msg = "Expected $expected but got $input"
            if(message.isNullOrBlank()) return msg

            return "$msg. $message"
        }
    }
}

class DivideByZeroException(cause: Throwable? = null) : QualculatorException("Division by Zero!", cause)