package dev.boralo;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class BoraloItems {
    public static final Item BOBBY1545_TOKEN = register("bobby1545_token");
    public static final Item CATALINA_TOKEN = register("catalina_token");
    public static final Item KEVIN1545_TOKEN = register("kevin1545_token");
    public static final Item COCO_TOKEN = register("coco_token");

    private BoraloItems() {}

    private static Item register(String path) {
        return Registry.register(Registries.ITEM, Identifier.of(BoraloMod.MOD_ID, path),
                new Item(new Item.Settings()));
    }

    public static void register() {
        BoraloMod.LOGGER.info("Registered BoraLo character tokens.");
    }
}
