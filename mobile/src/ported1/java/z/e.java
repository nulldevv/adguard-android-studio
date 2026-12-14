package z;

/** EventRefererPage.kt */
public enum e implements J3.k {
    EulaScreen("eula_screen"),
    AllowLocalVpn("allow_local_vpn"),
    HomeScreen("home_screen"),
    Background("background"),
    SellingScreen("selling_screen"),
    TrialExpiredScreen("trial_expired_screen"),
    LicenseExpiredScreen("license_expired_screen"),
    SettingsScreen("settings_screen"),
    LicenseSettingsScreen("license_settings_screen"),
    UpdatesScreen("updates_screen"),
    TuneAppAdBlockingScreen("tune_app_ad_blocking_screen"),
    TuneAppSocialMediaScreen("tune_app_social_media_screen"),
    TuneAppAnnoyanceBlockingScreen("tune_app_annoyance_blocking_screen"),
    TuneAppYoutubeAdBlockingScreen("tune_app_youtube_ad_blocking_screen"),
    TuneAppPrivacyProtectionScreen("tune_app_privacy_protection_screen"),
    TuneAppDangerousWebsitesBlockingScreen("tune_app_dangerous_websites_blocking_screen"),
    AppSettingsScreen("app_settings_screen"),
    PrivateBrowserSettingsScreen("private_browser_settings_screen"),
    StatisticsScreen("statistics_screen"),
    FilteringScreen("filtering_screen"),
    FiltersScreen("filters_screen"),
    SupportScreen("support_screen"),
    AboutScreen("about_screen"),
    ExtensionsScreen("extensions_screen"),
    VpnScreen("vpn_screen"),
    UpAdRunningDialog("up_ad_running_dialog"),
    AppManagementScreen("app_management_screen"),
    AllowAppUsageStatsAccessDialog("allow_app_usage_stats_access_dialog"),
    QuitDialog("quit_dialog"),
    ProtectionScreen("protection_screen"),
    AdBlockingProtectionScreen("ad_blocking_protection_screen"),
    LanguageSpecificAdBlockingScreen("language_specific_ad_blocking_screen"),
    WebsiteAllowListScreen("website_allow_list_screen"),
    AddWebsiteToAllowListDialog("add_website_to_allow_list_dialog"),
    UserRulesScreen("user_rules_screen"),
    AddUserRuleDialog("add_user_rule_dialog"),
    TrackingProtectionScreen("tracking_protection_screen"),
    AnnoyanceBlockingScreen("annoyance_blocking_screen"),
    DnsProtectionScreen("dns_protection_screen"),
    DnsFiltersScreen("dns_filters_screen"),
    AddDnsFilterDialog("add_dns_filter_dialog"),
    DnsServerScreen("dns_server_screen"),
    FirewallScreen("firewall_screen"),
    GlobalFirewallRulesScreen("global_firewall_rules_screen"),
    CustomFirewallRulesScreen("custom_firewall_rules_screen"),
    AddAppToCustomFirewallRulesDialog("add_app_to_custom_firewall_rules_dialog"),
    NotificationsFirewallScreen("notifications_firewall_screen"),
    QuickActionsFirewallScreen("quick_actions_firewall_screen"),
    BrowserSecurityScreen("browser_security_screen"),
    HowToBlockAdOnYoutubeScreen("how_to_block_ad_on_youtube_screen"),
    RequiredUsageStatsAccessToastNotification("required_usage_stats_access_toast_notification"),
    FullVersionRequiredToastNotification("full_version_required_toast_notification"),
    FullVersionRequiredForInAppBlockingToastNotification("full_version_required_for_inapp_blocking_toast_notification"),
    DoubleUpProtectionVpnDialog("double_up_protection_vpn_dialog"),
    ShieldsDoubledVpnDialog("shields_doubled_vpn_dialog"),
    WhyFilterHttpsTrafficScreen("why_filter_https_traffic_screen"),
    HttpsFilteringIsSafeScreen("https_filtering_is_safe_screen"),
    AdGuardCertificateScreen("adguard_certificate_screen"),
    InstallationInstructionsScreen("installation_instructions_screen"),
    HttpsFilteringIsActiveDialog("https_filtering_is_active_dialog"),
    YoutubePlayerScreen("youtube_player_screen"),
    YoutubePlayerFailedScreen("youtube_player_failed_screen"),
    PrivateBrowserOnboardingScreen("private_browser_onboarding_screen"),
    PrivateBrowserScreen("private_browser_screen"),
    PrivateBrowserClearDataScreen("private_browser_clear_data_screen"),
    ResetLicenseDialog("reset_license_dialog"),
    EnterActivationCodeDialog("enter_activation_code_dialog"),
    AlreadyPurchasedDialog("already_purchased_dialog"),
    FullVersionActivatedScreen("full_version_activated_screen"),
    TrialStartedScreen("trial_started_screen"),
    OtherActivityScreen("other_activity_screen"),
    AutomaticFiltersUpdate("automatic_filters_update"),
    AssistantEmpty("assistant_empty"),
    RunInBackground("run_in_background"),
    GeneralSettings("general_settings"),
    StayAlwaysProtectedStory("stay_always_protected_story"),
    UnlockAdvancedFeaturesStory("unlock_advanced_features_story"),
    MorePrivacyToolsStory("more_privacy_tools_story"),
    CrossPromoStoryModal("cross_promo_story_modal"),
    EnableNotificationsModal("enable_notifications_modal"),
    WatchVideosAdFreeStory("watch_videos_ad_free_story"),
    StatisticsAdsBlockedStory("statistics_ads_blocked_story"),
    StatisticsTrackersBlockedStory("statistics_trackers_blocked_story"),
    StatisticsSavedDataStory("statistics_saved_data_story"),
    PauseDurationModal("pause_duration_modal"),
    ProtectionStateNotification("protection_state_notification");

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final String title;

    e(String title) {
        this.title = title;
    }

    public static m7.a getEntries() {
        return z.e.$ENTRIES;
    }

    public String getTitle() {
        return this.title;
    }
}
