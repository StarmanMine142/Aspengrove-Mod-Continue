package starman.aspengrove.classes;

import starman.aspengrove.AspenGrove;

import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.*;

public class AspenGroveWoodTypes {
    public static final Identifier ASPEN_ID = Identifier.fromNamespaceAndPath(AspenGrove.MOD_ID, "aspen");

    public static final BlockSetType ASPEN_BLOCK_SET_TYPE = new BlockSetType(
            true,
            true,
            true,
            BlockSetType.PressurePlateSensitivity.EVERYTHING,
            BlockSoundSets.WOOD,
            SoundEvents.WOODEN_DOOR_CLOSE,
            SoundEvents.WOODEN_DOOR_OPEN,
            SoundEvents.WOODEN_TRAPDOOR_CLOSE,
            SoundEvents.WOODEN_TRAPDOOR_OPEN,
            SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF,
            SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON,
            SoundEvents.WOODEN_BUTTON_CLICK_OFF,
            SoundEvents.WOODEN_BUTTON_CLICK_ON
    );

    public static final WoodType ASPEN = new WoodType(ASPEN_ID.toString(), ASPEN_BLOCK_SET_TYPE);

    public static void initialize() {
    }
}