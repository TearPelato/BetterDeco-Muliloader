package net.tearpelato.better_deco.platform;

import net.tearpelato.better_deco.Constants;
import net.tearpelato.better_deco.platform.services.IClientHelper;
import net.tearpelato.better_deco.platform.services.INetworkHelper;
import net.tearpelato.better_deco.platform.services.IPlatformHelper;
import net.tearpelato.better_deco.platform.services.IRecipeHelper;

import java.util.ServiceLoader;

public class Services {

    public static final IPlatformHelper PLATFORM = load(IPlatformHelper.class);
    public static final IClientHelper CLIENT = load(IClientHelper.class);
    public static final INetworkHelper NETWORK = load(INetworkHelper.class);
    public static final IRecipeHelper RECIPE = load(IRecipeHelper.class);

    public static <T> T load(Class<T> clazz) {
        final T loadedService = ServiceLoader.load(clazz).findFirst().orElseThrow(() -> new NullPointerException("Failed to load service for " + clazz.getName()));
        Constants.LOGGER.debug("Loaded {} for service {}", loadedService, clazz);
        return loadedService;
    }
}
