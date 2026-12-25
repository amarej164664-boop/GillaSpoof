package dev.orbit.lab;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProfilesTest {
    @Test public void lifecycle() {
        Profiles p = new Profiles(Profiles.ORIGINAL, "");
        p.apply();
        assertEquals(Profiles.ORIGINAL, p.active);
        p.generate();
        String first = p.preview;
        assertEquals(Profiles.ORIGINAL, p.active);
        assertTrue(Profiles.values(first)[0].startsWith("sim-"));
        p.apply();
        assertEquals(first, p.active);
        assertEquals("", p.preview);
        p.generate();
        Profiles reopened = new Profiles(p.active, p.preview);
        assertEquals(first, reopened.active);
        assertNotEquals(first, reopened.preview);
        reopened.restore();
        assertEquals(Profiles.ORIGINAL, reopened.active);
        assertEquals("", reopened.preview);
    }
}
