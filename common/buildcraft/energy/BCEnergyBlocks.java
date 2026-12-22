/*
 * Copyright (c) 2017 SpaceToad and the BuildCraft team
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/
 */

package buildcraft.energy;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Block;

import buildcraft.api.enums.EnumEngineType;
import buildcraft.api.enums.EnumSpring;

import buildcraft.lib.item.ItemBlockBC_Neptune;
import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.core.BCCoreBlocks;
import buildcraft.energy.blocks.BlockDynamoMJ;
import buildcraft.energy.tile.TileDynamoMJ;
import buildcraft.energy.tile.TileEngineIron_BC8;
import buildcraft.energy.tile.TileEngineRF;
import buildcraft.energy.tile.TileEngineStone_BC8;
import buildcraft.energy.tile.TileSpringOil;

public class BCEnergyBlocks {

    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockDynamoMJ mjDynamo;

    public static BlockEntityType<TileDynamoMJ> tileDynamoMJ;
    public static BlockEntityType<TileSpringOil> tileSpringOil;
    public static BlockEntityType<TileEngineStone_BC8> tileEngineStone;
    public static BlockEntityType<TileEngineIron_BC8> tileEngineIron;
    public static BlockEntityType<TileEngineRF> tileEngineRF;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCEnergyBlocks::preInit);
    }

    public static void preInit() {

        if (BCCoreBlocks.engine != null) {
            BCCoreBlocks.engine.registerEngine(EnumEngineType.STONE, TileEngineStone_BC8::new);
            BCCoreBlocks.engine.registerEngine(EnumEngineType.IRON, TileEngineIron_BC8::new);
            if (BCEnergyConfig.enableRfEngine) {
                BCCoreBlocks.engine.registerEngine(EnumEngineType.RF, TileEngineRF::new);
            }
        }

        if (BCEnergyConfig.enableMjDynamo) {
            mjDynamo = HELPER.addForcedBlock(new BlockDynamoMJ(Block.Properties.of(), "block.mj_dynamo"));
            HELPER.addForcedItem(new ItemBlockBC_Neptune(mjDynamo));
            tileDynamoMJ = HELPER.registerTile("tile.mj_dynamo", TileDynamoMJ::new, mjDynamo);
        }

        EnumSpring.OIL.liquidBlock = BCEnergyFluids.crudeOil[0].getBlock().defaultBlockState();
        EnumSpring.OIL.tileConstructor = TileSpringOil::new;

        tileSpringOil = HELPER.registerTile("tile.spring.oil", TileSpringOil::new, BCCoreBlocks.spring);
        tileEngineStone = HELPER.registerTile("tile.engine.stone", TileEngineStone_BC8::new, BCCoreBlocks.engine);
        tileEngineIron = HELPER.registerTile("tile.engine.iron", TileEngineIron_BC8::new, BCCoreBlocks.engine);
        tileEngineRF = HELPER.registerTile("tile.engine.rf", TileEngineRF::new, BCCoreBlocks.engine);
    }
}
