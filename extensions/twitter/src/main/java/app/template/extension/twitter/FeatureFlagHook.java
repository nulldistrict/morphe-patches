package app.template.extension.twitter;

import java.util.HashMap;
import java.util.Map;

public final class FeatureFlagHook {
    private static final Map<String, Boolean> OVERRIDES = new HashMap<>();

    static {
        // --- Ads ---
        OVERRIDES.put("android_x_lite_ssp_ads_enabled", false);
        OVERRIDES.put("android_x_lite_ssp_ads_evict_bound_ads_enabled", false);
        OVERRIDES.put("android_x_lite_ssp_ads_gsig_ad_unit_binding_enabled", false);
        OVERRIDES.put("android_x_lite_ssp_ads_immersive_media_click_enabled", false);
        OVERRIDES.put("android_x_lite_ssp_ads_diagnostics_enabled", false);
        OVERRIDES.put("android_x_lite_ncaafb_hub_ads_enabled", false);
        OVERRIDES.put("ssp_ads_debug_mock_ads_enabled", false);
        OVERRIDES.put("ssp_ads_google_dsp_client_context_enabled", false);
        OVERRIDES.put("video_promoted_logging_content_log_enabled", false);
        OVERRIDES.put("xlite_immersive_promoted_video_loop_enabled", false);
        OVERRIDES.put("grok_android_analyze_ads_enabled", false);

        // --- Paywall ---
        OVERRIDES.put("complat_app_open_paywall_bf_channel_enabled", false);
        OVERRIDES.put("complat_app_open_paywall_legacy_subscribers_enabled", false);
        OVERRIDES.put("paywall_enabled", false);

        // --- Grok upsells ---
        OVERRIDES.put("android_grok_bot_offer_paid_enabled", false);
        OVERRIDES.put("grok_android_credit_top_up_discount_upsells_enabled", false);
        OVERRIDES.put("grok_android_credit_top_up_native_checkout_enabled", false);
        OVERRIDES.put("grok_android_credit_top_up_web_checkout_enabled", false);
        OVERRIDES.put("grok_bot_black_friday_offer_enabled", false);
        OVERRIDES.put("grok_bot_usage_x_subscription_switch_enabled", false);
        OVERRIDES.put("grok_android_usage_limit_x_subscription_switch_enabled", false);
        OVERRIDES.put("grok_android_webview_usage_limit_x_subscription_switch_enabled", false);
        OVERRIDES.put("subscriptions_upsells_first_period_price_grok_bot_enabled", false);
        OVERRIDES.put("subscriptions_upsells_grok_offer_waterfall_enabled", false);
        OVERRIDES.put("subscriptions_upsells_offer_aware_grok_bot_enabled", false);
        OVERRIDES.put("subscriptions_upsells_offer_aware_grok_tab_enabled", false);

        // --- Grok buttons/features ---
        OVERRIDES.put("android_grok_replaces_view_count_enabled", false);
        OVERRIDES.put("grok_android_download_grok_cta_enabled", false);
        OVERRIDES.put("grok_android_native_experience_enabled", false);
        OVERRIDES.put("grok_android_imagine_cta_enabled", false);
        OVERRIDES.put("grok_android_imagine_cta_profile_enabled", false);
        OVERRIDES.put("grok_android_analyze_long_press_menu_enabled", false);
        OVERRIDES.put("grok_android_analyze_timelines_enabled", false);
        OVERRIDES.put("grok_bot_auto_send_prompt_enabled", false);

        // --- Sensitive content ---
        OVERRIDES.put("android_sensitive_content_web_settings_row_enabled", false);

        // --- Downloads ---
        OVERRIDES.put("background_downloads_enabled", true);
        OVERRIDES.put("subscriptions_watermarked_video_download_enabled", false);

        // --- Telemetry ---
        OVERRIDES.put("android.net.http.EnableTelemetry", false);
        OVERRIDES.put("app_logs_diagnostics_cached_enabled", false);
        OVERRIDES.put("android_scribe_immersive_back_dismiss_enabled", false);
        OVERRIDES.put("android_scribe_immersive_linger_segment_flush_enabled", false);
        OVERRIDES.put("android_scribe_immersive_top_show_enabled", false);
    }

    public static Boolean getOverride(String key) {
        return OVERRIDES.get(key);
    }
}
