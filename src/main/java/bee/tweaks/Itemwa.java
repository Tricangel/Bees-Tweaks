package bee.tweaks;

import bee.tweaks.data.CustomWeatherData;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

import java.util.function.Function;

public class Itemwa extends net.minecraft.world.item.Item {
    public Itemwa(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {

        if (level instanceof ServerLevel serverLevel) {

            CustomWeatherData customWeatherData = CustomWeatherData.getSavedBlockData(serverLevel);




            if (player.isCrouching()) {
                customWeatherData.setHeavyRainTime(1000);
                customWeatherData.setHeavyRain(true);
            } else {
                player.sendOverlayMessage(Component.literal(String.valueOf(


                                serverLevel.getRainLevel(10)

                )));
            }




        }

        return InteractionResult.SUCCESS;
    }

    public static void init() {}

    public static final Item test = register("test", Itemwa::new, new Properties());


    public static <T extends Item> T register(String name, Function<Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key.
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Tweaks.id(name));

        // Create the item instance.
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item.
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

}
