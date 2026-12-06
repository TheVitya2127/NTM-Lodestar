package com.thevitya.ntmlodestar.items;

import com.thevitya.ntmlodestar.main.MainRegistry;

import cpw.mods.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;

public class ModItems {
    
    public static Item dimcube;

    public static void init() {
        dimcube = new /*ItemDimCube*/Item().setUnlocalizedName(MainRegistry.MODID + ":dimcube")
                //.setCreativeTab(MainRegistry.itemsTab)
                .setTextureName(MainRegistry.MODID + ":dimcube");
    }

    public static void register() {
        GameRegistry.registerItem(dimcube, dimcube.getUnlocalizedName());
    }
    
}
