package com.khang.economycraftplaceholder;

import com.reazip.economycraft.EconomyCraft;
import me.neznamy.tab.api.TabAPI;
import net.minecraft.server.network.ServerPlayerEntity;

public final class PlaceholderRegistry {

    private PlaceholderRegistry() {
    }

    public static void register() {

        TabAPI.getInstance()
                .getPlaceholderManager()
                .registerPlayerPlaceholder(
                        "%economycraft_balance%",
                        500,
                        tabPlayer -> {

                            ServerPlayerEntity player =
                                    (ServerPlayerEntity) tabPlayer.getPlayer();

                            if (player == null) {
                                return "0";
                            }

                            long balance = EconomyCraft
                                    .getManager(player.getEntityWorld().getServer())
                                    .getBalance(player.getUuid(), true);

                            return EconomyCraft.formatMoney(balance);
                        }
                );


        TabAPI.getInstance()
                .getPlaceholderManager()
                .registerPlayerPlaceholder(
                        "%economycraft_balance_raw%",
                        500,
                        tabPlayer -> {

                            ServerPlayerEntity player =
                                    (ServerPlayerEntity) tabPlayer.getPlayer();

                            if (player == null) {
                                return "0";
                            }

                            long balance = EconomyCraft
                                    .getManager(player.getEntityWorld().getServer())
                                    .getBalance(player.getUuid(), true);

                            return Long.toString(balance);
                        }
                );

        EconomyCraftPlaceholder.LOGGER.info(
                "Registered EconomyCraft TAB placeholders."
        );
    }
}