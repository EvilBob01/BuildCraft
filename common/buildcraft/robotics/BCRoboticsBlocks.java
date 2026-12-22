/*
 * Copyright (c) 2017 SpaceToad and the BuildCraft team
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/
 */

package buildcraft.robotics;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Block;

import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.robotics.block.BlockZonePlanner;
import buildcraft.robotics.tile.TileZonePlanner;

public class BCRoboticsBlocks {
    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockZonePlanner zonePlanner;

    public static BlockEntityType<TileZonePlanner> tileZonePlanner;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCRoboticsBlocks::preInit);
    }

    public static void preInit() {
        zonePlanner = HELPER.addBlockAndItem(new BlockZonePlanner(Block.Properties.of(), "block.zone_planner"));

        tileZonePlanner = HELPER.registerTile("tile.zone_planner", TileZonePlanner::new, zonePlanner);
    }
}
