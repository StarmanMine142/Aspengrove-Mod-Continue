package starman.aspengrove.classes;

import starman.aspengrove.AspenGrove;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.state.properties.*;
import net.fabricmc.fabric.api.object.builder.v1.block.type.*;

public class AspenGroveWoodTypes {
    public static final Identifier ASPEN_ID = Identifier.fromNamespaceAndPath(AspenGrove.MOD_ID, "aspen");

    public static final BlockSetType ASPEN_BLOCK_SET_TYPE = new BlockSetTypeBuilder().build();

    public static final WoodType ASPEN = new WoodTypeBuilder().build(ASPEN_ID, ASPEN_BLOCK_SET_TYPE);

    public static void initialize() {
    }
}