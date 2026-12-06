package luke.stardew.model;

import luke.stardew.blocks.StardewBlocks;
import luke.stardew.entities.ProjectileTomato;
import luke.stardew.entities.duck.MobDuck;
import luke.stardew.entities.duck.ProjectileEggDuck;
import luke.stardew.entities.goat.MobGoat;
import luke.stardew.items.StardewItems;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.EntityRendererDispatcher;
import net.minecraft.client.render.block.model.*;
import net.minecraft.client.render.block.model.generic.*;
import net.minecraft.client.render.entity.EntityRendererSprite;
import net.minecraft.client.render.entity.MobRendererQuadruped;
import net.minecraft.client.render.item.model.ItemModelDispatcher;
import net.minecraft.client.render.item.model.ItemModelStandard;
import net.minecraft.client.render.texture.stitcher.IconCoordinate;
import net.minecraft.client.render.texture.stitcher.TextureRegistry;
import net.minecraft.core.entity.Entity;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.util.collection.NamespaceID;
import net.minecraft.core.util.helper.Side;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import static luke.stardew.model.StardewModels.MODEL_TYPE.*;

@Environment(EnvType.CLIENT)
public class StardewModels {

    public enum MODEL_TYPE {
        CROSS, HASH, PLUS
    }

    private StardewModels() {
    }

