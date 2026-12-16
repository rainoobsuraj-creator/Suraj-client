
package com.suraj.client;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ModuleManager {

    private static final List<Module> MODULES = new ArrayList<>();

    private ModuleManager() {}

    public static void init() {
        MODULES.clear();

        MODULES.add(new Module("Sprint", "Movement"));
        MODULES.add(new Module("Fullbright", "Render"));
        MODULES.add(new Module("Storage ESP", "Render"));
        MODULES.add(new Module("Entity ESP", "Render"));
        MODULES.add(new Module("Coordinates", "Utility"));
        MODULES.add(new Module("Chunk Scanner", "World"));
    }

    public static List<Module> getModules() {
        return Collections.unmodifiableList(MODULES);
    }
}
