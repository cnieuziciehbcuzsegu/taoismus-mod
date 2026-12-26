package de.dao.mod;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;

public class DaoMod implements ModInitializer {
    public static final String MOD_ID = "dao";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        Qi.init();
        DaoItems.init();
        Meditation.init();
        DaoWorldgen.init();
    }
}
