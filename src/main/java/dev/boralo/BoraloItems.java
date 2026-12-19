package dev.boralo;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public final class BoraloItems {
    public static final Item BOBBY1545_TOKEN = register("bobby1545_token");
    public static final Item CATALINA_TOKEN = register("catalina_token");
    public static final Item KEVIN1545_TOKEN = register("kevin1545_token");
    public static final Item COCO_TOKEN = register("coco_token");
    public static final Item TURKISHMINECRAFTLEGEND_TOKEN = register("turkishminecraftlegend_token");
    public static final Item CODEMAN_TOKEN = register("codeman_token");
    public static final Item BARS_TOKEN = register("bars_token");
    public static final Item BORALO_TOKEN = register("boralo_token");
    public static final Item CEVDET_ABI_TOKEN = register("cevdet_abi_token");
    public static final Item GREAT_MASTER_TOKEN = register("great_master_token");
    public static final Item CHRIS1545_TOKEN = register("chris1545_token");

    private BoraloItems() {}

    private static Item register(String path) {
        return Registry.register(Registries.ITEM, Identifier.of(BoraloMod.MOD_ID, path),
                new Item(new Item.Settings()));
    }

    public static void register() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(BOBBY1545_TOKEN);
            entries.add(CATALINA_TOKEN);
            entries.add(KEVIN1545_TOKEN);
            entries.add(COCO_TOKEN);
            entries.add(CHRIS1545_TOKEN);
            entries.add(GREAT_MASTER_TOKEN);
            entries.add(CEVDET_ABI_TOKEN);
            entries.add(BORALO_TOKEN);
            entries.add(BARS_TOKEN);
            entries.add(CODEMAN_TOKEN);
            entries.add(TURKISHMINECRAFTLEGEND_TOKEN);
        });
        BoraloMod.LOGGER.info("Registered BoraLo character tokens.");
    }
}
