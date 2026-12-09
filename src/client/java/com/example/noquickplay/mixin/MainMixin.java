package com.example.noquickplay.mixin;

import net.minecraft.client.main.Main;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.ArrayList;
import java.util.List;

@Mixin(Main.class)
public class MainMixin {

    @ModifyVariable(method = "main", at = @At("HEAD"), argsOnly = true)
    private static String[] noQuickPlay(String[] args) {
        List<String> filtered = new ArrayList<>();
        boolean skipNext = false;

        for (String arg : args) {
            if (skipNext) {
                skipNext = false;
                continue;
            }
            // Вырезаем только multiplayer quickplay (singleplayer/realms не трогаем)
            if (arg.equalsIgnoreCase("--quickPlayMultiplayer")) {
                skipNext = true; // следующий аргумент - адрес сервера, тоже убираем
                continue;
            }
            filtered.add(arg);
        }

        return filtered.toArray(new String[0]);
    }
}
