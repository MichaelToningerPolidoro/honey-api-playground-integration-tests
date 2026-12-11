package com.honey.apiplayground.config.environment;

import static com.honey.apiplayground.config.environment.EnvironmentVariablesProvider.getEnv;
import static com.honey.apiplayground.constants.EnvironmentVariablesConstants.*;

public final class EnvironmentVariables {

    private static final String defaultBaseUrl = getEnv(API_BASE_URL) == null ? "http://localhost:8080" : getEnv(API_BASE_URL);
    private static final boolean isRequestBodyCacheEnabled = Boolean.parseBoolean(getEnv(CACHE_REQUEST_BODIES));
    private static final int getParallelScenariosCount = getEnv(PARALLEL_SCENARIOS_COUNT) == null ? 1 : Integer.parseInt(getEnv(PARALLEL_SCENARIOS_COUNT));

    private EnvironmentVariables() {
    }

    public static int getParallelScenariosCount() {
        return getParallelScenariosCount;
    }

    public static boolean isJsonBodyCacheEnabled() {
        return isRequestBodyCacheEnabled;
    }

    public static String getApiBaseUrl() {
        return defaultBaseUrl;
    }

}
