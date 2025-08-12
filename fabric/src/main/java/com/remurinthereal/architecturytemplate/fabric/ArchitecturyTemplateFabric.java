package com.remurinthereal.architecturytemplate.fabric;

import net.fabricmc.api.ModInitializer;

import com.remurinthereal.architecturytemplate.ArchitecturyTemplate;

public final class ArchitecturyTemplateFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        ArchitecturyTemplate.init();
    }
}
