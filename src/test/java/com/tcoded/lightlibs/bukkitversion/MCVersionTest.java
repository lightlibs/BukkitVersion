package com.tcoded.lightlibs.bukkitversion;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MCVersionTest {

    // fromMcVersion

    @Test
    void fromMcVersion_standard() {
        assertEquals(MCVersion.v1_20_4, MCVersion.fromMcVersion("1.20.4"));
        assertEquals(MCVersion.v1_21_3, MCVersion.fromMcVersion("1.21.3"));
        assertEquals(MCVersion.v26_1_2, MCVersion.fromMcVersion("26.1.2"));
    }

    @Test
    void fromMcVersion_unknown_returnsNull() {
        assertNull(MCVersion.fromMcVersion("99.0.0"));
    }

    @Test
    void fromMcVersion_null_throws() {
        assertThrows(NullPointerException.class, () -> MCVersion.fromMcVersion(null));
    }

    // fromServerVersion — modern Paper format

    @Test
    void fromServerVersion_modernPaper() {
        // 1.21.1-98-master@9b1ee0d
        assertEquals(MCVersion.v1_21_1, MCVersion.fromServerVersion("1.21.1-98-master@9b1ee0d"));
        assertEquals(MCVersion.v1_20_4, MCVersion.fromServerVersion("1.20.4-123-master@abc1234"));
        assertEquals(MCVersion.v26_1_2, MCVersion.fromServerVersion("26.1.2-5-d61d8df"));
    }

    // fromServerVersion — legacy Spigot format (MC: x.y.z) regex

    @Test
    void fromServerVersion_legacyPaper() {
        // git-Paper-496 (MC: 1.20.4)
        assertEquals(MCVersion.v1_20_4, MCVersion.fromServerVersion("git-Paper-496 (MC: 1.20.4)"));
    }

    @Test
    void fromServerVersion_legacySpigot() {
        // 4352-Spigot-5eb8a94-55141ae (MC: 1.21.3)
        assertEquals(MCVersion.v1_21_3, MCVersion.fromServerVersion("4352-Spigot-5eb8a94-55141ae (MC: 1.21.3)"));
    }

    @Test
    void fromServerVersion_legacyNewVersionScheme() {
        // 26.1.2-5-d61d8df (MC: 26.1.2) — modern version in legacy format
        assertEquals(MCVersion.v26_1_2, MCVersion.fromServerVersion("some-build-123 (MC: 26.1.2)"));
    }

    @Test
    void fromServerVersion_unknown_returnsNull() {
        assertNull(MCVersion.fromServerVersion("git-Paper-496 (MC: 99.0.0)"));
    }

    @Test
    void fromServerVersion_null_throws() {
        assertThrows(NullPointerException.class, () -> MCVersion.fromServerVersion(null));
    }
}