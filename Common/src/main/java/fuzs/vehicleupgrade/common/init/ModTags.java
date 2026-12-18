package fuzs.vehicleupgrade.common.init;

import fuzs.puzzleslib.common.api.init.v4.ContentRegistrationHelper;
import fuzs.vehicleupgrade.common.VehicleUpgrade;
import fuzs.vehicleupgrade.common.config.ClientConfig;
import fuzs.vehicleupgrade.common.config.ServerConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Leashable;
import net.minecraft.world.entity.ai.attributes.Attribute;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public class ModTags {

    public static class Blocks {
        /**
         * Blocks that can be passed through by mobs defined in {@link EntityTypes#TRAVERSING_MOUNTS_ENTITY_TYPE_TAG}
         * while they are ridden.
         *
         * @see ServerConfig#mountsPassThroughLeaves
         */
        public static final TagKey<Block> RIDING_TRAVERSABLE_BLOCK_TAG = register("riding_traversable");

        private static TagKey<Block> register(String name) {
            return TagKey.create(Registries.BLOCK, VehicleUpgrade.id(name));
        }
    }

    public static class Items {
        /**
         * Items that can still be seen held in a hand while rowing in a boat.
         *
         * @see ClientConfig#holdItemsWhileRowing
         */
        public static final TagKey<Item> HOLDABLE_WHILE_ROWING_ITEM_TAG = register("holdable_while_rowing");
        public static final TagKey<Item> SHEAR_TOOLS_ITEM_TAG = registerCommon("tools/shear");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, VehicleUpgrade.id(name));
        }

        private static TagKey<Item> registerCommon(String name) {
            return TagKey.create(Registries.ITEM, ContentRegistrationHelper.commonId(name));
        }
    }

    public static class EntityTypes {
        /**
         * Mobs that are implemented similarly to horses (via extending
         * {@link net.minecraft.world.entity.animal.equine.AbstractHorse}).
         */
        public static final TagKey<EntityType<?>> EQUINE_ENTITY_TYPE_TAG = register("equine");
        /**
         * Mobs that are controlled holding a specific item (like carrot on a stick) when riding.
         */
        public static final TagKey<EntityType<?>> ITEM_STEERABLE_ENTITY_TYPE_TAG = register("item_steerable");
        /**
         * Mobs that are required to stay at a given location after a riding player dismounts. The maximum distance from
         * the dismount location is provided via {@link Leashable#leashElasticDistance()}.
         * <p>
         * They also have an additional {@link net.minecraft.world.entity.ai.goal.Goal} added for returning to the
         * dismount location if forcefully removed.
         *
         * @see ServerConfig#saddledMountsDoNotWander
         */
        public static final TagKey<EntityType<?>> RESTRICTED_MOUNTS_ENTITY_TYPE_TAG = register("restricted_mounts");
        /**
         * Mobs that can pass through blocks defined in {@link Blocks#RIDING_TRAVERSABLE_BLOCK_TAG} when ridden by a
         * player.
         *
         * @see ServerConfig#mountsPassThroughLeaves
         */
        public static final TagKey<EntityType<?>> TRAVERSING_MOUNTS_ENTITY_TYPE_TAG = register("traversing_mounts");
        /**
         * Mobs that turn translucent (i.e. begin to fade) when a riding player looks down on them.
         *
         * @see ClientConfig#translucentMount
         */
        public static final TagKey<EntityType<?>> TRANSLUCENT_MOUNTS_ENTITY_TYPE_TAG = register("translucent_mounts");
        /**
         * Mobs that can be made to sprint by a riding player, just like the player normally would when on foot.
         * <p>
         * In vanilla, this behavior is only enabled for {@link net.minecraft.world.entity.animal.equine.Llama llamas}.
         *
         * @see ServerConfig#sprintWhileRiding
         */
        public static final TagKey<EntityType<?>> SPRINTING_MOUNTS_ENTITY_TYPE_TAG = register("sprinting_mounts");
        /**
         * Mobs that have an inventory screen added for changing equipment like saddle or armor, similar to horses.
         *
         * @see ServerConfig#openMobInventoryByInteracting
         */
        public static final TagKey<EntityType<?>> CUSTOM_EQUIPMENT_USER_ENTITY_TYPE_TAG = register(
                "custom_equipment_user");
        /**
         * Mobs that will be able to fit onto boats despite having a larger hitbox than the boat itself. As a workaround
         * the mob hitbox is scaled down while the mob is a passenger in the boat.
         *
         * @see ServerConfig#shrinkOverSizedBoatPassengers
         */
        public static final TagKey<EntityType<?>> OVER_SIZED_BOAT_PASSENGERS_ENTITY_TYPE_TAG = register(
                "over_sized_boat_passengers");
        /**
         * Mobs that can equip {@link net.minecraft.world.item.Items#WOLF_ARMOR} in the
         * {@link net.minecraft.world.entity.EquipmentSlot#BODY} slot.
         * <p>
         * Used for picking the body slot icon in the mob inventory screen.
         */
        public static final TagKey<EntityType<?>> CAN_WEAR_WOLF_ARMOR_ENTITY_TYPE_TAG = register(
                "can_wear_wolf_armor");
        /**
         * Mobs that can equip {@link net.minecraft.tags.ItemTags#WOOL_CARPETS} in the
         * {@link net.minecraft.world.entity.EquipmentSlot#BODY} slot.
         * <p>
         * Used for picking the body slot icon in the mob inventory screen.
         */
        public static final TagKey<EntityType<?>> CAN_EQUIP_CARPET_ENTITY_TYPE_TAG = register("can_equip_carpet");
        /**
         * Mobs that can equip an item in the {@link net.minecraft.world.entity.EquipmentSlot#BODY} slot.
         * <p>
         * Used for picking the body slot icon in the mob inventory screen.
         */
        public static final TagKey<EntityType<?>> CAN_EQUIP_BODY_ITEM_ENTITY_TYPE_TAG = register(
                "can_equip_body_item");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, VehicleUpgrade.id(name));
        }
    }

    public static class Attributes {
        /**
         * Attributes that render in the {@link net.minecraft.client.gui.components.DebugScreenOverlay} when targeting
         * an entity.
         */
        public static final TagKey<Attribute> DEBUG_ATTRIBUTES_ATTRIBUTE_TAG = register("debug_attributes");

        private static TagKey<Attribute> register(String name) {
            return TagKey.create(Registries.ATTRIBUTE, VehicleUpgrade.id(name));
        }
    }
}
