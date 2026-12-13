package p120M;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DnsBootstrapUpstreamsType;
import com.adguard.android.storage.DnsFallbackUpstreamsType;
import com.adguard.android.storage.LogLevel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p110L.Category;
import p110L.DataToImpEx;
import p190T.DnsSettingsImpExData;
import p210V.FilteringSettingsImpExData;
import p240Y.HttpsFilteringSettingsImpExData;
import p276b0.OutboundProxySettingsImpExData;
import p316e0.ProtectionSettingsImpExData;
import p338g0.SettingsImpExData;
import p349h0.UiSettingsImpExData;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M.b, reason: use source file name */
/* JADX INFO: compiled from: CategorizationAssistant.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0013\u0010\t\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0007J\u0013\u0010\n\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u0007J\u0013\u0010\u000b\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\u0007J\u0013\u0010\f\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0007J\u0013\u0010\r\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0007J\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u0013\u0010\u000f\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0007J\u0013\u0010\u0010\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0007J\u0013\u0010\u0011\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0007J\u0013\u0010\u0012\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0007J\u0013\u0010\u0013\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0007J\u0013\u0010\u0014\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0007J\u0013\u0010\u0015\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0007J\u001b\u0010\u0018\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001b\u0010\u001a\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u001b\u0010\u001b\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u001b\u0010\u001d\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0019J\u001b\u0010\u001e\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u001b\u0010\u001f\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010\u0019J\u001b\u0010 \u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b \u0010\u0019J\u001b\u0010!\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b!\u0010\u0019J\u001b\u0010\"\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010\u0019J\u001b\u0010#\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b#\u0010\u0019J\u001b\u0010$\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b$\u0010\u0019J\u001b\u0010%\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b%\u0010\u0019J\u001b\u0010&\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010\u0019J\u001b\u0010'\u001a\u00020\u0017*\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0019J\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b*\u0010+J%\u0010.\u001a\u00020\u00042\u0006\u0010,\u001a\u00020\u00042\f\u0010-\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016¢\u0006\u0004\b.\u0010/¨\u00060"}, m34209d2 = {"LM/b;", "LM/a;", "<init>", "()V", "LL/d;", "", "k", "(LL/d;)Z", "l", IntegerTokenConverter.CONVERTER_KEY, "c", "o", "e", "g", "j", "f", "q", "m", "h", DateTokenConverter.CONVERTER_KEY, "p", "n", "data", "Le7/E;", "z", "(LL/d;LL/d;)V", "A", "v", "r", "w", "t", "s", "u", "x", "y", "D", "F", "B", "E", "C", "", "LL/a;", "b", "(LL/d;)Ljava/util/List;", "oldData", "enabledCategories", "a", "(LL/d;Ljava/util/List;)LL/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CategorizationAssistant2 implements CategorizationAssistant {

    /* JADX INFO: renamed from: b */
    public static final Logger2 f6691b = LoggerFactory.f756a.m1215b(Reflection.m34216b(CategorizationAssistant2.class));

    /* JADX INFO: renamed from: M.b$b */
    /* JADX INFO: compiled from: CategorizationAssistant.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6692a;

        static {
            int[] iArr = new int[Category.values().length];
            try {
                iArr[Category.GeneralSettings.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Category.LicenseInfo.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Category.Dns.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Category.AdBlocking.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Category.Extensions.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Category.Annoyances.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Category.AdvancedSettings.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[Category.BrowsingSecurity.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[Category.Filters.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[Category.Firewall.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[Category.Tracking.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[Category.VpnIntegration.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[Category.NetworkSettings.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[Category.TrafficFiltering.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[Category.PrivateBrowser.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            f6692a = iArr;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m7731A(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        SettingsImpExData settings = dataToImpEx2.getSettings();
        dataToImpEx2.m7287H(settings.m28772a((2097023 & 1) != 0 ? settings.logLevel : null, (2097023 & 2) != 0 ? settings.privacyPolicy : null, (2097023 & 4) != 0 ? settings.automaticCrashReporting : null, (2097023 & 8) != 0 ? settings.technicalAndInteractionData : null, (2097023 & 16) != 0 ? settings.onboardingFirstShown : null, (2097023 & 32) != 0 ? settings.onboardingSecondShown : null, (2097023 & 64) != 0 ? settings.protectionHasBeenStartedOnce : null, (2097023 & 128) != 0 ? settings.userEmail : dataToImpEx.getSettings().getUserEmail(), (2097023 & 256) != 0 ? settings.autoStart : null, (2097023 & 512) != 0 ? settings.highContrastTheme : null, (2097023 & 1024) != 0 ? settings.theme : null, (2097023 & 2048) != 0 ? settings.watchdogPeriod : null, (2097023 & 4096) != 0 ? settings.watchdogEnabled : null, (2097023 & 8192) != 0 ? settings.languageCode : null, (2097023 & 16384) != 0 ? settings.autoUpdatePeriod : null, (2097023 & 32768) != 0 ? settings.updateChannel : null, (2097023 & 65536) != 0 ? settings.autoUpdateEnabled : null, (2097023 & 131072) != 0 ? settings.updateNotificationShowsCount : null, (2097023 & 262144) != 0 ? settings.updateOnlyViaWiFi : null, (2097023 & 524288) != 0 ? settings.useSimplifiedUiMode : null, (2097023 & 1048576) != 0 ? settings.pauseProtectionDuration : null));
        dataToImpEx2.m7283D(dataToImpEx2.getPlusSettings().m16013a(dataToImpEx.getPlusSettings().getLicenseKey()));
    }

    /* JADX INFO: renamed from: B */
    public final void m7732B(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        HttpsFilteringSettingsImpExData httpsFilteringSettings = dataToImpEx2.getHttpsFilteringSettings();
        dataToImpEx2.m7315z(httpsFilteringSettings.m13634a((245760 & 1) != 0 ? httpsFilteringSettings.httpsFilteringEnabled : dataToImpEx.getHttpsFilteringSettings().getHttpsFilteringEnabled(), (245760 & 2) != 0 ? httpsFilteringSettings.filterWithEvCertificate : dataToImpEx.getHttpsFilteringSettings().getFilterWithEvCertificate(), (245760 & 4) != 0 ? httpsFilteringSettings.mode : dataToImpEx.getHttpsFilteringSettings().getMode(), (245760 & 8) != 0 ? httpsFilteringSettings.allowlistEnabled : dataToImpEx.getHttpsFilteringSettings().getAllowlistEnabled(), (245760 & 16) != 0 ? httpsFilteringSettings.blocklistEnabled : dataToImpEx.getHttpsFilteringSettings().getBlocklistEnabled(), (245760 & 32) != 0 ? httpsFilteringSettings.allowList : dataToImpEx.getHttpsFilteringSettings().m13635c(), (245760 & 64) != 0 ? httpsFilteringSettings.blockList : dataToImpEx.getHttpsFilteringSettings().m13638f(), (245760 & 128) != 0 ? httpsFilteringSettings.deletedAllowlistDefaultRules : dataToImpEx.getHttpsFilteringSettings().m13640h(), (245760 & 256) != 0 ? httpsFilteringSettings.disabledAllowlistDefaultRules : dataToImpEx.getHttpsFilteringSettings().m13642j(), (245760 & 512) != 0 ? httpsFilteringSettings.allowlistCustomRules : dataToImpEx.getHttpsFilteringSettings().m13636d(), (245760 & 1024) != 0 ? httpsFilteringSettings.disabledAllowlistCustomRules : dataToImpEx.getHttpsFilteringSettings().m13641i(), (245760 & 2048) != 0 ? httpsFilteringSettings.disabledBlocklistRules : dataToImpEx.getHttpsFilteringSettings().m13643k(), (245760 & 4096) != 0 ? httpsFilteringSettings.excludedSubdomainsAllowlistRules : dataToImpEx.getHttpsFilteringSettings().m13645m(), (245760 & 8192) != 0 ? httpsFilteringSettings.excludedSubdomainsBlocklistRules : dataToImpEx.getHttpsFilteringSettings().m13646n(), (245760 & 16384) != 0 ? httpsFilteringSettings.enableEch : null, (245760 & 32768) != 0 ? httpsFilteringSettings.http3FilteringEnabled : null, (245760 & 65536) != 0 ? httpsFilteringSettings.ocspCheckEnabled : null, (245760 & 131072) != 0 ? httpsFilteringSettings.filteringPermissions : null));
        dataToImpEx2.m7282C(OutboundProxySettingsImpExData.m15229b(dataToImpEx2.getOutboundProxySettings(), dataToImpEx.getOutboundProxySettings().getOutboundProxyEnabled(), dataToImpEx.getOutboundProxySettings().m15234f(), dataToImpEx.getOutboundProxySettings().getSelectedProxyId(), null, dataToImpEx.getOutboundProxySettings().m15233e(), 8, null));
        ProtectionSettingsImpExData protectionSettings = dataToImpEx2.getProtectionSettings();
        dataToImpEx2.m7285F(protectionSettings.m27552a((64767 & 1) != 0 ? protectionSettings.portRanges : null, (64767 & 2) != 0 ? protectionSettings.removedHtmlLogEnabled : null, (64767 & 4) != 0 ? protectionSettings.scriptletsDebuggingEnabled : null, (64767 & 8) != 0 ? protectionSettings.excludedPackagesAndUids : null, (64767 & 16) != 0 ? protectionSettings.excludedIPv4Routes : null, (64767 & 32) != 0 ? protectionSettings.excludedIPv6Routes : null, (64767 & 64) != 0 ? protectionSettings.ipv6FilteringEnabled : null, (64767 & 128) != 0 ? protectionSettings.reconfigureAutoProxyOnNetworkChange : null, (64767 & 256) != 0 ? protectionSettings.proxyPort : dataToImpEx.getProtectionSettings().getProxyPort(), (64767 & 512) != 0 ? protectionSettings.routingMode : dataToImpEx.getProtectionSettings().getRoutingMode(), (64767 & 1024) != 0 ? protectionSettings.vpnRevocationRecoveryDelay : null, (64767 & 2048) != 0 ? protectionSettings.vpnRevocationRecoveryRescheduleDelay : null, (64767 & 4096) != 0 ? protectionSettings.quicBypassPackages : null, (64767 & 8192) != 0 ? protectionSettings.tcpKeepAliveProbes : null, (64767 & 16384) != 0 ? protectionSettings.tcpKeepAliveIdleTimeSeconds : null, (64767 & 32768) != 0 ? protectionSettings.tcpKeepAliveTimeoutSeconds : null));
        UiSettingsImpExData uiSettings = dataToImpEx2.getUiSettings();
        dataToImpEx2.m7288I(uiSettings.m29437a((260095 & 1) != 0 ? uiSettings.selectedStatisticsDatePeriod : null, (260095 & 2) != 0 ? uiSettings.selectedNetworkTypeForRequestsOnStatisticsScreen : null, (260095 & 4) != 0 ? uiSettings.selectedNetworkTypeForDataUsageOnStatisticsScreen : null, (260095 & 8) != 0 ? uiSettings.selectedStatisticsSortedByForApplications : null, (260095 & 16) != 0 ? uiSettings.selectedStatisticsSortedByForCompanies : null, (260095 & 32) != 0 ? uiSettings.selectedNetworkTypeForDnsOnStatisticsScreen : null, (260095 & 64) != 0 ? uiSettings.selectedSortedByOnAllDomainsStatisticsScreen : null, (260095 & 128) != 0 ? uiSettings.selectedSortedByOnAllSubdomainsStatisticsScreen : null, (260095 & 256) != 0 ? uiSettings.selectedSortedByForDomainsOnCompanyStatisticsScreen : null, (260095 & 512) != 0 ? uiSettings.selectedSortedByForApplicationsOnCompanyStatisticsScreen : null, (260095 & 1024) != 0 ? uiSettings.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen : null, (260095 & 2048) != 0 ? uiSettings.foreverDismissedHttpsFilteringSnackbar : dataToImpEx.getUiSettings().getForeverDismissedHttpsFilteringSnackbar(), (260095 & 4096) != 0 ? uiSettings.integrationDialogWasShown : null, (260095 & 8192) != 0 ? uiSettings.exitDialogShouldBeShown : null, (260095 & 16384) != 0 ? uiSettings.whatsNewDialogShownLastVersion : null, (260095 & 32768) != 0 ? uiSettings.privateBrowserOnboardingShouldBeShown : null, (260095 & 65536) != 0 ? uiSettings.hiddenHomeCards : null, (260095 & 131072) != 0 ? uiSettings.showDeveloperToolsOnHomeScreen : null));
        HttpsFilteringSettingsImpExData httpsFilteringSettings2 = dataToImpEx2.getHttpsFilteringSettings();
        dataToImpEx2.m7315z(httpsFilteringSettings2.m13634a((245760 & 1) != 0 ? httpsFilteringSettings2.httpsFilteringEnabled : null, (245760 & 2) != 0 ? httpsFilteringSettings2.filterWithEvCertificate : null, (245760 & 4) != 0 ? httpsFilteringSettings2.mode : null, (245760 & 8) != 0 ? httpsFilteringSettings2.allowlistEnabled : null, (245760 & 16) != 0 ? httpsFilteringSettings2.blocklistEnabled : null, (245760 & 32) != 0 ? httpsFilteringSettings2.allowList : null, (245760 & 64) != 0 ? httpsFilteringSettings2.blockList : null, (245760 & 128) != 0 ? httpsFilteringSettings2.deletedAllowlistDefaultRules : null, (245760 & 256) != 0 ? httpsFilteringSettings2.disabledAllowlistDefaultRules : null, (245760 & 512) != 0 ? httpsFilteringSettings2.allowlistCustomRules : null, (245760 & 1024) != 0 ? httpsFilteringSettings2.disabledAllowlistCustomRules : null, (245760 & 2048) != 0 ? httpsFilteringSettings2.disabledBlocklistRules : null, (245760 & 4096) != 0 ? httpsFilteringSettings2.excludedSubdomainsAllowlistRules : null, (245760 & 8192) != 0 ? httpsFilteringSettings2.excludedSubdomainsBlocklistRules : null, (245760 & 16384) != 0 ? httpsFilteringSettings2.enableEch : null, (245760 & 32768) != 0 ? httpsFilteringSettings2.http3FilteringEnabled : null, (245760 & 65536) != 0 ? httpsFilteringSettings2.ocspCheckEnabled : null, (245760 & 131072) != 0 ? httpsFilteringSettings2.filteringPermissions : dataToImpEx.getHttpsFilteringSettings().m13648p()));
    }

    /* JADX INFO: renamed from: C */
    public final void m7733C(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        dataToImpEx2.m7284E(dataToImpEx.getPrivateBrowserSettings());
    }

    /* JADX INFO: renamed from: D */
    public final void m7734D(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : null, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : null, (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : null, (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : null, (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : dataToImpEx.getFilteringSettings().getStealthModeEnabled(), (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : dataToImpEx.getFilteringSettings().getSelfDestructingFirstPartyCookie(), (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : dataToImpEx.getFilteringSettings().getFirstPartyCookieValue(), (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : dataToImpEx.getFilteringSettings().getSelfDestructingThirdPartyCookie(), (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : dataToImpEx.getFilteringSettings().getThirdPartyCookieValue(), (15 & 512) != 0 ? filteringSettings.hideUserAgent : dataToImpEx.getFilteringSettings().getHideUserAgent(), (15 & 1024) != 0 ? filteringSettings.customUserAgent : dataToImpEx.getFilteringSettings().getCustomUserAgent(), (15 & 2048) != 0 ? filteringSettings.hideIpAddress : dataToImpEx.getFilteringSettings().getHideIpAddress(), (15 & 4096) != 0 ? filteringSettings.customIpAddress : dataToImpEx.getFilteringSettings().getCustomIpAddress(), (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : dataToImpEx.getFilteringSettings().getHideRefererFromThirdParties(), (15 & 16384) != 0 ? filteringSettings.customReferer : dataToImpEx.getFilteringSettings().getCustomReferer(), (15 & 32768) != 0 ? filteringSettings.blockLocation : dataToImpEx.getFilteringSettings().getBlockLocation(), (15 & 65536) != 0 ? filteringSettings.blockPushApi : dataToImpEx.getFilteringSettings().getBlockPushApi(), (15 & 131072) != 0 ? filteringSettings.blockWebRtc : dataToImpEx.getFilteringSettings().getBlockWebRtc(), (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : dataToImpEx.getFilteringSettings().getDisableThirdPartyRequestsAuthorization(), (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : dataToImpEx.getFilteringSettings().getDisableCacheForThirdPartyRequests(), (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : dataToImpEx.getFilteringSettings().getRemoveXClientDataHeader(), (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : dataToImpEx.getFilteringSettings().getProtectFromDpi(), (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : dataToImpEx.getFilteringSettings().getClientHelloSplitFragmentEnabled(), (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : dataToImpEx.getFilteringSettings().getClientHelloSplitFragmentSize(), (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : dataToImpEx.getFilteringSettings().getClientHelloSplitStrategy(), (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : dataToImpEx.getFilteringSettings().getHttpSplitFragmentEnabled(), (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : dataToImpEx.getFilteringSettings().getHttpSplitFragmentSize(), (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : dataToImpEx.getFilteringSettings().getSplitDelayMs(), (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : dataToImpEx.getFilteringSettings().getHttpSpaceJuggling(), (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : dataToImpEx.getFilteringSettings().getIncreaseFirstPacketSize(), (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : dataToImpEx.getFilteringSettings().getSendDoNotTrackSignals(), (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : dataToImpEx.getFilteringSettings().getHideSearchQuery(), (2047 & 1) != 0 ? filteringSettings.writeHar : null, (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : null, (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : null, (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : null, (2047 & 16) != 0 ? filteringSettings.allUserRules : null, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : null, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : null, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : null, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : null, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : null, (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : null));
    }

    /* JADX INFO: renamed from: E */
    public final void m7735E(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : null, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : null, (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : null, (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : null, (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : null, (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : null, (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : null, (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : null, (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : null, (15 & 512) != 0 ? filteringSettings.hideUserAgent : null, (15 & 1024) != 0 ? filteringSettings.customUserAgent : null, (15 & 2048) != 0 ? filteringSettings.hideIpAddress : null, (15 & 4096) != 0 ? filteringSettings.customIpAddress : null, (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : null, (15 & 16384) != 0 ? filteringSettings.customReferer : null, (15 & 32768) != 0 ? filteringSettings.blockLocation : null, (15 & 65536) != 0 ? filteringSettings.blockPushApi : null, (15 & 131072) != 0 ? filteringSettings.blockWebRtc : null, (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : null, (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : null, (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : null, (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : null, (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : null, (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : null, (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : null, (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : null, (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : null, (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : null, (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : null, (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : null, (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : null, (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : null, (2047 & 1) != 0 ? filteringSettings.writeHar : null, (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : null, (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : dataToImpEx.getFilteringSettings().m12047Q(), (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : null, (2047 & 16) != 0 ? filteringSettings.allUserRules : null, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : null, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : null, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : null, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : null, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : null, (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : null));
    }

    /* JADX INFO: renamed from: F */
    public final void m7736F(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        UiSettingsImpExData uiSettings = dataToImpEx2.getUiSettings();
        dataToImpEx2.m7288I(uiSettings.m29437a((260095 & 1) != 0 ? uiSettings.selectedStatisticsDatePeriod : null, (260095 & 2) != 0 ? uiSettings.selectedNetworkTypeForRequestsOnStatisticsScreen : null, (260095 & 4) != 0 ? uiSettings.selectedNetworkTypeForDataUsageOnStatisticsScreen : null, (260095 & 8) != 0 ? uiSettings.selectedStatisticsSortedByForApplications : null, (260095 & 16) != 0 ? uiSettings.selectedStatisticsSortedByForCompanies : null, (260095 & 32) != 0 ? uiSettings.selectedNetworkTypeForDnsOnStatisticsScreen : null, (260095 & 64) != 0 ? uiSettings.selectedSortedByOnAllDomainsStatisticsScreen : null, (260095 & 128) != 0 ? uiSettings.selectedSortedByOnAllSubdomainsStatisticsScreen : null, (260095 & 256) != 0 ? uiSettings.selectedSortedByForDomainsOnCompanyStatisticsScreen : null, (260095 & 512) != 0 ? uiSettings.selectedSortedByForApplicationsOnCompanyStatisticsScreen : null, (260095 & 1024) != 0 ? uiSettings.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen : null, (260095 & 2048) != 0 ? uiSettings.foreverDismissedHttpsFilteringSnackbar : null, (260095 & 4096) != 0 ? uiSettings.integrationDialogWasShown : dataToImpEx.getUiSettings().getIntegrationDialogWasShown(), (260095 & 8192) != 0 ? uiSettings.exitDialogShouldBeShown : null, (260095 & 16384) != 0 ? uiSettings.whatsNewDialogShownLastVersion : null, (260095 & 32768) != 0 ? uiSettings.privateBrowserOnboardingShouldBeShown : null, (260095 & 65536) != 0 ? uiSettings.hiddenHomeCards : null, (260095 & 131072) != 0 ? uiSettings.showDeveloperToolsOnHomeScreen : null));
        dataToImpEx2.m7280A(dataToImpEx2.getIntegrationSettings().m13944a(dataToImpEx.getIntegrationSettings().getIntegrationEnabled()));
    }

    @Override // p120M.CategorizationAssistant
    /* JADX INFO: renamed from: a */
    public DataToImpEx mo7729a(DataToImpEx oldData, List<? extends Category> enabledCategories) {
        Intrinsics3.m34267g(oldData, "oldData");
        Intrinsics3.m34267g(enabledCategories, "enabledCategories");
        DataToImpEx dataToImpEx = new DataToImpEx();
        Iterator<T> it = enabledCategories.iterator();
        while (it.hasNext()) {
            switch (b.f6692a[((Category) it.next()).ordinal()]) {
                case 1:
                    m7760z(oldData, dataToImpEx);
                    break;
                case 2:
                    m7731A(oldData, dataToImpEx);
                    break;
                case 3:
                    m7756v(oldData, dataToImpEx);
                    break;
                case 4:
                    m7752r(oldData, dataToImpEx);
                    break;
                case 5:
                    m7757w(oldData, dataToImpEx);
                    break;
                case 6:
                    m7754t(oldData, dataToImpEx);
                    break;
                case 7:
                    m7753s(oldData, dataToImpEx);
                    break;
                case 8:
                    m7755u(oldData, dataToImpEx);
                    break;
                case 9:
                    m7758x(oldData, dataToImpEx);
                    break;
                case 10:
                    m7759y(oldData, dataToImpEx);
                    break;
                case 11:
                    m7734D(oldData, dataToImpEx);
                    break;
                case 12:
                    m7736F(oldData, dataToImpEx);
                    break;
                case 13:
                    m7732B(oldData, dataToImpEx);
                    break;
                case 14:
                    m7735E(oldData, dataToImpEx);
                    break;
                case 15:
                    m7733C(oldData, dataToImpEx);
                    break;
            }
        }
        return dataToImpEx;
    }

    @Override // p120M.CategorizationAssistant
    /* JADX INFO: renamed from: b */
    public List<Category> mo7730b(DataToImpEx data) {
        Intrinsics3.m34267g(data, "data");
        ArrayList arrayList = new ArrayList();
        if (m7745k(data)) {
            arrayList.add(Category.GeneralSettings);
        }
        if (m7746l(data)) {
            arrayList.add(Category.LicenseInfo);
        }
        if (m7741g(data)) {
            arrayList.add(Category.Dns);
        }
        if (m7737c(data)) {
            arrayList.add(Category.AdBlocking);
        }
        if (m7742h(data)) {
            arrayList.add(Category.Extensions);
        }
        if (m7739e(data)) {
            arrayList.add(Category.Annoyances);
        }
        if (m7738d(data)) {
            arrayList.add(Category.AdvancedSettings);
        }
        if (m7740f(data)) {
            arrayList.add(Category.BrowsingSecurity);
        }
        if (m7743i(data)) {
            arrayList.add(Category.Filters);
        }
        if (m7744j(data)) {
            arrayList.add(Category.Firewall);
        }
        if (m7749o(data)) {
            arrayList.add(Category.Tracking);
        }
        if (m7751q(data)) {
            arrayList.add(Category.VpnIntegration);
        }
        if (m7747m(data)) {
            arrayList.add(Category.NetworkSettings);
        }
        if (m7750p(data)) {
            arrayList.add(Category.TrafficFiltering);
        }
        if (m7748n(data)) {
            arrayList.add(Category.PrivateBrowser);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7737c(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFilteringSettings().getAdBlockingEnabled() != null || dataToImpEx.getFilteringSettings().getUserFiltersEnabled() != null || dataToImpEx.getFilteringSettings().m12053e() != null || dataToImpEx.getFilteringSettings().m12071w() != null || dataToImpEx.getFilteringSettings().getAllowListEnabled() != null || dataToImpEx.getFilteringSettings().getAllAllowListRules() != null || dataToImpEx.getFilteringSettings().getDisabledAllowListRules() != null || dataToImpEx.getFilteringSettings().m12057i() != null || dataToImpEx.getFilteringSettings().getLanguageSpecificAdBlockingEnabled() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain adBlocking category data");
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m7738d(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFilteringSettings().getWriteHar() != null || dataToImpEx.getDnsSettings().getFallbackUpstreamsType() != null || dataToImpEx.getDnsSettings().m11158u() != null || dataToImpEx.getDnsSettings().m11144g() != null || dataToImpEx.getDnsSettings().getDnsBootstrapUpstreamsType() != null || dataToImpEx.getDnsSettings().m11157t() != null || dataToImpEx.getDnsSettings().getDetectSearchDomains() != null || dataToImpEx.getDnsSettings().getBlockEch() != null || dataToImpEx.getDnsSettings().getTryHttp3ForDoH() != null || dataToImpEx.getDnsSettings().getEnableServfailOnUpstreamsFailure() != null || dataToImpEx.getDnsSettings().getEnableFallbackForNonFallbackDomains() != null || dataToImpEx.getDnsSettings().getEnableUpstreamsValidation() != null || dataToImpEx.getDnsSettings().getAdBlockRulesBlockingMode() != null || dataToImpEx.getDnsSettings().getHostsRulesBlockingMode() != null || dataToImpEx.getDnsSettings().getRequestTimeout() != null || dataToImpEx.getDnsSettings().getBlockedResponseTtlSecs() != null || dataToImpEx.getDnsSettings().getCustomBlockingIpv4() != null || dataToImpEx.getDnsSettings().getCustomBlockingIpv6() != null || dataToImpEx.getDnsSettings().getDnsCacheSize() != null || dataToImpEx.getDnsSettings().getFilterSecureDnsEnabled() != null || dataToImpEx.getDnsSettings().getFilterSecureDnsType() != null || dataToImpEx.getDnsSettings().getPostQuantumCryptographyEnabled() != null || dataToImpEx.getDnsSettings().getUseSystemDnsResolverForAutomaticDns() != null || dataToImpEx.getSettings().getWatchdogPeriod() != null || dataToImpEx.getSettings().getWatchdogEnabled() != null || dataToImpEx.getSettings().getUseSimplifiedUiMode() != null || dataToImpEx.getOutboundProxySettings().getAllowToFilterDnsRequests() != null || dataToImpEx.getProtectionSettings().m27557g() != null || dataToImpEx.getProtectionSettings().getRemovedHtmlLogEnabled() != null || dataToImpEx.getProtectionSettings().getScriptletsDebuggingEnabled() != null || dataToImpEx.getProtectionSettings().getExcludedPackagesAndUids() != null || dataToImpEx.getProtectionSettings().getVpnRevocationRecoveryDelay() != null || dataToImpEx.getProtectionSettings().getVpnRevocationRecoveryRescheduleDelay() != null || dataToImpEx.getProtectionSettings().getQuicBypassPackages() != null || dataToImpEx.getProtectionSettings().getTcpKeepAliveProbes() != null || dataToImpEx.getProtectionSettings().getTcpKeepAliveIdleTimeSeconds() != null || dataToImpEx.getProtectionSettings().getTcpKeepAliveTimeoutSeconds() != null || dataToImpEx.getProtectionSettings().getExcludedIPv4Routes() != null || dataToImpEx.getProtectionSettings().getExcludedIPv6Routes() != null || dataToImpEx.getProtectionSettings().getIpv6FilteringEnabled() != null || dataToImpEx.getProtectionSettings().getReconfigureAutoProxyOnNetworkChange() != null || dataToImpEx.getVpnServiceSettings().getMtu() != null || dataToImpEx.getVpnServiceSettings().getIpv4Address() != null || dataToImpEx.getVpnServiceSettings().getIncludeGateway() != null || dataToImpEx.getVpnServiceSettings().getForceIPv4DefaultRoute() != null || dataToImpEx.getVpnServiceSettings().getForceIPv4ComplexRoute() != null || dataToImpEx.getVpnServiceSettings().getIpv6Address() != null || dataToImpEx.getVpnServiceSettings().getWritePcap() != null || dataToImpEx.getSamsungPaySettings().getEnableSamsungPayDetection() != null || dataToImpEx.getAutomationSettings().getAutomationEnabled() != null || dataToImpEx.getAutomationSettings().getAutomationPinCode() != null || dataToImpEx.getHttpsFilteringSettings().getEnableEch() != null || dataToImpEx.getHttpsFilteringSettings().getHttp3FilteringEnabled() != null || dataToImpEx.getHttpsFilteringSettings().getOcspCheckEnabled() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain advanced settings category data");
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7739e(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFilteringSettings().getAnnoyancesBlockingEnabled() != null || dataToImpEx.getFilteringSettings().m12055g() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain annoyances category data");
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7740f(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFilteringSettings().getBrowsingSecurityEnabled() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain browsing security category data");
        return false;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m7741g(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getDnsSettings().getDnsModuleEnabled() != null || dataToImpEx.getDnsSettings().getDnsFilteringEnabled() != null || dataToImpEx.getDnsSettings().m11134E() != null || dataToImpEx.getDnsSettings().getSelectedServerId() != null || dataToImpEx.getDnsSettings().m11147j() != null || dataToImpEx.getDnsSettings().getUserFiltersEnabled() != null || dataToImpEx.getDnsSettings().m11141d() != null || dataToImpEx.getDnsSettings().m11149l() != null || dataToImpEx.getDnsSettings().m11130A() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain DNS category data");
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m7742h(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getExtensionsSettings().getExtensionsEnabled() != null || dataToImpEx.getExtensionsSettings().m11713b() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain extensions category data");
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7743i(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getDnsSettings().m11162y() != null || dataToImpEx.getFilteringSettings().m12072x() != null || dataToImpEx.getLocalizationsSettings().m14230b() != null || dataToImpEx.getLocalizationsSettings().m14231c() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain filters category data");
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7744j(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFirewallSettings().getEnabled() != null || dataToImpEx.getFirewallSettings().getGlobalRuleEnabled() != null || dataToImpEx.getFirewallSettings().getCustomRulesEnabled() != null || dataToImpEx.getFirewallSettings().getGlobalRule() != null || dataToImpEx.getFirewallSettings().m13384b() != null || dataToImpEx.getFirewallSettings().getNotificationsEnabled() != null || dataToImpEx.getFirewallSettings().m13387e() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain firewall category data");
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m7745k(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getSettings().getLogLevel() != null || dataToImpEx.getSettings().getAutoStart() != null || dataToImpEx.getSettings().getHighContrastTheme() != null || dataToImpEx.getSettings().getPrivacyPolicy() != null || dataToImpEx.getSettings().getAutomaticCrashReporting() != null || dataToImpEx.getSettings().getTechnicalAndInteractionData() != null || dataToImpEx.getSettings().getOnboardingFirstShown() != null || dataToImpEx.getSettings().getOnboardingSecondShown() != null || dataToImpEx.getSettings().getProtectionHasBeenStartedOnce() != null || dataToImpEx.getSettings().getTheme() != null || dataToImpEx.getSettings().getLanguageCode() != null || dataToImpEx.getSettings().getAutoUpdatePeriod() != null || dataToImpEx.getSettings().getUpdateChannel() != null || dataToImpEx.getSettings().getAutoUpdateEnabled() != null || dataToImpEx.getSettings().getUpdateNotificationShowsCount() != null || dataToImpEx.getSettings().getUpdateOnlyViaWiFi() != null || dataToImpEx.getSettings().getPauseProtectionDuration() != null || dataToImpEx.getFilteringLogSettings().m12781g() != null || dataToImpEx.getFilteringLogSettings().m12780f() != null || dataToImpEx.getFilteringLogSettings().m12779e() != null || dataToImpEx.getFilteringLogSettings().m12782h() != null || dataToImpEx.getFilteringLogSettings().m12777c() != null || dataToImpEx.getFilteringLogSettings().m12778d() != null || dataToImpEx.getFilteringLogSettings().getShowUniqueUrlsOnly() != null || dataToImpEx.getUiSettings().getSelectedStatisticsDatePeriod() != null || dataToImpEx.getUiSettings().getSelectedNetworkTypeForRequestsOnStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedNetworkTypeForDataUsageOnStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedStatisticsSortedByForApplications() != null || dataToImpEx.getUiSettings().getSelectedStatisticsSortedByForCompanies() != null || dataToImpEx.getUiSettings().getSelectedNetworkTypeForDnsOnStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedSortedByOnAllDomainsStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedSortedByOnAllSubdomainsStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedSortedByForDomainsOnCompanyStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedSortedByForApplicationsOnCompanyStatisticsScreen() != null || dataToImpEx.getUiSettings().getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen() != null || dataToImpEx.getUiSettings().getExitDialogShouldBeShown() != null || dataToImpEx.getUiSettings().getWhatsNewDialogShownLastVersion() != null || dataToImpEx.getUiSettings().m29440e() != null || dataToImpEx.getUiSettings().getPrivateBrowserOnboardingShouldBeShown() != null || dataToImpEx.getUiSettings().getShowDeveloperToolsOnHomeScreen() != null || dataToImpEx.getConflictCaseSettings().m10546b() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain general settings category data");
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m7746l(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getSettings().getUserEmail() != null || dataToImpEx.getPlusSettings().getLicenseKey() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain license info category data");
        return false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m7747m(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getHttpsFilteringSettings().getHttpsFilteringEnabled() != null || dataToImpEx.getHttpsFilteringSettings().getFilterWithEvCertificate() != null || dataToImpEx.getHttpsFilteringSettings().getMode() != null || dataToImpEx.getHttpsFilteringSettings().getAllowlistEnabled() != null || dataToImpEx.getHttpsFilteringSettings().getBlocklistEnabled() != null || dataToImpEx.getHttpsFilteringSettings().m13635c() != null || dataToImpEx.getHttpsFilteringSettings().m13638f() != null || dataToImpEx.getHttpsFilteringSettings().m13640h() != null || dataToImpEx.getHttpsFilteringSettings().m13642j() != null || dataToImpEx.getHttpsFilteringSettings().m13636d() != null || dataToImpEx.getHttpsFilteringSettings().m13641i() != null || dataToImpEx.getHttpsFilteringSettings().m13643k() != null || dataToImpEx.getHttpsFilteringSettings().m13645m() != null || dataToImpEx.getHttpsFilteringSettings().m13646n() != null || dataToImpEx.getHttpsFilteringSettings().m13648p() != null || dataToImpEx.getOutboundProxySettings().getOutboundProxyEnabled() != null || dataToImpEx.getOutboundProxySettings().m15234f() != null || dataToImpEx.getOutboundProxySettings().getSelectedProxyId() != null || dataToImpEx.getOutboundProxySettings().m15233e() != null || dataToImpEx.getProtectionSettings().getProxyPort() != null || dataToImpEx.getProtectionSettings().getRoutingMode() != null || dataToImpEx.getUiSettings().getForeverDismissedHttpsFilteringSnackbar() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain network settings category data");
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m7748n(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getPrivateBrowserSettings().getSearchSuggestionsEnabled() != null || dataToImpEx.getPrivateBrowserSettings().getEnabledSearchSuggestionsDialogWasShown() != null || dataToImpEx.getPrivateBrowserSettings().getCreateShortcutDialogWasShown() != null || dataToImpEx.getPrivateBrowserSettings().getCountOfOpeningPrivateBrowser() != null || dataToImpEx.getPrivateBrowserSettings().getCanShowCreateShortcutXiaomiDialog() != null || dataToImpEx.getPrivateBrowserSettings().getBrowserDefaultDialogWasShown() != null || dataToImpEx.getPrivateBrowserSettings().getSearchEngine() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain private browser category data");
        return false;
    }

    /* JADX INFO: renamed from: o */
    public final boolean m7749o(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFilteringSettings().getStealthModeEnabled() != null || dataToImpEx.getFilteringSettings().getSelfDestructingFirstPartyCookie() != null || dataToImpEx.getFilteringSettings().getFirstPartyCookieValue() != null || dataToImpEx.getFilteringSettings().getSelfDestructingThirdPartyCookie() != null || dataToImpEx.getFilteringSettings().getThirdPartyCookieValue() != null || dataToImpEx.getFilteringSettings().getHideUserAgent() != null || dataToImpEx.getFilteringSettings().getCustomUserAgent() != null || dataToImpEx.getFilteringSettings().getHideIpAddress() != null || dataToImpEx.getFilteringSettings().getCustomIpAddress() != null || dataToImpEx.getFilteringSettings().getHideRefererFromThirdParties() != null || dataToImpEx.getFilteringSettings().getCustomReferer() != null || dataToImpEx.getFilteringSettings().getBlockLocation() != null || dataToImpEx.getFilteringSettings().getBlockPushApi() != null || dataToImpEx.getFilteringSettings().getBlockWebRtc() != null || dataToImpEx.getFilteringSettings().getDisableThirdPartyRequestsAuthorization() != null || dataToImpEx.getFilteringSettings().getDisableCacheForThirdPartyRequests() != null || dataToImpEx.getFilteringSettings().getRemoveXClientDataHeader() != null || dataToImpEx.getFilteringSettings().getProtectFromDpi() != null || dataToImpEx.getFilteringSettings().getClientHelloSplitFragmentEnabled() != null || dataToImpEx.getFilteringSettings().getClientHelloSplitFragmentSize() != null || dataToImpEx.getFilteringSettings().getClientHelloSplitStrategy() != null || dataToImpEx.getFilteringSettings().getSplitDelayMs() != null || dataToImpEx.getFilteringSettings().getHttpSplitFragmentEnabled() != null || dataToImpEx.getFilteringSettings().getHttpSplitFragmentSize() != null || dataToImpEx.getFilteringSettings().getHttpSpaceJuggling() != null || dataToImpEx.getFilteringSettings().getIncreaseFirstPacketSize() != null || dataToImpEx.getFilteringSettings().getSendDoNotTrackSignals() != null || dataToImpEx.getFilteringSettings().getHideSearchQuery() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain tracking category data");
        return false;
    }

    /* JADX INFO: renamed from: p */
    public final boolean m7750p(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getFilteringSettings().m12047Q() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain traffic filtering category data");
        return false;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m7751q(DataToImpEx dataToImpEx) {
        if (dataToImpEx.getUiSettings().getIntegrationDialogWasShown() != null || dataToImpEx.getIntegrationSettings().getIntegrationEnabled() != null) {
            return true;
        }
        f6691b.debug("DataToImpex doesn't contain VPN integration category data");
        return false;
    }

    /* JADX INFO: renamed from: r */
    public final void m7752r(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        Boolean adBlockingEnabled = dataToImpEx.getFilteringSettings().getAdBlockingEnabled();
        Boolean userFiltersEnabled = dataToImpEx.getFilteringSettings().getUserFiltersEnabled();
        List<String> listM12053e = dataToImpEx.getFilteringSettings().m12053e();
        List<String> listM12071w = dataToImpEx.getFilteringSettings().m12071w();
        Boolean allowListEnabled = dataToImpEx.getFilteringSettings().getAllowListEnabled();
        String allAllowListRules = dataToImpEx.getFilteringSettings().getAllAllowListRules();
        String disabledAllowListRules = dataToImpEx.getFilteringSettings().getDisabledAllowListRules();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : adBlockingEnabled, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : null, (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : null, (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : dataToImpEx.getFilteringSettings().getLanguageSpecificAdBlockingEnabled(), (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : null, (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : null, (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : null, (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : null, (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : null, (15 & 512) != 0 ? filteringSettings.hideUserAgent : null, (15 & 1024) != 0 ? filteringSettings.customUserAgent : null, (15 & 2048) != 0 ? filteringSettings.hideIpAddress : null, (15 & 4096) != 0 ? filteringSettings.customIpAddress : null, (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : null, (15 & 16384) != 0 ? filteringSettings.customReferer : null, (15 & 32768) != 0 ? filteringSettings.blockLocation : null, (15 & 65536) != 0 ? filteringSettings.blockPushApi : null, (15 & 131072) != 0 ? filteringSettings.blockWebRtc : null, (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : null, (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : null, (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : null, (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : null, (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : null, (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : null, (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : null, (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : null, (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : null, (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : null, (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : null, (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : null, (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : null, (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : null, (2047 & 1) != 0 ? filteringSettings.writeHar : null, (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : dataToImpEx.getFilteringSettings().m12057i(), (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : null, (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : userFiltersEnabled, (2047 & 16) != 0 ? filteringSettings.allUserRules : listM12053e, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : listM12071w, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : allowListEnabled, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : allAllowListRules, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : disabledAllowListRules, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : null, (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : null));
    }

    /* JADX INFO: renamed from: s */
    public final void m7753s(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : null, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : null, (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : null, (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : null, (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : null, (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : null, (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : null, (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : null, (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : null, (15 & 512) != 0 ? filteringSettings.hideUserAgent : null, (15 & 1024) != 0 ? filteringSettings.customUserAgent : null, (15 & 2048) != 0 ? filteringSettings.hideIpAddress : null, (15 & 4096) != 0 ? filteringSettings.customIpAddress : null, (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : null, (15 & 16384) != 0 ? filteringSettings.customReferer : null, (15 & 32768) != 0 ? filteringSettings.blockLocation : null, (15 & 65536) != 0 ? filteringSettings.blockPushApi : null, (15 & 131072) != 0 ? filteringSettings.blockWebRtc : null, (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : null, (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : null, (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : null, (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : null, (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : null, (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : null, (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : null, (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : null, (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : null, (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : null, (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : null, (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : null, (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : null, (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : null, (2047 & 1) != 0 ? filteringSettings.writeHar : dataToImpEx.getFilteringSettings().getWriteHar(), (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : null, (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : null, (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : null, (2047 & 16) != 0 ? filteringSettings.allUserRules : null, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : null, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : null, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : null, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : null, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : null, (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : null));
        DnsSettingsImpExData dnsSettings = dataToImpEx2.getDnsSettings();
        DnsFallbackUpstreamsType fallbackUpstreamsType = dataToImpEx.getDnsSettings().getFallbackUpstreamsType();
        List<String> listM11158u = dataToImpEx.getDnsSettings().m11158u();
        List<String> listM11144g = dataToImpEx.getDnsSettings().m11144g();
        DnsBootstrapUpstreamsType dnsBootstrapUpstreamsType = dataToImpEx.getDnsSettings().getDnsBootstrapUpstreamsType();
        dataToImpEx2.m7310u(dnsSettings.m11139a((274464831 & 1) != 0 ? dnsSettings.dnsModuleEnabled : null, (274464831 & 2) != 0 ? dnsSettings.dnsFilteringEnabled : null, (274464831 & 4) != 0 ? dnsSettings.selectedServerId : null, (274464831 & 8) != 0 ? dnsSettings.selectedServer : null, (274464831 & 16) != 0 ? dnsSettings.customServers : null, (274464831 & 32) != 0 ? dnsSettings.preferredServersByUser : null, (274464831 & 64) != 0 ? dnsSettings.fallbackUpstreamsType : fallbackUpstreamsType, (274464831 & 128) != 0 ? dnsSettings.fallbackUpstreams : listM11158u, (274464831 & 256) != 0 ? dnsSettings.bootstrapUpstreams : listM11144g, (274464831 & 512) != 0 ? dnsSettings.fallbackDomains : dataToImpEx.getDnsSettings().m11157t(), (274464831 & 1024) != 0 ? dnsSettings.detectSearchDomains : dataToImpEx.getDnsSettings().getDetectSearchDomains(), (274464831 & 2048) != 0 ? dnsSettings.adBlockRulesBlockingMode : dataToImpEx.getDnsSettings().getAdBlockRulesBlockingMode(), (274464831 & 4096) != 0 ? dnsSettings.hostsRulesBlockingMode : dataToImpEx.getDnsSettings().getHostsRulesBlockingMode(), (274464831 & 8192) != 0 ? dnsSettings.requestTimeout : dataToImpEx.getDnsSettings().getRequestTimeout(), (274464831 & 16384) != 0 ? dnsSettings.blockedResponseTtlSecs : dataToImpEx.getDnsSettings().getBlockedResponseTtlSecs(), (274464831 & 32768) != 0 ? dnsSettings.customBlockingIpv4 : dataToImpEx.getDnsSettings().getCustomBlockingIpv4(), (274464831 & 65536) != 0 ? dnsSettings.customBlockingIpv6 : dataToImpEx.getDnsSettings().getCustomBlockingIpv6(), (274464831 & 131072) != 0 ? dnsSettings.dnsCacheSize : dataToImpEx.getDnsSettings().getDnsCacheSize(), (274464831 & 262144) != 0 ? dnsSettings.userFiltersEnabled : null, (274464831 & 524288) != 0 ? dnsSettings.allUserRules : null, (274464831 & 1048576) != 0 ? dnsSettings.disabledUserRules : null, (274464831 & 2097152) != 0 ? dnsSettings.dnsBootstrapUpstreamsType : dnsBootstrapUpstreamsType, (274464831 & 4194304) != 0 ? dnsSettings.filtersWithPaths : null, (274464831 & 8388608) != 0 ? dnsSettings.blockEch : dataToImpEx.getDnsSettings().getBlockEch(), (274464831 & 16777216) != 0 ? dnsSettings.tryHttp3ForDoH : dataToImpEx.getDnsSettings().getTryHttp3ForDoH(), (274464831 & 33554432) != 0 ? dnsSettings.enableServfailOnUpstreamsFailure : dataToImpEx.getDnsSettings().getEnableServfailOnUpstreamsFailure(), (274464831 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? dnsSettings.enableFallbackForNonFallbackDomains : dataToImpEx.getDnsSettings().getEnableFallbackForNonFallbackDomains(), (274464831 & 134217728) != 0 ? dnsSettings.enableUpstreamsValidation : dataToImpEx.getDnsSettings().getEnableUpstreamsValidation(), (274464831 & 268435456) != 0 ? dnsSettings.outboundProxyUpstreams : null, (274464831 & 536870912) != 0 ? dnsSettings.filterSecureDnsEnabled : dataToImpEx.getDnsSettings().getFilterSecureDnsEnabled(), (274464831 & BasicMeasure.EXACTLY) != 0 ? dnsSettings.filterSecureDnsType : dataToImpEx.getDnsSettings().getFilterSecureDnsType(), (274464831 & Integer.MIN_VALUE) != 0 ? dnsSettings.postQuantumCryptographyEnabled : dataToImpEx.getDnsSettings().getPostQuantumCryptographyEnabled(), (0 & 1) != 0 ? dnsSettings.useSystemDnsResolverForAutomaticDns : dataToImpEx.getDnsSettings().getUseSystemDnsResolverForAutomaticDns()));
        SettingsImpExData settings = dataToImpEx2.getSettings();
        dataToImpEx2.m7287H(settings.m28772a((2097023 & 1) != 0 ? settings.logLevel : null, (2097023 & 2) != 0 ? settings.privacyPolicy : null, (2097023 & 4) != 0 ? settings.automaticCrashReporting : null, (2097023 & 8) != 0 ? settings.technicalAndInteractionData : null, (2097023 & 16) != 0 ? settings.onboardingFirstShown : null, (2097023 & 32) != 0 ? settings.onboardingSecondShown : null, (2097023 & 64) != 0 ? settings.protectionHasBeenStartedOnce : null, (2097023 & 128) != 0 ? settings.userEmail : null, (2097023 & 256) != 0 ? settings.autoStart : null, (2097023 & 512) != 0 ? settings.highContrastTheme : null, (2097023 & 1024) != 0 ? settings.theme : null, (2097023 & 2048) != 0 ? settings.watchdogPeriod : dataToImpEx.getSettings().getWatchdogPeriod(), (2097023 & 4096) != 0 ? settings.watchdogEnabled : dataToImpEx.getSettings().getWatchdogEnabled(), (2097023 & 8192) != 0 ? settings.languageCode : null, (2097023 & 16384) != 0 ? settings.autoUpdatePeriod : null, (2097023 & 32768) != 0 ? settings.updateChannel : null, (2097023 & 65536) != 0 ? settings.autoUpdateEnabled : null, (2097023 & 131072) != 0 ? settings.updateNotificationShowsCount : null, (2097023 & 262144) != 0 ? settings.updateOnlyViaWiFi : null, (2097023 & 524288) != 0 ? settings.useSimplifiedUiMode : dataToImpEx.getSettings().getUseSimplifiedUiMode(), (2097023 & 1048576) != 0 ? settings.pauseProtectionDuration : null));
        dataToImpEx2.m7282C(OutboundProxySettingsImpExData.m15229b(dataToImpEx2.getOutboundProxySettings(), null, null, null, dataToImpEx.getOutboundProxySettings().getAllowToFilterDnsRequests(), null, 23, null));
        ProtectionSettingsImpExData protectionSettings = dataToImpEx2.getProtectionSettings();
        dataToImpEx2.m7285F(protectionSettings.m27552a((64767 & 1) != 0 ? protectionSettings.portRanges : dataToImpEx.getProtectionSettings().m27557g(), (64767 & 2) != 0 ? protectionSettings.removedHtmlLogEnabled : dataToImpEx.getProtectionSettings().getRemovedHtmlLogEnabled(), (64767 & 4) != 0 ? protectionSettings.scriptletsDebuggingEnabled : dataToImpEx.getProtectionSettings().getScriptletsDebuggingEnabled(), (64767 & 8) != 0 ? protectionSettings.excludedPackagesAndUids : dataToImpEx.getProtectionSettings().getExcludedPackagesAndUids(), (64767 & 16) != 0 ? protectionSettings.excludedIPv4Routes : null, (64767 & 32) != 0 ? protectionSettings.excludedIPv6Routes : null, (64767 & 64) != 0 ? protectionSettings.ipv6FilteringEnabled : null, (64767 & 128) != 0 ? protectionSettings.reconfigureAutoProxyOnNetworkChange : null, (64767 & 256) != 0 ? protectionSettings.proxyPort : null, (64767 & 512) != 0 ? protectionSettings.routingMode : null, (64767 & 1024) != 0 ? protectionSettings.vpnRevocationRecoveryDelay : dataToImpEx.getProtectionSettings().getVpnRevocationRecoveryDelay(), (64767 & 2048) != 0 ? protectionSettings.vpnRevocationRecoveryRescheduleDelay : dataToImpEx.getProtectionSettings().getVpnRevocationRecoveryRescheduleDelay(), (64767 & 4096) != 0 ? protectionSettings.quicBypassPackages : dataToImpEx.getProtectionSettings().getQuicBypassPackages(), (64767 & 8192) != 0 ? protectionSettings.tcpKeepAliveProbes : dataToImpEx.getProtectionSettings().getTcpKeepAliveProbes(), (64767 & 16384) != 0 ? protectionSettings.tcpKeepAliveIdleTimeSeconds : dataToImpEx.getProtectionSettings().getTcpKeepAliveIdleTimeSeconds(), (64767 & 32768) != 0 ? protectionSettings.tcpKeepAliveTimeoutSeconds : dataToImpEx.getProtectionSettings().getTcpKeepAliveTimeoutSeconds()));
        dataToImpEx2.m7289J(dataToImpEx2.getVpnServiceSettings().m29705a(dataToImpEx.getVpnServiceSettings().getMtu(), dataToImpEx.getVpnServiceSettings().getIpv4Address(), dataToImpEx.getVpnServiceSettings().getIncludeGateway(), dataToImpEx.getVpnServiceSettings().getForceIPv4DefaultRoute(), dataToImpEx.getVpnServiceSettings().getForceIPv4ComplexRoute(), dataToImpEx.getVpnServiceSettings().getIpv6Address(), dataToImpEx.getVpnServiceSettings().getWritePcap()));
        dataToImpEx2.m7286G(dataToImpEx2.getSamsungPaySettings().m27786a(dataToImpEx.getSamsungPaySettings().getEnableSamsungPayDetection()));
        dataToImpEx2.m7308s(dataToImpEx2.getAutomationSettings().m10257a(dataToImpEx.getAutomationSettings().getAutomationEnabled(), dataToImpEx.getAutomationSettings().getAutomationPinCode()));
        HttpsFilteringSettingsImpExData httpsFilteringSettings = dataToImpEx2.getHttpsFilteringSettings();
        dataToImpEx2.m7315z(httpsFilteringSettings.m13634a((245760 & 1) != 0 ? httpsFilteringSettings.httpsFilteringEnabled : null, (245760 & 2) != 0 ? httpsFilteringSettings.filterWithEvCertificate : null, (245760 & 4) != 0 ? httpsFilteringSettings.mode : null, (245760 & 8) != 0 ? httpsFilteringSettings.allowlistEnabled : null, (245760 & 16) != 0 ? httpsFilteringSettings.blocklistEnabled : null, (245760 & 32) != 0 ? httpsFilteringSettings.allowList : null, (245760 & 64) != 0 ? httpsFilteringSettings.blockList : null, (245760 & 128) != 0 ? httpsFilteringSettings.deletedAllowlistDefaultRules : null, (245760 & 256) != 0 ? httpsFilteringSettings.disabledAllowlistDefaultRules : null, (245760 & 512) != 0 ? httpsFilteringSettings.allowlistCustomRules : null, (245760 & 1024) != 0 ? httpsFilteringSettings.disabledAllowlistCustomRules : null, (245760 & 2048) != 0 ? httpsFilteringSettings.disabledBlocklistRules : null, (245760 & 4096) != 0 ? httpsFilteringSettings.excludedSubdomainsAllowlistRules : null, (245760 & 8192) != 0 ? httpsFilteringSettings.excludedSubdomainsBlocklistRules : null, (245760 & 16384) != 0 ? httpsFilteringSettings.enableEch : dataToImpEx.getHttpsFilteringSettings().getEnableEch(), (245760 & 32768) != 0 ? httpsFilteringSettings.http3FilteringEnabled : dataToImpEx.getHttpsFilteringSettings().getHttp3FilteringEnabled(), (245760 & 65536) != 0 ? httpsFilteringSettings.ocspCheckEnabled : dataToImpEx.getHttpsFilteringSettings().getOcspCheckEnabled(), (245760 & 131072) != 0 ? httpsFilteringSettings.filteringPermissions : null));
        ProtectionSettingsImpExData protectionSettings2 = dataToImpEx2.getProtectionSettings();
        dataToImpEx2.m7285F(protectionSettings2.m27552a((64767 & 1) != 0 ? protectionSettings2.portRanges : null, (64767 & 2) != 0 ? protectionSettings2.removedHtmlLogEnabled : null, (64767 & 4) != 0 ? protectionSettings2.scriptletsDebuggingEnabled : null, (64767 & 8) != 0 ? protectionSettings2.excludedPackagesAndUids : null, (64767 & 16) != 0 ? protectionSettings2.excludedIPv4Routes : dataToImpEx.getProtectionSettings().getExcludedIPv4Routes(), (64767 & 32) != 0 ? protectionSettings2.excludedIPv6Routes : dataToImpEx.getProtectionSettings().getExcludedIPv6Routes(), (64767 & 64) != 0 ? protectionSettings2.ipv6FilteringEnabled : dataToImpEx.getProtectionSettings().getIpv6FilteringEnabled(), (64767 & 128) != 0 ? protectionSettings2.reconfigureAutoProxyOnNetworkChange : dataToImpEx.getProtectionSettings().getReconfigureAutoProxyOnNetworkChange(), (64767 & 256) != 0 ? protectionSettings2.proxyPort : null, (64767 & 512) != 0 ? protectionSettings2.routingMode : null, (64767 & 1024) != 0 ? protectionSettings2.vpnRevocationRecoveryDelay : null, (64767 & 2048) != 0 ? protectionSettings2.vpnRevocationRecoveryRescheduleDelay : null, (64767 & 4096) != 0 ? protectionSettings2.quicBypassPackages : null, (64767 & 8192) != 0 ? protectionSettings2.tcpKeepAliveProbes : null, (64767 & 16384) != 0 ? protectionSettings2.tcpKeepAliveIdleTimeSeconds : null, (64767 & 32768) != 0 ? protectionSettings2.tcpKeepAliveTimeoutSeconds : null));
    }

    /* JADX INFO: renamed from: t */
    public final void m7754t(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : null, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : dataToImpEx.getFilteringSettings().getAnnoyancesBlockingEnabled(), (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : null, (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : null, (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : null, (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : null, (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : null, (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : null, (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : null, (15 & 512) != 0 ? filteringSettings.hideUserAgent : null, (15 & 1024) != 0 ? filteringSettings.customUserAgent : null, (15 & 2048) != 0 ? filteringSettings.hideIpAddress : null, (15 & 4096) != 0 ? filteringSettings.customIpAddress : null, (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : null, (15 & 16384) != 0 ? filteringSettings.customReferer : null, (15 & 32768) != 0 ? filteringSettings.blockLocation : null, (15 & 65536) != 0 ? filteringSettings.blockPushApi : null, (15 & 131072) != 0 ? filteringSettings.blockWebRtc : null, (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : null, (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : null, (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : null, (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : null, (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : null, (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : null, (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : null, (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : null, (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : null, (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : null, (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : null, (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : null, (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : null, (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : null, (2047 & 1) != 0 ? filteringSettings.writeHar : null, (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : null, (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : null, (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : null, (2047 & 16) != 0 ? filteringSettings.allUserRules : null, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : null, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : null, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : null, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : null, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : null, (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : dataToImpEx.getFilteringSettings().m12055g()));
    }

    /* JADX INFO: renamed from: u */
    public final void m7755u(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : null, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : null, (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : dataToImpEx.getFilteringSettings().getBrowsingSecurityEnabled(), (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : null, (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : null, (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : null, (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : null, (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : null, (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : null, (15 & 512) != 0 ? filteringSettings.hideUserAgent : null, (15 & 1024) != 0 ? filteringSettings.customUserAgent : null, (15 & 2048) != 0 ? filteringSettings.hideIpAddress : null, (15 & 4096) != 0 ? filteringSettings.customIpAddress : null, (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : null, (15 & 16384) != 0 ? filteringSettings.customReferer : null, (15 & 32768) != 0 ? filteringSettings.blockLocation : null, (15 & 65536) != 0 ? filteringSettings.blockPushApi : null, (15 & 131072) != 0 ? filteringSettings.blockWebRtc : null, (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : null, (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : null, (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : null, (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : null, (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : null, (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : null, (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : null, (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : null, (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : null, (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : null, (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : null, (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : null, (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : null, (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : null, (2047 & 1) != 0 ? filteringSettings.writeHar : null, (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : null, (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : null, (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : null, (2047 & 16) != 0 ? filteringSettings.allUserRules : null, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : null, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : null, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : null, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : null, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : null, (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : null));
    }

    /* JADX INFO: renamed from: v */
    public final void m7756v(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        DnsSettingsImpExData dnsSettings = dataToImpEx2.getDnsSettings();
        dataToImpEx2.m7310u(dnsSettings.m11139a((274464831 & 1) != 0 ? dnsSettings.dnsModuleEnabled : dataToImpEx.getDnsSettings().getDnsModuleEnabled(), (274464831 & 2) != 0 ? dnsSettings.dnsFilteringEnabled : dataToImpEx.getDnsSettings().getDnsFilteringEnabled(), (274464831 & 4) != 0 ? dnsSettings.selectedServerId : dataToImpEx.getDnsSettings().getSelectedServerId(), (274464831 & 8) != 0 ? dnsSettings.selectedServer : dataToImpEx.getDnsSettings().m11134E(), (274464831 & 16) != 0 ? dnsSettings.customServers : dataToImpEx.getDnsSettings().m11147j(), (274464831 & 32) != 0 ? dnsSettings.preferredServersByUser : dataToImpEx.getDnsSettings().m11132C(), (274464831 & 64) != 0 ? dnsSettings.fallbackUpstreamsType : null, (274464831 & 128) != 0 ? dnsSettings.fallbackUpstreams : null, (274464831 & 256) != 0 ? dnsSettings.bootstrapUpstreams : null, (274464831 & 512) != 0 ? dnsSettings.fallbackDomains : null, (274464831 & 1024) != 0 ? dnsSettings.detectSearchDomains : null, (274464831 & 2048) != 0 ? dnsSettings.adBlockRulesBlockingMode : null, (274464831 & 4096) != 0 ? dnsSettings.hostsRulesBlockingMode : null, (274464831 & 8192) != 0 ? dnsSettings.requestTimeout : null, (274464831 & 16384) != 0 ? dnsSettings.blockedResponseTtlSecs : null, (274464831 & 32768) != 0 ? dnsSettings.customBlockingIpv4 : null, (274464831 & 65536) != 0 ? dnsSettings.customBlockingIpv6 : null, (274464831 & 131072) != 0 ? dnsSettings.dnsCacheSize : null, (274464831 & 262144) != 0 ? dnsSettings.userFiltersEnabled : dataToImpEx.getDnsSettings().getUserFiltersEnabled(), (274464831 & 524288) != 0 ? dnsSettings.allUserRules : dataToImpEx.getDnsSettings().m11141d(), (274464831 & 1048576) != 0 ? dnsSettings.disabledUserRules : dataToImpEx.getDnsSettings().m11149l(), (274464831 & 2097152) != 0 ? dnsSettings.dnsBootstrapUpstreamsType : null, (274464831 & 4194304) != 0 ? dnsSettings.filtersWithPaths : null, (274464831 & 8388608) != 0 ? dnsSettings.blockEch : null, (274464831 & 16777216) != 0 ? dnsSettings.tryHttp3ForDoH : null, (274464831 & 33554432) != 0 ? dnsSettings.enableServfailOnUpstreamsFailure : null, (274464831 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? dnsSettings.enableFallbackForNonFallbackDomains : null, (274464831 & 134217728) != 0 ? dnsSettings.enableUpstreamsValidation : null, (274464831 & 268435456) != 0 ? dnsSettings.outboundProxyUpstreams : dataToImpEx.getDnsSettings().m11130A(), (274464831 & 536870912) != 0 ? dnsSettings.filterSecureDnsEnabled : null, (274464831 & BasicMeasure.EXACTLY) != 0 ? dnsSettings.filterSecureDnsType : null, (274464831 & Integer.MIN_VALUE) != 0 ? dnsSettings.postQuantumCryptographyEnabled : null, (0 & 1) != 0 ? dnsSettings.useSystemDnsResolverForAutomaticDns : null));
    }

    /* JADX INFO: renamed from: w */
    public final void m7757w(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        dataToImpEx2.m7311v(dataToImpEx2.getExtensionsSettings().m11712a(dataToImpEx.getExtensionsSettings().getExtensionsEnabled(), dataToImpEx.getExtensionsSettings().m11713b()));
    }

    /* JADX INFO: renamed from: x */
    public final void m7758x(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        DnsSettingsImpExData dnsSettings = dataToImpEx2.getDnsSettings();
        dataToImpEx2.m7310u(dnsSettings.m11139a((274464831 & 1) != 0 ? dnsSettings.dnsModuleEnabled : null, (274464831 & 2) != 0 ? dnsSettings.dnsFilteringEnabled : null, (274464831 & 4) != 0 ? dnsSettings.selectedServerId : null, (274464831 & 8) != 0 ? dnsSettings.selectedServer : null, (274464831 & 16) != 0 ? dnsSettings.customServers : null, (274464831 & 32) != 0 ? dnsSettings.preferredServersByUser : null, (274464831 & 64) != 0 ? dnsSettings.fallbackUpstreamsType : null, (274464831 & 128) != 0 ? dnsSettings.fallbackUpstreams : null, (274464831 & 256) != 0 ? dnsSettings.bootstrapUpstreams : null, (274464831 & 512) != 0 ? dnsSettings.fallbackDomains : null, (274464831 & 1024) != 0 ? dnsSettings.detectSearchDomains : null, (274464831 & 2048) != 0 ? dnsSettings.adBlockRulesBlockingMode : null, (274464831 & 4096) != 0 ? dnsSettings.hostsRulesBlockingMode : null, (274464831 & 8192) != 0 ? dnsSettings.requestTimeout : null, (274464831 & 16384) != 0 ? dnsSettings.blockedResponseTtlSecs : null, (274464831 & 32768) != 0 ? dnsSettings.customBlockingIpv4 : null, (274464831 & 65536) != 0 ? dnsSettings.customBlockingIpv6 : null, (274464831 & 131072) != 0 ? dnsSettings.dnsCacheSize : null, (274464831 & 262144) != 0 ? dnsSettings.userFiltersEnabled : null, (274464831 & 524288) != 0 ? dnsSettings.allUserRules : null, (274464831 & 1048576) != 0 ? dnsSettings.disabledUserRules : null, (274464831 & 2097152) != 0 ? dnsSettings.dnsBootstrapUpstreamsType : null, (274464831 & 4194304) != 0 ? dnsSettings.filtersWithPaths : dataToImpEx.getDnsSettings().m11162y(), (274464831 & 8388608) != 0 ? dnsSettings.blockEch : null, (274464831 & 16777216) != 0 ? dnsSettings.tryHttp3ForDoH : null, (274464831 & 33554432) != 0 ? dnsSettings.enableServfailOnUpstreamsFailure : null, (274464831 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? dnsSettings.enableFallbackForNonFallbackDomains : null, (274464831 & 134217728) != 0 ? dnsSettings.enableUpstreamsValidation : null, (274464831 & 268435456) != 0 ? dnsSettings.outboundProxyUpstreams : null, (274464831 & 536870912) != 0 ? dnsSettings.filterSecureDnsEnabled : null, (274464831 & BasicMeasure.EXACTLY) != 0 ? dnsSettings.filterSecureDnsType : null, (274464831 & Integer.MIN_VALUE) != 0 ? dnsSettings.postQuantumCryptographyEnabled : null, (0 & 1) != 0 ? dnsSettings.useSystemDnsResolverForAutomaticDns : null));
        FilteringSettingsImpExData filteringSettings = dataToImpEx2.getFilteringSettings();
        dataToImpEx2.m7313x(filteringSettings.m12050a((15 & 1) != 0 ? filteringSettings.adBlockingEnabled : null, (15 & 2) != 0 ? filteringSettings.annoyancesBlockingEnabled : null, (15 & 4) != 0 ? filteringSettings.browsingSecurityEnabled : null, (15 & 8) != 0 ? filteringSettings.languageSpecificAdBlockingEnabled : null, (15 & 16) != 0 ? filteringSettings.stealthModeEnabled : null, (15 & 32) != 0 ? filteringSettings.selfDestructingFirstPartyCookie : null, (15 & 64) != 0 ? filteringSettings.firstPartyCookieValue : null, (15 & 128) != 0 ? filteringSettings.selfDestructingThirdPartyCookie : null, (15 & 256) != 0 ? filteringSettings.thirdPartyCookieValue : null, (15 & 512) != 0 ? filteringSettings.hideUserAgent : null, (15 & 1024) != 0 ? filteringSettings.customUserAgent : null, (15 & 2048) != 0 ? filteringSettings.hideIpAddress : null, (15 & 4096) != 0 ? filteringSettings.customIpAddress : null, (15 & 8192) != 0 ? filteringSettings.hideRefererFromThirdParties : null, (15 & 16384) != 0 ? filteringSettings.customReferer : null, (15 & 32768) != 0 ? filteringSettings.blockLocation : null, (15 & 65536) != 0 ? filteringSettings.blockPushApi : null, (15 & 131072) != 0 ? filteringSettings.blockWebRtc : null, (15 & 262144) != 0 ? filteringSettings.disableThirdPartyRequestsAuthorization : null, (15 & 524288) != 0 ? filteringSettings.disableCacheForThirdPartyRequests : null, (15 & 1048576) != 0 ? filteringSettings.removeXClientDataHeader : null, (15 & 2097152) != 0 ? filteringSettings.protectFromDpi : null, (15 & 4194304) != 0 ? filteringSettings.clientHelloSplitFragmentEnabled : null, (15 & 8388608) != 0 ? filteringSettings.clientHelloSplitFragmentSize : null, (15 & 16777216) != 0 ? filteringSettings.clientHelloSplitStrategy : null, (15 & 33554432) != 0 ? filteringSettings.httpSplitFragmentEnabled : null, (15 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? filteringSettings.httpSplitFragmentSize : null, (15 & 134217728) != 0 ? filteringSettings.splitDelayMs : null, (15 & 268435456) != 0 ? filteringSettings.httpSpaceJuggling : null, (15 & 536870912) != 0 ? filteringSettings.increaseFirstPacketSize : null, (15 & BasicMeasure.EXACTLY) != 0 ? filteringSettings.sendDoNotTrackSignals : null, (15 & Integer.MIN_VALUE) != 0 ? filteringSettings.hideSearchQuery : null, (2047 & 1) != 0 ? filteringSettings.writeHar : null, (2047 & 2) != 0 ? filteringSettings.blockAdsPermissions : null, (2047 & 4) != 0 ? filteringSettings.trafficFilteringPermissions : null, (2047 & 8) != 0 ? filteringSettings.userFiltersEnabled : null, (2047 & 16) != 0 ? filteringSettings.allUserRules : null, (2047 & 32) != 0 ? filteringSettings.disabledUserRules : null, (2047 & 64) != 0 ? filteringSettings.allowListEnabled : null, (2047 & 128) != 0 ? filteringSettings.allAllowListRules : null, (2047 & 256) != 0 ? filteringSettings.disabledAllowListRules : null, (2047 & 512) != 0 ? filteringSettings.filtersWithPaths : dataToImpEx.getFilteringSettings().m12072x(), (2047 & 1024) != 0 ? filteringSettings.annoyancesAndSocialFilters : null));
        dataToImpEx2.m7281B(dataToImpEx2.getLocalizationsSettings().m14229a(dataToImpEx.getLocalizationsSettings().m14230b(), dataToImpEx.getLocalizationsSettings().m14231c()));
    }

    /* JADX INFO: renamed from: y */
    public final void m7759y(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        dataToImpEx2.m7314y(dataToImpEx2.getFirewallSettings().m13383a(dataToImpEx.getFirewallSettings().getEnabled(), dataToImpEx.getFirewallSettings().getGlobalRuleEnabled(), dataToImpEx.getFirewallSettings().getCustomRulesEnabled(), dataToImpEx.getFirewallSettings().getGlobalRule(), dataToImpEx.getFirewallSettings().m13384b(), dataToImpEx.getFirewallSettings().getNotificationsEnabled(), dataToImpEx.getFirewallSettings().m13387e()));
    }

    /* JADX INFO: renamed from: z */
    public final void m7760z(DataToImpEx dataToImpEx, DataToImpEx dataToImpEx2) {
        SettingsImpExData settings = dataToImpEx2.getSettings();
        LogLevel logLevel = dataToImpEx.getSettings().getLogLevel();
        Boolean autoStart = dataToImpEx.getSettings().getAutoStart();
        dataToImpEx2.m7287H(settings.m28772a((2097023 & 1) != 0 ? settings.logLevel : logLevel, (2097023 & 2) != 0 ? settings.privacyPolicy : dataToImpEx.getSettings().getPrivacyPolicy(), (2097023 & 4) != 0 ? settings.automaticCrashReporting : dataToImpEx.getSettings().getAutomaticCrashReporting(), (2097023 & 8) != 0 ? settings.technicalAndInteractionData : dataToImpEx.getSettings().getTechnicalAndInteractionData(), (2097023 & 16) != 0 ? settings.onboardingFirstShown : dataToImpEx.getSettings().getOnboardingFirstShown(), (2097023 & 32) != 0 ? settings.onboardingSecondShown : dataToImpEx.getSettings().getOnboardingSecondShown(), (2097023 & 64) != 0 ? settings.protectionHasBeenStartedOnce : dataToImpEx.getSettings().getProtectionHasBeenStartedOnce(), (2097023 & 128) != 0 ? settings.userEmail : null, (2097023 & 256) != 0 ? settings.autoStart : autoStart, (2097023 & 512) != 0 ? settings.highContrastTheme : dataToImpEx.getSettings().getHighContrastTheme(), (2097023 & 1024) != 0 ? settings.theme : dataToImpEx.getSettings().getTheme(), (2097023 & 2048) != 0 ? settings.watchdogPeriod : null, (2097023 & 4096) != 0 ? settings.watchdogEnabled : null, (2097023 & 8192) != 0 ? settings.languageCode : dataToImpEx.getSettings().getLanguageCode(), (2097023 & 16384) != 0 ? settings.autoUpdatePeriod : dataToImpEx.getSettings().getAutoUpdatePeriod(), (2097023 & 32768) != 0 ? settings.updateChannel : dataToImpEx.getSettings().getUpdateChannel(), (2097023 & 65536) != 0 ? settings.autoUpdateEnabled : dataToImpEx.getSettings().getAutoUpdateEnabled(), (2097023 & 131072) != 0 ? settings.updateNotificationShowsCount : dataToImpEx.getSettings().getUpdateNotificationShowsCount(), (2097023 & 262144) != 0 ? settings.updateOnlyViaWiFi : dataToImpEx.getSettings().getUpdateOnlyViaWiFi(), (2097023 & 524288) != 0 ? settings.useSimplifiedUiMode : null, (2097023 & 1048576) != 0 ? settings.pauseProtectionDuration : dataToImpEx.getSettings().getPauseProtectionDuration()));
        dataToImpEx2.getFilteringLogSettings().m12788n(dataToImpEx.getFilteringLogSettings().m12781g());
        dataToImpEx2.getFilteringLogSettings().m12787m(dataToImpEx.getFilteringLogSettings().m12780f());
        dataToImpEx2.getFilteringLogSettings().m12786l(dataToImpEx.getFilteringLogSettings().m12779e());
        dataToImpEx2.getFilteringLogSettings().m12789o(dataToImpEx.getFilteringLogSettings().m12782h());
        dataToImpEx2.getFilteringLogSettings().m12784j(dataToImpEx.getFilteringLogSettings().m12777c());
        dataToImpEx2.getFilteringLogSettings().m12785k(dataToImpEx.getFilteringLogSettings().m12778d());
        dataToImpEx2.getFilteringLogSettings().m12790p(dataToImpEx.getFilteringLogSettings().getShowUniqueUrlsOnly());
        UiSettingsImpExData uiSettings = dataToImpEx2.getUiSettings();
        dataToImpEx2.m7288I(uiSettings.m29437a((260095 & 1) != 0 ? uiSettings.selectedStatisticsDatePeriod : dataToImpEx.getUiSettings().getSelectedStatisticsDatePeriod(), (260095 & 2) != 0 ? uiSettings.selectedNetworkTypeForRequestsOnStatisticsScreen : dataToImpEx.getUiSettings().getSelectedNetworkTypeForRequestsOnStatisticsScreen(), (260095 & 4) != 0 ? uiSettings.selectedNetworkTypeForDataUsageOnStatisticsScreen : dataToImpEx.getUiSettings().getSelectedNetworkTypeForDataUsageOnStatisticsScreen(), (260095 & 8) != 0 ? uiSettings.selectedStatisticsSortedByForApplications : dataToImpEx.getUiSettings().getSelectedStatisticsSortedByForApplications(), (260095 & 16) != 0 ? uiSettings.selectedStatisticsSortedByForCompanies : dataToImpEx.getUiSettings().getSelectedStatisticsSortedByForCompanies(), (260095 & 32) != 0 ? uiSettings.selectedNetworkTypeForDnsOnStatisticsScreen : dataToImpEx.getUiSettings().getSelectedNetworkTypeForDnsOnStatisticsScreen(), (260095 & 64) != 0 ? uiSettings.selectedSortedByOnAllDomainsStatisticsScreen : dataToImpEx.getUiSettings().getSelectedSortedByOnAllDomainsStatisticsScreen(), (260095 & 128) != 0 ? uiSettings.selectedSortedByOnAllSubdomainsStatisticsScreen : dataToImpEx.getUiSettings().getSelectedSortedByOnAllSubdomainsStatisticsScreen(), (260095 & 256) != 0 ? uiSettings.selectedSortedByForDomainsOnCompanyStatisticsScreen : dataToImpEx.getUiSettings().getSelectedSortedByForDomainsOnCompanyStatisticsScreen(), (260095 & 512) != 0 ? uiSettings.selectedSortedByForApplicationsOnCompanyStatisticsScreen : dataToImpEx.getUiSettings().getSelectedSortedByForApplicationsOnCompanyStatisticsScreen(), (260095 & 1024) != 0 ? uiSettings.selectedNetworkTypeForDataUsageOnCompanyStatisticsScreen : dataToImpEx.getUiSettings().getSelectedNetworkTypeForDataUsageOnCompanyStatisticsScreen(), (260095 & 2048) != 0 ? uiSettings.foreverDismissedHttpsFilteringSnackbar : null, (260095 & 4096) != 0 ? uiSettings.integrationDialogWasShown : null, (260095 & 8192) != 0 ? uiSettings.exitDialogShouldBeShown : dataToImpEx.getUiSettings().getExitDialogShouldBeShown(), (260095 & 16384) != 0 ? uiSettings.whatsNewDialogShownLastVersion : dataToImpEx.getUiSettings().getWhatsNewDialogShownLastVersion(), (260095 & 32768) != 0 ? uiSettings.privateBrowserOnboardingShouldBeShown : dataToImpEx.getUiSettings().getPrivateBrowserOnboardingShouldBeShown(), (260095 & 65536) != 0 ? uiSettings.hiddenHomeCards : dataToImpEx.getUiSettings().m29440e(), (260095 & 131072) != 0 ? uiSettings.showDeveloperToolsOnHomeScreen : dataToImpEx.getUiSettings().getShowDeveloperToolsOnHomeScreen()));
        dataToImpEx2.m7309t(dataToImpEx2.getConflictCaseSettings().m10545a(dataToImpEx.getConflictCaseSettings().m10546b()));
    }
}
