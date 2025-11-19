package com.example.myapp1.utils

import android.util.Patterns

class ValidationHelper {

    fun validateName(name: String): String? {
        return when {
            name.isEmpty() -> "El nombre es requerido"
            name.length < 3 -> "El nombre debe tener al menos 3 caracteres"
            !name.matches(Regex("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) -> "El nombre solo puede contener letras"
            else -> null
        }
    }

    fun validateEmail(email: String): String? {
        return when {
            email.isEmpty() -> "El email es requerido"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Email inválido"
            else -> null
        }
    }

    fun validateRut(rut: String): String? {
        return when {
            rut.isEmpty() -> "El RUT es requerido"
            !rut.matches(Regex("^\\d{1,2}\\.\\d{3}\\.\\d{3}-[\\dkK]$")) -> "Formato de RUT inválido (ej: 12.345.678-9)"
            !isValidRut(rut) -> "RUT inválido"
            else -> null
        }
    }

    fun validateAddress(address: String): String? {
        return when {
            address.isEmpty() -> "La dirección es requerida"
            address.length < 10 -> "La dirección debe tener al menos 10 caracteres"
            else -> null
        }
    }

    fun validatePassword(password: String): String? {
        return when {
            password.isEmpty() -> "La contraseña es requerida"
            password.length < 6 -> "La contraseña debe tener al menos 6 caracteres"
            !password.matches(Regex(".*[A-Z].*")) -> "Debe contener al menos una mayúscula"
            !password.matches(Regex(".*[a-z].*")) -> "Debe contener al menos una minúscula"
            !password.matches(Regex(".*\\d.*")) -> "Debe contener al menos un número"
            else -> null
        }
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): String? {
        return when {
            confirmPassword.isEmpty() -> "Confirme su contraseña"
            password != confirmPassword -> "Las contraseñas no coinciden"
            else -> null
        }
    }

    fun validatePhone(phone: String): String? {
        return when {
            phone.isEmpty() -> "El teléfono es requerido"
            !phone.matches(Regex("^\\+?56\\s?9\\s?\\d{4}\\s?\\d{4}$")) -> "Formato inválido (ej: +56 9 1234 5678)"
            else -> null
        }
    }

    fun validateCardNumber(cardNumber: String): String? {
        val cleaned = cardNumber.replace(" ", "")
        return when {
            cleaned.isEmpty() -> "El número de tarjeta es requerido"
            cleaned.length != 16 -> "Debe tener 16 dígitos"
            !cleaned.matches(Regex("^\\d+$")) -> "Solo números"
            !isValidLuhn(cleaned) -> "Número de tarjeta inválido"
            else -> null
        }
    }

    fun validateCVV(cvv: String): String? {
        return when {
            cvv.isEmpty() -> "El CVV es requerido"
            cvv.length != 3 -> "Debe tener 3 dígitos"
            !cvv.matches(Regex("^\\d{3}$")) -> "CVV inválido"
            else -> null
        }
    }

    fun validateExpiryDate(expiry: String): String? {
        return when {
            expiry.isEmpty() -> "La fecha de expiración es requerida"
            !expiry.matches(Regex("^(0[1-9]|1[0-2])/\\d{2}$")) -> "Formato inválido (MM/YY)"
            isExpired(expiry) -> "Tarjeta expirada"
            else -> null
        }
    }

    private fun isValidRut(rut: String): Boolean {
        val cleanRut = rut.replace(".", "").replace("-", "")
        val body = cleanRut.dropLast(1)
        val dv = cleanRut.last().uppercaseChar()

        var sum = 0
        var multiplier = 2

        for (i in body.length - 1 downTo 0) {
            sum += body[i].toString().toInt() * multiplier
            multiplier = if (multiplier == 7) 2 else multiplier + 1
        }

        val expectedDv = when (val mod = 11 - (sum % 11)) {
            11 -> '0'
            10 -> 'K'
            else -> mod.toString()[0]
        }

        return dv == expectedDv
    }

    private fun isValidLuhn(number: String): Boolean {
        var sum = 0
        var alternate = false

        for (i in number.length - 1 downTo 0) {
            var n = number[i].toString().toInt()
            if (alternate) {
                n *= 2
                if (n > 9) n -= 9
            }
            sum += n
            alternate = !alternate
        }

        return sum % 10 == 0
    }

    private fun isExpired(expiry: String): Boolean {
        val parts = expiry.split("/")
        val month = parts[0].toInt()
        val year = 2000 + parts[1].toInt()

        val calendar = java.util.Calendar.getInstance()
        val currentYear = calendar.get(java.util.Calendar.YEAR)
        val currentMonth = calendar.get(java.util.Calendar.MONTH) + 1

        return year < currentYear || (year == currentYear && month < currentMonth)
    }
}