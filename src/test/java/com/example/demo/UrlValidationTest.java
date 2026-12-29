package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UrlValidationTest {

    @Test
    void acceptsHttpsUrl() {
        assertTrue(UrlController.isValid("https://google.com"));
    }

    @Test
    void rejectsPlainText() {
        assertFalse(UrlController.isValid("hello"));
    }

    @Test
    void rejectsNonNumericPort() {
        assertFalse(UrlController.isValid("http://google.com:invalidport"));
    }

    @Test
    void rejectsFtpUrl() {
        assertFalse(UrlController.isValid("ftp://example.com"));
    }
}