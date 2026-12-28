package com.example.domain.engine

import kotlin.math.abs
import kotlin.math.pow
import kotlin.math.sqrt

data class VerificationResult(
    val isCorrect: Boolean,
    val normalizedInput: String,
    val normalizedExpected: String,
    val feedbackFr: String
)

/**
 * Deterministic mathematical parser and verifier used across lessons,
 * diagnostics, mock exams, and to cross-check AI Professor answers.
 */
object DeterministicMathEngine {

    private const val EPSILON = 1e-6

    fun normalize(raw: String): String = raw
        .trim()
        .replace(',', '.')
        .replace('−', '-')
        .replace('×', '*')
        .replace('÷', '/')
        .replace(" ", "")
        .replace("x=", "", ignoreCase = true)
        .lowercase()

    fun verifyAnswer(
        userInput: String,
        expectedAnswer: String
    ): VerificationResult {
        val rawIn = userInput.trim()
        val rawExp = expectedAnswer.trim()
        if (rawIn.isEmpty()) {
            return VerificationResult(
                isCorrect = false,
                normalizedInput = "",
                normalizedExpected = rawExp,
                feedbackFr = "Veuillez saisir ou choisir une réponse avant de valider."
            )
        }

        val normIn = normalize(rawIn)
        val normExp = normalize(rawExp)

        // 1. Direct normalized text equivalence (MCQ, symbolic expressions, French error labels)
        if (normIn == normExp) {
            return VerificationResult(
                isCorrect = true,
                normalizedInput = normIn,
                normalizedExpected = normExp,
                feedbackFr = "Exact ! Réponse validée par le moteur déterministe."
            )
        }

        // 2. Deterministic numeric / expression / fraction evaluation
        val evalIn = evaluateExpression(normIn)
        val evalExp = evaluateExpression(normExp)
        if (evalIn != null && evalExp != null && abs(evalIn - evalExp) <= EPSILON) {
            return VerificationResult(
                isCorrect = true,
                normalizedInput = normIn,
                normalizedExpected = normExp,
                feedbackFr = "Exact ! Valeur mathématiquement équivalente vérifiée."
            )
        }

        // 3. Feedback detailing why wrong (never validate an incorrect answer!)
        val hint = if (evalIn != null && evalExp != null) {
            val formattedIn = formatCleanNumber(evalIn)
            "Incorrect : votre expression vaut $formattedIn, ce qui ne correspond pas à la valeur attendue."
        } else {
            "Incorrect : vérifiez votre raisonnement, votre signe ou la simplification."
        }
        return VerificationResult(
            isCorrect = false,
            normalizedInput = normIn,
            normalizedExpected = normExp,
            feedbackFr = hint
        )
    }

    /**
     * Checks any inline "A = B" equality written by a user or AI Professor.
     * Returns null if no verifiable equality pattern is present.
     */
    fun auditEqualityClaim(text: String): String? {
        val match = Regex("([-+*/().^0-9]+)\\s*=\\s*([-+*/().^0-9]+)").find(text) ?: return null
        val lhsStr = match.groupValues[1].trim()
        val rhsStr = match.groupValues[2].trim()
        val lhs = evaluateExpression(normalize(lhsStr)) ?: return null
        val rhs = evaluateExpression(normalize(rhsStr)) ?: return null
        return if (abs(lhs - rhs) <= EPSILON) {
            "Vérifié : $lhsStr = $rhsStr"
        } else {
            "Alerte calcul : $lhsStr = ${formatCleanNumber(lhs)} (≠ $rhsStr)"
        }
    }

    fun evaluateExpression(raw: String): Double? {
        val cleaned = normalize(raw)
        if (cleaned.isEmpty()) return null
        return runCatching {
            val parser = ExpressionParser(cleaned)
            val value = parser.parse()
            if (parser.isAtEnd() && value.isFinite()) value else null
        }.getOrNull()
    }

    fun reduceFraction(numerator: Long, denominator: Long): Pair<Long, Long> {
        require(denominator != 0L) { "Division par zéro interdite" }
        val sign = if (denominator < 0) -1L else 1L
        val n = numerator * sign
        val d = abs(denominator)
        val g = gcd(abs(n), d)
        return (n / g) to (d / g)
    }

    fun gcd(a: Long, b: Long): Long {
        var x = abs(a)
        var y = abs(b)
        while (y != 0L) {
            val t = x % y
            x = y
            y = t
        }
        return if (x == 0L) 1L else x
    }

    fun formatCleanNumber(value: Double): String {
        val rounded = value.toLong()
        return if (abs(value - rounded) < EPSILON) rounded.toString()
        else String.format(java.util.Locale.US, "%.4f", value).trimEnd('0').trimEnd('.')
    }

    private class ExpressionParser(private val s: String) {
        private var pos = 0

        fun isAtEnd(): Boolean = pos >= s.length

        fun parse(): Double = parseAddSub()

        private fun parseAddSub(): Double {
            var left = parseMulDiv()
            while (pos < s.length) {
                when (s[pos]) {
                    '+' -> { pos++; left += parseMulDiv() }
                    '-' -> { pos++; left -= parseMulDiv() }
                    else -> break
                }
            }
            return left
        }

        private fun parseMulDiv(): Double {
            var left = parsePower()
            while (pos < s.length) {
                when (s[pos]) {
                    '*' -> { pos++; left *= parsePower() }
                    '/' -> {
                        pos++
                        val right = parsePower()
                        if (abs(right) < EPSILON) error("Division by zero")
                        left /= right
                    }
                    else -> break
                }
            }
            return left
        }

        private fun parsePower(): Double {
            val base = parseUnary()
            return if (pos < s.length && s[pos] == '^') {
                pos++
                val exp = parsePower()
                base.pow(exp)
            } else {
                base
            }
        }

        private fun parseUnary(): Double {
            if (pos < s.length && s[pos] == '+') {
                pos++
                return parseUnary()
            }
            if (pos < s.length && s[pos] == '-') {
                pos++
                return -parseUnary()
            }
            return parsePrimary()
        }

        private fun parsePrimary(): Double {
            if (pos < s.length && s[pos] == '(') {
                pos++
                val value = parseAddSub()
                if (pos >= s.length || s[pos] != ')') error("Unclosed paren")
                pos++
                return value
            }
            if (s.startsWith("sqrt(", pos)) {
                pos += 5
                val arg = parseAddSub()
                if (arg < 0 || pos >= s.length || s[pos] != ')') error("Invalid sqrt")
                pos++
                return sqrt(arg)
            }
            if (s.startsWith("pi", pos)) {
                pos += 2
                return Math.PI
            }
            val start = pos
            while (pos < s.length && (s[pos].isDigit() || s[pos] == '.')) pos++
            if (start == pos) error("Unexpected token at $pos")
            return s.substring(start, pos).toDouble()
        }
    }
}
