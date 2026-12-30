package twilightforest.world;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.world.WorldSavedData;
import net.minecraft.world.WorldServer;

public final class TFWorldgenVersion extends WorldSavedData {

    public static final int LEGACY = 0;
    public static final int CORRECTED_TERRAIN = 1;

    private static final String DATA_NAME = "TFWorldgenVersion";
    private static final String VERSION_KEY = "Version";

    private int version;

    public TFWorldgenVersion(String name) {
        super(name);
    }

    public static int getVersion(World world) {
        if (!(world instanceof WorldServer server)) {
            throw new IllegalArgumentException("Worldgen version requires a server world");
        }

        TFWorldgenVersion data = (TFWorldgenVersion) world.perWorldStorage.loadData(TFWorldgenVersion.class, DATA_NAME);

        if (data == null) {
            data = new TFWorldgenVersion(DATA_NAME);
            data.version = hasExistingChunks(server.getChunkSaveLocation()) ? LEGACY : CORRECTED_TERRAIN;

            world.perWorldStorage.setData(DATA_NAME, data);
            data.markDirty();
            world.perWorldStorage.saveAllData();
        }

        return data.version;
    }

    private static boolean hasExistingChunks(File dimensionDirectory) {
        Path regionDirectory = dimensionDirectory.toPath().resolve("region");

        if (Files.notExists(regionDirectory)) {
            return false;
        }

        try (DirectoryStream<Path> regions = Files.newDirectoryStream(regionDirectory, "r.*.*.{mca,palettized}")) {
            for (Path region : regions) {
                if (region.toString().endsWith(".palettized")) {
                    return true;
                }

                try (RandomAccessFile file = new RandomAccessFile(region.toFile(), "r")) {
                    for (int i = 0; i < 1024; i++) {
                        if (file.readInt() != 0) {
                            return true;
                        }
                    }
                }
            }
        } catch (IOException e) {
            throw new IllegalStateException("Unable to determine Twilight Forest worldgen version", e);
        }

        return false;
    }

    @Override
    public void readFromNBT(NBTTagCompound nbt) {
        version = nbt.getInteger(VERSION_KEY);
    }

    @Override
    public void writeToNBT(NBTTagCompound nbt) {
        nbt.setInteger(VERSION_KEY, version);
    }
}
