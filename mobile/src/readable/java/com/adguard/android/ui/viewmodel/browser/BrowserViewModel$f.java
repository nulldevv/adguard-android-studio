package com.adguard.android.ui.viewmodel.browser;

import com.adguard.android.storage.Theme;
import com.adguard.android.ui.viewmodel.browser.BrowserViewModel$e;
import z1.p;

/** BrowserViewModel.kt */
@kotlin.Metadata(
    k = 3,
    mv = {1, 9, 0},
    xi = 48
)
public final class BrowserViewModel$f {
    private BrowserViewModel$f() {}

    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] caseByOrdinal = new int[Theme.values().length];

        try {
            caseByOrdinal[Theme.Dark.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            caseByOrdinal[Theme.Light.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }

        try {
            caseByOrdinal[Theme.System.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError3) {
        }

        try {
            caseByOrdinal[Theme.SystemDynamic.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError4) {
        }

        a = caseByOrdinal;
        caseByOrdinal = new int[p.values().length];

        try {
            caseByOrdinal[p.BackgroundActivityCardShouldBeShown.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError5) {
        }

        try {
            caseByOrdinal[p.PrivateBrowserOnboardingShouldBeShown.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError6) {
        }

        try {
            caseByOrdinal[p.HiddenHomeCards.ordinal()] = 3;
        } catch (NoSuchFieldError noSuchFieldError7) {
        }

        try {
            caseByOrdinal[p.ApplicableHomeCardIds.ordinal()] = 4;
        } catch (NoSuchFieldError noSuchFieldError8) {
        }

        try {
            caseByOrdinal[p.ShownHomeStoryCards.ordinal()] = 5;
        } catch (NoSuchFieldError noSuchFieldError9) {
        }

        try {
            caseByOrdinal[p.LogLevel.ordinal()] = 6;
        } catch (NoSuchFieldError noSuchFieldError10) {
        }

        try {
            caseByOrdinal[p.WebmasterId.ordinal()] = 7;
        } catch (NoSuchFieldError noSuchFieldError11) {
        }

        try {
            caseByOrdinal[p.CouponId.ordinal()] = 8;
        } catch (NoSuchFieldError noSuchFieldError12) {
        }

        try {
            caseByOrdinal[p.PrivacyPolicy.ordinal()] = 9;
        } catch (NoSuchFieldError noSuchFieldError13) {
        }

        try {
            caseByOrdinal[p.AutomaticCrashReporting.ordinal()] = 10;
        } catch (NoSuchFieldError noSuchFieldError14) {
        }

        try {
            caseByOrdinal[p.TechnicalAndInteractionData.ordinal()] = 11;
        } catch (NoSuchFieldError noSuchFieldError15) {
        }

        try {
            caseByOrdinal[p.OnboardingFirstShown.ordinal()] = 12;
        } catch (NoSuchFieldError noSuchFieldError16) {
        }

        try {
            caseByOrdinal[p.OnboardingSecondShown.ordinal()] = 13;
        } catch (NoSuchFieldError noSuchFieldError17) {
        }

        try {
            caseByOrdinal[p.ProtectionHasBeenStartedOnce.ordinal()] = 14;
        } catch (NoSuchFieldError noSuchFieldError18) {
        }

        try {
            caseByOrdinal[p.UserEmail.ordinal()] = 15;
        } catch (NoSuchFieldError noSuchFieldError19) {
        }

        try {
            caseByOrdinal[p.AutoStart.ordinal()] = 16;
        } catch (NoSuchFieldError noSuchFieldError20) {
        }

        try {
            caseByOrdinal[p.LastTimeProtectionEnabled.ordinal()] = 17;
        } catch (NoSuchFieldError noSuchFieldError21) {
        }

        try {
            caseByOrdinal[p.HighContrastTheme.ordinal()] = 18;
        } catch (NoSuchFieldError noSuchFieldError22) {
        }

        try {
            caseByOrdinal[p.Theme.ordinal()] = 19;
        } catch (NoSuchFieldError noSuchFieldError23) {
        }

        try {
            caseByOrdinal[p.TVTheme.ordinal()] = 20;
        } catch (NoSuchFieldError noSuchFieldError24) {
        }

        try {
            caseByOrdinal[p.AutomationEnabled.ordinal()] = 21;
        } catch (NoSuchFieldError noSuchFieldError25) {
        }

        try {
            caseByOrdinal[p.AutomationPinCode.ordinal()] = 22;
        } catch (NoSuchFieldError noSuchFieldError26) {
        }

        try {
            caseByOrdinal[p.WatchdogPeriod.ordinal()] = 23;
        } catch (NoSuchFieldError noSuchFieldError27) {
        }

        try {
            caseByOrdinal[p.WatchdogEnabled.ordinal()] = 24;
        } catch (NoSuchFieldError noSuchFieldError28) {
        }

        try {
            caseByOrdinal[p.PostQuantumCryptographyEnabled.ordinal()] = 25;
        } catch (NoSuchFieldError noSuchFieldError29) {
        }

        try {
            caseByOrdinal[p.BatteryStatistics.ordinal()] = 26;
        } catch (NoSuchFieldError noSuchFieldError30) {
        }

        try {
            caseByOrdinal[p.PauseProtectionDuration.ordinal()] = 27;
        } catch (NoSuchFieldError noSuchFieldError31) {
        }

        try {
            caseByOrdinal[p.EnableSamsungPayDetection.ordinal()] = 28;
        } catch (NoSuchFieldError noSuchFieldError32) {
        }

        try {
            caseByOrdinal[p.ShownAppConflictNotifications.ordinal()] = 29;
        } catch (NoSuchFieldError noSuchFieldError33) {
        }

        try {
            caseByOrdinal[p.LanguageCode.ordinal()] = 30;
        } catch (NoSuchFieldError noSuchFieldError34) {
        }

        try {
            caseByOrdinal[p.WidgetAlpha.ordinal()] = 31;
        } catch (NoSuchFieldError noSuchFieldError35) {
        }

        try {
            caseByOrdinal[p.SelectedStatisticsDatePeriod.ordinal()] = 32;
        } catch (NoSuchFieldError noSuchFieldError36) {
        }

        try {
            caseByOrdinal[p.SelectedNetworkTypeForRequestsOnStatisticsScreen.ordinal()] = 33;
        } catch (NoSuchFieldError noSuchFieldError37) {
        }

        try {
            caseByOrdinal[p.SelectedStatisticsSortedByForApplications.ordinal()] = 34;
        } catch (NoSuchFieldError noSuchFieldError38) {
        }

        try {
            caseByOrdinal[p.SelectedStatisticsSortedByForCompanies.ordinal()] = 35;
        } catch (NoSuchFieldError noSuchFieldError39) {
        }

        try {
            caseByOrdinal[p.SelectedNetworkTypeForDataUsageOnStatisticsScreen.ordinal()] = 36;
        } catch (NoSuchFieldError noSuchFieldError40) {
        }

        try {
            caseByOrdinal[p.SelectedNetworkTypeForDnsOnStatisticsScreen.ordinal()] = 37;
        } catch (NoSuchFieldError noSuchFieldError41) {
        }

        try {
            caseByOrdinal[p.SelectedSortedByOnAllDomainsStatisticsScreen.ordinal()] = 38;
        } catch (NoSuchFieldError noSuchFieldError42) {
        }

        try {
            caseByOrdinal[p.SelectedSortedByOnAllSubdomainsStatisticsScreen.ordinal()] = 39;
        } catch (NoSuchFieldError noSuchFieldError43) {
        }

        try {
            caseByOrdinal[p.SelectedSortedByForDomainsOnCompanyStatisticsScreen.ordinal()] = 40;
        } catch (NoSuchFieldError noSuchFieldError44) {
        }

        try {
            caseByOrdinal[p.SelectedSortedByForApplicationsOnCompanyStatisticsScreen.ordinal()] = 41;
        } catch (NoSuchFieldError noSuchFieldError45) {
        }

        try {
            caseByOrdinal[p.SelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen.ordinal()] = 42;
        } catch (NoSuchFieldError noSuchFieldError46) {
        }

        try {
            caseByOrdinal[p.ForeverDismissedHttpsFilteringCard.ordinal()] = 43;
        } catch (NoSuchFieldError noSuchFieldError47) {
        }

        try {
            caseByOrdinal[p.IntegrationDialogWasShown.ordinal()] = 44;
        } catch (NoSuchFieldError noSuchFieldError48) {
        }

        try {
            caseByOrdinal[p.ExitDialogShouldBeShown.ordinal()] = 45;
        } catch (NoSuchFieldError noSuchFieldError49) {
        }

        try {
            caseByOrdinal[p.PromoNotification.ordinal()] = 46;
        } catch (NoSuchFieldError noSuchFieldError50) {
        }

        try {
            caseByOrdinal[p.LicenseExpirationNotification.ordinal()] = 47;
        } catch (NoSuchFieldError noSuchFieldError51) {
        }

        try {
            caseByOrdinal[p.TrialExpirationNotification.ordinal()] = 48;
        } catch (NoSuchFieldError noSuchFieldError52) {
        }

        try {
            caseByOrdinal[p.CallToBuyLicenseNotification.ordinal()] = 49;
        } catch (NoSuchFieldError noSuchFieldError53) {
        }

        try {
            caseByOrdinal[p.OutboundProxyAllowToFilterDnsRequests.ordinal()] = 50;
        } catch (NoSuchFieldError noSuchFieldError54) {
        }

        try {
            caseByOrdinal[p.AutoUpdatePeriod.ordinal()] = 51;
        } catch (NoSuchFieldError noSuchFieldError55) {
        }

        try {
            caseByOrdinal[p.AutoUpdateEnabled.ordinal()] = 52;
        } catch (NoSuchFieldError noSuchFieldError56) {
        }

        try {
            caseByOrdinal[p.UpdateNotificationShowsCount.ordinal()] = 53;
        } catch (NoSuchFieldError noSuchFieldError57) {
        }

        try {
            caseByOrdinal[p.UpdateViaWiFiOnly.ordinal()] = 54;
        } catch (NoSuchFieldError noSuchFieldError58) {
        }

        try {
            caseByOrdinal[p.UpdateChannel.ordinal()] = 55;
        } catch (NoSuchFieldError noSuchFieldError59) {
        }

        try {
            caseByOrdinal[p.DeveloperName.ordinal()] = 56;
        } catch (NoSuchFieldError noSuchFieldError60) {
        }

        try {
            caseByOrdinal[p.FilterRequestsTypes.ordinal()] = 57;
        } catch (NoSuchFieldError noSuchFieldError61) {
        }

        try {
            caseByOrdinal[p.FilterRequestsOrigins.ordinal()] = 58;
        } catch (NoSuchFieldError noSuchFieldError62) {
        }

        try {
            caseByOrdinal[p.FilterEventTypes.ordinal()] = 59;
        } catch (NoSuchFieldError noSuchFieldError63) {
        }

        try {
            caseByOrdinal[p.FilterResourceTypes.ordinal()] = 60;
        } catch (NoSuchFieldError noSuchFieldError64) {
        }

        try {
            caseByOrdinal[p.FilterApps.ordinal()] = 61;
        } catch (NoSuchFieldError noSuchFieldError65) {
        }

        try {
            caseByOrdinal[p.FilterCompanies.ordinal()] = 62;
        } catch (NoSuchFieldError noSuchFieldError66) {
        }

        try {
            caseByOrdinal[p.ShowUniqueUrlsOnly.ordinal()] = 63;
        } catch (NoSuchFieldError noSuchFieldError67) {
        }

        try {
            caseByOrdinal[p.BrowsingSecurityRecommendedUpdateTime.ordinal()] = 64;
        } catch (NoSuchFieldError noSuchFieldError68) {
        }

        try {
            caseByOrdinal[p.CRLiteRecommendedUpdateTime.ordinal()] = 65;
        } catch (NoSuchFieldError noSuchFieldError69) {
        }

        try {
            caseByOrdinal[p.PreferredServersByUser.ordinal()] = 66;
        } catch (NoSuchFieldError noSuchFieldError70) {
        }

        try {
            caseByOrdinal[p.IntegrationEnabled.ordinal()] = 67;
        } catch (NoSuchFieldError noSuchFieldError71) {
        }

        try {
            caseByOrdinal[p.RemovedHtmlLogEnabled.ordinal()] = 68;
        } catch (NoSuchFieldError noSuchFieldError72) {
        }

        try {
            caseByOrdinal[p.ScriptletsDebuggingEnabled.ordinal()] = 69;
        } catch (NoSuchFieldError noSuchFieldError73) {
        }

        try {
            caseByOrdinal[p.WhatsNewDialogShownLastVersion.ordinal()] = 70;
        } catch (NoSuchFieldError noSuchFieldError74) {
        }

        try {
            caseByOrdinal[p.EnableUpstreamsValidation.ordinal()] = 71;
        } catch (NoSuchFieldError noSuchFieldError75) {
        }

        try {
            caseByOrdinal[p.ProcessedFiltersUpdatesProblemsSnacks.ordinal()] = 72;
        } catch (NoSuchFieldError noSuchFieldError76) {
        }

        try {
            caseByOrdinal[p.ShowDeveloperToolsOnHomeScreen.ordinal()] = 73;
        } catch (NoSuchFieldError noSuchFieldError77) {
        }

        try {
            caseByOrdinal[p.DisableYoutubePlayer.ordinal()] = 74;
        } catch (NoSuchFieldError noSuchFieldError78) {
        }

        try {
            caseByOrdinal[p.AnnoyanceFilterIdsWithConsentApproved.ordinal()] = 75;
        } catch (NoSuchFieldError noSuchFieldError79) {
        }

        try {
            caseByOrdinal[p.SynchronizationLastTime.ordinal()] = 76;
        } catch (NoSuchFieldError noSuchFieldError80) {
        }

        try {
            caseByOrdinal[p.LocalizationUpdateCounter.ordinal()] = 77;
        } catch (NoSuchFieldError noSuchFieldError81) {
        }

        try {
            caseByOrdinal[p.DnsLocalizationUpdateCounter.ordinal()] = 78;
        } catch (NoSuchFieldError noSuchFieldError82) {
        }

        try {
            caseByOrdinal[p.BrowserDefaultDialogWasShown.ordinal()] = 79;
        } catch (NoSuchFieldError noSuchFieldError83) {
        }

        try {
            caseByOrdinal[p.SearchSuggestionsEnabled.ordinal()] = 80;
        } catch (NoSuchFieldError noSuchFieldError84) {
        }

        try {
            caseByOrdinal[p.EnabledSearchSuggestionsDialogWasShown.ordinal()] = 81;
        } catch (NoSuchFieldError noSuchFieldError85) {
        }

        try {
            caseByOrdinal[p.CreateShortcutDialogWasShown.ordinal()] = 82;
        } catch (NoSuchFieldError noSuchFieldError86) {
        }

        try {
            caseByOrdinal[p.CountOfOpeningPrivateBrowser.ordinal()] = 83;
        } catch (NoSuchFieldError noSuchFieldError87) {
        }

        try {
            caseByOrdinal[p.CanShowCreateShortcutXiaomiDialog.ordinal()] = 84;
        } catch (NoSuchFieldError noSuchFieldError88) {
        }

        try {
            caseByOrdinal[p.VpnRevocationRecoveryDelay.ordinal()] = 85;
        } catch (NoSuchFieldError noSuchFieldError89) {
        }

        try {
            caseByOrdinal[p.VpnRevocationRecoveryRescheduleDelay.ordinal()] = 86;
        } catch (NoSuchFieldError noSuchFieldError90) {
        }

        try {
            caseByOrdinal[p.FirewallEnabled.ordinal()] = 87;
        } catch (NoSuchFieldError noSuchFieldError91) {
        }

        try {
            caseByOrdinal[p.FirewallGlobalRuleEnabled.ordinal()] = 88;
        } catch (NoSuchFieldError noSuchFieldError92) {
        }

        try {
            caseByOrdinal[p.FirewallCustomRulesEnabled.ordinal()] = 89;
        } catch (NoSuchFieldError noSuchFieldError93) {
        }

        try {
            caseByOrdinal[p.FirewallGlobalRule.ordinal()] = 90;
        } catch (NoSuchFieldError noSuchFieldError94) {
        }

        try {
            caseByOrdinal[p.FirewallNotificationsEnabled.ordinal()] = 91;
        } catch (NoSuchFieldError noSuchFieldError95) {
        }

        try {
            caseByOrdinal[p.FirewallCustomRules.ordinal()] = 92;
        } catch (NoSuchFieldError noSuchFieldError96) {
        }

        try {
            caseByOrdinal[p.FirewallNotificationRules.ordinal()] = 93;
        } catch (NoSuchFieldError noSuchFieldError97) {
        }

        try {
            caseByOrdinal[p.ReconfigureAutoProxyOnNetworkChange.ordinal()] = 94;
        } catch (NoSuchFieldError noSuchFieldError98) {
        }

        try {
            caseByOrdinal[p.ShowToastAfterProtectionRestart.ordinal()] = 95;
        } catch (NoSuchFieldError noSuchFieldError99) {
        }

        try {
            caseByOrdinal[p.ProxyPort.ordinal()] = 96;
        } catch (NoSuchFieldError noSuchFieldError100) {
        }

        try {
            caseByOrdinal[p.RoutingMode.ordinal()] = 97;
        } catch (NoSuchFieldError noSuchFieldError101) {
        }

        try {
            caseByOrdinal[p.WritePcap.ordinal()] = 98;
        } catch (NoSuchFieldError noSuchFieldError102) {
        }

        try {
            caseByOrdinal[p.FilteringPermissionsList.ordinal()] = 99;
        } catch (NoSuchFieldError noSuchFieldError103) {
        }

        try {
            caseByOrdinal[p.CertKeyPairInPem.ordinal()] = 100;
        } catch (NoSuchFieldError noSuchFieldError104) {
        }

        try {
            caseByOrdinal[p.SecondaryCertKeyPairInPem.ordinal()] = 101;
        } catch (NoSuchFieldError noSuchFieldError105) {
        }

        try {
            caseByOrdinal[p.FilterWithEvCertificate.ordinal()] = 102;
        } catch (NoSuchFieldError noSuchFieldError106) {
        }

        try {
            caseByOrdinal[p.HttpsFilteringMode.ordinal()] = 103;
        } catch (NoSuchFieldError noSuchFieldError107) {
        }

        try {
            caseByOrdinal[p.HttpsAllowlistEnabled.ordinal()] = 104;
        } catch (NoSuchFieldError noSuchFieldError108) {
        }

        try {
            caseByOrdinal[p.HttpsBlocklistEnabled.ordinal()] = 105;
        } catch (NoSuchFieldError noSuchFieldError109) {
        }

        try {
            caseByOrdinal[p.HttpsAllowList.ordinal()] = 106;
        } catch (NoSuchFieldError noSuchFieldError110) {
        }

        try {
            caseByOrdinal[p.HttpsBlockList.ordinal()] = 107;
        } catch (NoSuchFieldError noSuchFieldError111) {
        }

        try {
            caseByOrdinal[p.DisabledHttpsBlocklistRules.ordinal()] = 108;
        } catch (NoSuchFieldError noSuchFieldError112) {
        }

        try {
            caseByOrdinal[p.ExcludedSubdomainsHttpsAllowlistRules.ordinal()] = 109;
        } catch (NoSuchFieldError noSuchFieldError113) {
        }

        try {
            caseByOrdinal[p.ExcludedSubdomainsHttpsBlocklistRules.ordinal()] = 110;
        } catch (NoSuchFieldError noSuchFieldError114) {
        }

        try {
            caseByOrdinal[p.DeletedHttpsAllowlistDefaultRules.ordinal()] = 111;
        } catch (NoSuchFieldError noSuchFieldError115) {
        }

        try {
            caseByOrdinal[p.DisabledHttpsAllowlistDefaultRules.ordinal()] = 112;
        } catch (NoSuchFieldError noSuchFieldError116) {
        }

        try {
            caseByOrdinal[p.HttpsAllowlistCustomRules.ordinal()] = 113;
        } catch (NoSuchFieldError noSuchFieldError117) {
        }

        try {
            caseByOrdinal[p.DisabledHttpsAllowlistCustomRules.ordinal()] = 114;
        } catch (NoSuchFieldError noSuchFieldError118) {
        }

        try {
            caseByOrdinal[p.PortRanges.ordinal()] = 115;
        } catch (NoSuchFieldError noSuchFieldError119) {
        }

        try {
            caseByOrdinal[p.ExcludedPackagesAndUids.ordinal()] = 116;
        } catch (NoSuchFieldError noSuchFieldError120) {
        }

        try {
            caseByOrdinal[p.QuicBypassPackages.ordinal()] = 117;
        } catch (NoSuchFieldError noSuchFieldError121) {
        }

        try {
            caseByOrdinal[p.Mtu.ordinal()] = 118;
        } catch (NoSuchFieldError noSuchFieldError122) {
        }

        try {
            caseByOrdinal[p.IPv4Address.ordinal()] = 119;
        } catch (NoSuchFieldError noSuchFieldError123) {
        }

        try {
            caseByOrdinal[p.ExcludedIPv4Routes.ordinal()] = 120;
        } catch (NoSuchFieldError noSuchFieldError124) {
        }

        try {
            caseByOrdinal[p.IncludeGateway.ordinal()] = 121;
        } catch (NoSuchFieldError noSuchFieldError125) {
        }

        try {
            caseByOrdinal[p.ForceIPv4DefaultRoute.ordinal()] = 122;
        } catch (NoSuchFieldError noSuchFieldError126) {
        }

        try {
            caseByOrdinal[p.ForceIPv4ComplexRoute.ordinal()] = 123;
        } catch (NoSuchFieldError noSuchFieldError127) {
        }

        try {
            caseByOrdinal[p.IPv6Address.ordinal()] = 124;
        } catch (NoSuchFieldError noSuchFieldError128) {
        }

        try {
            caseByOrdinal[p.IPv6FilteringEnabled.ordinal()] = 125;
        } catch (NoSuchFieldError noSuchFieldError129) {
        }

        try {
            caseByOrdinal[p.ExcludedIPv6Routes.ordinal()] = 126;
        } catch (NoSuchFieldError noSuchFieldError130) {
        }

        try {
            caseByOrdinal[p.TcpKeepAliveProbes.ordinal()] = 127;
        } catch (NoSuchFieldError noSuchFieldError131) {
        }

        try {
            caseByOrdinal[p.TcpKeepAliveIdleTimeSeconds.ordinal()] = 128;
        } catch (NoSuchFieldError noSuchFieldError132) {
        }

        try {
            caseByOrdinal[p.TcpKeepAliveTimeoutSeconds.ordinal()] = 129;
        } catch (NoSuchFieldError noSuchFieldError133) {
        }

        try {
            caseByOrdinal[p.DnsEnabled.ordinal()] = 130;
        } catch (NoSuchFieldError noSuchFieldError134) {
        }

        try {
            caseByOrdinal[p.DnsFilteringEnabled.ordinal()] = 131;
        } catch (NoSuchFieldError noSuchFieldError135) {
        }

        try {
            caseByOrdinal[p.SelectedDnsServerId.ordinal()] = 132;
        } catch (NoSuchFieldError noSuchFieldError136) {
        }

        try {
            caseByOrdinal[p.CustomDnsServers.ordinal()] = 133;
        } catch (NoSuchFieldError noSuchFieldError137) {
        }

        try {
            caseByOrdinal[p.DnsFallbackUpstreamsType.ordinal()] = 134;
        } catch (NoSuchFieldError noSuchFieldError138) {
        }

        try {
            caseByOrdinal[p.DnsFallbackUpstreams.ordinal()] = 135;
        } catch (NoSuchFieldError noSuchFieldError139) {
        }

        try {
            caseByOrdinal[p.DnsBootstrapUpstreamsType.ordinal()] = 136;
        } catch (NoSuchFieldError noSuchFieldError140) {
        }

        try {
            caseByOrdinal[p.DnsBootstrapUpstreams.ordinal()] = 137;
        } catch (NoSuchFieldError noSuchFieldError141) {
        }

        try {
            caseByOrdinal[p.DnsFallbackDomains.ordinal()] = 138;
        } catch (NoSuchFieldError noSuchFieldError142) {
        }

        try {
            caseByOrdinal[p.FilterSecureDnsEnabled.ordinal()] = 139;
        } catch (NoSuchFieldError noSuchFieldError143) {
        }

        try {
            caseByOrdinal[p.FilterSecureDnsType.ordinal()] = 140;
        } catch (NoSuchFieldError noSuchFieldError144) {
        }

        try {
            caseByOrdinal[p.EnableECH.ordinal()] = 141;
        } catch (NoSuchFieldError noSuchFieldError145) {
        }

        try {
            caseByOrdinal[p.Http3FilteringEnabled.ordinal()] = 142;
        } catch (NoSuchFieldError noSuchFieldError146) {
        }

        try {
            caseByOrdinal[p.EnableOSCP.ordinal()] = 143;
        } catch (NoSuchFieldError noSuchFieldError147) {
        }

        try {
            caseByOrdinal[p.DnsDetectSearchDomains.ordinal()] = 144;
        } catch (NoSuchFieldError noSuchFieldError148) {
        }

        try {
            caseByOrdinal[p.DnsAdBlockingRulesBlockingType.ordinal()] = 145;
        } catch (NoSuchFieldError noSuchFieldError149) {
        }

        try {
            caseByOrdinal[p.DnsHostsRulesBlockingType.ordinal()] = 146;
        } catch (NoSuchFieldError noSuchFieldError150) {
        }

        try {
            caseByOrdinal[p.DnsRequestTimeout.ordinal()] = 147;
        } catch (NoSuchFieldError noSuchFieldError151) {
        }

        try {
            caseByOrdinal[p.DnsFiltersList.ordinal()] = 148;
        } catch (NoSuchFieldError noSuchFieldError152) {
        }

        try {
            caseByOrdinal[p.DnsFiltersMeta.ordinal()] = 149;
        } catch (NoSuchFieldError noSuchFieldError153) {
        }

        try {
            caseByOrdinal[p.DnsUserFilterEnabled.ordinal()] = 150;
        } catch (NoSuchFieldError noSuchFieldError154) {
        }

        try {
            caseByOrdinal[p.DnsUserRules.ordinal()] = 151;
        } catch (NoSuchFieldError noSuchFieldError155) {
        }

        try {
            caseByOrdinal[p.DnsBlockedResponseTtlSecs.ordinal()] = 152;
        } catch (NoSuchFieldError noSuchFieldError156) {
        }

        try {
            caseByOrdinal[p.DnsCustomBlockingIpv4.ordinal()] = 153;
        } catch (NoSuchFieldError noSuchFieldError157) {
        }

        try {
            caseByOrdinal[p.DnsCustomBlockingIpv6.ordinal()] = 154;
        } catch (NoSuchFieldError noSuchFieldError158) {
        }

        try {
            caseByOrdinal[p.DnsCacheSize.ordinal()] = 155;
        } catch (NoSuchFieldError noSuchFieldError159) {
        }

        try {
            caseByOrdinal[p.DnsBlockEch.ordinal()] = 156;
        } catch (NoSuchFieldError noSuchFieldError160) {
        }

        try {
            caseByOrdinal[p.DnsOutboundProxyAutomaticUpstreams.ordinal()] = 157;
        } catch (NoSuchFieldError noSuchFieldError161) {
        }

        try {
            caseByOrdinal[p.TryHttp3ForDoH.ordinal()] = 158;
        } catch (NoSuchFieldError noSuchFieldError162) {
        }

        try {
            caseByOrdinal[p.EnableServfailOnUpstreamsFailure.ordinal()] = 159;
        } catch (NoSuchFieldError noSuchFieldError163) {
        }

        try {
            caseByOrdinal[p.EnableFallbackForNonFallbackDomains.ordinal()] = 160;
        } catch (NoSuchFieldError noSuchFieldError164) {
        }

        try {
            caseByOrdinal[p.DisabledDnsUserRules.ordinal()] = 161;
        } catch (NoSuchFieldError noSuchFieldError165) {
        }

        try {
            caseByOrdinal[p.OutboundProxyPermissionsList.ordinal()] = 162;
        } catch (NoSuchFieldError noSuchFieldError166) {
        }

        try {
            caseByOrdinal[p.SearchEngine.ordinal()] = 163;
        } catch (NoSuchFieldError noSuchFieldError167) {
        }

        try {
            caseByOrdinal[p.DisableIntegration.ordinal()] = 164;
        } catch (NoSuchFieldError noSuchFieldError168) {
        }

        try {
            caseByOrdinal[p.EventsSyntheticId.ordinal()] = 165;
        } catch (NoSuchFieldError noSuchFieldError169) {
        }

        try {
            caseByOrdinal[p.DeviceFallbackId.ordinal()] = 166;
        } catch (NoSuchFieldError noSuchFieldError170) {
        }

        try {
            caseByOrdinal[p.FirstOpenTimeInMs.ordinal()] = 167;
        } catch (NoSuchFieldError noSuchFieldError171) {
        }

        try {
            caseByOrdinal[p.CustomTelemetryUrl.ordinal()] = 168;
        } catch (NoSuchFieldError noSuchFieldError172) {
        }

        try {
            caseByOrdinal[p.MigrationOutcomeSucceeded.ordinal()] = 169;
        } catch (NoSuchFieldError noSuchFieldError173) {
        }

        try {
            caseByOrdinal[p.NotificationsDialogShouldBeShown.ordinal()] = 170;
        } catch (NoSuchFieldError noSuchFieldError174) {
        }

        try {
            caseByOrdinal[p.SimplifiedUiMode.ordinal()] = 171;
        } catch (NoSuchFieldError noSuchFieldError175) {
        }

        try {
            caseByOrdinal[p.DisableSecurityRelatedFeatures.ordinal()] = 172;
        } catch (NoSuchFieldError noSuchFieldError176) {
        }

        try {
            caseByOrdinal[p.DisablePauseProtection.ordinal()] = 173;
        } catch (NoSuchFieldError noSuchFieldError177) {
        }

        try {
            caseByOrdinal[p.UpdateBadgeActive.ordinal()] = 174;
        } catch (NoSuchFieldError noSuchFieldError178) {
        }

        try {
            caseByOrdinal[p.LanguageAgreedWithSystem.ordinal()] = 175;
        } catch (NoSuchFieldError noSuchFieldError179) {
        }

        try {
            caseByOrdinal[p.DnsUseSystemDnsResolverForAutomaticDns.ordinal()] = 176;
        } catch (NoSuchFieldError noSuchFieldError180) {
        }

        try {
            caseByOrdinal[p.LastSeenUpdateVersion.ordinal()] = 177;
        } catch (NoSuchFieldError noSuchFieldError181) {
        }

        try {
            caseByOrdinal[p.PlusCachedState.ordinal()] = 178;
        } catch (NoSuchFieldError noSuchFieldError182) {
        }

        try {
            caseByOrdinal[p.FilteringQuality.ordinal()] = 179;
        } catch (NoSuchFieldError noSuchFieldError183) {
        }

        try {
            caseByOrdinal[p.FiltersList.ordinal()] = 180;
        } catch (NoSuchFieldError noSuchFieldError184) {
        }

        try {
            caseByOrdinal[p.FiltersMeta.ordinal()] = 181;
        } catch (NoSuchFieldError noSuchFieldError185) {
        }

        try {
            caseByOrdinal[p.UserFilterEnabled.ordinal()] = 182;
        } catch (NoSuchFieldError noSuchFieldError186) {
        }

        try {
            caseByOrdinal[p.AllUserFilterRules.ordinal()] = 183;
        } catch (NoSuchFieldError noSuchFieldError187) {
        }

        try {
            caseByOrdinal[p.DisabledUserFilterRules.ordinal()] = 184;
        } catch (NoSuchFieldError noSuchFieldError188) {
        }

        try {
            caseByOrdinal[p.AllowListEnabled.ordinal()] = 185;
        } catch (NoSuchFieldError noSuchFieldError189) {
        }

        try {
            caseByOrdinal[p.AllAllowListRules.ordinal()] = 186;
        } catch (NoSuchFieldError noSuchFieldError190) {
        }

        try {
            caseByOrdinal[p.DisabledAllowListRules.ordinal()] = 187;
        } catch (NoSuchFieldError noSuchFieldError191) {
        }

        try {
            caseByOrdinal[p.AdBlockingEnabled.ordinal()] = 188;
        } catch (NoSuchFieldError noSuchFieldError192) {
        }

        try {
            caseByOrdinal[p.AnnoyancesEnabled.ordinal()] = 189;
        } catch (NoSuchFieldError noSuchFieldError193) {
        }

        try {
            caseByOrdinal[p.BrowsingSecurityEnabled.ordinal()] = 190;
        } catch (NoSuchFieldError noSuchFieldError194) {
        }

        try {
            caseByOrdinal[p.LanguageSpecificAdBlockingEnabled.ordinal()] = 191;
        } catch (NoSuchFieldError noSuchFieldError195) {
        }

        try {
            caseByOrdinal[p.StealthModeEnabled.ordinal()] = 192;
        } catch (NoSuchFieldError noSuchFieldError196) {
        }

        try {
            caseByOrdinal[p.SelfDestructingFirstPartyCookie.ordinal()] = 193;
        } catch (NoSuchFieldError noSuchFieldError197) {
        }

        try {
            caseByOrdinal[p.FirstPartyCookieValue.ordinal()] = 194;
        } catch (NoSuchFieldError noSuchFieldError198) {
        }

        try {
            caseByOrdinal[p.SelfDestructingThirdPartyCookie.ordinal()] = 195;
        } catch (NoSuchFieldError noSuchFieldError199) {
        }

        try {
            caseByOrdinal[p.ThirdPartyCookieValue.ordinal()] = 196;
        } catch (NoSuchFieldError noSuchFieldError200) {
        }

        try {
            caseByOrdinal[p.HideUserAgent.ordinal()] = 197;
        } catch (NoSuchFieldError noSuchFieldError201) {
        }

        try {
            caseByOrdinal[p.CustomUserAgent.ordinal()] = 198;
        } catch (NoSuchFieldError noSuchFieldError202) {
        }

        try {
            caseByOrdinal[p.HideIpAddress.ordinal()] = 199;
        } catch (NoSuchFieldError noSuchFieldError203) {
        }

        try {
            caseByOrdinal[p.CustomIpAddress.ordinal()] = 200;
        } catch (NoSuchFieldError noSuchFieldError204) {
        }

        try {
            caseByOrdinal[p.HideRefererFromThirdParties.ordinal()] = 201;
        } catch (NoSuchFieldError noSuchFieldError205) {
        }

        try {
            caseByOrdinal[p.CustomReferer.ordinal()] = 202;
        } catch (NoSuchFieldError noSuchFieldError206) {
        }

        try {
            caseByOrdinal[p.BlockLocation.ordinal()] = 203;
        } catch (NoSuchFieldError noSuchFieldError207) {
        }

        try {
            caseByOrdinal[p.BlockPushApi.ordinal()] = 204;
        } catch (NoSuchFieldError noSuchFieldError208) {
        }

        try {
            caseByOrdinal[p.BlockWebRtc.ordinal()] = 205;
        } catch (NoSuchFieldError noSuchFieldError209) {
        }

        try {
            caseByOrdinal[p.DisableThirdPartyRequestsAuthorization.ordinal()] = 206;
        } catch (NoSuchFieldError noSuchFieldError210) {
        }

        try {
            caseByOrdinal[p.DisableCacheForThirdPartyRequests.ordinal()] = 207;
        } catch (NoSuchFieldError noSuchFieldError211) {
        }

        try {
            caseByOrdinal[p.RemoveXClientDataHeader.ordinal()] = 208;
        } catch (NoSuchFieldError noSuchFieldError212) {
        }

        try {
            caseByOrdinal[p.ProtectFromDpi.ordinal()] = 209;
        } catch (NoSuchFieldError noSuchFieldError213) {
        }

        try {
            caseByOrdinal[p.ClientHelloSplitFragmentEnabled.ordinal()] = 210;
        } catch (NoSuchFieldError noSuchFieldError214) {
        }

        try {
            caseByOrdinal[p.ClientHelloSplitFragmentSize.ordinal()] = 211;
        } catch (NoSuchFieldError noSuchFieldError215) {
        }

        try {
            caseByOrdinal[p.ClientHelloSplitStrategy.ordinal()] = 212;
        } catch (NoSuchFieldError noSuchFieldError216) {
        }

        try {
            caseByOrdinal[p.HttpSplitFragmentEnabled.ordinal()] = 213;
        } catch (NoSuchFieldError noSuchFieldError217) {
        }

        try {
            caseByOrdinal[p.HttpSplitFragmentSize.ordinal()] = 214;
        } catch (NoSuchFieldError noSuchFieldError218) {
        }

        try {
            caseByOrdinal[p.SplitDelayMs.ordinal()] = 215;
        } catch (NoSuchFieldError noSuchFieldError219) {
        }

        try {
            caseByOrdinal[p.HttpSpaceJuggling.ordinal()] = 216;
        } catch (NoSuchFieldError noSuchFieldError220) {
        }

        try {
            caseByOrdinal[p.IncreaseFirstPacketSize.ordinal()] = 217;
        } catch (NoSuchFieldError noSuchFieldError221) {
        }

        try {
            caseByOrdinal[p.SendDoNotTrackSignals.ordinal()] = 218;
        } catch (NoSuchFieldError noSuchFieldError222) {
        }

        try {
            caseByOrdinal[p.HideSearchQuery.ordinal()] = 219;
        } catch (NoSuchFieldError noSuchFieldError223) {
        }

        try {
            caseByOrdinal[p.HttpsFilteringEnabled.ordinal()] = 220;
        } catch (NoSuchFieldError noSuchFieldError224) {
        }

        try {
            caseByOrdinal[p.WriteHAR.ordinal()] = 221;
        } catch (NoSuchFieldError noSuchFieldError225) {
        }

        try {
            caseByOrdinal[p.OutboundProxyEnabled.ordinal()] = 222;
        } catch (NoSuchFieldError noSuchFieldError226) {
        }

        try {
            caseByOrdinal[p.Proxies.ordinal()] = 223;
        } catch (NoSuchFieldError noSuchFieldError227) {
        }

        try {
            caseByOrdinal[p.SelectedProxyId.ordinal()] = 224;
        } catch (NoSuchFieldError noSuchFieldError228) {
        }

        try {
            caseByOrdinal[p.ExtensionsEnabled.ordinal()] = 225;
        } catch (NoSuchFieldError noSuchFieldError229) {
        }

        try {
            caseByOrdinal[p.ExtensionInfos.ordinal()] = 226;
        } catch (NoSuchFieldError noSuchFieldError230) {
        }

        b = caseByOrdinal;
        caseByOrdinal = new int[BrowserViewModel$e.values().length];

        try {
            caseByOrdinal[BrowserViewModel$e.Add.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError231) {
        }

        try {
            caseByOrdinal[BrowserViewModel$e.Remove.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError232) {
        }

        c = caseByOrdinal;
    }
}
