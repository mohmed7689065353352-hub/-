package com.knowledgechallenge.app

import java.text.Normalizer
import java.util.Locale

/**
 * Normalizes Arabic and Latin answers before comparison.
 * This is intentionally deterministic and does not use network/AI services.
 */
internal fun normalizeAnswer(value: String): String {
    val compatibilityNormalized = Normalizer.normalize(value.replace("\u0640", ""), Normalizer.Form.NFKC)
    val output = StringBuilder(compatibilityNormalized.length)

    for (character in compatibilityNormalized) {
        val mapped = when (character) {
            in '٠'..'٩' -> ('0'.code + (character.code - '٠'.code)).toChar()
            in '۰'..'۹' -> ('0'.code + (character.code - '۰'.code)).toChar()
            'أ', 'إ', 'آ', 'ٱ' -> 'ا'
            'ى' -> 'ي'
            'ة' -> 'ه'
            'ؤ' -> 'و'
            'ئ' -> 'ي'
            '\u0640' -> null // tatweel
            else -> character
        } ?: continue

        val type = Character.getType(mapped)
        if (type == Character.NON_SPACING_MARK.toInt() ||
            type == Character.COMBINING_SPACING_MARK.toInt() ||
            type == Character.ENCLOSING_MARK.toInt()
        ) continue

        if (mapped.isLetterOrDigit() || mapped.isWhitespace()) {
            output.append(mapped)
        } else {
            // Treat punctuation and decorative symbols as word boundaries.
            output.append(' ')
        }
    }

    return output.toString()
        .lowercase(Locale.ROOT)
        .trim()
        .replace(Regex("\\s+"), " ")
}
