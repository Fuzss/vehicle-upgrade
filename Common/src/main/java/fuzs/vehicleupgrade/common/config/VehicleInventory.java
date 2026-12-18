package fuzs.vehicleupgrade.common.config;

import com.mojang.blaze3d.platform.InputConstants;
import fuzs.puzzleslib.common.api.network.v4.MessageSender;
import fuzs.vehicleupgrade.common.VehicleUpgrade;
import fuzs.vehicleupgrade.common.init.ModTags;
import fuzs.vehicleupgrade.common.network.client.ServerboundOpenEquipmentInventoryMessage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.HasCustomInventoryScreen;
import org.jspecify.annotations.Nullable;

public enum VehicleInventory {
    PLAYER {
        /**
         * @see Minecraft#handleKeybinds()
         */
        @Override
        public void openInventory(Minecraft minecraft, @Nullable Screen screen) {
            // fix mouse cursor position resetting as the old screen is closed before the new one is opened
            double xpos = minecraft.mouseHandler.xpos;
            double ypos = minecraft.mouseHandler.ypos;
            if (screen != null) {
                screen.onClose();
            }

            if (minecraft.player.hasInfiniteMaterials()) {
                minecraft.gui.setScreen(new CreativeModeInventoryScreen(minecraft.player,
                        minecraft.player.connection.enabledFeatures(),
                        minecraft.options.operatorItemsTab().get()));
            } else {
                minecraft.gui.setScreen(new InventoryScreen(minecraft.player));
            }

            if (screen != null && minecraft.gui.screen() != null) {
                minecraft.mouseHandler.xpos = xpos;
                minecraft.mouseHandler.ypos = ypos;
                InputConstants.releaseMouse(minecraft.getWindow(), xpos, ypos);
            }
        }

        @Override
        public VehicleInventory getOpposite() {
            return VEHICLE;
        }
    },
    VEHICLE {
        @Override
        public void openInventory(Minecraft minecraft, @Nullable Screen screen) {
            // this resets the active container menu; but should not be necessary for the inventory, as that is handled fully client-side
//            if (screen != null) {
//                screen.onClose();
//            }

            if (minecraft.player != null && minecraft.player.isPassenger()) {
                Entity vehicle = minecraft.player.getVehicle();
                if (vehicle instanceof HasCustomInventoryScreen) {
                    minecraft.player.sendOpenInventory();
                } else if (vehicle != null && vehicle.is(ModTags.EntityTypes.CUSTOM_EQUIPMENT_USER_ENTITY_TYPE_TAG)) {
                    MessageSender.broadcast(new ServerboundOpenEquipmentInventoryMessage(vehicle.getId()));
                }
            }
        }

        @Override
        public VehicleInventory getOpposite() {
            return PLAYER;
        }
    };

    public abstract void openInventory(Minecraft minecraft, @Nullable Screen screen);

    public abstract VehicleInventory getOpposite();

    public static boolean isPlayerInventory(Screen screen) {
        return screen instanceof InventoryScreen || screen instanceof CreativeModeInventoryScreen;
    }

    public static VehicleInventory getInventory(@Nullable MultiPlayerGameMode gameMode) {
        // Do not alter vanilla behaviour for mobs that do not have a server-controlled inventory.
        // This means we still open to the player inventory for mobs that have their inventory screen added by us.
        if (gameMode != null && gameMode.isServerControlledInventory()) {
            return VehicleUpgrade.CONFIG.get(ClientConfig.class).defaultVehicleInventory;
        } else {
            return VehicleInventory.PLAYER;
        }
    }

    public static VehicleInventory getInventory(@Nullable Screen screen) {
        return isPlayerInventory(screen) ? PLAYER : VEHICLE;
    }

    public static boolean trigger(VehicleInventory vehicleInventory, Minecraft minecraft, @Nullable Screen screen, boolean openAlways) {
        InventorySwitch inventorySwitch = VehicleUpgrade.CONFIG.get(ClientConfig.class).switchVehicleInventory;
        boolean isActive = inventorySwitch.isActive();
        if (inventorySwitch.isActive()) {
            vehicleInventory = vehicleInventory.getOpposite();
        } else {
            inventorySwitch.reset();
        }

        if (openAlways || isActive) {
            vehicleInventory.openInventory(minecraft, screen);
            return true;
        } else {
            return false;
        }
    }
}
