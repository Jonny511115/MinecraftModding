package net.jonny5.tutorialmod.item;

import net.jonny5.tutorialmod.TutorialMod;
import net.jonny5.tutorialmod.item.custom.AreaClearToolItem;
import net.jonny5.tutorialmod.item.custom.ChiselItem;
import net.jonny5.tutorialmod.item.custom.IdentifierItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, TutorialMod.MOD_ID);

    //------------------------------------------------------------------------------------------------//

    public static final RegistryObject<Item> JAGINITE = ITEMS.register("jaginite",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_JAGINITE = ITEMS.register("raw_jaginite",
            () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CHISEL = ITEMS.register("chisel",
            () -> new ChiselItem(new Item.Properties().durability(128)));
    public static final RegistryObject<Item> IDENTIFIER = ITEMS.register("identifier",
            () -> new IdentifierItem(new Item.Properties().durability(1024)));
    public static final RegistryObject<Item> AREA_CLEAR_TOOL = ITEMS.register("area_clear_tool",
            () -> new AreaClearToolItem(new Item.Properties().durability(512)));

    //------------------------------------------------------------------------------------------------//

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
