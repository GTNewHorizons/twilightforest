package twilightforest.structures.finalcastle;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.ChunkCoordinates;
import net.minecraft.world.World;
import net.minecraft.world.gen.structure.StructureBoundingBox;
import net.minecraft.world.gen.structure.StructureComponent;

import twilightforest.block.TFBlocks;
import twilightforest.structures.StructureTFComponent;

public class ComponentTFFinalCastleDamagedTower extends ComponentTFFinalCastleMazeTower13 {

    private static final String NBT_FIXED_DESTROY_AREAS = "fixedDestroyAreas";

    protected boolean fixedDestroyAreas;

    public ComponentTFFinalCastleDamagedTower() {}

    public ComponentTFFinalCastleDamagedTower(Random rand, int i, int x, int y, int z, int direction) {
        super(rand, i, x, y, z, 2, direction); // TODO: change rune type
        fixedDestroyAreas = true;
    }

    @Override
    protected void func_143012_a(NBTTagCompound nbt) {
        super.func_143012_a(nbt);
        nbt.setBoolean(NBT_FIXED_DESTROY_AREAS, fixedDestroyAreas);
    }

    @Override
    protected void func_143011_b(NBTTagCompound nbt) {
        super.func_143011_b(nbt);
        fixedDestroyAreas = nbt.getBoolean(NBT_FIXED_DESTROY_AREAS);
    }

    @Override
    public void buildComponent(StructureComponent parent, List<StructureComponent> list, Random rand) {
        if (parent != null && parent instanceof StructureTFComponent) {
            this.deco = ((StructureTFComponent) parent).deco;
        }

        // add foundation
        ComponentTFFinalCastleFoundation13 foundation = new ComponentTFFinalCastleFoundation13(rand, 0, this);
        list.add(foundation);
        foundation.buildComponent(this, list, rand);

        // add thorns
        ComponentTFFinalCastleFoundation13 thorns = new ComponentTFFinalCastleFoundation13Thorns(rand, 0, this);
        list.add(thorns);
        thorns.buildComponent(this, list, rand);

        // // add roof
        // StructureTFComponent roof = rand.nextBoolean() ? new Roof13Conical(rand, 4, this) : new
        // Roof13Crenellated(rand, 4, this);
        // list.add(roof);
        // roof.buildComponent(this, list, rand);

        // keep on building?
        this.buildNonCriticalTowers(parent, list, rand);
    }

    protected ComponentTFFinalCastleMazeTower13 makeNewDamagedTower(Random rand, int direction, ChunkCoordinates tc) {
        return new ComponentTFFinalCastleWreckedTower(
                rand,
                this.getComponentType() + 1,
                tc.posX,
                tc.posY,
                tc.posZ,
                direction);
    }

    @Override
    public boolean addComponentParts(World world, Random rand, StructureBoundingBox sbb) {
        super.addComponentParts(world, rand, sbb);
        Random decoRNG = new Random(
                world.getSeed() + (this.boundingBox.minX * 321534781) ^ (this.boundingBox.minZ * 756839));

        this.destroyTower(world, decoRNG, sbb);

        return true;
    }

    public void destroyTower(World world, Random rand, StructureBoundingBox sbb) {

        // each region is replaced when its destruction has passed the current layer
        ArrayList<DestroyArea> areas = makeInitialDestroyList(rand);

        boolean hitDeadRock = false;

        // go down from the top of the tower to the ground, taking out rectangular chunks
        // for (int y = this.boundingBox.maxY; y > this.boundingBox.minY; y--) {
        for (int y = this.boundingBox.maxY; !hitDeadRock && y > 64; y--) {
            for (int x = this.boundingBox.minX - 2; x <= this.boundingBox.maxX + 2; x++) {
                for (int z = this.boundingBox.minZ - 2; z <= this.boundingBox.maxZ + 2; z++) {
                    if (sbb.isVecInside(x, y, z)) {
                        if (world.getBlock(x, y, z) == TFBlocks.deadrock) {
                            hitDeadRock = true;
                        }
                        determineBlockDestroyed(world, areas, y, x, z);
                    }
                }
            }

            if (fixedDestroyAreas) {
                // descending indices prevent newly created areas from being processed twice
                for (int i = areas.size() - 1; i >= 0; i--) {
                    DestroyArea area = areas.get(i);
                    if (area == null || area.isEntirelyAbove(y)) {
                        areas.remove(i);
                        DestroyArea replacement = createDestroyArea(rand, y, areas);
                        if (replacement != null) {
                            areas.add(replacement);
                        }
                    }
                }
            } else {
                // preserve the original area selection and random sequence for saved towers
                DestroyArea removeArea = null;
                for (DestroyArea area : areas) {
                    if (area == null || area.isEntirelyAbove(y)) {
                        removeArea = area;
                    }
                }
                if (removeArea != null) {
                    areas.remove(removeArea);
                    areas.add(createDestroyArea(rand, y, areas));
                }
            }
        }
    }

    protected DestroyArea createDestroyArea(Random rand, int y, List<DestroyArea> areas) {
        return fixedDestroyAreas ? DestroyArea.createNonIntersecting(getBoundingBox(), rand, y, areas)
                : DestroyArea.createLegacyNonIntersecting(getBoundingBox(), rand, y, areas);
    }

    protected ArrayList<DestroyArea> makeInitialDestroyList(Random rand) {
        ArrayList<DestroyArea> areas = new ArrayList<>(3);
        for (int i = 0; i < 3; i++) {
            areas.add(createDestroyArea(rand, getBoundingBox().maxY - 1, areas));
        }
        return areas;
    }

    protected void determineBlockDestroyed(World world, ArrayList<DestroyArea> areas, int y, int x, int z) {
        for (DestroyArea dArea : areas) {
            if (dArea != null && dArea.isVecInside(x, y, z)) {
                world.setBlockToAir(x, y, z);
                return;
            }
        }
    }
}
