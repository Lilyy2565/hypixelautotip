package com.lilyy2565.hypixelautotip;

//? if >=26.4
import net.minecraft.client.gui.components.debug.DebugGroup;
import net.minecraft.client.gui.components.debug.DebugScreenDisplayer;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
//? if >=26.4 {
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.resources.ResourceKey;
//?}
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;

public class HypixelAutoTipDebugEntry implements DebugScreenEntry {
    public static final Identifier ENTRY_ID = Identifier.fromNamespaceAndPath("hypixelautotip", "autotip_status");
    //? if >=26.4 {
    public static final ResourceKey<DebugScreenEntry> KEY = ResourceKey.create(ClientRegistries.DEBUG_SCREEN_ENTRY, ENTRY_ID);
    private static final DebugGroup GROUP = DebugGroup.Builder.titled("Hypixel AutoTip").build();
    //?}

    @Override
    public void display(DebugScreenDisplayer displayer, Level level, LevelChunk chunk, LevelChunk chunk2) {
        //? if >=26.4 {
        displayer.addToGroup(GROUP, HypixelAutoTipClient.getDebugInfo());
        //?} else
        //displayer.addToGroup(ENTRY_ID, HypixelAutoTipClient.getDebugInfo());
    }

    @Override
    public boolean isAllowed(boolean reducedDebugInfo) {
        return true;
    }
}
