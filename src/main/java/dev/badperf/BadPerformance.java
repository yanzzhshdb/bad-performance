package dev.badperf;

import net.fabricmc.api.ClientModInitializer;

public class BadPerformance implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Config.load();
    }
}
