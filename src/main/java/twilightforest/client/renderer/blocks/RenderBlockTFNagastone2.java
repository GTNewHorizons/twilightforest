package twilightforest.client.renderer.blocks;

import net.minecraft.block.Block;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderBlocks;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.util.IIcon;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

import org.lwjgl.opengl.GL11;

import cpw.mods.fml.client.registry.ISimpleBlockRenderingHandler;
import twilightforest.block.BlockTFNagastone2;
import twilightforest.block.BlockTFNagastone2.Direction;
import twilightforest.block.BlockTFNagastone2.Yaw;
import twilightforest.tileentity.TileEntityTFNagastone;

public class RenderBlockTFNagastone2 implements ISimpleBlockRenderingHandler {

    final int renderID;

    public RenderBlockTFNagastone2(int nagastoneRenderID) {
        this.renderID = nagastoneRenderID;
    }

    @Override
    public void renderInventoryBlock(Block block, int metadata, int modelID, RenderBlocks renderer) {
        renderInvNormalBlock(renderer, block, metadata);
        restoreRendererRotate(renderer);
    }

    @Override
    public boolean renderWorldBlock(IBlockAccess world, int x, int y, int z, Block block, int modelId,
            RenderBlocks renderer) {
        renderRotatedBlock(renderer, (BlockTFNagastone2) block, x, y, z);
        return true;
    }

    private void restoreRendererRotate(RenderBlocks renderer) {
        renderer.uvRotateSouth = 0;
        renderer.uvRotateEast = 0;
        renderer.uvRotateWest = 0;
        renderer.uvRotateNorth = 0;
        renderer.uvRotateTop = 0;
        renderer.uvRotateBottom = 0;
    }

