package bee.tweaks.mixin;

import bee.tweaks.data.CustomWeatherData;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.AtmosphericFogEnvironment;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.saveddata.WeatherData;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BooleanSupplier;

@Mixin(AtmosphericFogEnvironment.class)
public abstract class EnumMixin {

    @Inject(at = @At("TAIL"), method = "setupFog", cancellable = true)
    private void init(FogData fog, Camera camera, ClientLevel level, float renderDistance, DeltaTracker deltaTracker, CallbackInfo ci) {

        if (level.getBiome(camera.blockPosition()).value().getPrecipitationAt(camera.blockPosition(), level.getSeaLevel()).equals(Biome.Precipitation.HEAVY_RAIN)) {
            fog.environmentalStart = 3;
            fog.environmentalEnd = 8;

            fog.renderDistanceEnd = 12;


            fog.skyEnd = 8;
            fog.cloudEnd = 8;
        }


    }

}