package app.template.extension.twitter;

import java.util.HashMap;
import java.util.Map;

public final class FeatureFlagHook {
    private static final Map<String, Boolean> OVERRIDES = new HashMap<>();

    static {
        // Disable ads in X Lite SSP
        OVERRIDES.put("android_x_lite_ssp_ads_enabled", false);
        OVERRIDES.put("android_x_lite_ssp_ads_evict_bound_ads_enabled", false);
        OVERRIDES.put("android_x_lite_ssp_ads_gsig_ad_unit_binding_enabled", false);

        // Disable paywall
        OVERRIDES.put("complat_app_open_paywall_bf_channel_enabled", false);
        OVERRIDES.put("complat_app_open_paywall_legacy_subscribers_enabled", false);
        OVERRIDES.put("paywall_enabled", false);
    }

    public static Boolean getOverride(String key) {
        return OVERRIDES.get(key);
    }
}
