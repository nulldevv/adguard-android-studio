package p554I2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.DatePeriod;
import p026C5.OptionalHolder;
import p032D1.Links;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationAssistant;
import p131N0.LicenseActivationState;
import p131N0.PlusState;
import p171R0.PromotionCampaign;
import p171R0.PromotionManager;
import p262a1.SettingsManager;
import p288c1.StatisticsManager;
import p323e7.Unit;
import p337g.DatePeriodExtensions;
import p337g.PlusStateExtensions2;
import p343g5.RealTimeLiveData;
import p350h1.SimplifiedConnectionStatistics;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p516w2.ActivationStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.M, reason: use source file name */
/* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0002H&BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u0016J\u0015\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0014¢\u0006\u0004\b$\u0010\u0016J\u000f\u0010%\u001a\u00020\u0014H\u0002¢\u0006\u0004\b%\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u000205048\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R#\u0010?\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;048\u0006¢\u0006\f\n\u0004\b=\u00107\u001a\u0004\b>\u00109R\u0014\u0010B\u001a\u00020@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010AR\u0016\u0010E\u001a\u00020C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010F¨\u0006I"}, m34209d2 = {"LI2/M;", "LM5/a;", "LD1/h;", "links", "Lc1/n;", "statisticsManager", "Lj1/c;", "uiSettingsManager", "LK0/a;", "plusManager", "La1/a;", "settingsManager", "LR0/c;", "promotionManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LD1/h;Lc1/n;Lj1/c;LK0/a;La1/a;LR0/c;LJ3/t;Lm3/N;)V", "Le7/E;", "r", "()V", "s", "p", "", Action.KEY_ATTRIBUTE, "LN0/f;", "k", "(Ljava/lang/String;)LN0/f;", "t", "Lw2/b;", "strategy", "LN0/c;", "l", "(Lw2/b;)LN0/c;", "m", "q", "b", "LD1/h;", "c", "Lc1/n;", DateTokenConverter.CONVERTER_KEY, "Lj1/c;", "e", "LK0/a;", "f", "La1/a;", "g", "LR0/c;", "h", "Lm3/N;", "Lg5/l;", "LI2/M$a;", IntegerTokenConverter.CONVERTER_KEY, "Lg5/l;", "n", "()Lg5/l;", "configurationLiveData", "LC5/b;", "LI2/M$b;", "j", "o", "promotionConfigurationLiveData", "Lm3/L;", "Lm3/L;", "singleThread", "", "Z", "needShowCheckLicenseDialog", "LC5/b;", "promotionConfigurationHolder", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LicenseOrTrialExpiredViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final PromotionManager promotionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<a> configurationLiveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<PromotionConfig>> promotionConfigurationLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean needShowCheckLicenseDialog;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final OptionalHolder<PromotionConfig> promotionConfigurationHolder;

    /* JADX INFO: renamed from: I2.M$a */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/M$a;", "", "a", "b", "LI2/M$a$a;", "LI2/M$a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {

        /* JADX INFO: renamed from: I2.M$a$a, reason: collision with other inner class name and from toString */
        /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
        @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b\u001b\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\"\u001a\u0004\b\u001d\u0010\u000f¨\u0006#"}, m34209d2 = {"LI2/M$a$a;", "LI2/M$a;", "", "savedDataUsage", "totalBlocked", "", "paid", "", "licenseUrl", "activateLicenseUrl", "adBlockerUrl", "buyLicenseUrl", "<init>", "(JJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "J", "f", "()J", "b", "g", "c", "Z", "e", "()Z", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Config implements a {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final long savedDataUsage;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final long totalBlocked;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final boolean paid;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final String licenseUrl;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final String activateLicenseUrl;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final String adBlockerUrl;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final String buyLicenseUrl;

            public Config(long j10, long j11, boolean z9, String licenseUrl, String activateLicenseUrl, String adBlockerUrl, String buyLicenseUrl) {
                Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                this.savedDataUsage = j10;
                this.totalBlocked = j11;
                this.paid = z9;
                this.licenseUrl = licenseUrl;
                this.activateLicenseUrl = activateLicenseUrl;
                this.adBlockerUrl = adBlockerUrl;
                this.buyLicenseUrl = buyLicenseUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getActivateLicenseUrl() {
                return this.activateLicenseUrl;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getAdBlockerUrl() {
                return this.adBlockerUrl;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getBuyLicenseUrl() {
                return this.buyLicenseUrl;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getLicenseUrl() {
                return this.licenseUrl;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final boolean getPaid() {
                return this.paid;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Config)) {
                    return false;
                }
                Config config = (Config) other;
                return this.savedDataUsage == config.savedDataUsage && this.totalBlocked == config.totalBlocked && this.paid == config.paid && Intrinsics3.m34262b(this.licenseUrl, config.licenseUrl) && Intrinsics3.m34262b(this.activateLicenseUrl, config.activateLicenseUrl) && Intrinsics3.m34262b(this.adBlockerUrl, config.adBlockerUrl) && Intrinsics3.m34262b(this.buyLicenseUrl, config.buyLicenseUrl);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final long getSavedDataUsage() {
                return this.savedDataUsage;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final long getTotalBlocked() {
                return this.totalBlocked;
            }

            public int hashCode() {
                return (((((((((((Long.hashCode(this.savedDataUsage) * 31) + Long.hashCode(this.totalBlocked)) * 31) + Boolean.hashCode(this.paid)) * 31) + this.licenseUrl.hashCode()) * 31) + this.activateLicenseUrl.hashCode()) * 31) + this.adBlockerUrl.hashCode()) * 31) + this.buyLicenseUrl.hashCode();
            }

            public String toString() {
                return "Config(savedDataUsage=" + this.savedDataUsage + ", totalBlocked=" + this.totalBlocked + ", paid=" + this.paid + ", licenseUrl=" + this.licenseUrl + ", activateLicenseUrl=" + this.activateLicenseUrl + ", adBlockerUrl=" + this.adBlockerUrl + ", buyLicenseUrl=" + this.buyLicenseUrl + ")";
            }
        }

        /* JADX INFO: renamed from: I2.M$a$b */
        /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/M$a$b;", "LI2/M$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements a {

            /* JADX INFO: renamed from: a */
            public static final b f3999a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 830133833;
            }

            public String toString() {
                return "DialogCheckInProgress";
            }
        }
    }

    /* JADX INFO: renamed from: I2.M$b, reason: from toString */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LI2/M$b;", "", "LR0/a;", "campaign", "", "bannerClosed", "<init>", "(LR0/a;Z)V", "a", "(LR0/a;Z)LI2/M$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LR0/a;", DateTokenConverter.CONVERTER_KEY, "()LR0/a;", "b", "Z", "c", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class PromotionConfig {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final PromotionCampaign campaign;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean bannerClosed;

        public PromotionConfig(PromotionCampaign promotionCampaign, boolean z9) {
            this.campaign = promotionCampaign;
            this.bannerClosed = z9;
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ PromotionConfig m5116b(PromotionConfig promotionConfig, PromotionCampaign promotionCampaign, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                promotionCampaign = promotionConfig.campaign;
            }
            if ((i10 & 2) != 0) {
                z9 = promotionConfig.bannerClosed;
            }
            return promotionConfig.m5117a(promotionCampaign, z9);
        }

        /* JADX INFO: renamed from: a */
        public final PromotionConfig m5117a(PromotionCampaign campaign, boolean bannerClosed) {
            return new PromotionConfig(campaign, bannerClosed);
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getBannerClosed() {
            return this.bannerClosed;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final PromotionCampaign getCampaign() {
            return this.campaign;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PromotionConfig)) {
                return false;
            }
            PromotionConfig promotionConfig = (PromotionConfig) other;
            return Intrinsics3.m34262b(this.campaign, promotionConfig.campaign) && this.bannerClosed == promotionConfig.bannerClosed;
        }

        public int hashCode() {
            PromotionCampaign promotionCampaign = this.campaign;
            return ((promotionCampaign == null ? 0 : promotionCampaign.hashCode()) * 31) + Boolean.hashCode(this.bannerClosed);
        }

        public String toString() {
            return "PromotionConfig(campaign=" + this.campaign + ", bannerClosed=" + this.bannerClosed + ")";
        }
    }

    /* JADX INFO: renamed from: I2.M$c */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/f;", "a", "()LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<LicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4003i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f4003i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke() {
            return LicenseOrTrialExpiredViewModel.this.plusManager.mo7014Y1(this.f4003i);
        }
    }

    /* JADX INFO: renamed from: I2.M$d */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivationStrategy f4005i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ActivationStrategy activationStrategy) {
            super(0);
            this.f4005i = activationStrategy;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckLicenseActivationState invoke() {
            return LicenseActivationAssistant.f7126a.m8270a(LicenseOrTrialExpiredViewModel.this.plusManager, this.f4005i);
        }
    }

    /* JADX INFO: renamed from: I2.M$e */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OptionalHolder optionalHolder = LicenseOrTrialExpiredViewModel.this.promotionConfigurationHolder;
            PromotionConfig promotionConfig = (PromotionConfig) LicenseOrTrialExpiredViewModel.this.promotionConfigurationHolder.m1363a();
            optionalHolder.m1367e(promotionConfig != null ? PromotionConfig.m5116b(promotionConfig, null, true, 1, null) : null);
            LicenseOrTrialExpiredViewModel.this.m5105q();
        }
    }

    /* JADX INFO: renamed from: I2.M$f */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PlusState plusStateM7019a = PlusManager.b.m7019a(LicenseOrTrialExpiredViewModel.this.plusManager, PlusManager.a.b.C10939a.f5927a, null, 2, null);
            boolean zM7808c = PlusStateExtensions.m7808c(plusStateM7019a);
            String strMo1616F = LicenseOrTrialExpiredViewModel.this.links.mo1616F(PlusStateExtensions2.m28748a(plusStateM7019a), LicenseOrTrialExpiredViewModel.this.settingsManager.mo14248I4(), LicenseOrTrialExpiredViewModel.this.settingsManager.mo14258P3());
            String strMo1613C = LicenseOrTrialExpiredViewModel.this.links.mo1613C();
            String strMo1623M = LicenseOrTrialExpiredViewModel.this.links.mo1623M(LicenseOrTrialExpiredViewModel.this.settingsManager.mo14248I4(), "license");
            String strMo1647f = LicenseOrTrialExpiredViewModel.this.links.mo1647f();
            long blockedAds = 0;
            long bytesSaved = 0;
            for (SimplifiedConnectionStatistics simplifiedConnectionStatistics : LicenseOrTrialExpiredViewModel.this.statisticsManager.m16128I(DatePeriodExtensions.m28734b(DatePeriod.AllTime))) {
                bytesSaved += simplifiedConnectionStatistics.getBytesSaved();
                blockedAds += simplifiedConnectionStatistics.getBlockedAds() + simplifiedConnectionStatistics.getBlockedTrackers() + simplifiedConnectionStatistics.getBlockedThreats();
            }
            LicenseOrTrialExpiredViewModel.this.m5102n().postValue(new a.Config(bytesSaved, blockedAds, zM7808c, strMo1613C, strMo1623M, strMo1647f, strMo1616F));
        }
    }

    /* JADX INFO: renamed from: I2.M$g */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.M$g$a */
        /* JADX INFO: compiled from: LicenseOrTrialExpiredViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LicenseOrTrialExpiredViewModel f4009e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PromotionCampaign f4010i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LicenseOrTrialExpiredViewModel licenseOrTrialExpiredViewModel, PromotionCampaign promotionCampaign) {
                super(0);
                this.f4009e = licenseOrTrialExpiredViewModel;
                this.f4010i = promotionCampaign;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PromotionConfig promotionConfig = (PromotionConfig) this.f4009e.promotionConfigurationHolder.m1363a();
                this.f4009e.promotionConfigurationHolder.m1367e(new PromotionConfig(this.f4010i, promotionConfig != null ? promotionConfig.getBannerClosed() : false));
                this.f4009e.m5105q();
            }
        }

        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LicenseOrTrialExpiredViewModel.this.singleThread.mo34931d(new a(LicenseOrTrialExpiredViewModel.this, LicenseOrTrialExpiredViewModel.this.promotionManager.mo10268a()));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LicenseOrTrialExpiredViewModel(Links links, StatisticsManager statisticsManager, UiSettingsManager uiSettingsManager, PlusManager plusManager, SettingsManager settingsManager, PromotionManager promotionManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(promotionManager, "promotionManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.links = links;
        this.statisticsManager = statisticsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.plusManager = plusManager;
        this.settingsManager = settingsManager;
        this.promotionManager = promotionManager;
        this.threading = threading;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.promotionConfigurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("license_or_trial_expired-view-model");
        this.promotionConfigurationHolder = new OptionalHolder<>(null, 1, null);
    }

    /* JADX INFO: renamed from: k */
    public final LicenseActivationState m5099k(String key) {
        Intrinsics3.m34267g(key, "key");
        return (LicenseActivationState) this.singleThread.mo34949b(new c(key));
    }

    /* JADX INFO: renamed from: l */
    public final CheckLicenseActivationState m5100l(ActivationStrategy strategy) {
        Intrinsics3.m34267g(strategy, "strategy");
        return (CheckLicenseActivationState) this.singleThread.mo34949b(new d(strategy));
    }

    /* JADX INFO: renamed from: m */
    public final void m5101m() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: n */
    public final RealTimeLiveData<a> m5102n() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<OptionalHolder<PromotionConfig>> m5103o() {
        return this.promotionConfigurationLiveData;
    }

    /* JADX INFO: renamed from: p */
    public final void m5104p() {
        this.uiSettingsManager.mo32966I9(true);
    }

    /* JADX INFO: renamed from: q */
    public final void m5105q() {
        this.promotionConfigurationLiveData.postValue(this.promotionConfigurationHolder);
    }

    /* JADX INFO: renamed from: r */
    public final void m5106r() {
        if (!this.needShowCheckLicenseDialog) {
            this.singleThread.mo34931d(new f());
        } else {
            this.needShowCheckLicenseDialog = false;
            this.configurationLiveData.setValue(a.b.f3999a);
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m5107s() {
        this.threading.getBackground().mo34931d(new g());
    }

    /* JADX INFO: renamed from: t */
    public final void m5108t() {
        this.needShowCheckLicenseDialog = true;
    }
}
