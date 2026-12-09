package com.example.noquickplay.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.quickplay.QuickPlayLog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(QuickPlayLog.class)
public class QuickPlayLogMixin {

    @Inject(method = "log", at = @At("HEAD"), cancellable = true)
    private void noquickplay$skipLogging(Minecraft minecraft, CallbackInfo ci) {
        // Полностью отключаем логирование QuickPlay - убираем гонку потоков,
        // которая вызывала краш при смене сервера/измерения
        ci.cancel();
    }
}