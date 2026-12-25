package dev.orbit.lab;

import java.util.UUID;

final class Profiles {
    static final String ORIGINAL = "0000000000000000";
    String active, preview;

    Profiles(String current, String pending) {
        active = current;
        preview = pending;
    }

    void generate() {
        preview = UUID.randomUUID().toString().replace("-", "").substring(0,16);
    }

    void apply() {
        if (!preview.isEmpty()) {
            active = preview;
            preview = "";
        }
    }

    void restore() {
        active = ORIGINAL;
        preview = "";
    }

    static String[] values(String seed) {
        if (seed.isEmpty()) return new String[]{"—","—","—"};
        return new String[]{"sim-" + seed, "ORB-" + seed.substring(0,8),
                "lab/atlas/" + seed.substring(8)};
    }
}
