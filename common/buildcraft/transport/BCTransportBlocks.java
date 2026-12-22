/*
 * Copyright (c) 2017 SpaceToad and the BuildCraft team
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/
 */

package buildcraft.transport;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Block;

import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.transport.block.BlockFilteredBuffer;
import buildcraft.transport.block.BlockPipeHolder;
import buildcraft.transport.tile.TileFilteredBuffer;
import buildcraft.transport.tile.TilePipeHolder;

public class BCTransportBlocks {
    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockFilteredBuffer filteredBuffer;
    public static BlockPipeHolder pipeHolder;

    public static BlockEntityType<TileFilteredBuffer> tileFilteredBuffer;
    public static BlockEntityType<TilePipeHolder> tilePipeHolder;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCTransportBlocks::preInit);
    }

    public static void preInit() {
        filteredBuffer = HELPER.addBlockAndItem(new BlockFilteredBuffer(Block.Properties.of(), "block.filtered_buffer"));
        pipeHolder = HELPER.addBlock(new BlockPipeHolder(Block.Properties.of(), "block.pipe_holder"));

        tileFilteredBuffer = HELPER.registerTile("tile.filtered_buffer", TileFilteredBuffer::new, filteredBuffer);
        tilePipeHolder = HELPER.registerTile("tile.pipe_holder", TilePipeHolder::new, pipeHolder);
    }
}
