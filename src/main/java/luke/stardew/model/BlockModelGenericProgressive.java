package luke.stardew.model;

import net.minecraft.client.render.block.model.BlockModelDispatcher;
import net.minecraft.client.render.block.model.generic.BlockModelGeneric;
import net.minecraft.client.render.tessellator.TessellatorGeneral;
import net.minecraft.client.render.texture.stitcher.IconCoordinate;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogic;
import net.minecraft.core.world.WorldSource;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.useless.dragonfly.models.block.StaticBlockModel;

public class BlockModelGenericProgressive<T extends BlockLogic> extends BlockModelGeneric<T> {

    public final StaticBlockModel[] models;


    public BlockModelGenericProgressive(@NotNull Block<T> block, @NotNull String dataModelPath, int amount) {
        super(block, BlockModelDispatcher.loadDataModel(dataModelPath + "/0"));

        this.models = new StaticBlockModel[amount];

        for(int i = 0; i < this.models.length; ++i) {
            this.models[i] = BlockModelDispatcher.loadDataModel(dataModelPath + "/" + i).asModel();
        }

    }

    public boolean renderAttached(@NotNull TessellatorGeneral tessellator, @NotNull WorldSource worldSource, @NotNull TilePosc tilePos, boolean cullFaces, @Nullable IconCoordinate overrideTexture) {
        return this.getModel(worldSource, tilePos).renderAttached(this, tessellator, worldSource, tilePos, 0, 0, 0, 0.0F, -1f / 16F, 0.0F, false, cullFaces, overrideTexture);
    }

    @Override
    public @NotNull StaticBlockModel getModelFromData(int data) {
        return this.models[data % this.models.length];
    }
}
