package net.jonny5.tutorialmod.component;

import com.mojang.serialization.Codec;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModDataComponents {

    public static final DeferredRegister<DataComponentType<?>> DATA_COMPONENTS =
            DeferredRegister.create(Registries.DATA_COMPONENT_TYPE, "tutorialmod");

    public static final RegistryObject<DataComponentType<Integer>> RANGE =
            DATA_COMPONENTS.register("range",
                    () -> DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .build());
}
