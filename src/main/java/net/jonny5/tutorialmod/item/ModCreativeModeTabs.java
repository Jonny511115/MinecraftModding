package net.jonny5.tutorialmod.item;

import net.jonny5.tutorialmod.TutorialMod;
import net.jonny5.tutorialmod.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, TutorialMod.MOD_ID);

    //--------------------------------------------------------------------------------//

    public static final RegistryObject<CreativeModeTab> JAGINITE_ITEMS_TAB = CREATIVE_MODE_TABS.register("jaginite_items_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.JAGINITE.get()))
                    .title(Component.translatable("creativetab.tutorialmod.jaginite_items"))
                    .displayItems((ItemDisplayParameters, output) -> {
                        output.accept(ModItems.JAGINITE.get());
                        output.accept(ModItems.RAW_JAGINITE.get());

                        output.accept(ModItems.CHISEL.get());
                        output.accept(ModItems.IDENTIFIER.get());
                        output.accept(ModItems.AREA_CLEAR_TOOL.get());
                    }).build());

    public static final RegistryObject<CreativeModeTab> JAGINITE_BLOCKS_TAB = CREATIVE_MODE_TABS.register("jaginite_blocks_tab",
        () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModBlocks.BLOCK_OF_JAGINITE.get()))
                    .withTabsBefore(JAGINITE_ITEMS_TAB.getId()) //This ensures that this tab is always after JAGINITE_ITEMS_TAB
                    .title(Component.translatable("creativetab.tutorialmod.jaginite_blocks"))
                    .displayItems((ItemDisplayParameters, output) -> {
                        output.accept(ModBlocks.BLOCK_OF_JAGINITE.get());
                        output.accept(ModBlocks.RAW_JAGINITE_BLOCK.get());

                        output.accept(ModBlocks.JAGINITE_ORE.get());
                        output.accept(ModBlocks.JAGINITE_DEEPSLATE_ORE.get());

                    }).build());



    //--------------------------------------------------------------------------------//

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
