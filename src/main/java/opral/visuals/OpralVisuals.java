package opral.visuals;

import net.fabricmc.api.ClientModInitializer;

public final class OpralVisuals implements ClientModInitializer {
    public static final String MOD_ID = "opralvisuals";
    public static final ModuleManager MODULES = new ModuleManager();

    @Override
    public void onInitializeClient() {
        System.out.println("[OpralVisuals] Client initialized.");
    }
}
