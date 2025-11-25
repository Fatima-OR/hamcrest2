package com.example.hamcrest2

class PasswordValidator {
    fun validerMotDePasse(password: String): Boolean {
        if (password.length < 8) return false
        if (!password.any { it.isUpperCase() }) return false
        if (!password.any { it.isDigit() }) return false
        return true
    }
}