package com.khang.economycraftplaceholder;

import net.fabricmc.api.DedicatedServerModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class EconomyCraftPlaceholder implements DedicatedServerModInitializer {

    public static final Logger LOGGER =
            LoggerFactory.getLogger("economycraft-placeholder");

    @Override
    public void onInitializeServer() {

        ServerLifecycleEvents.SERVER_STARTED.register(server -> {

            new Thread(() -> {

                try {
                    // Chờ TAB load xong
                    Thread.sleep(3000);

                    PlaceholderRegistry.register();

                    LOGGER.info(
                            "TAB placeholders registered!"
                    );

                } catch (Exception e) {
                    LOGGER.error(
                            "Failed to register TAB placeholders",
                            e
                    );
                }

            }, "EconomyCraft-TAB-Delay").start();

        });

    }
}