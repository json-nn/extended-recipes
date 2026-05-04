package org.minechestplate.extended;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

@Mod(CreateExtendedRecipes.MOD_ID)
public class CreateExtendedRecipes {
    public static final String MOD_ID = "extended_recipes";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CreateExtendedRecipes(IEventBus modEventBus, ModContainer modContainer) {

        String version = modContainer.getModInfo().getVersion().toString();

        LOGGER.info("Create Extended Recipes v{} initializing!", version);

        modEventBus.addListener(this::commonSetup);

        NeoForge.EVENT_BUS.register(this);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
