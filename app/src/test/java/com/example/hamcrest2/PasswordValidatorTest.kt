package com.example.hamcrest2

import org.hamcrest.CoreMatchers.`is`
import org.hamcrest.MatcherAssert.assertThat
import org.junit.Test

class PasswordValidatorTest {

    private val validator = PasswordValidator()

    @Test
    fun validerMotDePasse_shouldReturnTrue_whenPasswordIsValid() {
        val result = validator.validerMotDePasse("Password123")
        assertThat(result, `is`(true))
    }

    @Test
    fun validerMotDePasse_shouldReturnFalse_whenPasswordIsTooShort() {
        val result = validator.validerMotDePasse("Pass1")
        assertThat(result, `is`(false))
    }

    @Test
    fun validerMotDePasse_shouldReturnFalse_whenPasswordHasNoUpperCase() {
        val result = validator.validerMotDePasse("password123")
        assertThat(result, `is`(false))
    }

    @Test
    fun validerMotDePasse_shouldReturnFalse_whenPasswordHasNoDigit() {
        val result = validator.validerMotDePasse("PasswordNoDigit")
        assertThat(result, `is`(false))
    }
}
