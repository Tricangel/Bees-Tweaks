package bee.tweaks.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.state.level.WeatherRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Random;

@Mixin(WeatherEffectRenderer.class)
public abstract class WeatherRenderermixin {


	@Shadow
	protected abstract WeatherEffectRenderer.ColumnInstance createRainColumnInstance(RandomSource random, int ticks, int x, int bottomY, int topY, int z, int lightCoords, float partialTicks);

	@Shadow
	protected abstract Biome.Precipitation getPrecipitationAt(Level level, BlockPos pos);

	@Inject(at = @At(value = "TAIL"), method = "extractRenderState")
	private void init(Level level, int ticks, float partialTicks, Vec3 cameraPos, WeatherRenderState renderState, CallbackInfo ci) {


		for (int i = 0; i < 2; i++) {
			renderState.radius = Minecraft.getInstance().options.weatherRadius().get();
			int cameraBlockX = Mth.floor(cameraPos.x);
			int cameraBlockY = Mth.floor(cameraPos.y);
			int cameraBlockZ = Mth.floor(cameraPos.z);
			BlockPos.MutableBlockPos mutablePos = new BlockPos.MutableBlockPos();
			RandomSource random = RandomSource.createThreadLocalInstance();

			for (int z = cameraBlockZ - renderState.radius; z <= cameraBlockZ + renderState.radius; z++) {
				for (int x = cameraBlockX - renderState.radius; x <= cameraBlockX + renderState.radius; x++) {
					Biome.Precipitation precipitation = this.getPrecipitationAt(level, mutablePos.set(x, cameraBlockY, z));
					int terrainHeight = level.getHeight(Heightmap.Types.MOTION_BLOCKING, x, z);
					int y0 = Math.max(cameraBlockY - renderState.radius, terrainHeight);
					int y1 = Math.max(cameraBlockY + renderState.radius, terrainHeight) + random.nextInt(0, 10);
					if (y1 - y0 != 0) {

						if (precipitation != Biome.Precipitation.NONE && precipitation.equals(Biome.Precipitation.HEAVY_RAIN)) {
							int seed = i * x * x * 3121 + x * 45238971 ^ z * z * 418711 + z * 13761;
							random.setSeed(seed);
							int lightSampleY = Math.max(cameraBlockY, terrainHeight);
							int lightCoords = LevelRenderer.getLightCoords(level, mutablePos.set(x, lightSampleY, z));
							renderState.rainColumns.add(this.createRainColumnInstance(random, ticks, x, y0, y1, z, lightCoords, partialTicks));
						}
					}
				}
			}
		}
	}

}