package org.leavesmc.leaves.protocol.servux;

import io.papermc.paper.ServerBuildInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permission;
import net.minecraft.server.permissions.PermissionLevel;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Contract;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ServuxProtocol {

    public static final String PROTOCOL_ID = "servux";
    public static final Logger LOGGER = LoggerFactory.getLogger(PROTOCOL_ID.toUpperCase());
    // Masa clients validate this prefix before accepting a Servux handshake.
    public static final String SERVUX_STRING = "servux-fabric-" + ServerBuildInfo.buildInfo().minecraftVersionId()
            + "-lophine-" + ServerBuildInfo.buildInfo().asString(ServerBuildInfo.StringRepresentation.VERSION_SIMPLE);

    public static boolean hasPermissionLevel(ServerPlayer player, int level) {
        int safeLevel = Mth.clamp(level, 0, PermissionLevel.OWNERS.id());
        return player.permissions().hasPermission(new Permission.HasCommandLevel(PermissionLevel.byId(safeLevel)));
    }

    @Contract("_ -> new")
    public static Identifier id(String path) {
        return Identifier.tryBuild(PROTOCOL_ID, path);
    }
}

