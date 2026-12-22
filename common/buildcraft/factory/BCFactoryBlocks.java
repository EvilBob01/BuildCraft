/* Copyright (c) 2016 SpaceToad and the BuildCraft team
 * 
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/. */
package buildcraft.factory;

import buildcraft.factory.tile.TileAutoWorkbenchFluids;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.MapColor;

import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.factory.block.BlockAutoWorkbenchItems;
import buildcraft.factory.block.BlockChute;
import buildcraft.factory.block.BlockDistiller;
import buildcraft.factory.block.BlockFloodGate;
import buildcraft.factory.block.BlockHeatExchange;
import buildcraft.factory.block.BlockMiningWell;
import buildcraft.factory.block.BlockPump;
import buildcraft.factory.block.BlockTank;
import buildcraft.factory.block.BlockTube;
import buildcraft.factory.block.BlockWaterGel;
import buildcraft.factory.tile.TileAutoWorkbenchItems;
import buildcraft.factory.tile.TileChute;
import buildcraft.factory.tile.TileDistiller_BC8;
import buildcraft.factory.tile.TileFloodGate;
import buildcraft.factory.tile.TileHeatExchange;
import buildcraft.factory.tile.TileMiningWell;
import buildcraft.factory.tile.TilePump;
import buildcraft.factory.tile.TileTank;

public class BCFactoryBlocks {

    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockAutoWorkbenchItems autoWorkbenchItems;
    public static BlockMiningWell miningWell;
    public static BlockPump pump;
    public static BlockTube tube;
    public static BlockFloodGate floodGate;
    public static BlockTank tank;
    public static BlockChute chute;
    public static BlockDistiller distiller;
    public static BlockHeatExchange heatExchange;

    // public static BlockAutoWorkbenchFluids autoWorkbenchFluids;
    public static BlockWaterGel waterGel;

    public static BlockEntityType<TileAutoWorkbenchItems> tileAutoWorkbenchItems;
    public static BlockEntityType<TileMiningWell> tileMiningWell;
    public static BlockEntityType<TilePump> tilePump;
    public static BlockEntityType<TileFloodGate> tileFloodGate;
    public static BlockEntityType<TileTank> tileTank;
    public static BlockEntityType<TileChute> tileChute;
    public static BlockEntityType<TileDistiller_BC8> tileDistiller;
    public static BlockEntityType<TileHeatExchange> tileHeatExchange;
    public static BlockEntityType<TileAutoWorkbenchFluids> tileAutoWorkbenchFluids;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCFactoryBlocks::fmlPreInit);
    }

    public static void fmlPreInit() {
        autoWorkbenchItems = HELPER.addBlockAndItem(new BlockAutoWorkbenchItems(Block.Properties.of(), "block.autoworkbench.item"));
        miningWell = HELPER.addBlockAndItem(new BlockMiningWell(Block.Properties.of(), "block.mining_well"));
        pump = HELPER.addBlockAndItem(new BlockPump(Block.Properties.of(), "block.pump"));
        tube = HELPER.addBlock(new BlockTube(Block.Properties.of(), "block.tube"));
        floodGate = HELPER.addBlockAndItem(new BlockFloodGate(Block.Properties.of(), "block.flood_gate"));
        tank = HELPER.addBlockAndItem(new BlockTank(Block.Properties.of(), "block.tank"));
        chute = HELPER.addBlockAndItem(new BlockChute(Block.Properties.of(), "block.chute"));
        distiller = HELPER.addBlockAndItem(new BlockDistiller(Block.Properties.of(), "block.distiller"));
        heatExchange = HELPER.addBlockAndItem(new BlockHeatExchange(Block.Properties.of(), "block.heat_exchange"));
        waterGel = HELPER.addBlock(new BlockWaterGel(BlockBehaviour.Properties.of(), "block.water_gel"));

        tileAutoWorkbenchItems = HELPER.registerTile("tile.autoworkbench.item", TileAutoWorkbenchItems::new, autoWorkbenchItems);
        tileMiningWell = HELPER.registerTile("tile.mining_well", TileMiningWell::new, miningWell);
        tilePump = HELPER.registerTile("tile.pump", TilePump::new, pump);
        tileFloodGate = HELPER.registerTile("tile.flood_gate", TileFloodGate::new, floodGate);
        tileTank = HELPER.registerTile("tile.tank", TileTank::new, tank);
        tileChute = HELPER.registerTile("tile.chute", TileChute::new, chute);
        tileDistiller = HELPER.registerTile("tile.distiller", TileDistiller_BC8::new, distiller);
        tileHeatExchange = HELPER.registerTile("tile.heat_exchange", TileHeatExchange::new, heatExchange);
    }
}
