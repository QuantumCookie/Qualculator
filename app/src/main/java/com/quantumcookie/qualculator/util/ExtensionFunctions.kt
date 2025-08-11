package com.quantumcookie.qualculator.util

//BEGIN: String extension functions

internal fun String.isInteger() : Boolean
{
    return this.removePrefix("+")
        .removePrefix("-")
        .all { it in '0'..'9' }
}

internal fun String.isRealNumber() : Boolean
{
    return this.removePrefix("+")
        .removePrefix("-")
        .removePrefix(".")
        .let {
            it.count { it == '.' } + it.count { it in '0'..'9'} == it.length
        }
}

internal fun String.isComplexNumber() : Boolean
{
    TODO()
    return false
}

//END: String extension functions