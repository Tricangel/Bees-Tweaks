package bee.tweaks.mixin;

import bee.tweaks.data.CustomWeatherData;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.*;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.saveddata.WeatherData;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.function.BooleanSupplier;

@Mixin(ServerLevel.class)
public abstract class EnderchestMixin {

	@Shadow
	@Final
	private MinecraftServer server;

	@Shadow
	public abstract WeatherData getWeatherData();

	@Inject(at = @At("TAIL"), method = "tick", cancellable = true)
	private void init(BooleanSupplier haveTime, CallbackInfo ci) {

		ServerLevel level = (ServerLevel) (Object) this;

		CustomWeatherData customWeatherData = CustomWeatherData.getSavedBlockData(level);

		WeatherData weatherData = this.getWeatherData();

		if (customWeatherData.isHeavyRain()) {
			//weatherData.setRainTime(customWeatherData.getHeavyRainTime());
			level.setRainLevel(45000000000f);
		}


	}

}