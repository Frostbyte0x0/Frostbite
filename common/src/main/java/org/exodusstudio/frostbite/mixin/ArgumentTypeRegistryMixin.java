package org.exodusstudio.frostbite.mixin;

import net.minecraft.commands.arguments.SerializableArgument;
import net.minecraft.commands.arguments.SerializableArgumentTypes;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.exodusstudio.frostbite.Frostbite;
import org.exodusstudio.frostbite.common.commands.FragmentArgument;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(SerializableArgumentTypes.class)
public class ArgumentTypeRegistryMixin {
    @Inject(method = "bootstrap", at = @At("RETURN"))
    private static void registerArgument(WritableRegistry<SerializableArgument.Type<?>> registry, CallbackInfo ci) {
        Registry.register(registry, Frostbite.MOD_ID + ":fragment_argument", FragmentArgument.TYPE);
    }
}
