package de.relaxoo.threebypickaxe;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ThreeX3Drill implements ModInitializer {

    public static final String MOD_ID = "threebypickaxe";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        ModItems.initialize();
        ModMining.initialize();

        LOGGER.info("3x3 Drill initialized!");
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}