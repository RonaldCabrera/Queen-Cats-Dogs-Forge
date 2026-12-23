package net.pevori.queencats.config;

import com.electronwill.nightconfig.core.file.CommentedFileConfig;
import com.electronwill.nightconfig.core.io.WritingMode;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.ModConfigSpec.ConfigValue;
import org.apache.commons.lang3.tuple.Pair;

import java.io.File;

public class QueenCatsConfig {
    public static class Server {
        public final ConfigValue<Boolean> enable_humanoid_cat_sounds;
        public final ConfigValue<Boolean> enable_humanoid_dog_sounds;
        public final ConfigValue<Boolean> enable_humanoid_bunny_sounds;
        public final ConfigValue<Boolean> enable_humanoid_cow_sounds;
        public final ConfigValue<Boolean> enable_humanoid_sheep_sounds;

        public Server(ModConfigSpec.Builder builder) {
            builder.push("Humanoid Animal Sounds");
            this.enable_humanoid_cat_sounds = builder.translation("text.queencats.config.enable_humanoid_cat_sounds")
                    .define("Enable Humanoid Cat Sounds", true);
            this.enable_humanoid_dog_sounds = builder.translation("text.queencats.config.enable_humanoid_dog_sounds")
                    .define("Enable Humanoid Dog Sounds", true);
            this.enable_humanoid_bunny_sounds = builder.translation("text.queencats.config.enable_humanoid_bunny_sounds")
                    .define("Enable Humanoid Bunny Sounds", true);
            this.enable_humanoid_cow_sounds = builder.translation("text.queencats.config.enable_humanoid_cow_sounds")
                    .define("Enable Humanoid Cow Sounds", true);
            this.enable_humanoid_sheep_sounds = builder.translation("text.queencats.config.enable_humanoid_sheep_sounds")
                    .define("Enable Humanoid Sheep Sounds", true);
            builder.pop();
        }
    }

    public static final Server SERVER;
    public static final ModConfigSpec SERVER_SPEC;

    static {
        Pair<Server, ModConfigSpec> commonSpecPair = new ModConfigSpec.Builder().configure(Server::new);
        SERVER = commonSpecPair.getLeft();
        SERVER_SPEC = commonSpecPair.getRight();
    }
}