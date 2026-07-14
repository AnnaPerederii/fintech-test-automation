package framework;

import lombok.experimental.UtilityClass;
import org.aeonbits.owner.ConfigCache;

@UtilityClass
public class ConfigurationManager {

    public static Configuration getConfiguration() {
        return ConfigCache.getOrCreate(Configuration.class);
    }

}
