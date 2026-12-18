package fuzs.vehicleupgrade.common.init;

import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.vehicleupgrade.common.VehicleUpgrade;
import fuzs.vehicleupgrade.common.world.inventory.MountInventoryMenu;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.util.Util;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.entity.ai.attributes.RangedAttribute;
import net.minecraft.world.inventory.MenuType;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(VehicleUpgrade.MOD_ID);
    public static final Holder.Reference<Attribute> AIRBORNE_MINING_SPEED_ATTRIBUTE = REGISTRIES.register(Registries.ATTRIBUTE,
            "airborne_mining_speed",
            () -> new RangedAttribute(Util.makeDescriptionId(Registries.elementsDirPath(Registries.ATTRIBUTE),
                    REGISTRIES.id("airborne_mining_speed")), 0.2, 0.0, 20.0).setSyncable(true));
    public static final Holder.Reference<MenuType<MountInventoryMenu>> EQUIPMENT_USER_MENU_TYPE = REGISTRIES.registerMenuType(
            "equipment_user",
            MountInventoryMenu::new,
            ByteBufCodecs.INT);

    public static void bootstrap() {
        // NO-OP
    }
}
