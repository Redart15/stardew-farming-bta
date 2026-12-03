package luke.stardew.items;

import net.minecraft.core.block.Block;
import net.minecraft.core.block.BlockLogicFarmland;
import net.minecraft.core.block.Blocks;
import net.minecraft.core.block.entity.TileEntityActivator;
import net.minecraft.core.block.tag.BlockTags;
import net.minecraft.core.entity.player.Player;
import net.minecraft.core.enums.EnumBlockSoundEffectType;
import net.minecraft.core.item.ItemFood;
import net.minecraft.core.item.ItemStack;
import net.minecraft.core.util.helper.Direction;
import net.minecraft.core.util.helper.Side;
import net.minecraft.core.world.World;
import net.minecraft.core.world.pos.TilePos;
import net.minecraft.core.world.pos.TilePosc;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Random;

public class ItemEatableSeeds extends ItemFood {
    private final @NotNull Block<?> cropsBlock;

    public ItemEatableSeeds(@NotNull String name, @NotNull String namespaceId, int id, @NotNull Block<?> cropsBlock, int healAmount, int ticksPerHeal, int maxStackSize) {
        super(name, namespaceId, id, healAmount, ticksPerHeal, false, maxStackSize);
        this.cropsBlock = cropsBlock;
    }

    @Override
    public boolean onUseOnBlock(@NotNull ItemStack selfStack, @NotNull World world, @Nullable Player player, @NotNull TilePosc blockPos, @NotNull Side side, double xHit, double yHit) {
        if (!world.canPlaceInsideBlock(blockPos)) {
            blockPos = blockPos.add(side.direction(), new TilePos());
        }

        if (world.getBlockType(blockPos.down(new TilePos())) == Blocks.FARMLAND_DIRT && world.canPlaceInsideBlock(blockPos) && world.setBlockTypeNotify(blockPos, this.cropsBlock)) {
            world.playBlockSoundEffect(player, (float)blockPos.x() + 0.5F, (float)blockPos.y() + 0.5F, (float)blockPos.z() + 0.5F, this.cropsBlock, EnumBlockSoundEffectType.PLACE);
            selfStack.consumeItem(player);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void onUseByActivator(@NotNull ItemStack selfStack, @NotNull World world, @NotNull TileEntityActivator activator, @NotNull Random random, @NotNull TilePosc blockPos, @NotNull Direction direction, double offX, double offY, double offZ) {
        TilePosc var15 = blockPos.add(direction, new TilePos());
        Block<?> b = world.getBlockType(var15);
        boolean isFarmland = Block.hasLogicClass(b, BlockLogicFarmland.class);
        if (isFarmland || BlockTags.PLACE_OVERWRITES.appliesTo(b)) {
            this.onUseOnBlock(selfStack, world, null, var15.add(0, isFarmland ? 1 : 0, 0, new TilePos()), direction.side(), 0.5F, 0.5F);
        }

    }
}
