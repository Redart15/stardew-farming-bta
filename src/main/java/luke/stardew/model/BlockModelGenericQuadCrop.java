package luke.stardew.model;

import net.minecraft.client.render.tessellator.TessellatorGeneral;
import net.minecraft.client.render.texture.stitcher.IconCoordinate;
import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogic;
import net.minecraft.core.world.WorldSource;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.useless.dragonfly.models.block.StaticBlockModel;

public class BlockModelGenericQuadCrop<T extends BlockLogic> extends BlockModelGenericProgressive<T> {
    private static final double JITTER = 4.0 / 16.0; // total range, so +-1 pixel

    public BlockModelGenericQuadCrop(@NotNull Block<T> block, @NotNull String dataModelPath, int amount) {
        super(block, dataModelPath, amount);
    }

    @Override
    public boolean renderAttached(@NotNull TessellatorGeneral tessellator, @NotNull WorldSource worldSource, @NotNull TilePosc tilePos, boolean cullFaces, @Nullable IconCoordinate overrideTexture) {
        long seed = (long) tilePos.x() * 3129871L ^ (long) tilePos.z() * 116129781L ^ (long) tilePos.y();
        seed = seed * seed * 42317861L + seed * 11L;
        StaticBlockModel model = this.getModel(worldSource, tilePos);
        boolean rendered = false;
        for (int i = 0; i < 4; i++) {
            double nudge = i * 0.002;
            long bits = seed >> (16 + i * 8);
            double baseX = (i & 1) == 0 ? -0.25 : 0.25;
            double baseZ = (i & 2) == 0 ? -0.25 : 0.25;
            double xd = baseX + ((bits & 15L) / 15.0 - 0.5) * JITTER + nudge;
            double zd = baseZ + (((bits >> 4) & 15L) / 15.0 - 0.5) * JITTER + nudge;
            rendered |= model.renderAttached(this, tessellator, worldSource, tilePos, 0, 0, 0, xd, -1F/ 16F, zd, false, cullFaces, overrideTexture);
        }
        return rendered;
    }
}
