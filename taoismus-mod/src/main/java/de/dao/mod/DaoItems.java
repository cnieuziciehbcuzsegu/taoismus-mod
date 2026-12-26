package de.dao.mod;

import java.util.function.Function;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class DaoItems {
    public static final Block ZINNOBER_ERZ = block("zinnober_erz");
    public static final Item ZINNOBER_ERZ_ITEM = item("zinnober_erz",
            props -> new BlockItem(ZINNOBER_ERZ, props.useBlockDescriptionPrefix()));

    public static final Item ZINNOBER = item("zinnober", Item::new);
    public static final Item TALISMAN_PAPIER = item("talisman_papier", Item::new);
    public static final Item TALISMAN_SCHUTZ = item("talisman_schutz",
            props -> new TalismanItem(props, TalismanItem.Type.SCHUTZ));
    public static final Item TALISMAN_BLITZ = item("talisman_blitz",
            props -> new TalismanItem(props, TalismanItem.Type.BLITZ));
    public static final Item TALISMAN_EILE = item("talisman_eile",
            props -> new TalismanItem(props, TalismanItem.Type.EILE));

    private static Block block(String name) {
        ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, DaoMod.id(name));
        BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
                .setId(key)
                .strength(3.0F, 3.0F)
                .sound(SoundType.STONE)
                .requiresCorrectToolForDrops();
        return Registry.register(BuiltInRegistries.BLOCK, key, new Block(props));
    }

    private static Item item(String name, Function<Item.Properties, Item> factory) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, DaoMod.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, factory.apply(new Item.Properties().setId(key)));
    }

    public static void init() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register(output -> {
            output.accept(ZINNOBER_ERZ_ITEM);
            output.accept(ZINNOBER);
            output.accept(TALISMAN_PAPIER);
            output.accept(TALISMAN_SCHUTZ);
            output.accept(TALISMAN_BLITZ);
            output.accept(TALISMAN_EILE);
        });
    }
}
