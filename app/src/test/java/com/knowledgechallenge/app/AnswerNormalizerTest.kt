package com.knowledgechallenge.app

import org.junit.Assert.assertEquals
import org.junit.Test

class AnswerNormalizerTest {
    @Test fun normalizesArabicAlefAndDiacritics() {
        assertEquals("الاختبار", normalizeAnswer("الإِخْتِبَار"))
    }

    @Test fun normalizesArabicAndPersianDigits() {
        assertEquals("12345", normalizeAnswer("١٢۳٤٥"))
    }

    @Test fun removesTatweelAndNormalizesWhitespace() {
        assertEquals(normalizeAnswer("تحدي المعرفة"), normalizeAnswer("تـحدي   المعرفة"))
    }

    @Test fun treatsPunctuationAsWordBoundary() {
        assertEquals("hello world", normalizeAnswer("Hello، World!"))
    }

    @Test fun handlesEmptyAndWhitespaceOnlyValues() {
        assertEquals("", normalizeAnswer("   "))
    }
}
