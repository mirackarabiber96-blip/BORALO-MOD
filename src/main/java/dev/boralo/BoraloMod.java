package dev.boralo;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class BoraloMod implements ModInitializer {
    public static final String MOD_ID = "boralo";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        BoraloItems.register();
        LOGGER.info("BORALO MOD V1 initialized.");
    }
}
