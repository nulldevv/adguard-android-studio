package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.UpdateChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import p010B.ProtectionExperiment;
import p032D1.Links;
import p070H.FirewallManager;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p104K3.ExperimentManager;
import p104K3.ProductExperimentVariant;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p161Q0.ProcessManager;
import p243Y2.AppStoreDetector;
import p262a1.SettingsManager;
import p319e3.IntegrationInfo;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.MarketRedirectFallback;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p415n0.IntegrationManager;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p534y.DnsFilteringManager;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.U, reason: use source file name */
/* JADX INFO: compiled from: ProtectionViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\u0018\u0000 [2\u00020\u0001:\u0003h68Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020 2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b'\u0010(J\u001b\u0010,\u001a\u00020&2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\u0004\b,\u0010-J\r\u0010.\u001a\u00020&¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010HR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010IR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001d\u0010T\u001a\b\u0012\u0004\u0012\u00020O0N8\u0006¢\u0006\f\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010SR\u001d\u0010V\u001a\b\u0012\u0004\u0012\u0002000N8\u0006¢\u0006\f\n\u0004\bR\u0010Q\u001a\u0004\bU\u0010SR$\u0010Z\u001a\u0002032\u0006\u0010W\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u00105\"\u0004\bX\u0010YR$\u0010]\u001a\u0002032\u0006\u0010W\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b[\u00105\"\u0004\b\\\u0010YR$\u0010`\u001a\u0002032\u0006\u0010W\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u00105\"\u0004\b_\u0010YR$\u0010c\u001a\u0002032\u0006\u0010W\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u00105\"\u0004\bb\u0010YR$\u0010e\u001a\u0002032\u0006\u0010W\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u00105\"\u0004\bd\u0010YR$\u0010g\u001a\u0002032\u0006\u0010W\u001a\u0002038F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bL\u00105\"\u0004\bf\u0010Y¨\u0006i"}, m34209d2 = {"LI2/U;", "LM5/a;", "LK0/a;", "plusManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LH/x;", "firewallManager", "LQ0/a;", "processManager", "Ln0/b;", "integrationManager", "La1/a;", "settingsManager", "Lx/a;", "distributionManager", "LK3/b;", "experimentManager", "LB/b;", "protectionExperiment", "LD1/h;", "links", "LY2/c;", "appStoreDetector", "Lm3/L;", "asyncExecutor", "LJ3/t;", "eventsManager", "<init>", "(LK0/a;Lcom/adguard/android/management/filtering/a;Ly/c;LH/x;LQ0/a;Ln0/b;La1/a;Lx/a;LK3/b;LB/b;LD1/h;LY2/c;Lm3/L;LJ3/t;)V", "", "channelName", "k", "(Ljava/lang/String;)Ljava/lang/String;", "Lz/e;", "currentPage", "Le7/E;", "v", "(Lz/e;)V", "", "", "filterIds", "z", "(Ljava/util/List;)V", "u", "()V", "LI2/U$c;", "l", "()LI2/U$c;", "", "w", "()Z", "b", "LK0/a;", "c", "Lcom/adguard/android/management/filtering/a;", DateTokenConverter.CONVERTER_KEY, "Ly/c;", "e", "LH/x;", "f", "LQ0/a;", "g", "Ln0/b;", "h", "La1/a;", IntegerTokenConverter.CONVERTER_KEY, "Lx/a;", "j", "LK3/b;", "LB/b;", "LD1/h;", "m", "LY2/c;", "n", "Lm3/L;", "Lg5/l;", "LI2/U$b;", "o", "Lg5/l;", "p", "()Lg5/l;", "configurationLiveData", "t", "uiEffectLiveData", "value", "x", "(Z)V", "adBlockingEnabled", "q", "B", "dnsModuleEnabled", "r", "C", "firewallEnabled", "s", "D", "stealthModeEnabled", "A", "browsingSecurityEnabled", "y", "annoyanceBlockingEnabled", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ExperimentManager experimentManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ProtectionExperiment protectionExperiment;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final AppStoreDetector appStoreDetector;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final SerialWorkExecutor asyncExecutor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> configurationLiveData;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final RealTimeLiveData<c> uiEffectLiveData;

    /* JADX INFO: renamed from: I2.U$b, reason: from toString */
    /* JADX INFO: compiled from: ProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00022\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b!\u0010,R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b#\u0010 R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b.\u0010 R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001e\u001a\u0004\b/\u0010 R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b-\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b'\u0010\u0016¨\u00062"}, m34209d2 = {"LI2/U$b;", "", "", "fullFunctionalityAvailable", "showProtectionLevelBadge", "Le3/d;", "integrationInfo", "Lcom/adguard/android/storage/UpdateChannel;", "updateChannel", "", "Lp1/d;", "annoyanceFiltersWithoutConsent", "adGuardVpnPromotionAllowed", "disableYoutubePlayer", "securityRelatedFeaturesAllowed", "usageAccessGiven", "", "privacyUrl", "filterPolicy", "<init>", "(ZZLe3/d;Lcom/adguard/android/storage/UpdateChannel;Ljava/util/List;ZZZZLjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "e", "()Z", "b", IntegerTokenConverter.CONVERTER_KEY, "c", "Le3/d;", "f", "()Le3/d;", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/storage/UpdateChannel;", "getUpdateChannel", "()Lcom/adguard/android/storage/UpdateChannel;", "Ljava/util/List;", "()Ljava/util/List;", "g", "h", "j", "Ljava/lang/String;", "k", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showProtectionLevelBadge;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final IntegrationInfo integrationInfo;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final UpdateChannel updateChannel;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final List<FilterWithMeta> annoyanceFiltersWithoutConsent;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean adGuardVpnPromotionAllowed;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean disableYoutubePlayer;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean securityRelatedFeaturesAllowed;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean usageAccessGiven;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final String privacyUrl;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final String filterPolicy;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(boolean z9, boolean z10, IntegrationInfo integrationInfo, UpdateChannel updateChannel, List<? extends FilterWithMeta> annoyanceFiltersWithoutConsent, boolean z11, boolean z12, boolean z13, boolean z14, String privacyUrl, String filterPolicy) {
            Intrinsics3.m34267g(integrationInfo, "integrationInfo");
            Intrinsics3.m34267g(updateChannel, "updateChannel");
            Intrinsics3.m34267g(annoyanceFiltersWithoutConsent, "annoyanceFiltersWithoutConsent");
            Intrinsics3.m34267g(privacyUrl, "privacyUrl");
            Intrinsics3.m34267g(filterPolicy, "filterPolicy");
            this.fullFunctionalityAvailable = z9;
            this.showProtectionLevelBadge = z10;
            this.integrationInfo = integrationInfo;
            this.updateChannel = updateChannel;
            this.annoyanceFiltersWithoutConsent = annoyanceFiltersWithoutConsent;
            this.adGuardVpnPromotionAllowed = z11;
            this.disableYoutubePlayer = z12;
            this.securityRelatedFeaturesAllowed = z13;
            this.usageAccessGiven = z14;
            this.privacyUrl = privacyUrl;
            this.filterPolicy = filterPolicy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdGuardVpnPromotionAllowed() {
            return this.adGuardVpnPromotionAllowed;
        }

        /* JADX INFO: renamed from: b */
        public final List<FilterWithMeta> m5252b() {
            return this.annoyanceFiltersWithoutConsent;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDisableYoutubePlayer() {
            return this.disableYoutubePlayer;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getFilterPolicy() {
            return this.filterPolicy;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && this.showProtectionLevelBadge == configuration.showProtectionLevelBadge && Intrinsics3.m34262b(this.integrationInfo, configuration.integrationInfo) && this.updateChannel == configuration.updateChannel && Intrinsics3.m34262b(this.annoyanceFiltersWithoutConsent, configuration.annoyanceFiltersWithoutConsent) && this.adGuardVpnPromotionAllowed == configuration.adGuardVpnPromotionAllowed && this.disableYoutubePlayer == configuration.disableYoutubePlayer && this.securityRelatedFeaturesAllowed == configuration.securityRelatedFeaturesAllowed && this.usageAccessGiven == configuration.usageAccessGiven && Intrinsics3.m34262b(this.privacyUrl, configuration.privacyUrl) && Intrinsics3.m34262b(this.filterPolicy, configuration.filterPolicy);
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final IntegrationInfo getIntegrationInfo() {
            return this.integrationInfo;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final String getPrivacyUrl() {
            return this.privacyUrl;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getSecurityRelatedFeaturesAllowed() {
            return this.securityRelatedFeaturesAllowed;
        }

        public int hashCode() {
            return (((((((((((((((((((Boolean.hashCode(this.fullFunctionalityAvailable) * 31) + Boolean.hashCode(this.showProtectionLevelBadge)) * 31) + this.integrationInfo.hashCode()) * 31) + this.updateChannel.hashCode()) * 31) + this.annoyanceFiltersWithoutConsent.hashCode()) * 31) + Boolean.hashCode(this.adGuardVpnPromotionAllowed)) * 31) + Boolean.hashCode(this.disableYoutubePlayer)) * 31) + Boolean.hashCode(this.securityRelatedFeaturesAllowed)) * 31) + Boolean.hashCode(this.usageAccessGiven)) * 31) + this.privacyUrl.hashCode()) * 31) + this.filterPolicy.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getShowProtectionLevelBadge() {
            return this.showProtectionLevelBadge;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getUsageAccessGiven() {
            return this.usageAccessGiven;
        }

        public String toString() {
            return "Configuration(fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", showProtectionLevelBadge=" + this.showProtectionLevelBadge + ", integrationInfo=" + this.integrationInfo + ", updateChannel=" + this.updateChannel + ", annoyanceFiltersWithoutConsent=" + this.annoyanceFiltersWithoutConsent + ", adGuardVpnPromotionAllowed=" + this.adGuardVpnPromotionAllowed + ", disableYoutubePlayer=" + this.disableYoutubePlayer + ", securityRelatedFeaturesAllowed=" + this.securityRelatedFeaturesAllowed + ", usageAccessGiven=" + this.usageAccessGiven + ", privacyUrl=" + this.privacyUrl + ", filterPolicy=" + this.filterPolicy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.U$c */
    /* JADX INFO: compiled from: ProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/U$c;", "", "a", "b", "LI2/U$c$a;", "LI2/U$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: I2.U$c$a, reason: from toString */
        /* JADX INFO: compiled from: ProtectionViewModel.kt */
        @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LI2/U$c$a;", "LI2/U$c;", "", "packageName", "Lg5/d;", "fallback", "<init>", "(Ljava/lang/String;Lg5/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lg5/d;", "()Lg5/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class RedirectToMarket implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String packageName;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final MarketRedirectFallback fallback;

            public RedirectToMarket(String packageName, MarketRedirectFallback fallback) {
                Intrinsics3.m34267g(packageName, "packageName");
                Intrinsics3.m34267g(fallback, "fallback");
                this.packageName = packageName;
                this.fallback = fallback;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final MarketRedirectFallback getFallback() {
                return this.fallback;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getPackageName() {
                return this.packageName;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof RedirectToMarket)) {
                    return false;
                }
                RedirectToMarket redirectToMarket = (RedirectToMarket) other;
                return Intrinsics3.m34262b(this.packageName, redirectToMarket.packageName) && Intrinsics3.m34262b(this.fallback, redirectToMarket.fallback);
            }

            public int hashCode() {
                return (this.packageName.hashCode() * 31) + this.fallback.hashCode();
            }

            public String toString() {
                return "RedirectToMarket(packageName=" + this.packageName + ", fallback=" + this.fallback + ")";
            }
        }

        /* JADX INFO: renamed from: I2.U$c$b, reason: from toString */
        /* JADX INFO: compiled from: ProtectionViewModel.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"LI2/U$c$b;", "LI2/U$c;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class RedirectToWebSite implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final String url;

            public RedirectToWebSite(String url) {
                Intrinsics3.m34267g(url, "url");
                this.url = url;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof RedirectToWebSite) && Intrinsics3.m34262b(this.url, ((RedirectToWebSite) other).url);
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            public String toString() {
                return "RedirectToWebSite(url=" + this.url + ")";
            }
        }
    }

    /* JADX INFO: renamed from: I2.U$d */
    /* JADX INFO: compiled from: ProtectionViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4140a;

        static {
            int[] iArr = new int[UpdateChannel.values().length];
            try {
                iArr[UpdateChannel.Release.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateChannel.Nightly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4140a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.U$e */
    /* JADX INFO: compiled from: ProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventRefererPage f4142i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(EventRefererPage eventRefererPage) {
            super(0);
            this.f4142i = eventRefererPage;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Set<Integer> setMo16568p7 = ProtectionViewModel.this.filteringManager.mo16568p7();
            List<FilterWithMeta> listMo16512X5 = ProtectionViewModel.this.filteringManager.mo16512X5(FilterGroup.Annoyances);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo16512X5) {
                if (((FilterWithMeta) obj).getMeta().getEnabled()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (true ^ setMo16568p7.contains(Integer.valueOf(((FilterWithMeta) obj2).m37226b()))) {
                    arrayList2.add(obj2);
                }
            }
            boolean zMo10118b = ProtectionViewModel.this.processManager.mo10118b();
            Configuration value = ProtectionViewModel.this.m5240p().getValue();
            if (value != null && !value.getUsageAccessGiven() && zMo10118b) {
                ProtectionViewModel.this.m7880a(EventName2.FirewallActivated, this.f4142i);
            }
            boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(ProtectionViewModel.this.plusManager, null, null, 3, null));
            ProtectionViewModel.this.m5240p().postValue(new Configuration(zM7806a, !zM7806a && ProtectionViewModel.this.m5247w(), ProtectionViewModel.this.integrationManager.m35323d5(), ProtectionViewModel.this.settingsManager.mo14280k2(), arrayList2, ProtectionViewModel.this.settingsManager.mo14282kb(), ProtectionViewModel.this.distributionManager.mo39729e(), !ProtectionViewModel.this.distributionManager.mo39725a(), zMo10118b, ProtectionViewModel.this.links.mo1656m("protection_view_model"), ProtectionViewModel.this.links.mo1652i()));
        }
    }

    /* JADX INFO: renamed from: I2.U$f */
    /* JADX INFO: compiled from: ProtectionViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<Integer> f4144i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(List<Integer> list) {
            super(0);
            this.f4144i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionViewModel.this.filteringManager.mo16490L9(this.f4144i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProtectionViewModel(PlusManager plusManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, FirewallManager firewallManager, ProcessManager processManager, IntegrationManager integrationManager, SettingsManager settingsManager, DistributionManager distributionManager, ExperimentManager experimentManager, ProtectionExperiment protectionExperiment, Links links, AppStoreDetector appStoreDetector, SerialWorkExecutor asyncExecutor, EventsManager eventsManager) {
        super(eventsManager);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(experimentManager, "experimentManager");
        Intrinsics3.m34267g(protectionExperiment, "protectionExperiment");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(appStoreDetector, "appStoreDetector");
        Intrinsics3.m34267g(asyncExecutor, "asyncExecutor");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        this.plusManager = plusManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.firewallManager = firewallManager;
        this.processManager = processManager;
        this.integrationManager = integrationManager;
        this.settingsManager = settingsManager;
        this.distributionManager = distributionManager;
        this.experimentManager = experimentManager;
        this.protectionExperiment = protectionExperiment;
        this.links = links;
        this.appStoreDetector = appStoreDetector;
        this.asyncExecutor = asyncExecutor;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.uiEffectLiveData = new RealTimeLiveData<>();
    }

    /* JADX INFO: renamed from: k */
    private final String m5231k(String channelName) {
        return this.links.mo1640b0("protection_view_model", channelName, String.valueOf(this.appStoreDetector.mo13790a()));
    }

    /* JADX INFO: renamed from: A */
    public final void m5232A(boolean z9) {
        this.filteringManager.mo16544i5(z9);
    }

    /* JADX INFO: renamed from: B */
    public final void m5233B(boolean z9) {
        this.dnsFilteringManager.mo40053L6(z9);
    }

    /* JADX INFO: renamed from: C */
    public final void m5234C(boolean z9) {
        this.firewallManager.setEnabled(z9);
    }

    /* JADX INFO: renamed from: D */
    public final void m5235D(boolean z9) {
        this.filteringManager.mo16585ub(z9);
    }

    /* JADX INFO: renamed from: l */
    public final c m5236l() {
        UpdateChannel updateChannelMo14280k2 = this.settingsManager.mo14280k2();
        int i10 = d.f4140a[updateChannelMo14280k2.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return new c.RedirectToMarket("com.adguard.vpn", new MarketRedirectFallback.CustomTab(m5231k(updateChannelMo14280k2.getChannelName()), null, false, 6, null));
        }
        if (i10 == 3) {
            return new c.RedirectToWebSite(m5231k(updateChannelMo14280k2.getChannelName()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5237m() {
        return this.filteringManager.mo16565p0();
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5238n() {
        return this.filteringManager.mo16583u();
    }

    /* JADX INFO: renamed from: o */
    public final boolean m5239o() {
        return this.filteringManager.mo16549j3();
    }

    /* JADX INFO: renamed from: p */
    public final RealTimeLiveData<Configuration> m5240p() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: q */
    public final boolean m5241q() {
        return this.dnsFilteringManager.mo40089d2();
    }

    /* JADX INFO: renamed from: r */
    public final boolean m5242r() {
        return this.firewallManager.mo4088G2();
    }

    /* JADX INFO: renamed from: s */
    public final boolean m5243s() {
        return this.filteringManager.mo16485I2();
    }

    /* JADX INFO: renamed from: t */
    public final RealTimeLiveData<c> m5244t() {
        return this.uiEffectLiveData;
    }

    /* JADX INFO: renamed from: u */
    public final void m5245u() {
        m7880a(EventName2.InstallVpnClick, EventRefererPage.DoubleUpProtectionVpnDialog);
        this.uiEffectLiveData.postValue(m5236l());
    }

    /* JADX INFO: renamed from: v */
    public final void m5246v(EventRefererPage currentPage) {
        Intrinsics3.m34267g(currentPage, "currentPage");
        this.asyncExecutor.mo34931d(new e(currentPage));
    }

    /* JADX INFO: renamed from: w */
    public final boolean m5247w() {
        ProductExperimentVariant productExperimentVariantM7161e = this.experimentManager.m7161e(this.protectionExperiment.getExperimentName());
        if (productExperimentVariantM7161e == null) {
            productExperimentVariantM7161e = this.protectionExperiment.getDefaultVariant();
        }
        return Intrinsics3.m34262b(productExperimentVariantM7161e, ProtectionExperiment.INSTANCE.m619a());
    }

    /* JADX INFO: renamed from: x */
    public final void m5248x(boolean z9) {
        this.filteringManager.mo16528c6(z9);
    }

    /* JADX INFO: renamed from: y */
    public final void m5249y(boolean z9) {
        this.filteringManager.mo16484H7(z9);
    }

    /* JADX INFO: renamed from: z */
    public final void m5250z(List<Integer> filterIds) {
        Intrinsics3.m34267g(filterIds, "filterIds");
        this.asyncExecutor.mo34931d(new f(filterIds));
    }
}
