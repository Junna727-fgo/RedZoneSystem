package com.redzone.util;

import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordUtilTest {

    @Test
    @Tag("smoke")
    void UTIL_001_HashSHA256_ValidInput() {
        String hash1 = PasswordUtil.hashSHA256("123456");
        String hash2 = PasswordUtil.hashSHA256("123456");

        assertNotNull(hash1);
        assertEquals(64, hash1.length());
        assertNotEquals("123456", hash1);
        assertEquals(hash1, hash2);
    }

    @Test
    void UTIL_002_HashSHA256_NullInput() {
        assertNull(PasswordUtil.hashSHA256(null));
    }

    @Test
    void UTIL_003_HashSHA256_EmptyAndSpecialChars() {
        String emptyHash = PasswordUtil.hashSHA256("");
        String specialHash = PasswordUtil.hashSHA256("P@ss!2026");

        assertEquals(64, emptyHash.length());
        assertEquals(64, specialHash.length());
        assertNotEquals(emptyHash, specialHash);
    }
}