    private void renderRotatedBlock(RenderBlocks renderer, BlockTFNagastone2 block, int x, int y, int z) {
        World world = Minecraft.getMinecraft().theWorld;
        int meta = world.getBlockMetadata(x, y, z);
        block.checkForNeighbor(world, x, y, z);
        TileEntityTFNagastone te = (TileEntityTFNagastone) world.getTileEntity(x, y, z);
        Direction dir = block.directionFromMeta(meta);
        Yaw face = block.facingFromMeta(meta);

        IIcon iconXPos = block.getIcon(2, meta);
        IIcon iconXNeg = block.getIcon(3, meta);
        IIcon iconZPos = block.getIcon(5, meta);
        IIcon iconZNeg = block.getIcon(4, meta);
        IIcon iconYPos = block.getIcon(1, meta);
        IIcon iconYNeg = block.getIcon(0, meta);

        // heads
        if (block.isHead) {
            switch (dir) {
                case DOWN -> {
                    switch (face) {
                        case WEST -> {
                            renderer.uvRotateEast = 2;
                            renderer.uvRotateWest = 1;
                            renderer.uvRotateSouth = 1;
                            renderer.uvRotateNorth = 2;
                            renderer.uvRotateTop = 1;
                            renderer.uvRotateBottom = 2;
                            iconXPos = BlockTFNagastone2.TOP_TIP;
                            iconXNeg = BlockTFNagastone2.BOTTOM_TIP;
                            iconZPos = BlockTFNagastone2.FACE_RIGHT;
                            iconZNeg = BlockTFNagastone2.FACE_RIGHT;
                        }
                        case NORTH -> {
                            renderer.uvRotateEast = 1;
                            renderer.uvRotateWest = 2;
                            renderer.uvRotateSouth = 2;
                            renderer.uvRotateNorth = 1;
                            renderer.uvRotateTop = 0;
                            renderer.uvRotateBottom = 3;
                            iconXPos = BlockTFNagastone2.FACE_RIGHT;
                            iconXNeg = BlockTFNagastone2.FACE_RIGHT;
                            iconZPos = BlockTFNagastone2.TOP_TIP;
                            iconZNeg = BlockTFNagastone2.BOTTOM_TIP;
                        }
                        case SOUTH -> {
                            renderer.uvRotateEast = 1;
                            renderer.uvRotateWest = 2;
                            renderer.uvRotateSouth = 1;
                            renderer.uvRotateNorth = 2;
                            renderer.uvRotateTop = 3;
                            renderer.uvRotateBottom = 0;
                            iconXPos = BlockTFNagastone2.FACE_LEFT;
                            iconXNeg = BlockTFNagastone2.FACE_LEFT;
                            iconZPos = BlockTFNagastone2.BOTTOM_TIP;
                            iconZNeg = BlockTFNagastone2.TOP_TIP;
                        }
                        default -> {
                            renderer.uvRotateEast = 1;
                            renderer.uvRotateWest = 2;
                            renderer.uvRotateSouth = 1;
                            renderer.uvRotateNorth = 2;
                            renderer.uvRotateTop = 2;
                            renderer.uvRotateBottom = 1;
                            iconXPos = BlockTFNagastone2.BOTTOM_TIP;
                            iconXNeg = BlockTFNagastone2.TOP_TIP;
                            iconZPos = BlockTFNagastone2.FACE_LEFT;
                            iconZNeg = BlockTFNagastone2.FACE_LEFT;
                        }
                    }

                    iconYPos = BlockTFNagastone2.CROSS_SECTION;
                    iconYNeg = BlockTFNagastone2.FACE_FRONT;
                }
                case UP -> {
                    switch (face) {
                        case WEST -> {
                            renderer.uvRotateEast = 2;
                            renderer.uvRotateWest = 1;
                            renderer.uvRotateSouth = 2;
                            renderer.uvRotateNorth = 1;
                            renderer.uvRotateTop = 1;
                            renderer.uvRotateBottom = 2;
                            iconXPos = BlockTFNagastone2.TOP_TIP;
                            iconXNeg = BlockTFNagastone2.BOTTOM_TIP;
                            iconZPos = BlockTFNagastone2.FACE_LEFT;
                            iconZNeg = BlockTFNagastone2.FACE_LEFT;
                        }
                        case NORTH -> {
                            renderer.uvRotateEast = 2;
                            renderer.uvRotateWest = 1;
                            renderer.uvRotateSouth = 2;
                            renderer.uvRotateNorth = 1;
                            renderer.uvRotateTop = 3;
                            renderer.uvRotateBottom = 0;
                            iconXPos = BlockTFNagastone2.FACE_LEFT;
                            iconXNeg = BlockTFNagastone2.FACE_LEFT;
                            iconZPos = BlockTFNagastone2.TOP_TIP;
                            iconZNeg = BlockTFNagastone2.BOTTOM_TIP;
                        }
                        case SOUTH -> {
                            renderer.uvRotateEast = 2;
                            renderer.uvRotateWest = 1;
                            renderer.uvRotateSouth = 1;
                            renderer.uvRotateNorth = 2;
                            renderer.uvRotateTop = 0;
                            renderer.uvRotateBottom = 3;
                            iconXPos = BlockTFNagastone2.FACE_RIGHT;
                            iconXNeg = BlockTFNagastone2.FACE_RIGHT;
                            iconZPos = BlockTFNagastone2.BOTTOM_TIP;
                            iconZNeg = BlockTFNagastone2.TOP_TIP;
                        }
                        default -> {
                            renderer.uvRotateEast = 1;
                            renderer.uvRotateWest = 2;
                            renderer.uvRotateSouth = 2;
                            renderer.uvRotateNorth = 1;
                            renderer.uvRotateTop = 2;
                            renderer.uvRotateBottom = 1;
                            iconXPos = BlockTFNagastone2.BOTTOM_TIP;
                            iconXNeg = BlockTFNagastone2.TOP_TIP;
                            iconZPos = BlockTFNagastone2.FACE_RIGHT;
                            iconZNeg = BlockTFNagastone2.FACE_RIGHT;
                        }
                    }

                    iconYPos = BlockTFNagastone2.FACE_FRONT;
                    iconYNeg = BlockTFNagastone2.CROSS_SECTION;
                }
                default -> {
                    switch (face) {
                        case WEST -> {
                            renderer.uvRotateEast = 0;
                            renderer.uvRotateWest = 0;
                            renderer.uvRotateSouth = 0;
                            renderer.uvRotateNorth = 0;
                            renderer.uvRotateTop = 0;
                            renderer.uvRotateBottom = 0;
                            iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            iconXNeg = BlockTFNagastone2.FACE_FRONT;
                            iconZPos = BlockTFNagastone2.FACE_LEFT;
                            iconZNeg = BlockTFNagastone2.FACE_RIGHT;
                            iconYPos = BlockTFNagastone2.TOP_TIP;
                            iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                        }
                        case NORTH -> {
                            renderer.uvRotateEast = 0;
                            renderer.uvRotateWest = 0;
                            renderer.uvRotateSouth = 0;
                            renderer.uvRotateNorth = 0;
                            renderer.uvRotateTop = 1;
                            renderer.uvRotateBottom = 2;
                            iconXPos = BlockTFNagastone2.FACE_RIGHT;
                            iconXNeg = BlockTFNagastone2.FACE_LEFT;
                            iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            iconZNeg = BlockTFNagastone2.FACE_FRONT;
                            iconYPos = BlockTFNagastone2.TOP_TIP;
                            iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                        }
                        case SOUTH -> {
                            renderer.uvRotateEast = 0;
                            renderer.uvRotateWest = 0;
                            renderer.uvRotateSouth = 0;
                            renderer.uvRotateNorth = 0;
                            renderer.uvRotateTop = 2;
                            renderer.uvRotateBottom = 1;
                            iconXPos = BlockTFNagastone2.FACE_LEFT;
                            iconXNeg = BlockTFNagastone2.FACE_RIGHT;
                            iconZPos = BlockTFNagastone2.FACE_FRONT;
                            iconZNeg = BlockTFNagastone2.CROSS_SECTION;
                            iconYPos = BlockTFNagastone2.TOP_TIP;
                            iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                        }
                        default -> {
                            renderer.uvRotateEast = 0;
                            renderer.uvRotateWest = 0;
                            renderer.uvRotateSouth = 0;
                            renderer.uvRotateNorth = 0;
                            renderer.uvRotateTop = 3;
                            renderer.uvRotateBottom = 3;
                            iconXPos = BlockTFNagastone2.FACE_FRONT;
                            iconXNeg = BlockTFNagastone2.CROSS_SECTION;
                            iconZPos = BlockTFNagastone2.FACE_RIGHT;
                            iconZNeg = BlockTFNagastone2.FACE_LEFT;
                            iconYPos = BlockTFNagastone2.TOP_TIP;
                            iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                        }
                    }
                }
            }
        }
        // Tails
        else {
            switch (dir) {
                case DOWN -> {
                    iconYNeg = BlockTFNagastone2.CROSS_SECTION;
                    iconYPos = BlockTFNagastone2.CROSS_SECTION;
                    switch (face) {
                        case WEST -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WS, WN, triE, W -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case ES, EN, triW, E -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case EW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triN -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces
                            if (te.neighbourEast) iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourWest) {
                                    renderer.uvRotateSouth = 1;
                                    iconXPos = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateSouth = 2;
                                    iconXPos = BlockTFNagastone2.TOP_LONG;
                                }
                            }
                            if (te.neighbourWest) iconXNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourEast) {
                                    renderer.uvRotateNorth = 1;
                                    iconXNeg = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateNorth = 2;
                                    iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }

                            // Northern & southern faces

                            switch (te.getConnectionType(4)) {
                                case W, triE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 1;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 2;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                    }
                                }
                                case E, triW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 1;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 2;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                    }
                                }
                                case UW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                }
                                case UE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                }
                                case DW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                }
                                case DE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                }
                                case EW, CROSS -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 1;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 2;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                            }
                        }
                        case NORTH -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WN, EN, triS, N -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case WS, ES, triN, S -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case NS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triE -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces

                            switch (te.getConnectionType(2)) {
                                case N, triS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 2;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 1;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                    }
                                }
                                case S, triN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 2;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 1;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                    }
                                }
                                case UN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                }
                                case US -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                }
                                case DN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                }
                                case DS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                }
                                case NS, CROSS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_CROSS;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 2;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 1;
                                        iconXNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                            }

                            // Northern & southern faces
                            if (te.neighbourSouth) iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourNorth) {
                                    renderer.uvRotateWest = 2;
                                    iconZPos = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateWest = 2;
                                    iconZPos = BlockTFNagastone2.TOP_LONG;
                                }
                            }
                            if (te.neighbourNorth) iconZNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourSouth) {
                                    renderer.uvRotateEast = 2;
                                    iconZNeg = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateEast = 1;
                                    iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }
                        }
                        case SOUTH -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WN, EN, triS, N -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case WS, ES, triN, S -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case NS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triE -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces

                            switch (te.getConnectionType(2)) {
                                case N, triS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 1;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 2;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                    }
                                }
                                case S, triN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 1;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 2;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                    }
                                }
                                case UN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                }
                                case US -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                }
                                case DN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                }
                                case DS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                }
                                case NS, CROSS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 1;
                                        iconXPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 2;
                                        iconXNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                            }

                            // Northern & southern faces
                            if (te.neighbourSouth) iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourNorth) {
                                    renderer.uvRotateWest = 1;
                                    iconZPos = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateWest = 2;
                                    iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }
                            if (te.neighbourNorth) iconZNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourSouth) {
                                    renderer.uvRotateEast = 1;
                                    iconZNeg = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateEast = 2;
                                    iconZNeg = BlockTFNagastone2.TOP_LONG;
                                }
                            }
                        }
                        default -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WS, WN, triE, W -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case ES, EN, triW, E -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case EW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triN -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces
                            if (te.neighbourEast) iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourWest) {
                                    renderer.uvRotateSouth = 2;
                                    iconXPos = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateSouth = 1;
                                    iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }
                            if (te.neighbourWest) iconXNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourEast) {
                                    renderer.uvRotateNorth = 2;
                                    iconXNeg = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateNorth = 1;
                                    iconXNeg = BlockTFNagastone2.TOP_LONG;
                                }
                            }

                            // Northern & southern faces

                            switch (te.getConnectionType(4)) {
                                case W, triE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                    }
                                }
                                case E, triW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                    }
                                }
                                case UW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                }
                                case UE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                }
                                case DW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                }
                                case DE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                }
                                case EW, CROSS -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                            }
                        }
                    }
                }
                case UP -> {
                    iconYNeg = BlockTFNagastone2.CROSS_SECTION;
                    iconYPos = BlockTFNagastone2.CROSS_SECTION;
                    switch (face) {
                        case WEST -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WS, WN, triE, W -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case ES, EN, triW, E -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case EW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triN -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces
                            if (te.neighbourEast) iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourWest) {
                                    renderer.uvRotateSouth = 1;
                                    iconXPos = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateSouth = 2;
                                    iconXPos = BlockTFNagastone2.TOP_LONG;
                                }
                            }
                            if (te.neighbourWest) iconXNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourEast) {
                                    renderer.uvRotateNorth = 1;
                                    iconXNeg = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateNorth = 1;
                                    iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }

                            // Northern & southern faces

                            switch (te.getConnectionType(4)) {
                                case W, triE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 1;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 2;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                }
                                case E, triW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 1;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 2;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                }
                                case UW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                }
                                case UE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                }
                                case DW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                }
                                case DE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                }
                                case EW, CROSS -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 1;
                                        iconZPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 2;
                                        iconZNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                            }
                        }
                        case NORTH -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WN, EN, triS, N -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case WS, ES, triN, S -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case NS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triE -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces

                            switch (te.getConnectionType(2)) {
                                case N, triS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 2;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 1;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                }
                                case S, triN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 2;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 1;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                }
                                case UN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                }
                                case US -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                }
                                case DN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                }
                                case DS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                }
                                case NS, CROSS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_CROSS;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 2;
                                        iconXPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 1;
                                        iconXNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                            }

                            // Northern & southern faces
                            if (te.neighbourSouth) iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourNorth) {
                                    renderer.uvRotateWest = 2;
                                    iconZPos = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateWest = 2;
                                    iconZPos = BlockTFNagastone2.TOP_LONG;
                                }
                            }
                            if (te.neighbourNorth) iconZNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourSouth) {
                                    renderer.uvRotateEast = 2;
                                    iconZNeg = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateEast = 2;
                                    iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }
                        }
                        case SOUTH -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WN, EN, triS, N -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case WS, ES, triN, S -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case NS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triE -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces

                            switch (te.getConnectionType(2)) {
                                case N, triS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 1;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 2;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                }
                                case S, triN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 1;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 2;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                }
                                case UN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                }
                                case US -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                }
                                case DN -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                }
                                case DS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                }
                                case NS, CROSS -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 1;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 2;
                                        iconXNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                            }

                            // Northern & southern faces
                            if (te.neighbourSouth) iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourNorth) {
                                    renderer.uvRotateWest = 1;
                                    iconZPos = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateWest = 1;
                                    iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }
                            if (te.neighbourNorth) iconZNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourSouth) {
                                    renderer.uvRotateEast = 1;
                                    iconZNeg = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateEast = 2;
                                    iconZNeg = BlockTFNagastone2.TOP_LONG;
                                }
                            }
                        }
                        default -> {
                            // Lower & upper faces
                            switch (te.getConnectionType(0)) {
                                case WS, WN, triE, W -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TIP;
                                    }
                                }
                                case ES, EN, triW, E -> {
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                    }
                                }
                                case EW -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_LONG;
                                    }
                                }
                                case triN -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case CROSS -> {
                                    if (!te.neighbourDown && te.neighbourUp) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (te.neighbourDown && !te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Eastern & western faces
                            if (te.neighbourEast) iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourUp && te.neighbourDown && te.neighbourWest) {
                                    renderer.uvRotateSouth = 2;
                                    iconXPos = BlockTFNagastone2.BOTTOM_TIP;
                                } else {
                                    renderer.uvRotateSouth = 2;
                                    iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                }
                            }
                            if (te.neighbourWest) iconXNeg = BlockTFNagastone2.CROSS_SECTION;
                            else {
                                if (!te.neighbourDown && te.neighbourUp && te.neighbourEast) {
                                    renderer.uvRotateNorth = 2;
                                    iconXNeg = BlockTFNagastone2.TOP_TIP;
                                } else {
                                    renderer.uvRotateNorth = 1;
                                    iconXNeg = BlockTFNagastone2.TOP_LONG;
                                }
                            }

                            // Northern & southern faces

                            switch (te.getConnectionType(4)) {
                                case W, triE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                }
                                case E, triW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                }
                                case UW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                    }
                                }
                                case UE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                    }
                                }
                                case DW -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                    }
                                }
                                case DE -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                    }
                                }
                                case EW, CROSS -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.LEFT_CROSS;
                                    }
                                }
                                case triU -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                    }
                                }
                                case triD -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                    }
                                }
                                default -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 2;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 1;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                            }
                        }
                    }
                }
                default -> {
                    iconYNeg = BlockTFNagastone2.BOTTOM_LONG;
                    iconYPos = BlockTFNagastone2.TOP_LONG;
                    TileEntityTFNagastone upperTE = null;
                    Direction upperDirection = null;
                    Yaw upperFacing = null;
                    if (te.neighbourUp) {
                        upperTE = (TileEntityTFNagastone) world.getTileEntity(x, y + 1, z);
                        int upperMeta = world.getBlockMetadata(x, y + 1, z);
                        upperDirection = block.directionFromMeta(upperMeta);
                        upperFacing = block.facingFromMeta(upperMeta);
                    }
                    TileEntityTFNagastone lowerTE = null;
                    Direction lowerDirection = null;
                    Yaw lowerFacing = null;
                    if (te.neighbourDown) {
                        lowerTE = (TileEntityTFNagastone) world.getTileEntity(x, y - 1, z);
                        int lowerMeta = world.getBlockMetadata(x, y - 1, z);
                        lowerDirection = block.directionFromMeta(lowerMeta);
                        lowerFacing = block.facingFromMeta(lowerMeta);
                    }
                    switch (face) {
                        case WEST -> {
                            // Lower & upper faces
                            renderer.uvRotateBottom = 0;
                            renderer.uvRotateTop = 0;
                            switch (te.getConnectionType(0)) {
                                case N, triS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case S, triN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case WS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case ES -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case WN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case EN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case triW -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triE -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case NS, CROSS -> {
                                    if (!te.neighbourDown) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (!te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                    if (!(te.neighbourEast && te.neighbourWest)) {
                                        if (te.neighbourUp && !te.neighbourDown) {
                                            if (upperFacing == Yaw.EAST) {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateBottom = 0;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                                if (te.neighbourWest) renderer.uvRotateBottom = 0;
                                            } else {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateBottom = 0;
                                                }
                                                if (te.neighbourWest) {
                                                    renderer.uvRotateBottom = 3;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                            }
                                        }
                                        if (!te.neighbourUp && te.neighbourDown) {
                                            if (lowerFacing == Yaw.EAST) {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateTop = 3;
                                                }
                                                if (te.neighbourWest) {
                                                    renderer.uvRotateTop = 3;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                            } else {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateTop = 0;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                                if (te.neighbourWest) {
                                                    renderer.uvRotateTop = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Eastern & western faces
                            iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            iconXNeg = BlockTFNagastone2.CROSS_SECTION;

                            switch (te.getConnectionType(2)) {
                                case UN, DN, N -> {
                                    if (!te.neighbourEast && te.neighbourWest) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (te.neighbourEast && !te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                                case US, DS, S -> {
                                    if (!te.neighbourEast && te.neighbourWest) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourEast && !te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                case triN, triS, CROSS, UD -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourEast && te.neighbourWest) {
                                                renderer.uvRotateSouth = 1;
                                                iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                            if (te.neighbourEast && !te.neighbourWest) {
                                                renderer.uvRotateNorth = 2;
                                                iconXNeg = BlockTFNagastone2.TOP_TIP;
                                            }
                                        } else {
                                            if (!te.neighbourEast && te.neighbourWest) {
                                                renderer.uvRotateSouth = 1;
                                                iconXPos = BlockTFNagastone2.TOP_TIP;
                                            }
                                            if (te.neighbourEast && !te.neighbourWest) {
                                                renderer.uvRotateNorth = 1;
                                                iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                        }
                                    }
                                }
                                case U -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TOP_TIP;
                                        }
                                    } else {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TOP_TIP;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    }
                                }
                                case D -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                    }
                                }
                                case triU, triD, NS -> {
                                    if (!te.neighbourEast && te.neighbourWest) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourEast && !te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Northern & southern faces
                            switch (te.getConnectionType(4)) {
                                case triE -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                        } else {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                        }
                                    }
                                }
                                case UW -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                    }
                                }
                                case triW -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                        } else {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                        }
                                    }
                                }
                                case UE -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                    }
                                }
                                case DW -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                    }
                                }
                                case DE -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                    }
                                }
                                case UD, CROSS -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                            }
                                        } else {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                            }
                                        }
                                    }
                                }
                                case U, triD -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                        }
                                    }
                                }
                                case D, triU -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                        }
                                    }
                                }
                                default -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                            }
                        }
                        case NORTH -> {
                            // Lower & upper faces
                            renderer.uvRotateBottom = 2;
                            renderer.uvRotateTop = 2;
                            switch (te.getConnectionType(0)) {
                                case W, triE -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case E, triW -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case WS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case ES -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case WN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case EN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case triN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case EW, CROSS -> {
                                    if (!te.neighbourDown) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (!te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                    if (!(te.neighbourSouth && te.neighbourNorth)) {
                                        if (te.neighbourUp && !te.neighbourDown) {
                                            if (upperFacing == Yaw.SOUTH) {
                                                if (te.neighbourSouth) {
                                                    renderer.uvRotateBottom = 2;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                                if (te.neighbourNorth) renderer.uvRotateBottom = 2;
                                            } else {
                                                if (te.neighbourSouth) {
                                                    renderer.uvRotateBottom = 2;
                                                }
                                                if (te.neighbourNorth) {
                                                    renderer.uvRotateBottom = 1;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                            }
                                        }
                                        if (!te.neighbourUp && te.neighbourDown) {
                                            if (lowerFacing == Yaw.SOUTH) {
                                                if (te.neighbourSouth) {
                                                    renderer.uvRotateTop = 2;
                                                }
                                                if (te.neighbourNorth) {
                                                    renderer.uvRotateTop = 2;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                            } else {
                                                if (te.neighbourSouth) {
                                                    renderer.uvRotateTop = 1;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                                if (te.neighbourNorth) {
                                                    renderer.uvRotateTop = 2;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Eastern & western faces
                            switch (te.getConnectionType(2)) {
                                case triS -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                        } else {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                        }
                                    }
                                }
                                case UN -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                    }
                                }
                                case triN -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                        } else {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                        }
                                    }
                                }
                                case US -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                    }
                                }
                                case DN -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                    }
                                }
                                case DS -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                    }
                                }
                                case UD, CROSS -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                            }
                                        } else {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                            }
                                        }
                                    }
                                }
                                case U, triD -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                        }
                                    }
                                }
                                case D, triU -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                        }
                                    }
                                }
                                default -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                            }

                            // Northern & southern faces
                            iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            iconZNeg = BlockTFNagastone2.CROSS_SECTION;

                            switch (te.getConnectionType(4)) {
                                case UW, DW, W -> {
                                    if (!te.neighbourSouth && te.neighbourNorth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourSouth && !te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                case UE, DE, E -> {
                                    if (!te.neighbourSouth && te.neighbourNorth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (te.neighbourSouth && !te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                                case triW, triE, CROSS, UD -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourSouth && te.neighbourNorth) {
                                                renderer.uvRotateWest = 2;
                                                iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                            if (te.neighbourSouth && !te.neighbourNorth) {
                                                renderer.uvRotateEast = 1;
                                                iconZNeg = BlockTFNagastone2.TOP_TIP;
                                            }
                                        } else {
                                            if (!te.neighbourSouth && te.neighbourNorth) {
                                                renderer.uvRotateWest = 2;
                                                iconZPos = BlockTFNagastone2.TOP_TIP;
                                            }
                                            if (te.neighbourSouth && !te.neighbourNorth) {
                                                renderer.uvRotateEast = 2;
                                                iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                        }
                                    }
                                }
                                case U -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TOP_TIP;
                                        }
                                    } else {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TOP_TIP;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    }
                                }
                                case D -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                    }
                                }
                                case triU, triD, EW -> {
                                    if (!te.neighbourSouth && te.neighbourNorth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourSouth && !te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                default -> {
                                }
                            }
                        }
                        case SOUTH -> {
                            // Lower & upper faces
                            renderer.uvRotateBottom = 1;
                            renderer.uvRotateTop = 1;
                            switch (te.getConnectionType(0)) {
                                case W, triE -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case E, triW -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case WS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case ES -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case WN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case EN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case triN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case EW, CROSS -> {
                                    if (!te.neighbourDown) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (!te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                    if (!(te.neighbourSouth && te.neighbourNorth)) {
                                        if (te.neighbourUp && !te.neighbourDown) {
                                            if (upperFacing == Yaw.SOUTH) {
                                                if (te.neighbourSouth) {
                                                    renderer.uvRotateBottom = 2;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                            } else {
                                                if (te.neighbourNorth) {
                                                    renderer.uvRotateBottom = 1;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                            }
                                        }
                                        if (!te.neighbourUp && te.neighbourDown) {
                                            if (lowerFacing == Yaw.SOUTH) {
                                                if (te.neighbourNorth) {
                                                    renderer.uvRotateTop = 2;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                            } else {
                                                if (te.neighbourSouth) {
                                                    renderer.uvRotateTop = 1;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Eastern & western faces
                            switch (te.getConnectionType(2)) {
                                case triS -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                        } else {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                        }
                                    }
                                }
                                case UN -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                    }
                                }
                                case triN -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                        } else {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                        }
                                    }
                                }
                                case US -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                    }
                                }
                                case DN -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                    }
                                }
                                case DS -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                    }
                                }
                                case UD, CROSS -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                            }
                                        } else {
                                            if (!te.neighbourEast) {
                                                renderer.uvRotateSouth = 0;
                                                iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                            }
                                            if (!te.neighbourWest) {
                                                renderer.uvRotateNorth = 0;
                                                iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                            }
                                        }
                                    }
                                }
                                case U, triD -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                    }
                                }
                                case D, triU -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                        }
                                    } else {
                                        if (!te.neighbourEast) {
                                            renderer.uvRotateSouth = 0;
                                            iconXPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                        if (!te.neighbourWest) {
                                            renderer.uvRotateNorth = 0;
                                            iconXNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                    }
                                }
                                default -> {
                                    if (!te.neighbourEast) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (!te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                            }

                            // Northern & southern faces
                            iconZPos = BlockTFNagastone2.CROSS_SECTION;
                            iconZNeg = BlockTFNagastone2.CROSS_SECTION;

                            switch (te.getConnectionType(4)) {
                                case UW, DW, W -> {
                                    if (!te.neighbourSouth && te.neighbourNorth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (te.neighbourSouth && !te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                                case UE, DE, E -> {
                                    if (!te.neighbourSouth && te.neighbourNorth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourSouth && !te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                case triW, triE, CROSS, UD -> {
                                    if (upperFacing == Yaw.SOUTH && lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else if (upperFacing == Yaw.NORTH && lowerFacing == Yaw.NORTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.SOUTH) {
                                            if (!te.neighbourSouth && te.neighbourNorth) {
                                                renderer.uvRotateWest = 1;
                                                iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                            if (te.neighbourSouth && !te.neighbourNorth) {
                                                renderer.uvRotateEast = 1;
                                                iconZNeg = BlockTFNagastone2.TOP_TIP;
                                            }
                                        } else {
                                            if (!te.neighbourSouth && te.neighbourNorth) {
                                                renderer.uvRotateWest = 2;
                                                iconZPos = BlockTFNagastone2.TOP_TIP;
                                            }
                                            if (te.neighbourSouth && !te.neighbourNorth) {
                                                renderer.uvRotateEast = 1;
                                                iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                        }
                                    }
                                }
                                case U -> {
                                    if (upperFacing == Yaw.SOUTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TOP_TIP;
                                        }
                                    } else {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TOP_TIP;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    }
                                }
                                case D -> {
                                    if (lowerFacing == Yaw.SOUTH) {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else {
                                        if (!te.neighbourSouth && te.neighbourNorth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourSouth && !te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                    }
                                }
                                case triU, triD, EW -> {
                                    if (!te.neighbourSouth && te.neighbourNorth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourSouth && !te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                default -> {
                                }
                            }
                        }
                        default -> {
                            // Lower & upper faces
                            renderer.uvRotateBottom = 3;
                            renderer.uvRotateTop = 3;
                            switch (te.getConnectionType(0)) {
                                case N, triS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case S, triN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_DOWN;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_DOWN;
                                    }
                                }
                                case WS -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case ES -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 3;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 3;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case WN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 0;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 0;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case EN -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_ANGLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_ANGLE_UP;
                                    }
                                }
                                case triW -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 2;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 1;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case triE -> {
                                    if (!te.neighbourDown) {
                                        renderer.uvRotateBottom = 1;
                                        iconYNeg = BlockTFNagastone2.BOTTOM_TRIPLE_UP;
                                    }
                                    if (!te.neighbourUp) {
                                        renderer.uvRotateTop = 2;
                                        iconYPos = BlockTFNagastone2.TOP_TRIPLE_UP;
                                    }
                                }
                                case NS, CROSS -> {
                                    if (!te.neighbourDown) {
                                        iconYNeg = BlockTFNagastone2.BOTTOM_CROSS;
                                    }
                                    if (!te.neighbourUp) {
                                        iconYPos = BlockTFNagastone2.TOP_CROSS;
                                    }
                                }
                                default -> {
                                    if (!(te.neighbourEast && te.neighbourWest)) {
                                        if (te.neighbourUp && !te.neighbourDown) {
                                            if (upperFacing == Yaw.EAST) {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateBottom = 0;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                                if (te.neighbourWest) renderer.uvRotateBottom = 3;
                                            } else {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateBottom = 3;
                                                }
                                                if (te.neighbourWest) {
                                                    renderer.uvRotateBottom = 3;
                                                    iconYNeg = BlockTFNagastone2.BOTTOM_TIP;
                                                }
                                            }
                                        }
                                        if (!te.neighbourUp && te.neighbourDown) {
                                            if (lowerFacing == Yaw.EAST) {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateTop = 3;
                                                }
                                                if (te.neighbourWest) {
                                                    renderer.uvRotateTop = 3;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                            } else {
                                                if (te.neighbourEast) {
                                                    renderer.uvRotateTop = 0;
                                                    iconYPos = BlockTFNagastone2.TOP_TIP;
                                                }
                                                if (te.neighbourWest) {
                                                    renderer.uvRotateTop = 0;
                                                }
                                            }
                                        }
                                    }
                                }
                            }

                            // Eastern & western faces
                            iconXPos = BlockTFNagastone2.CROSS_SECTION;
                            iconXNeg = BlockTFNagastone2.CROSS_SECTION;

                            switch (te.getConnectionType(2)) {
                                case UN, DN, N -> {
                                    if (!te.neighbourEast && te.neighbourWest) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourEast && !te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                }
                                case US, DS, S -> {
                                    if (!te.neighbourEast && te.neighbourWest) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                    if (te.neighbourEast && !te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                                case triN, triS, CROSS, UD -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourEast && te.neighbourWest) {
                                                renderer.uvRotateSouth = 2;
                                                iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                            if (te.neighbourEast && !te.neighbourWest) {
                                                renderer.uvRotateNorth = 2;
                                                iconXNeg = BlockTFNagastone2.TOP_TIP;
                                            }
                                        } else {
                                            if (!te.neighbourEast && te.neighbourWest) {
                                                renderer.uvRotateSouth = 1;
                                                iconXPos = BlockTFNagastone2.TOP_TIP;
                                            }
                                            if (te.neighbourEast && !te.neighbourWest) {
                                                renderer.uvRotateNorth = 2;
                                                iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                            }
                                        }
                                    }
                                }
                                case U -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TOP_TIP;
                                        }
                                    } else {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TOP_TIP;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.BOTTOM_LONG;
                                        }
                                    }
                                }
                                case D -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 2;
                                            iconXPos = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 2;
                                            iconXNeg = BlockTFNagastone2.TOP_LONG;
                                        }
                                    } else {
                                        if (!te.neighbourEast && te.neighbourWest) {
                                            renderer.uvRotateSouth = 1;
                                            iconXPos = BlockTFNagastone2.TOP_LONG;
                                        }
                                        if (te.neighbourEast && !te.neighbourWest) {
                                            renderer.uvRotateNorth = 1;
                                            iconXNeg = BlockTFNagastone2.BOTTOM_TIP;
                                        }
                                    }
                                }
                                case triU, triD, NS -> {
                                    if (!te.neighbourEast && te.neighbourWest) {
                                        renderer.uvRotateSouth = 0;
                                        iconXPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (te.neighbourEast && !te.neighbourWest) {
                                        renderer.uvRotateNorth = 0;
                                        iconXNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                                default -> {
                                }
                            }

                            // Northern & southern faces
                            switch (te.getConnectionType(4)) {
                                case triE -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                        } else {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                        }
                                    }
                                }
                                case UW -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                    }
                                }
                                case triW -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                            }
                                        } else {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                            }
                                        }
                                    }
                                }
                                case UE -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_UP_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_UP_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_UP_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_UP_CLEAR;
                                        }
                                    }
                                }
                                case DW -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                    }
                                }
                                case DE -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_DOWN_ORNATED;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_DOWN_ORNATED;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.RIGHT_DOWN_CLEAR;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.LEFT_DOWN_CLEAR;
                                        }
                                    }
                                }
                                case UD, CROSS -> {
                                    if (upperFacing == Yaw.EAST && lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 2;
                                            iconZPos = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 1;
                                            iconZNeg = BlockTFNagastone2.LEFT_CROSS;
                                        }
                                    } else if (upperFacing == Yaw.WEST && lowerFacing == Yaw.WEST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 1;
                                            iconZPos = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 2;
                                            iconZNeg = BlockTFNagastone2.RIGHT_CROSS;
                                        }
                                    } else {
                                        if (upperFacing == Yaw.EAST) {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                            }
                                        } else {
                                            if (!te.neighbourSouth) {
                                                renderer.uvRotateWest = 0;
                                                iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                            }
                                            if (!te.neighbourNorth) {
                                                renderer.uvRotateEast = 0;
                                                iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                            }
                                        }
                                    }
                                }
                                case U, triD -> {
                                    if (upperFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_RB;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_UP_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_UP_LB;
                                        }
                                    }
                                }
                                case D, triU -> {
                                    if (lowerFacing == Yaw.EAST) {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_LB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_RB;
                                        }
                                    } else {
                                        if (!te.neighbourSouth) {
                                            renderer.uvRotateWest = 0;
                                            iconZPos = BlockTFNagastone2.TRIPLE_LEFT_DOWN_RB;
                                        }
                                        if (!te.neighbourNorth) {
                                            renderer.uvRotateEast = 0;
                                            iconZNeg = BlockTFNagastone2.TRIPLE_RIGHT_DOWN_LB;
                                        }
                                    }
                                }
                                default -> {
                                    if (!te.neighbourSouth) {
                                        renderer.uvRotateWest = 0;
                                        iconZPos = BlockTFNagastone2.LEFT_SIDE;
                                    }
                                    if (!te.neighbourNorth) {
                                        renderer.uvRotateEast = 0;
                                        iconZNeg = BlockTFNagastone2.RIGHT_SIDE;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        float brightness = 1.0f;

        renderXPos(renderer, block, x, y, z, brightness, brightness, brightness, iconXPos);
        renderXNeg(renderer, block, x, y, z, brightness, brightness, brightness, iconXNeg);
        renderZPos(renderer, block, x, y, z, brightness, brightness, brightness, iconZPos);
        renderZNeg(renderer, block, x, y, z, brightness, brightness, brightness, iconZNeg);
        renderYPos(renderer, block, x, y, z, brightness, brightness, brightness, iconYPos);
        renderYNeg(renderer, block, x, y, z, brightness, brightness, brightness, iconYNeg);

        renderer.uvRotateEast = 0;
        renderer.uvRotateWest = 0;
        renderer.uvRotateSouth = 0;
        renderer.uvRotateNorth = 0;
        renderer.uvRotateTop = 0;
        renderer.uvRotateBottom = 0;
    }

    @Override
    public boolean shouldRender3DInInventory(int modelId) {
        return true;
    }

    @Override
    public int getRenderId() {
        return renderID;
    }

    public static void renderInvNormalBlock(RenderBlocks renderblocks, Block par1Block, int meta) {
        Tessellator tessellator = Tessellator.instance;

        GL11.glTranslatef(-0.5F, -0.5F, -0.5F);
        GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);

        par1Block.setBlockBounds(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);

        tessellator.startDrawingQuads();
        tessellator.setNormal(0.0F, -1.0F, 0.0F);
        renderblocks.uvRotateBottom = 3;
        renderblocks.renderFaceYNeg(par1Block, 0.0D, 0.0D, 0.0D, par1Block.getIcon(0, meta));
        tessellator.setNormal(0.0F, 1.0F, 0.0F);
        renderblocks.uvRotateTop = 3;
        renderblocks.renderFaceYPos(par1Block, 0.0D, 0.0D, 0.0D, par1Block.getIcon(1, meta));
        tessellator.setNormal(0.0F, 0.0F, -1.0F);
        renderblocks.renderFaceXPos(par1Block, 0.0D, 0.0D, 0.0D, par1Block.getIcon(2, meta));
        tessellator.setNormal(0.0F, 0.0F, 1.0F);
        renderblocks.renderFaceXNeg(par1Block, 0.0D, 0.0D, 0.0D, par1Block.getIcon(3, meta));
        tessellator.setNormal(-1.0F, 0.0F, 0.0F);
        renderblocks.renderFaceZNeg(par1Block, 0.0D, 0.0D, 0.0D, par1Block.getIcon(4, meta));
        tessellator.setNormal(1.0F, 0.0F, 0.0F);
        renderblocks.renderFaceZPos(par1Block, 0.0D, 0.0D, 0.0D, par1Block.getIcon(5, meta));
        tessellator.draw();
    }

    public boolean renderYNeg(RenderBlocks renderer, Block block, int x, int y, int z, float red, float green,
                              float blue, IIcon iicon) {
        renderer.enableAO = true;
        boolean flag = false;
        float f3 = 0.0F;
        float f4 = 0.0F;
        float f5 = 0.0F;
        float f6 = 0.0F;
        int l = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z);
        Tessellator tessellator = Tessellator.instance;
        tessellator.setBrightness(983055);
        int i1;
        float f7;

        if (renderer.renderAllFaces || block.shouldSideBeRendered(renderer.blockAccess, x, y - 1, z, 0)) {
            if (renderer.renderMinY <= 0.0D) {
                --y;
            }

            renderer.aoBrightnessXYNN = block.getMixedBrightnessForBlock(renderer.blockAccess, x - 1, y, z);
            renderer.aoBrightnessYZNN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z - 1);
            renderer.aoBrightnessYZNP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z + 1);
            renderer.aoBrightnessXYPN = block.getMixedBrightnessForBlock(renderer.blockAccess, x + 1, y, z);
            renderer.aoLightValueScratchXYNN = renderer.blockAccess.getBlock(x - 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZNN = renderer.blockAccess.getBlock(x, y, z - 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZNP = renderer.blockAccess.getBlock(x, y, z + 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXYPN = renderer.blockAccess.getBlock(x + 1, y, z)
                    .getAmbientOcclusionLightValue();

            renderer.aoLightValueScratchXYZNNN = renderer.aoLightValueScratchXYNN;
            renderer.aoBrightnessXYZNNN = renderer.aoBrightnessXYNN;
            renderer.aoLightValueScratchXYZNNP = renderer.aoLightValueScratchXYNN;
            renderer.aoBrightnessXYZNNP = renderer.aoBrightnessXYNN;
            renderer.aoLightValueScratchXYZPNN = renderer.aoLightValueScratchXYPN;
            renderer.aoBrightnessXYZPNN = renderer.aoBrightnessXYPN;
            renderer.aoLightValueScratchXYZPNP = renderer.aoLightValueScratchXYPN;
            renderer.aoBrightnessXYZPNP = renderer.aoBrightnessXYPN;

            if (renderer.renderMinY <= 0.0D) {
                ++y;
            }

            i1 = l;

            if (renderer.renderMinY <= 0.0D || !renderer.blockAccess.getBlock(x, y - 1, z).isOpaqueCube()) {
                i1 = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y - 1, z);
            }

            f7 = renderer.blockAccess.getBlock(x, y - 1, z).getAmbientOcclusionLightValue();
            f3 = (renderer.aoLightValueScratchXYZNNP + renderer.aoLightValueScratchXYNN
                    + renderer.aoLightValueScratchYZNP
                    + f7) / 4.0F;
            f6 = (renderer.aoLightValueScratchYZNP + f7
                    + renderer.aoLightValueScratchXYZPNP
                    + renderer.aoLightValueScratchXYPN) / 4.0F;
            f5 = (f7 + renderer.aoLightValueScratchYZNN
                    + renderer.aoLightValueScratchXYPN
                    + renderer.aoLightValueScratchXYZPNN) / 4.0F;
            f4 = (renderer.aoLightValueScratchXYNN + renderer.aoLightValueScratchXYZNNN
                    + f7
                    + renderer.aoLightValueScratchYZNN) / 4.0F;
            renderer.brightnessTopLeft = renderer.getAoBrightness(
                    renderer.aoBrightnessXYZNNP,
                    renderer.aoBrightnessXYNN,
                    renderer.aoBrightnessYZNP,
                    i1);
            renderer.brightnessTopRight = renderer.getAoBrightness(
                    renderer.aoBrightnessYZNP,
                    renderer.aoBrightnessXYZPNP,
                    renderer.aoBrightnessXYPN,
                    i1);
            renderer.brightnessBottomRight = renderer.getAoBrightness(
                    renderer.aoBrightnessYZNN,
                    renderer.aoBrightnessXYPN,
                    renderer.aoBrightnessXYZPNN,
                    i1);
            renderer.brightnessBottomLeft = renderer.getAoBrightness(
                    renderer.aoBrightnessXYNN,
                    renderer.aoBrightnessXYZNNN,
                    renderer.aoBrightnessYZNN,
                    i1);

            renderer.colorRedTopLeft = renderer.colorRedBottomLeft = renderer.colorRedBottomRight = renderer.colorRedTopRight = red
                    * 0.5F;
            renderer.colorGreenTopLeft = renderer.colorGreenBottomLeft = renderer.colorGreenBottomRight = renderer.colorGreenTopRight = green
                    * 0.5F;
            renderer.colorBlueTopLeft = renderer.colorBlueBottomLeft = renderer.colorBlueBottomRight = renderer.colorBlueTopRight = blue
                    * 0.5F;

            renderer.colorRedTopLeft *= f3;
            renderer.colorGreenTopLeft *= f3;
            renderer.colorBlueTopLeft *= f3;
            renderer.colorRedBottomLeft *= f4;
            renderer.colorGreenBottomLeft *= f4;
            renderer.colorBlueBottomLeft *= f4;
            renderer.colorRedBottomRight *= f5;
            renderer.colorGreenBottomRight *= f5;
            renderer.colorBlueBottomRight *= f5;
            renderer.colorRedTopRight *= f6;
            renderer.colorGreenTopRight *= f6;
            renderer.colorBlueTopRight *= f6;
            renderer.renderFaceYNeg(block, x, y, z, iicon);
            flag = true;
        }

        renderer.enableAO = false;
        return flag;
    }

    public boolean renderYPos(RenderBlocks renderer, Block block, int x, int y, int z, float red, float green,
                              float blue, IIcon iicon) {
        renderer.enableAO = true;
        boolean flag = false;
        float f3 = 0.0F;
        float f4 = 0.0F;
        float f5 = 0.0F;
        float f6 = 0.0F;
        int l = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z);
        Tessellator tessellator = Tessellator.instance;
        tessellator.setBrightness(983055);
        int i1;
        float f7;

        if (renderer.renderAllFaces || block.shouldSideBeRendered(renderer.blockAccess, x, y + 1, z, 1)) {
            if (renderer.renderMaxY >= 1.0D) {
                ++y;
            }

            renderer.aoBrightnessXYNP = block.getMixedBrightnessForBlock(renderer.blockAccess, x - 1, y, z);
            renderer.aoBrightnessXYPP = block.getMixedBrightnessForBlock(renderer.blockAccess, x + 1, y, z);
            renderer.aoBrightnessYZPN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z - 1);
            renderer.aoBrightnessYZPP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z + 1);
            renderer.aoLightValueScratchXYNP = renderer.blockAccess.getBlock(x - 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXYPP = renderer.blockAccess.getBlock(x + 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZPN = renderer.blockAccess.getBlock(x, y, z - 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZPP = renderer.blockAccess.getBlock(x, y, z + 1)
                    .getAmbientOcclusionLightValue();

            renderer.aoLightValueScratchXYZNPN = renderer.aoLightValueScratchXYNP;
            renderer.aoBrightnessXYZNPN = renderer.aoBrightnessXYNP;
            renderer.aoLightValueScratchXYZPPN = renderer.aoLightValueScratchXYPP;
            renderer.aoBrightnessXYZPPN = renderer.aoBrightnessXYPP;
            renderer.aoLightValueScratchXYZNPP = renderer.aoLightValueScratchXYNP;
            renderer.aoBrightnessXYZNPP = renderer.aoBrightnessXYNP;
            renderer.aoLightValueScratchXYZPPP = renderer.aoLightValueScratchXYPP;
            renderer.aoBrightnessXYZPPP = renderer.aoBrightnessXYPP;

            if (renderer.renderMaxY >= 1.0D) {
                --y;
            }

            i1 = l;

            if (renderer.renderMaxY >= 1.0D || !renderer.blockAccess.getBlock(x, y + 1, z).isOpaqueCube()) {
                i1 = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y + 1, z);
            }

            f7 = renderer.blockAccess.getBlock(x, y + 1, z).getAmbientOcclusionLightValue();
            f6 = (renderer.aoLightValueScratchXYZNPP + renderer.aoLightValueScratchXYNP
                    + renderer.aoLightValueScratchYZPP
                    + f7) / 4.0F;
            f3 = (renderer.aoLightValueScratchYZPP + f7
                    + renderer.aoLightValueScratchXYZPPP
                    + renderer.aoLightValueScratchXYPP) / 4.0F;
            f4 = (f7 + renderer.aoLightValueScratchYZPN
                    + renderer.aoLightValueScratchXYPP
                    + renderer.aoLightValueScratchXYZPPN) / 4.0F;
            f5 = (renderer.aoLightValueScratchXYNP + renderer.aoLightValueScratchXYZNPN
                    + f7
                    + renderer.aoLightValueScratchYZPN) / 4.0F;
            renderer.brightnessTopRight = renderer.getAoBrightness(
                    renderer.aoBrightnessXYZNPP,
                    renderer.aoBrightnessXYNP,
                    renderer.aoBrightnessYZPP,
                    i1);
            renderer.brightnessTopLeft = renderer.getAoBrightness(
                    renderer.aoBrightnessYZPP,
                    renderer.aoBrightnessXYZPPP,
                    renderer.aoBrightnessXYPP,
                    i1);
            renderer.brightnessBottomLeft = renderer.getAoBrightness(
                    renderer.aoBrightnessYZPN,
                    renderer.aoBrightnessXYPP,
                    renderer.aoBrightnessXYZPPN,
                    i1);
            renderer.brightnessBottomRight = renderer.getAoBrightness(
                    renderer.aoBrightnessXYNP,
                    renderer.aoBrightnessXYZNPN,
                    renderer.aoBrightnessYZPN,
                    i1);
            renderer.colorRedTopLeft = renderer.colorRedBottomLeft = renderer.colorRedBottomRight = renderer.colorRedTopRight = red;
            renderer.colorGreenTopLeft = renderer.colorGreenBottomLeft = renderer.colorGreenBottomRight = renderer.colorGreenTopRight = green;
            renderer.colorBlueTopLeft = renderer.colorBlueBottomLeft = renderer.colorBlueBottomRight = renderer.colorBlueTopRight = blue;
            renderer.colorRedTopLeft *= f3;
            renderer.colorGreenTopLeft *= f3;
            renderer.colorBlueTopLeft *= f3;
            renderer.colorRedBottomLeft *= f4;
            renderer.colorGreenBottomLeft *= f4;
            renderer.colorBlueBottomLeft *= f4;
            renderer.colorRedBottomRight *= f5;
            renderer.colorGreenBottomRight *= f5;
            renderer.colorBlueBottomRight *= f5;
            renderer.colorRedTopRight *= f6;
            renderer.colorGreenTopRight *= f6;
            renderer.colorBlueTopRight *= f6;
            renderer.renderFaceYPos(block, x, y, z, iicon);
            flag = true;
        }

        renderer.enableAO = false;
        return flag;
    }

    public boolean renderXNeg(RenderBlocks renderer, Block block, int x, int y, int z, float red, float green,
                              float blue, IIcon iicon) {
        renderer.enableAO = true;
        boolean flag = false;
        float f3 = 0.0F;
        float f4 = 0.0F;
        float f5 = 0.0F;
        float f6 = 0.0F;
        int l = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z);
        Tessellator tessellator = Tessellator.instance;
        tessellator.setBrightness(983055);
        int i1;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int j1;
        int k1;
        int l1;
        int i2;

        if (renderer.renderAllFaces || block.shouldSideBeRendered(renderer.blockAccess, x - 1, y, z, 4)) {
            if (renderer.renderMinX <= 0.0D) {
                --x;
            }

            renderer.aoLightValueScratchXYNN = renderer.blockAccess.getBlock(x, y - 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXZNN = renderer.blockAccess.getBlock(x, y, z - 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXZNP = renderer.blockAccess.getBlock(x, y, z + 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXYNP = renderer.blockAccess.getBlock(x, y + 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoBrightnessXYNN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y - 1, z);
            renderer.aoBrightnessXZNN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z - 1);
            renderer.aoBrightnessXZNP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z + 1);
            renderer.aoBrightnessXYNP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y + 1, z);

            renderer.aoLightValueScratchXYZNNN = renderer.aoLightValueScratchXZNN;
            renderer.aoBrightnessXYZNNN = renderer.aoBrightnessXZNN;
            renderer.aoLightValueScratchXYZNNP = renderer.aoLightValueScratchXZNP;
            renderer.aoBrightnessXYZNNP = renderer.aoBrightnessXZNP;
            renderer.aoLightValueScratchXYZNPN = renderer.aoLightValueScratchXZNN;
            renderer.aoBrightnessXYZNPN = renderer.aoBrightnessXZNN;
            renderer.aoLightValueScratchXYZNPP = renderer.aoLightValueScratchXZNP;
            renderer.aoBrightnessXYZNPP = renderer.aoBrightnessXZNP;

            if (renderer.renderMinX <= 0.0D) {
                ++x;
            }

            i1 = l;

            if (renderer.renderMinX <= 0.0D || !renderer.blockAccess.getBlock(x - 1, y, z).isOpaqueCube()) {
                i1 = block.getMixedBrightnessForBlock(renderer.blockAccess, x - 1, y, z);
            }

            f7 = renderer.blockAccess.getBlock(x - 1, y, z).getAmbientOcclusionLightValue();
            f8 = (renderer.aoLightValueScratchXYNN + renderer.aoLightValueScratchXYZNNP
                    + f7
                    + renderer.aoLightValueScratchXZNP) / 4.0F;
            f9 = (f7 + renderer.aoLightValueScratchXZNP
                    + renderer.aoLightValueScratchXYNP
                    + renderer.aoLightValueScratchXYZNPP) / 4.0F;
            f10 = (renderer.aoLightValueScratchXZNN + f7
                    + renderer.aoLightValueScratchXYZNPN
                    + renderer.aoLightValueScratchXYNP) / 4.0F;
            f11 = (renderer.aoLightValueScratchXYZNNN + renderer.aoLightValueScratchXYNN
                    + renderer.aoLightValueScratchXZNN
                    + f7) / 4.0F;
            f3 = (float) ((double) f9 * renderer.renderMaxY * renderer.renderMaxZ
                    + (double) f10 * renderer.renderMaxY * (1.0D - renderer.renderMaxZ)
                    + (double) f11 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxZ)
                    + (double) f8 * (1.0D - renderer.renderMaxY) * renderer.renderMaxZ);
            f4 = (float) ((double) f9 * renderer.renderMaxY * renderer.renderMinZ
                    + (double) f10 * renderer.renderMaxY * (1.0D - renderer.renderMinZ)
                    + (double) f11 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinZ)
                    + (double) f8 * (1.0D - renderer.renderMaxY) * renderer.renderMinZ);
            f5 = (float) ((double) f9 * renderer.renderMinY * renderer.renderMinZ
                    + (double) f10 * renderer.renderMinY * (1.0D - renderer.renderMinZ)
                    + (double) f11 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinZ)
                    + (double) f8 * (1.0D - renderer.renderMinY) * renderer.renderMinZ);
            f6 = (float) ((double) f9 * renderer.renderMinY * renderer.renderMaxZ
                    + (double) f10 * renderer.renderMinY * (1.0D - renderer.renderMaxZ)
                    + (double) f11 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxZ)
                    + (double) f8 * (1.0D - renderer.renderMinY) * renderer.renderMaxZ);
            j1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXYNN,
                    renderer.aoBrightnessXYZNNP,
                    renderer.aoBrightnessXZNP,
                    i1);
            k1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXZNP,
                    renderer.aoBrightnessXYNP,
                    renderer.aoBrightnessXYZNPP,
                    i1);
            l1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXZNN,
                    renderer.aoBrightnessXYZNPN,
                    renderer.aoBrightnessXYNP,
                    i1);
            i2 = renderer.getAoBrightness(
                    renderer.aoBrightnessXYZNNN,
                    renderer.aoBrightnessXYNN,
                    renderer.aoBrightnessXZNN,
                    i1);
            renderer.brightnessTopLeft = renderer.mixAoBrightness(
                    k1,
                    l1,
                    i2,
                    j1,
                    renderer.renderMaxY * renderer.renderMaxZ,
                    renderer.renderMaxY * (1.0D - renderer.renderMaxZ),
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxZ),
                    (1.0D - renderer.renderMaxY) * renderer.renderMaxZ);
            renderer.brightnessBottomLeft = renderer.mixAoBrightness(
                    k1,
                    l1,
                    i2,
                    j1,
                    renderer.renderMaxY * renderer.renderMinZ,
                    renderer.renderMaxY * (1.0D - renderer.renderMinZ),
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinZ),
                    (1.0D - renderer.renderMaxY) * renderer.renderMinZ);
            renderer.brightnessBottomRight = renderer.mixAoBrightness(
                    k1,
                    l1,
                    i2,
                    j1,
                    renderer.renderMinY * renderer.renderMinZ,
                    renderer.renderMinY * (1.0D - renderer.renderMinZ),
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinZ),
                    (1.0D - renderer.renderMinY) * renderer.renderMinZ);
            renderer.brightnessTopRight = renderer.mixAoBrightness(
                    k1,
                    l1,
                    i2,
                    j1,
                    renderer.renderMinY * renderer.renderMaxZ,
                    renderer.renderMinY * (1.0D - renderer.renderMaxZ),
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxZ),
                    (1.0D - renderer.renderMinY) * renderer.renderMaxZ);

            renderer.colorRedTopLeft = renderer.colorRedBottomLeft = renderer.colorRedBottomRight = renderer.colorRedTopRight = red
                    * 0.6F;
            renderer.colorGreenTopLeft = renderer.colorGreenBottomLeft = renderer.colorGreenBottomRight = renderer.colorGreenTopRight = green
                    * 0.6F;
            renderer.colorBlueTopLeft = renderer.colorBlueBottomLeft = renderer.colorBlueBottomRight = renderer.colorBlueTopRight = blue
                    * 0.6F;

            renderer.colorRedTopLeft *= f3;
            renderer.colorGreenTopLeft *= f3;
            renderer.colorBlueTopLeft *= f3;
            renderer.colorRedBottomLeft *= f4;
            renderer.colorGreenBottomLeft *= f4;
            renderer.colorBlueBottomLeft *= f4;
            renderer.colorRedBottomRight *= f5;
            renderer.colorGreenBottomRight *= f5;
            renderer.colorBlueBottomRight *= f5;
            renderer.colorRedTopRight *= f6;
            renderer.colorGreenTopRight *= f6;
            renderer.colorBlueTopRight *= f6;
            renderer.renderFaceXNeg(block, x, y, z, iicon);

            flag = true;
        }

        renderer.enableAO = false;
        return flag;
    }

    public boolean renderXPos(RenderBlocks renderer, Block block, int x, int y, int z, float red, float green,
                              float blue, IIcon iicon) {
        renderer.enableAO = true;
        boolean flag = false;
        float f3 = 0.0F;
        float f4 = 0.0F;
        float f5 = 0.0F;
        float f6 = 0.0F;
        int l = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z);
        Tessellator tessellator = Tessellator.instance;
        tessellator.setBrightness(983055);
        int i1;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int j1;
        int k1;
        int l1;
        int i2;

        if (renderer.renderAllFaces || block.shouldSideBeRendered(renderer.blockAccess, x + 1, y, z, 5)) {
            if (renderer.renderMaxX >= 1.0D) {
                ++x;
            }

            renderer.aoLightValueScratchXYPN = renderer.blockAccess.getBlock(x, y - 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXZPN = renderer.blockAccess.getBlock(x, y, z - 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXZPP = renderer.blockAccess.getBlock(x, y, z + 1)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXYPP = renderer.blockAccess.getBlock(x, y + 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoBrightnessXYPN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y - 1, z);
            renderer.aoBrightnessXZPN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z - 1);
            renderer.aoBrightnessXZPP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z + 1);
            renderer.aoBrightnessXYPP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y + 1, z);

            renderer.aoLightValueScratchXYZPNN = renderer.aoLightValueScratchXZPN;
            renderer.aoBrightnessXYZPNN = renderer.aoBrightnessXZPN;
            renderer.aoLightValueScratchXYZPNP = renderer.aoLightValueScratchXZPP;
            renderer.aoBrightnessXYZPNP = renderer.aoBrightnessXZPP;
            renderer.aoLightValueScratchXYZPPN = renderer.aoLightValueScratchXZPN;
            renderer.aoBrightnessXYZPPN = renderer.aoBrightnessXZPN;
            renderer.aoLightValueScratchXYZPPP = renderer.aoLightValueScratchXZPP;
            renderer.aoBrightnessXYZPPP = renderer.aoBrightnessXZPP;

            if (renderer.renderMaxX >= 1.0D) {
                --x;
            }

            i1 = l;

            if (renderer.renderMaxX >= 1.0D || !renderer.blockAccess.getBlock(x + 1, y, z).isOpaqueCube()) {
                i1 = block.getMixedBrightnessForBlock(renderer.blockAccess, x + 1, y, z);
            }

            f7 = renderer.blockAccess.getBlock(x + 1, y, z).getAmbientOcclusionLightValue();
            f8 = (renderer.aoLightValueScratchXYPN + renderer.aoLightValueScratchXYZPNP
                    + f7
                    + renderer.aoLightValueScratchXZPP) / 4.0F;
            f9 = (renderer.aoLightValueScratchXYZPNN + renderer.aoLightValueScratchXYPN
                    + renderer.aoLightValueScratchXZPN
                    + f7) / 4.0F;
            f10 = (renderer.aoLightValueScratchXZPN + f7
                    + renderer.aoLightValueScratchXYZPPN
                    + renderer.aoLightValueScratchXYPP) / 4.0F;
            f11 = (f7 + renderer.aoLightValueScratchXZPP
                    + renderer.aoLightValueScratchXYPP
                    + renderer.aoLightValueScratchXYZPPP) / 4.0F;
            f3 = (float) ((double) f8 * (1.0D - renderer.renderMinY) * renderer.renderMaxZ
                    + (double) f9 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxZ)
                    + (double) f10 * renderer.renderMinY * (1.0D - renderer.renderMaxZ)
                    + (double) f11 * renderer.renderMinY * renderer.renderMaxZ);
            f4 = (float) ((double) f8 * (1.0D - renderer.renderMinY) * renderer.renderMinZ
                    + (double) f9 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinZ)
                    + (double) f10 * renderer.renderMinY * (1.0D - renderer.renderMinZ)
                    + (double) f11 * renderer.renderMinY * renderer.renderMinZ);
            f5 = (float) ((double) f8 * (1.0D - renderer.renderMaxY) * renderer.renderMinZ
                    + (double) f9 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinZ)
                    + (double) f10 * renderer.renderMaxY * (1.0D - renderer.renderMinZ)
                    + (double) f11 * renderer.renderMaxY * renderer.renderMinZ);
            f6 = (float) ((double) f8 * (1.0D - renderer.renderMaxY) * renderer.renderMaxZ
                    + (double) f9 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxZ)
                    + (double) f10 * renderer.renderMaxY * (1.0D - renderer.renderMaxZ)
                    + (double) f11 * renderer.renderMaxY * renderer.renderMaxZ);
            j1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXYPN,
                    renderer.aoBrightnessXYZPNP,
                    renderer.aoBrightnessXZPP,
                    i1);
            k1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXZPP,
                    renderer.aoBrightnessXYPP,
                    renderer.aoBrightnessXYZPPP,
                    i1);
            l1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXZPN,
                    renderer.aoBrightnessXYZPPN,
                    renderer.aoBrightnessXYPP,
                    i1);
            i2 = renderer.getAoBrightness(
                    renderer.aoBrightnessXYZPNN,
                    renderer.aoBrightnessXYPN,
                    renderer.aoBrightnessXZPN,
                    i1);
            renderer.brightnessTopLeft = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    (1.0D - renderer.renderMinY) * renderer.renderMaxZ,
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxZ),
                    renderer.renderMinY * (1.0D - renderer.renderMaxZ),
                    renderer.renderMinY * renderer.renderMaxZ);
            renderer.brightnessBottomLeft = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    (1.0D - renderer.renderMinY) * renderer.renderMinZ,
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinZ),
                    renderer.renderMinY * (1.0D - renderer.renderMinZ),
                    renderer.renderMinY * renderer.renderMinZ);
            renderer.brightnessBottomRight = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    (1.0D - renderer.renderMaxY) * renderer.renderMinZ,
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinZ),
                    renderer.renderMaxY * (1.0D - renderer.renderMinZ),
                    renderer.renderMaxY * renderer.renderMinZ);
            renderer.brightnessTopRight = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    (1.0D - renderer.renderMaxY) * renderer.renderMaxZ,
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxZ),
                    renderer.renderMaxY * (1.0D - renderer.renderMaxZ),
                    renderer.renderMaxY * renderer.renderMaxZ);

            renderer.colorRedTopLeft = renderer.colorRedBottomLeft = renderer.colorRedBottomRight = renderer.colorRedTopRight = red
                    * 0.6F;
            renderer.colorGreenTopLeft = renderer.colorGreenBottomLeft = renderer.colorGreenBottomRight = renderer.colorGreenTopRight = green
                    * 0.6F;
            renderer.colorBlueTopLeft = renderer.colorBlueBottomLeft = renderer.colorBlueBottomRight = renderer.colorBlueTopRight = blue
                    * 0.6F;

            renderer.colorRedTopLeft *= f3;
            renderer.colorGreenTopLeft *= f3;
            renderer.colorBlueTopLeft *= f3;
            renderer.colorRedBottomLeft *= f4;
            renderer.colorGreenBottomLeft *= f4;
            renderer.colorBlueBottomLeft *= f4;
            renderer.colorRedBottomRight *= f5;
            renderer.colorGreenBottomRight *= f5;
            renderer.colorBlueBottomRight *= f5;
            renderer.colorRedTopRight *= f6;
            renderer.colorGreenTopRight *= f6;
            renderer.colorBlueTopRight *= f6;
            renderer.renderFaceXPos(block, x, y, z, iicon);

            flag = true;
        }

        renderer.enableAO = false;
        return flag;
    }

    public boolean renderZNeg(RenderBlocks renderer, Block block, int x, int y, int z, float red, float green,
                              float blue, IIcon iicon) {
        renderer.enableAO = true;
        boolean flag = false;
        float f3 = 0.0F;
        float f4 = 0.0F;
        float f5 = 0.0F;
        float f6 = 0.0F;
        int l = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z);
        Tessellator tessellator = Tessellator.instance;
        tessellator.setBrightness(983055);
        int i1;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int j1;
        int k1;
        int l1;
        int i2;

        if (renderer.renderAllFaces || block.shouldSideBeRendered(renderer.blockAccess, x, y, z - 1, 2)) {
            if (renderer.renderMinZ <= 0.0D) {
                --z;
            }

            renderer.aoLightValueScratchXZNN = renderer.blockAccess.getBlock(x - 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZNN = renderer.blockAccess.getBlock(x, y - 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZPN = renderer.blockAccess.getBlock(x, y + 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXZPN = renderer.blockAccess.getBlock(x + 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoBrightnessXZNN = block.getMixedBrightnessForBlock(renderer.blockAccess, x - 1, y, z);
            renderer.aoBrightnessYZNN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y - 1, z);
            renderer.aoBrightnessYZPN = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y + 1, z);
            renderer.aoBrightnessXZPN = block.getMixedBrightnessForBlock(renderer.blockAccess, x + 1, y, z);

            renderer.aoLightValueScratchXYZNNN = renderer.aoLightValueScratchXZNN;
            renderer.aoBrightnessXYZNNN = renderer.aoBrightnessXZNN;
            renderer.aoLightValueScratchXYZNPN = renderer.aoLightValueScratchXZNN;
            renderer.aoBrightnessXYZNPN = renderer.aoBrightnessXZNN;
            renderer.aoLightValueScratchXYZPNN = renderer.aoLightValueScratchXZPN;
            renderer.aoBrightnessXYZPNN = renderer.aoBrightnessXZPN;
            renderer.aoLightValueScratchXYZPPN = renderer.aoLightValueScratchXZPN;
            renderer.aoBrightnessXYZPPN = renderer.aoBrightnessXZPN;

            if (renderer.renderMinZ <= 0.0D) {
                ++z;
            }

            i1 = l;

            if (renderer.renderMinZ <= 0.0D || !renderer.blockAccess.getBlock(x, y, z - 1).isOpaqueCube()) {
                i1 = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z - 1);
            }

            f7 = renderer.blockAccess.getBlock(x, y, z - 1).getAmbientOcclusionLightValue();
            f8 = (renderer.aoLightValueScratchXZNN + renderer.aoLightValueScratchXYZNPN
                    + f7
                    + renderer.aoLightValueScratchYZPN) / 4.0F;
            f9 = (f7 + renderer.aoLightValueScratchYZPN
                    + renderer.aoLightValueScratchXZPN
                    + renderer.aoLightValueScratchXYZPPN) / 4.0F;
            f10 = (renderer.aoLightValueScratchYZNN + f7
                    + renderer.aoLightValueScratchXYZPNN
                    + renderer.aoLightValueScratchXZPN) / 4.0F;
            f11 = (renderer.aoLightValueScratchXYZNNN + renderer.aoLightValueScratchXZNN
                    + renderer.aoLightValueScratchYZNN
                    + f7) / 4.0F;
            f3 = (float) ((double) f8 * renderer.renderMaxY * (1.0D - renderer.renderMinX)
                    + (double) f9 * renderer.renderMaxY * renderer.renderMinX
                    + (double) f10 * (1.0D - renderer.renderMaxY) * renderer.renderMinX
                    + (double) f11 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinX));
            f4 = (float) ((double) f8 * renderer.renderMaxY * (1.0D - renderer.renderMaxX)
                    + (double) f9 * renderer.renderMaxY * renderer.renderMaxX
                    + (double) f10 * (1.0D - renderer.renderMaxY) * renderer.renderMaxX
                    + (double) f11 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxX));
            f5 = (float) ((double) f8 * renderer.renderMinY * (1.0D - renderer.renderMaxX)
                    + (double) f9 * renderer.renderMinY * renderer.renderMaxX
                    + (double) f10 * (1.0D - renderer.renderMinY) * renderer.renderMaxX
                    + (double) f11 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxX));
            f6 = (float) ((double) f8 * renderer.renderMinY * (1.0D - renderer.renderMinX)
                    + (double) f9 * renderer.renderMinY * renderer.renderMinX
                    + (double) f10 * (1.0D - renderer.renderMinY) * renderer.renderMinX
                    + (double) f11 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinX));
            j1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXZNN,
                    renderer.aoBrightnessXYZNPN,
                    renderer.aoBrightnessYZPN,
                    i1);
            k1 = renderer.getAoBrightness(
                    renderer.aoBrightnessYZPN,
                    renderer.aoBrightnessXZPN,
                    renderer.aoBrightnessXYZPPN,
                    i1);
            l1 = renderer.getAoBrightness(
                    renderer.aoBrightnessYZNN,
                    renderer.aoBrightnessXYZPNN,
                    renderer.aoBrightnessXZPN,
                    i1);
            i2 = renderer.getAoBrightness(
                    renderer.aoBrightnessXYZNNN,
                    renderer.aoBrightnessXZNN,
                    renderer.aoBrightnessYZNN,
                    i1);
            renderer.brightnessTopLeft = renderer.mixAoBrightness(
                    j1,
                    k1,
                    l1,
                    i2,
                    renderer.renderMaxY * (1.0D - renderer.renderMinX),
                    renderer.renderMaxY * renderer.renderMinX,
                    (1.0D - renderer.renderMaxY) * renderer.renderMinX,
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinX));
            renderer.brightnessBottomLeft = renderer.mixAoBrightness(
                    j1,
                    k1,
                    l1,
                    i2,
                    renderer.renderMaxY * (1.0D - renderer.renderMaxX),
                    renderer.renderMaxY * renderer.renderMaxX,
                    (1.0D - renderer.renderMaxY) * renderer.renderMaxX,
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxX));
            renderer.brightnessBottomRight = renderer.mixAoBrightness(
                    j1,
                    k1,
                    l1,
                    i2,
                    renderer.renderMinY * (1.0D - renderer.renderMaxX),
                    renderer.renderMinY * renderer.renderMaxX,
                    (1.0D - renderer.renderMinY) * renderer.renderMaxX,
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxX));
            renderer.brightnessTopRight = renderer.mixAoBrightness(
                    j1,
                    k1,
                    l1,
                    i2,
                    renderer.renderMinY * (1.0D - renderer.renderMinX),
                    renderer.renderMinY * renderer.renderMinX,
                    (1.0D - renderer.renderMinY) * renderer.renderMinX,
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinX));

            renderer.colorRedTopLeft = renderer.colorRedBottomLeft = renderer.colorRedBottomRight = renderer.colorRedTopRight = red
                    * 0.8F;
            renderer.colorGreenTopLeft = renderer.colorGreenBottomLeft = renderer.colorGreenBottomRight = renderer.colorGreenTopRight = green
                    * 0.8F;
            renderer.colorBlueTopLeft = renderer.colorBlueBottomLeft = renderer.colorBlueBottomRight = renderer.colorBlueTopRight = blue
                    * 0.8F;

            renderer.colorRedTopLeft *= f3;
            renderer.colorGreenTopLeft *= f3;
            renderer.colorBlueTopLeft *= f3;
            renderer.colorRedBottomLeft *= f4;
            renderer.colorGreenBottomLeft *= f4;
            renderer.colorBlueBottomLeft *= f4;
            renderer.colorRedBottomRight *= f5;
            renderer.colorGreenBottomRight *= f5;
            renderer.colorBlueBottomRight *= f5;
            renderer.colorRedTopRight *= f6;
            renderer.colorGreenTopRight *= f6;
            renderer.colorBlueTopRight *= f6;
            renderer.renderFaceZNeg(block, x, y, z, iicon);

            flag = true;
        }

        renderer.enableAO = false;
        return flag;
    }

    public boolean renderZPos(RenderBlocks renderer, Block block, int x, int y, int z, float red, float green,
                              float blue, IIcon iicon) {
        renderer.enableAO = true;
        boolean flag = false;
        float f3 = 0.0F;
        float f4 = 0.0F;
        float f5 = 0.0F;
        float f6 = 0.0F;
        int l = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z);
        Tessellator tessellator = Tessellator.instance;
        tessellator.setBrightness(983055);
        int i1;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int j1;
        int k1;
        int l1;
        int i2;

        if (renderer.renderAllFaces || block.shouldSideBeRendered(renderer.blockAccess, x, y, z + 1, 3)) {
            if (renderer.renderMaxZ >= 1.0D) {
                ++z;
            }

            renderer.aoLightValueScratchXZNP = renderer.blockAccess.getBlock(x - 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchXZPP = renderer.blockAccess.getBlock(x + 1, y, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZNP = renderer.blockAccess.getBlock(x, y - 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoLightValueScratchYZPP = renderer.blockAccess.getBlock(x, y + 1, z)
                    .getAmbientOcclusionLightValue();
            renderer.aoBrightnessXZNP = block.getMixedBrightnessForBlock(renderer.blockAccess, x - 1, y, z);
            renderer.aoBrightnessXZPP = block.getMixedBrightnessForBlock(renderer.blockAccess, x + 1, y, z);
            renderer.aoBrightnessYZNP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y - 1, z);
            renderer.aoBrightnessYZPP = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y + 1, z);

            renderer.aoLightValueScratchXYZNNP = renderer.aoLightValueScratchXZNP;
            renderer.aoBrightnessXYZNNP = renderer.aoBrightnessXZNP;
            renderer.aoLightValueScratchXYZNPP = renderer.aoLightValueScratchXZNP;
            renderer.aoBrightnessXYZNPP = renderer.aoBrightnessXZNP;
            renderer.aoLightValueScratchXYZPNP = renderer.aoLightValueScratchXZPP;
            renderer.aoBrightnessXYZPNP = renderer.aoBrightnessXZPP;
            renderer.aoLightValueScratchXYZPPP = renderer.aoLightValueScratchXZPP;
            renderer.aoBrightnessXYZPPP = renderer.aoBrightnessXZPP;

            if (renderer.renderMaxZ >= 1.0D) {
                --z;
            }

            i1 = l;

            if (renderer.renderMaxZ >= 1.0D || !renderer.blockAccess.getBlock(x, y, z + 1).isOpaqueCube()) {
                i1 = block.getMixedBrightnessForBlock(renderer.blockAccess, x, y, z + 1);
            }

            f7 = renderer.blockAccess.getBlock(x, y, z + 1).getAmbientOcclusionLightValue();
            f8 = (renderer.aoLightValueScratchXZNP + renderer.aoLightValueScratchXYZNPP
                    + f7
                    + renderer.aoLightValueScratchYZPP) / 4.0F;
            f9 = (f7 + renderer.aoLightValueScratchYZPP
                    + renderer.aoLightValueScratchXZPP
                    + renderer.aoLightValueScratchXYZPPP) / 4.0F;
            f10 = (renderer.aoLightValueScratchYZNP + f7
                    + renderer.aoLightValueScratchXYZPNP
                    + renderer.aoLightValueScratchXZPP) / 4.0F;
            f11 = (renderer.aoLightValueScratchXYZNNP + renderer.aoLightValueScratchXZNP
                    + renderer.aoLightValueScratchYZNP
                    + f7) / 4.0F;
            f3 = (float) ((double) f8 * renderer.renderMaxY * (1.0D - renderer.renderMinX)
                    + (double) f9 * renderer.renderMaxY * renderer.renderMinX
                    + (double) f10 * (1.0D - renderer.renderMaxY) * renderer.renderMinX
                    + (double) f11 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinX));
            f4 = (float) ((double) f8 * renderer.renderMinY * (1.0D - renderer.renderMinX)
                    + (double) f9 * renderer.renderMinY * renderer.renderMinX
                    + (double) f10 * (1.0D - renderer.renderMinY) * renderer.renderMinX
                    + (double) f11 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinX));
            f5 = (float) ((double) f8 * renderer.renderMinY * (1.0D - renderer.renderMaxX)
                    + (double) f9 * renderer.renderMinY * renderer.renderMaxX
                    + (double) f10 * (1.0D - renderer.renderMinY) * renderer.renderMaxX
                    + (double) f11 * (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxX));
            f6 = (float) ((double) f8 * renderer.renderMaxY * (1.0D - renderer.renderMaxX)
                    + (double) f9 * renderer.renderMaxY * renderer.renderMaxX
                    + (double) f10 * (1.0D - renderer.renderMaxY) * renderer.renderMaxX
                    + (double) f11 * (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxX));
            j1 = renderer.getAoBrightness(
                    renderer.aoBrightnessXZNP,
                    renderer.aoBrightnessXYZNPP,
                    renderer.aoBrightnessYZPP,
                    i1);
            k1 = renderer.getAoBrightness(
                    renderer.aoBrightnessYZPP,
                    renderer.aoBrightnessXZPP,
                    renderer.aoBrightnessXYZPPP,
                    i1);
            l1 = renderer.getAoBrightness(
                    renderer.aoBrightnessYZNP,
                    renderer.aoBrightnessXYZPNP,
                    renderer.aoBrightnessXZPP,
                    i1);
            i2 = renderer.getAoBrightness(
                    renderer.aoBrightnessXYZNNP,
                    renderer.aoBrightnessXZNP,
                    renderer.aoBrightnessYZNP,
                    i1);
            renderer.brightnessTopLeft = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    renderer.renderMaxY * (1.0D - renderer.renderMinX),
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMinX),
                    (1.0D - renderer.renderMaxY) * renderer.renderMinX,
                    renderer.renderMaxY * renderer.renderMinX);
            renderer.brightnessBottomLeft = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    renderer.renderMinY * (1.0D - renderer.renderMinX),
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMinX),
                    (1.0D - renderer.renderMinY) * renderer.renderMinX,
                    renderer.renderMinY * renderer.renderMinX);
            renderer.brightnessBottomRight = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    renderer.renderMinY * (1.0D - renderer.renderMaxX),
                    (1.0D - renderer.renderMinY) * (1.0D - renderer.renderMaxX),
                    (1.0D - renderer.renderMinY) * renderer.renderMaxX,
                    renderer.renderMinY * renderer.renderMaxX);
            renderer.brightnessTopRight = renderer.mixAoBrightness(
                    j1,
                    i2,
                    l1,
                    k1,
                    renderer.renderMaxY * (1.0D - renderer.renderMaxX),
                    (1.0D - renderer.renderMaxY) * (1.0D - renderer.renderMaxX),
                    (1.0D - renderer.renderMaxY) * renderer.renderMaxX,
                    renderer.renderMaxY * renderer.renderMaxX);

            renderer.colorRedTopLeft = renderer.colorRedBottomLeft = renderer.colorRedBottomRight = renderer.colorRedTopRight = red
                    * 0.8F;
            renderer.colorGreenTopLeft = renderer.colorGreenBottomLeft = renderer.colorGreenBottomRight = renderer.colorGreenTopRight = green
                    * 0.8F;
            renderer.colorBlueTopLeft = renderer.colorBlueBottomLeft = renderer.colorBlueBottomRight = renderer.colorBlueTopRight = blue
                    * 0.8F;

            renderer.colorRedTopLeft *= f3;
            renderer.colorGreenTopLeft *= f3;
            renderer.colorBlueTopLeft *= f3;
            renderer.colorRedBottomLeft *= f4;
            renderer.colorGreenBottomLeft *= f4;
            renderer.colorBlueBottomLeft *= f4;
            renderer.colorRedBottomRight *= f5;
            renderer.colorGreenBottomRight *= f5;
            renderer.colorBlueBottomRight *= f5;
            renderer.colorRedTopRight *= f6;
            renderer.colorGreenTopRight *= f6;
            renderer.colorBlueTopRight *= f6;
            renderer.renderFaceZPos(block, x, y, z, iicon);

            flag = true;
        }

        renderer.enableAO = false;
        return flag;
    }

}
