package com.theanonymous.client;

import com.theanonymous.net.VoicePayload;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.client.sound.SoundInstance;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.random.Random;

/** Plays the supplied recording the server chose and shows its exact subtitle. The server serialises playback; this also never overlaps. */
public final class VoiceClient {
    private static SoundInstance current;

    private VoiceClient() {}

    public static void play(VoicePayload p) {
        Identifier id = Identifier.tryParse(p.sound());
        if (id == null) return;
        MinecraftClient mc = MinecraftClient.getInstance();
        stop();

        // In Minecraft 1.21.11 the old master(...) factory was removed.
        // Use the public constructor with MASTER to keep the previous volume category.
        SoundInstance si = new PositionedSoundInstance(
                SoundEvent.of(id),
                SoundCategory.MASTER,
                1.0f,
                1.0f,
                Random.create(),
                0.0,
                0.0,
                0.0
        );
        current = si;
        mc.getSoundManager().play(si);
        GodHud.whisper(p.subtitle(), p.durationTicks());
    }

    public static void stop() {
        SoundInstance c = current;
        current = null;
        if (c != null) MinecraftClient.getInstance().getSoundManager().stop(c);
    }
}