    public static void initBlockModels(BlockModelDispatcher dispatcher) {

        dispatcher.addDispatch(new BlockModelGenericAxis<>(StardewBlocks.LOG_APPLE, BlockModelDispatcher.loadDataModel("stardew:block/log/apple")));
        dispatcher.addDispatch(new BlockModelGenericAxis<>(StardewBlocks.LOG_APPLE_GOLDEN, BlockModelDispatcher.loadDataModel("stardew:block/log/apple_golden")));

        dispatcher.addDispatch(new BlockModelGenericLeaves<>(StardewBlocks.LEAVES_APPLE, "stardew:block/leaves/apple/base"));
        dispatcher.addDispatch(new BlockModelGenericLeaves<>(StardewBlocks.LEAVES_APPLE_GOLDEN, "stardew:block/leaves/apple_golden/base"));

        String apple = "stardew:block/leaves/apple/";
        dispatcher.addDispatch(StardewBlocks.LEAVES_APPLE_FLOWERING,
            new BlockModelLeavesFlowering<>(StardewBlocks.LEAVES_APPLE, apple + "base", apple + "overlay", apple + "overlay_flowering"));
        String goldenApple = "stardew:block/leaves/apple_golden/";
        dispatcher.addDispatch(StardewBlocks.LEAVES_APPLE_GOLDEN_FLOWERING,
            new BlockModelLeavesFlowering<>(StardewBlocks.LEAVES_APPLE_GOLDEN, goldenApple + "base", goldenApple + "overlay", goldenApple + "overlay_flowering"));

        dispatcher.addDispatch((new BlockModelGeneric<>(StardewBlocks.SAPLING_APPLE, BlockModelDispatcher.loadDataModel("stardew:block/sapling/apple"))).render3D(false));
        dispatcher.addDispatch((new BlockModelGeneric<>(StardewBlocks.SAPLING_APPLE_GOLDEN, BlockModelDispatcher.loadDataModel("stardew:block/sapling/apple_golden"))).render3D(false));
        dispatcher.addDispatch((new BlockModelGeneric<>(StardewBlocks.MUSHROOM_TRUFFLE, BlockModelDispatcher.loadDataModel("stardew:block/mushroom_truffle"))).render3D(false));

        // not generic!
        dispatcher.addDispatch(StardewBlocks.THATCH, new BlockModelFullyRotatable<>(StardewBlocks.THATCH)
            .setTex("stardew:block/thatch/side", Side.sides)
            .setTex("stardew:block/thatch/top", Side.TOP, Side.BOTTOM));

        // short crops
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_STRAWBERRY, getCropModelPath("strawberry", HASH), 4));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_BLUEBERRY, getCropModelPath("blueberry", CROSS), 5));
        dispatcher.addDispatch(new BlockModelGenericQuadCrop<>(StardewBlocks.CROPS_CARROT, getCropModelPath("carrot", PLUS), 3));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_TOMATO, getCropModelPath("tomato", CROSS), 6));
        dispatcher.addDispatch(new BlockModelGenericQuadCrop<>(StardewBlocks.CROPS_POTATO, getCropModelPath("potato", PLUS), 5));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_CRANBERRIES, getCropModelPath("cranberry", CROSS), 4));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_PINEAPPLE, getCropModelPath("pineapple", CROSS), 5));


        // tall crops
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_GRAPE_BOTTOM, getCropModelPath("grape_bottom", HASH), 6));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_GRAPE_TOP, getCropModelPath("grape_top", HASH), 3));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_CORN_BOTTOM, getCropModelPath("corn_bottom", CROSS), 7));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_CORN_TOP, getCropModelPath("corn_top", CROSS), 4));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_BEANS_BOTTOM, getCropModelPath("beans_bottom", HASH), 7));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CROPS_BEANS_TOP, getCropModelPath("beans_top", HASH), 3));

        dispatcher.addDispatch(new BlockModelCropPumplike<>(StardewBlocks.CROPS_WATERMELON, "stardew:block/crops/watermelon", 5));
        dispatcher.addDispatch(new BlockModelCropPumplike<>(StardewBlocks.CROPS_CAULIFLOWER, "stardew:block/crops/cauliflower", 5));

        dispatcher.addDispatch(new BlockModelBush<>(StardewBlocks.BUSH, "stardew:block/bush").render3D(false));

        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.CAKE_CHOCOLATE, "stardew:block/cake_chocolate", 6));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.PIZZA, "stardew:block/pizza", 6));
        dispatcher.addDispatch(new BlockModelGenericProgressive<>(StardewBlocks.APPLE_PIE, "stardew:block/apple_pie", 6));

        // no generic version of glass out yet
        dispatcher.addDispatch(new BlockModelGlass<>(StardewBlocks.BLOCK_HONEY, "stardew:block/block_honey")
            .setAllTextures("stardew:block/block_honey").onRenderLayer(1));


        dispatcher.addDispatch(new BlockModelGenericRotatable<>(StardewBlocks.BEEHIVE, BlockModelDispatcher.loadDataModel("stardew:block/beehive/inactive")));
        dispatcher.addDispatch(new BlockModelGenericRotatable<>(StardewBlocks.BEEHIVE_IDLE, BlockModelDispatcher.loadDataModel("stardew:block/beehive/idle")));
        dispatcher.addDispatch(new BlockModelGenericRotatable<>(StardewBlocks.BEEHIVE_HONEY, BlockModelDispatcher.loadDataModel("stardew:block/beehive/full")));


        dispatcher.addDispatch(new BlockModelCandle<>(StardewBlocks.CANDLE));
        dispatcher.addDispatch(new BlockModelCandle<>(StardewBlocks.CANDLE_ACTIVE));

        dispatcher.addDispatch(new BlockModelStick<>(StardewBlocks.PLANT_STAKE, BlockModelDispatcher.loadDataModel("stardew:block/plant_stake").asModel()));

        dispatcher.addDispatch(new BlockModelGenericFullyRotatable<>(StardewBlocks.WATERMELON, BlockModelDispatcher.loadDataModel("stardew:block/watermelon").asModel()));
        dispatcher.addDispatch(new BlockModelGenericFullyRotatable<>(StardewBlocks.CAULIFLOWER, BlockModelDispatcher.loadDataModel("stardew:block/cauliflower").asModel()));
    }

    private static @NotNull String getCropModelPath(String oldPath, MODEL_TYPE type) {
        return "stardew:block/crops/" + oldPath + "/" + type.name();
    }

    public static void initItemModels(ItemModelDispatcher dispatcher) {
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.METADATA_STICK));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.BUSH));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_BLUEBERRY));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_CARROT));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_CAULIFLOWER));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_CORN));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_GRAPES));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_CRANBERRIES));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_PINEAPPLE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_TOMATO));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_STRAWBERRY));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.BEANS_COFFEE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_POTATO));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.SEEDS_WATERMELON));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.BLUEBERRY));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.CARROT));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.CORN));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.GRAPES));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.CRANBERRIES));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.PINEAPPLE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.TOMATO));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.STRAWBERRY));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.POTATO));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.HONEY));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.WAX));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.CANDLE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.RECORD_PINK));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.WORM));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.EGG_DUCK));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FIBER));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.WATERING_CAN));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.WATERING_CAN_STEEL));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_PIZZA));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_CAKE_CHOCOLATE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_BASS_COOKED));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_BASS_RAW));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_COFFEE));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_COFFEE_LARGE) {
            @Override
            public @NotNull IconCoordinate getIcon(@Nullable Entity entity, @NotNull ItemStack itemStack) {
                return TextureRegistry.getTexture(new NamespaceID(item.namespaceID.namespace(), item.namespaceID.value() + "_" + (itemStack.getMetadata() + 1)));
            }
        });

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_SALMON_COOKED));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_SALMON_RAW));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_SNAPPER_COOKED));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_SNAPPER_RAW));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_STEW_FRUIT));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_STEW_CHEESE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_STEW_VEGETABLE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_STEW_TRUFFLE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.EGG_COOKED));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.CHEESE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.JAR_JAM));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_SEEDS_ROASTED));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FISH_EEL_LAVA));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FISH_GHOST));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FISH_PIG));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FISH_STONE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FISH_SWORD));

        dispatcher.addDispatch(new ItemModelTieredFishingRod(StardewItems.TOOL_FISHINGROD_STONE, "stone"));
        dispatcher.addDispatch(new ItemModelTieredFishingRod(StardewItems.TOOL_FISHINGROD_IRON, "iron"));
        dispatcher.addDispatch(new ItemModelTieredFishingRod(StardewItems.TOOL_FISHINGROD_GOLD, "gold"));
        dispatcher.addDispatch(new ItemModelTieredFishingRod(StardewItems.TOOL_FISHINGROD_DIAMOND, "diamond"));
        dispatcher.addDispatch(new ItemModelTieredFishingRod(StardewItems.TOOL_FISHINGROD_STEEL, "steel"));

        dispatcher.addDispatch(new ItemModelBait(StardewItems.ARMOR_CAN_OF_WORMS));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.ARMOR_CAN_OF_WORMS_GOLDEN));

        dispatcher.addDispatch(new ItemModelStandard(StardewBlocks.CANDLE.asItem()));
        dispatcher.addDispatch(new ItemModelStandard(StardewBlocks.CANDLE_ACTIVE.asItem()));

        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_APPLE_PIE));
        dispatcher.addDispatch(new ItemModelStandard(StardewItems.FOOD_APPLE_PIE_SLICE));
    }

    public static void initEntityModels(EntityRendererDispatcher dispatcher) {
        dispatcher.assignRenderer(MobDuck.class, new MobRendererDuck<>(0.4F));
        dispatcher.assignRenderer(MobGoat.class, new MobRendererQuadruped<>(0.7F));

        dispatcher.assignRenderer(ProjectileEggDuck.class, new EntityRendererSprite<>(StardewItems.EGG_DUCK));
        dispatcher.assignRenderer(ProjectileTomato.class, new EntityRendererSprite<>(StardewItems.TOMATO));
    }

}
