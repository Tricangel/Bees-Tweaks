package bee.tweaks.data;

import bee.tweaks.Tweaks;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.datafix.DataFixTypes;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.SavedDataType;

public class CustomWeatherData extends SavedData {
    private boolean heavyRain = false;
    private int heavyRainTime = 0;

    public CustomWeatherData() {

    }

    public CustomWeatherData(boolean heavyRain, int heavyRainTime) {
        this.heavyRain = heavyRain;
        this.heavyRainTime = heavyRainTime;
    }

    public static final Codec<CustomWeatherData> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.BOOL.fieldOf("heavy_rain").forGetter(CustomWeatherData::isHeavyRain),
            Codec.INT.fieldOf("heavy_rain_time").forGetter(CustomWeatherData::getHeavyRainTime)
    ).apply(instance, CustomWeatherData::new));

    public static final SavedDataType<CustomWeatherData> TYPE = new SavedDataType<>(Tweaks.id("custom_weather"), CustomWeatherData::new, CODEC, DataFixTypes.SAVED_DATA_WEATHER);

    public static CustomWeatherData getSavedBlockData(ServerLevel level) {

        if (level == null) {
            return new CustomWeatherData();
        }

        return level.getDataStorage().computeIfAbsent(TYPE);
    }

    public int getHeavyRainTime() {
        return heavyRainTime;
    }

    public boolean isHeavyRain() {
        return heavyRain;
    }

    public void setHeavyRain(boolean heavyRain) {
        this.heavyRain = heavyRain;
    }

    public void setHeavyRainTime(int heavyRainTime) {
        this.heavyRainTime = heavyRainTime;
    }



}
