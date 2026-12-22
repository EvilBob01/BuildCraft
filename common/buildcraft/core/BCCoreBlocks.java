/* Copyright (c) 2016 SpaceToad and the BuildCraft team
 * 
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/. */
package buildcraft.core;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Block;

import buildcraft.api.enums.EnumEngineType;

import buildcraft.lib.BCLib;
import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.core.block.BlockDecoration;
import buildcraft.core.block.BlockEngine_BC8;
import buildcraft.core.block.BlockMarkerPath;
import buildcraft.core.block.BlockMarkerVolume;
import buildcraft.core.block.BlockPowerConsumerTester;
import buildcraft.core.block.BlockSpring;
import buildcraft.core.item.ItemBlockDecorated;
import buildcraft.core.item.ItemBlockSpring;
import buildcraft.core.item.ItemEngine_BC8;
import buildcraft.core.tile.TileEngineCreative;
import buildcraft.core.tile.TileEngineRedstone_BC8;
import buildcraft.core.tile.TileMarkerPath;
import buildcraft.core.tile.TileMarkerVolume;
import buildcraft.core.tile.TilePowerConsumerTester;

public class BCCoreBlocks {

    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockEngine_BC8 engine;
    public static BlockSpring spring;
    public static BlockDecoration decorated;
    public static BlockMarkerVolume markerVolume;
    public static BlockMarkerPath markerPath;
    public static BlockPowerConsumerTester powerTester;

    public static BlockEntityType<TileMarkerVolume> tileMarkerVolume;
    public static BlockEntityType<TileMarkerPath> tileMarkerPath;
    public static BlockEntityType<TileEngineRedstone_BC8> tileEngineRedstone;
    public static BlockEntityType<TileEngineCreative> tileEngineCreative;
    public static BlockEntityType<TilePowerConsumerTester> tilePowerConsumerTester;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCCoreBlocks::preInit);
    }

    public static void preInit() {
        spring = HELPER.addBlockAndItem(new BlockSpring("block.spring"), ItemBlockSpring::new);
        decorated = HELPER.addBlockAndItem(new BlockDecoration("block.decorated"), ItemBlockDecorated::new);
        markerVolume = HELPER.addBlockAndItem(new BlockMarkerVolume(Block.Properties.of(), "block.marker.volume"));
        markerPath = HELPER.addBlockAndItem(new BlockMarkerPath(Block.Properties.of(), "block.marker.path"));
        if (BCLib.DEV) {
            powerTester = HELPER.addBlockAndItem(new BlockPowerConsumerTester(Block.Properties.of(), "block.power_tester"));
        }

        engine = HELPER.addBlockAndItem(new BlockEngine_BC8(Block.Properties.of(), "block.engine.bc"), ItemEngine_BC8::new);
        if (engine != null) {
            engine.registerEngine(EnumEngineType.WOOD, TileEngineRedstone_BC8::new);
            engine.registerEngine(EnumEngineType.CREATIVE, TileEngineCreative::new);
        }

        tileMarkerVolume = HELPER.registerTile("tile.marker.volume", TileMarkerVolume::new, markerVolume);
        tileMarkerPath = HELPER.registerTile("tile.marker.path", TileMarkerPath::new, markerPath);
        tileEngineRedstone = HELPER.registerTile("tile.engine.wood", TileEngineRedstone_BC8::new, engine);
        tileEngineCreative = HELPER.registerTile("tile.engine.creative", TileEngineCreative::new, engine);
        if (BCLib.DEV) {
            tilePowerConsumerTester = HELPER.registerTile("tile.power_tester", TilePowerConsumerTester::new, powerTester);
        }
    }
}
