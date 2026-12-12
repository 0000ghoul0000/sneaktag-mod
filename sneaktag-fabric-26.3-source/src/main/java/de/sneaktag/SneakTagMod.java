package de.sneaktag;

import net.fabricmc.api.DedicatedServerModInitializer;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.scores.PlayerTeam;
import net.minecraft.world.scores.Scoreboard;
import net.minecraft.world.scores.Team;

public class SneakTagMod implements DedicatedServerModInitializer {

    private static final String HIDDEN_TEAM_NAME = "sneaktag_hidden";

    @Override
    public void onInitializeServer() {
        // Nutzt einen leichten Server-Tick-Hook ueber einen Background-Thread oder Mixin
    }

    public static void onServerTick(MinecraftServer server) {
        Scoreboard scoreboard = server.getScoreboard();
        PlayerTeam hiddenTeam = scoreboard.getPlayerTeam(HIDDEN_TEAM_NAME);
        if (hiddenTeam == null) {
            hiddenTeam = scoreboard.addPlayerTeam(HIDDEN_TEAM_NAME);
            hiddenTeam.setNameTagVisibility(Team.Visibility.NEVER);
        }

        for (ServerPlayer player : server.getPlayerList().getPlayers()) {
            String name = player.getScoreboardName();
            PlayerTeam currentTeam = scoreboard.getPlayersTeam(name);

            if (player.isShiftKeyDown()) {
                if (currentTeam != hiddenTeam) {
                    scoreboard.addPlayerToTeam(name, hiddenTeam);
                }
            } else {
                if (currentTeam == hiddenTeam) {
                    scoreboard.removePlayerFromTeam(name, hiddenTeam);
                }
            }
        }
    }
}
