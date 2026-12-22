/* Copyright (c) 2016 SpaceToad and the BuildCraft team
 * 
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/. */
package buildcraft.builders;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Block;

import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.builders.block.BlockArchitectTable;
import buildcraft.builders.block.BlockBuilder;
import buildcraft.builders.block.BlockElectronicLibrary;
import buildcraft.builders.block.BlockFiller;
import buildcraft.builders.block.BlockFrame;
import buildcraft.builders.block.BlockQuarry;
import buildcraft.builders.block.BlockReplacer;
import buildcraft.builders.tile.TileArchitectTable;
import buildcraft.builders.tile.TileBuilder;
import buildcraft.builders.tile.TileElectronicLibrary;
import buildcraft.builders.tile.TileFiller;
import buildcraft.builders.tile.TileQuarry;
import buildcraft.builders.tile.TileReplacer;

public class BCBuildersBlocks {

    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockFiller filler;
    public static BlockBuilder builder;
    public static BlockArchitectTable architect;
    public static BlockElectronicLibrary library;
    public static BlockReplacer replacer;

    public static BlockFrame frame;
    public static BlockQuarry quarry;

    public static BlockEntityType<TileFiller> tileFiller;
    public static BlockEntityType<TileBuilder> tileBuilder;
    public static BlockEntityType<TileArchitectTable> tileArchitectTable;
    public static BlockEntityType<TileElectronicLibrary> tileElectronicLibrary;
    public static BlockEntityType<TileReplacer> tileReplacer;
    public static BlockEntityType<TileQuarry> tileQuarry;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCBuildersBlocks::fmlPreInit);
    }

    public static void fmlPreInit() {
        filler = HELPER.addBlockAndItem(new BlockFiller(Block.Properties.of(), "block.filler"));
        builder = HELPER.addBlockAndItem(new BlockBuilder(Block.Properties.of(), "block.builder"));
        architect = HELPER.addBlockAndItem(new BlockArchitectTable(Block.Properties.of(), "block.architect"));
        library = HELPER.addBlockAndItem(new BlockElectronicLibrary(Block.Properties.of(), "block.library"));
        replacer = HELPER.addBlockAndItem(new BlockReplacer(Block.Properties.of(), "block.replacer"));

        frame = HELPER.addBlockAndItem(new BlockFrame(Block.Properties.of(), "block.frame"));
        quarry = HELPER.addBlockAndItem(new BlockQuarry(Block.Properties.of(), "block.quarry"));
        registerTiles();
    }

    private static void registerTiles() {
        tileFiller = HELPER.registerTile("tile.filler", TileFiller::new, filler);
        tileBuilder = HELPER.registerTile("tile.builder", TileBuilder::new, builder);
        tileArchitectTable = HELPER.registerTile("tile.architect", TileArchitectTable::new, architect);
        tileElectronicLibrary = HELPER.registerTile("tile.library", TileElectronicLibrary::new, library);
        tileReplacer = HELPER.registerTile("tile.replacer", TileReplacer::new, replacer);
        tileQuarry = HELPER.registerTile("tile.quarry", TileQuarry::new, quarry);
    }
}
