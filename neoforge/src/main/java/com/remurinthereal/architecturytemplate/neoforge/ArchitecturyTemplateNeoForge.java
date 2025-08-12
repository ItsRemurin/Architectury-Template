package com.remurinthereal.architecturytemplate.neoforge;

import net.neoforged.fml.common.Mod;

import com.remurinthereal.architecturytemplate.ArchitecturyTemplate;

@Mod(ArchitecturyTemplate.MOD_ID)
public final class ArchitecturyTemplateNeoForge {
    public ArchitecturyTemplateNeoForge() {
        ArchitecturyTemplate.init();
    }
}
