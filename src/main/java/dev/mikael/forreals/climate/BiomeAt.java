package dev.mikael.forreals.climate;

import net.minecraft.core.Holder;
//? if <26.4 {
/*import net.minecraft.core.QuartPos;
*///?}
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.biome.Biome;

/** Minecraft 26.4 stores a biome per block, where 26.3 stores one per 4x4x4 quart. */
public final class BiomeAt {
	private BiomeAt() {
	}

	public static Holder<Biome> block(final LevelReader level, final int x, final int y, final int z) {
		//? if >=26.4 {
		return level.getBiome(x, y, z);
		//?} else {
		/*return level.getNoiseBiome(QuartPos.fromBlock(x), QuartPos.fromBlock(y), QuartPos.fromBlock(z));
		*///?}
	}
}
