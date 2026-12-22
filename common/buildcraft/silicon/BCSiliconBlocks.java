/*
 * Copyright (c) 2017 SpaceToad and the BuildCraft team
 * This Source Code Form is subject to the terms of the Mozilla Public License, v. 2.0. If a copy of the MPL was not
 * distributed with this file, You can obtain one at https://mozilla.org/MPL/2.0/
 */

package buildcraft.silicon;

import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.block.Block;

import buildcraft.api.enums.EnumLaserTableType;

import buildcraft.lib.BCLib;
import buildcraft.lib.registry.RegistrationHelper;

import buildcraft.silicon.block.BlockLaser;
import buildcraft.silicon.block.BlockLaserTable;
import buildcraft.silicon.tile.TileAdvancedCraftingTable;
import buildcraft.silicon.tile.TileAssemblyTable;
import buildcraft.silicon.tile.TileChargingTable;
import buildcraft.silicon.tile.TileIntegrationTable;
import buildcraft.silicon.tile.TileLaser;
import buildcraft.silicon.tile.TileProgrammingTable_Neptune;

public class BCSiliconBlocks {
    private static final RegistrationHelper HELPER = new RegistrationHelper();

    public static BlockLaser laser;
    public static BlockLaserTable assemblyTable;
    public static BlockLaserTable advancedCraftingTable;
    public static BlockLaserTable integrationTable;
    public static BlockLaserTable chargingTable;
    public static BlockLaserTable programmingTable;

    public static BlockEntityType<TileLaser> tileLaser;
    public static BlockEntityType<TileAssemblyTable> tileAssemblyTable;
    public static BlockEntityType<TileAdvancedCraftingTable> tileAdvancedCraftingTable;
    public static BlockEntityType<TileIntegrationTable> tileIntegrationTable;
    public static BlockEntityType<TileChargingTable> tileChargingTable;
    public static BlockEntityType<TileProgrammingTable_Neptune> tileProgrammingTable;

    public static void init(IEventBus modEventBus) {
        HELPER.register(modEventBus, BCSiliconBlocks::preInit);
    }

    public static void preInit() {
        laser = HELPER.addBlockAndItem(new BlockLaser(Block.Properties.of(), "block.laser"));
        assemblyTable = createLaserTable(EnumLaserTableType.ASSEMBLY_TABLE, "block.assembly_table");
        advancedCraftingTable = createLaserTable(EnumLaserTableType.ADVANCED_CRAFTING_TABLE, "block.advanced_crafting_table");
        integrationTable = createLaserTable(EnumLaserTableType.INTEGRATION_TABLE, "block.integration_table");
        if (BCLib.DEV) {
            chargingTable = createLaserTable(EnumLaserTableType.CHARGING_TABLE, "block.charging_table");
            programmingTable = createLaserTable(EnumLaserTableType.PROGRAMMING_TABLE, "block.programming_table");
        }

        tileLaser = HELPER.registerTile("tile.laser", TileLaser::new, laser);
        tileAssemblyTable = HELPER.registerTile("tile.assembly_table", TileAssemblyTable::new, assemblyTable);
        tileAdvancedCraftingTable = HELPER.registerTile("tile.advanced_crafting_table", TileAdvancedCraftingTable::new, advancedCraftingTable);
        tileIntegrationTable = HELPER.registerTile("tile.integration_table", TileIntegrationTable::new, integrationTable);
        if (BCLib.DEV) {
            tileChargingTable = HELPER.registerTile("tile.charging_table", TileChargingTable::new, chargingTable);
            tileProgrammingTable = HELPER.registerTile("tile.programming_table", TileProgrammingTable_Neptune::new, programmingTable);
        }
    }

    private static BlockLaserTable createLaserTable(EnumLaserTableType type, String id) {
        BlockLaserTable block = new BlockLaserTable(type, Block.Properties.of(), id);
        return HELPER.addBlockAndItem(block);
    }
}
