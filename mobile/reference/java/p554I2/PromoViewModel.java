package p554I2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p026C5.OptionalHolder;
import p032D1.Links;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p111L0.ExtTrialInfo;
import p126M5.TelemetryViewModel;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationAssistant;
import p131N0.LicenseActivationState;
import p131N0.PlusState;
import p131N0.PlusStateChanged;
import p171R0.PromotionCampaign;
import p171R0.PromotionManager;
import p262a1.SettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.PlusStateExtensions2;
import p343g5.RealTimeLiveData;
import p372j1.UiSettingsManager;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p516w2.ActivationStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.T, reason: use source file name */
/* JADX INFO: compiled from: PromoViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0003,.0BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u001c\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\r\u0010\u001e\u001a\u00020\u0016¢\u0006\u0004\b\u001e\u0010\u001aJ\r\u0010\u001f\u001a\u00020\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ\u0015\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u0015\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010\u001aJ\r\u0010+\u001a\u00020\u0016¢\u0006\u0004\b+\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020;0:8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R#\u0010E\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A0:8\u0006¢\u0006\f\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?R\u0014\u0010H\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010GR$\u0010M\u001a\u0012\u0012\u0004\u0012\u00020J0Ij\b\u0012\u0004\u0012\u00020J`K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010LR\u0016\u0010P\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010OR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020B0A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010Q¨\u0006S"}, m34209d2 = {"LI2/T;", "LM5/a;", "LD1/h;", "links", "LK0/a;", "plusManager", "La1/a;", "settingsManager", "Lj1/c;", "uiSettingsManager", "Lm3/e;", "bus", "LR0/c;", "promotionManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LD1/h;LK0/a;La1/a;Lj1/c;Lm3/e;LR0/c;LJ3/t;Lm3/N;)V", "LN0/l;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "p", "(LN0/l;)V", "r", "()V", "q", "onCleared", "s", "t", "u", "", Action.KEY_ATTRIBUTE, "LN0/f;", "k", "(Ljava/lang/String;)LN0/f;", "Lw2/b;", "strategy", "LN0/c;", "l", "(Lw2/b;)LN0/c;", "v", "m", "b", "LD1/h;", "c", "LK0/a;", DateTokenConverter.CONVERTER_KEY, "La1/a;", "e", "Lj1/c;", "f", "Lm3/e;", "g", "LR0/c;", "h", "Lm3/N;", "Lg5/l;", "LI2/T$b;", IntegerTokenConverter.CONVERTER_KEY, "Lg5/l;", "n", "()Lg5/l;", "configurationLiveData", "LC5/b;", "LI2/T$c;", "j", "o", "promotionConfigurationLiveData", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "", "Z", "needShowCheckLicenseDialog", "LC5/b;", "promotionConfigurationHolder", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PromoViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final PromotionManager promotionManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<b> configurationLiveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<PromotionConfig>> promotionConfigurationLiveData;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean needShowCheckLicenseDialog;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final OptionalHolder<PromotionConfig> promotionConfigurationHolder;

    /* JADX INFO: renamed from: I2.T$a */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PlusStateChanged, Unit> {
        public a(Object obj) {
            super(1, obj, PromoViewModel.class, "onPlusStateChanged", "onPlusStateChanged(Lcom/adguard/android/management/plus/support/PlusStateChanged;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m5209b(PlusStateChanged p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((PromoViewModel) this.receiver).m5197p(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlusStateChanged plusStateChanged) {
            m5209b(plusStateChanged);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.T$b */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/T$b;", "", "a", "b", "LI2/T$b$a;", "LI2/T$b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: I2.T$b$a, reason: from toString */
        /* JADX INFO: compiled from: PromoViewModel.kt */
        @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b\u001c\u0010\u000fR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b#\u0010\u000fR\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010!\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010!\u001a\u0004\b \u0010\u000f¨\u0006$"}, m34209d2 = {"LI2/T$b$a;", "LI2/T$b;", "LI2/T$d;", "state", "LN0/k;", "plusState", "", "buyLicenseUrl", "activateTrialUrl", "licenseUrl", "activateLicenseUrl", "adBlockerUrl", "<init>", "(LI2/T$d;LN0/k;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI2/T$d;", "g", "()LI2/T$d;", "b", "LN0/k;", "f", "()LN0/k;", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Config implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final d state;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final PlusState plusState;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
            public final String buyLicenseUrl;

            /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
            public final String activateTrialUrl;

            /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
            public final String licenseUrl;

            /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
            public final String activateLicenseUrl;

            /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
            public final String adBlockerUrl;

            public Config(d state, PlusState plusState, String buyLicenseUrl, String activateTrialUrl, String licenseUrl, String activateLicenseUrl, String adBlockerUrl) {
                Intrinsics3.m34267g(state, "state");
                Intrinsics3.m34267g(plusState, "plusState");
                Intrinsics3.m34267g(buyLicenseUrl, "buyLicenseUrl");
                Intrinsics3.m34267g(activateTrialUrl, "activateTrialUrl");
                Intrinsics3.m34267g(licenseUrl, "licenseUrl");
                Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
                Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
                this.state = state;
                this.plusState = plusState;
                this.buyLicenseUrl = buyLicenseUrl;
                this.activateTrialUrl = activateTrialUrl;
                this.licenseUrl = licenseUrl;
                this.activateLicenseUrl = activateLicenseUrl;
                this.adBlockerUrl = adBlockerUrl;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getActivateLicenseUrl() {
                return this.activateLicenseUrl;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final String getActivateTrialUrl() {
                return this.activateTrialUrl;
            }

            /* JADX INFO: renamed from: c, reason: from getter */
            public final String getAdBlockerUrl() {
                return this.adBlockerUrl;
            }

            /* JADX INFO: renamed from: d, reason: from getter */
            public final String getBuyLicenseUrl() {
                return this.buyLicenseUrl;
            }

            /* JADX INFO: renamed from: e, reason: from getter */
            public final String getLicenseUrl() {
                return this.licenseUrl;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Config)) {
                    return false;
                }
                Config config = (Config) other;
                return this.state == config.state && Intrinsics3.m34262b(this.plusState, config.plusState) && Intrinsics3.m34262b(this.buyLicenseUrl, config.buyLicenseUrl) && Intrinsics3.m34262b(this.activateTrialUrl, config.activateTrialUrl) && Intrinsics3.m34262b(this.licenseUrl, config.licenseUrl) && Intrinsics3.m34262b(this.activateLicenseUrl, config.activateLicenseUrl) && Intrinsics3.m34262b(this.adBlockerUrl, config.adBlockerUrl);
            }

            /* JADX INFO: renamed from: f, reason: from getter */
            public final PlusState getPlusState() {
                return this.plusState;
            }

            /* JADX INFO: renamed from: g, reason: from getter */
            public final d getState() {
                return this.state;
            }

            public int hashCode() {
                return (((((((((((this.state.hashCode() * 31) + this.plusState.hashCode()) * 31) + this.buyLicenseUrl.hashCode()) * 31) + this.activateTrialUrl.hashCode()) * 31) + this.licenseUrl.hashCode()) * 31) + this.activateLicenseUrl.hashCode()) * 31) + this.adBlockerUrl.hashCode();
            }

            public String toString() {
                return "Config(state=" + this.state + ", plusState=" + this.plusState + ", buyLicenseUrl=" + this.buyLicenseUrl + ", activateTrialUrl=" + this.activateTrialUrl + ", licenseUrl=" + this.licenseUrl + ", activateLicenseUrl=" + this.activateLicenseUrl + ", adBlockerUrl=" + this.adBlockerUrl + ")";
            }
        }

        /* JADX INFO: renamed from: I2.T$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PromoViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LI2/T$b$b;", "LI2/T$b;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class C10917b implements b {

            /* JADX INFO: renamed from: a */
            public static final C10917b f4096a = new C10917b();

            public boolean equals(Object other) {
                return this == other || (other instanceof C10917b);
            }

            public int hashCode() {
                return -1052417523;
            }

            public String toString() {
                return "DialogCheckInProgress";
            }
        }
    }

    /* JADX INFO: renamed from: I2.T$c, reason: from toString */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"LI2/T$c;", "", "LR0/a;", "campaign", "", "bannerClosed", "<init>", "(LR0/a;Z)V", "a", "(LR0/a;Z)LI2/T$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "LR0/a;", DateTokenConverter.CONVERTER_KEY, "()LR0/a;", "b", "Z", "c", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        public static /* synthetic */ PromotionConfig m5217b(PromotionConfig promotionConfig, PromotionCampaign promotionCampaign, boolean z9, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                promotionCampaign = promotionConfig.campaign;
            }
            if ((i10 & 2) != 0) {
                z9 = promotionConfig.bannerClosed;
            }
            return promotionConfig.m5218a(promotionCampaign, z9);
        }

        /* JADX INFO: renamed from: a */
        public final PromotionConfig m5218a(PromotionCampaign campaign, boolean bannerClosed) {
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

    /* JADX INFO: renamed from: I2.T$d */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"LI2/T$d;", "", "<init>", "(Ljava/lang/String;I)V", "FreeTrialAvailable", "FreeTrialUnavailable", "Trial", "Paid", "ExpiredLicenseOrSubscription", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum d {
        FreeTrialAvailable,
        FreeTrialUnavailable,
        Trial,
        Paid,
        ExpiredLicenseOrSubscription;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: I2.T$e */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/f;", "a", "()LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<LicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f4100i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f4100i = str;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke() {
            return PromoViewModel.this.plusManager.mo7014Y1(this.f4100i);
        }
    }

    /* JADX INFO: renamed from: I2.T$f */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ActivationStrategy f4102i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ActivationStrategy activationStrategy) {
            super(0);
            this.f4102i = activationStrategy;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CheckLicenseActivationState invoke() {
            return LicenseActivationAssistant.f7126a.m8270a(PromoViewModel.this.plusManager, this.f4102i);
        }
    }

    /* JADX INFO: renamed from: I2.T$g */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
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
            OptionalHolder optionalHolder = PromoViewModel.this.promotionConfigurationHolder;
            PromotionConfig promotionConfig = (PromotionConfig) PromoViewModel.this.promotionConfigurationHolder.m1363a();
            optionalHolder.m1367e(promotionConfig != null ? PromotionConfig.m5217b(promotionConfig, null, true, 1, null) : null);
            PromoViewModel.this.m5198q();
        }
    }

    /* JADX INFO: renamed from: I2.T$h */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PromoViewModel.this.m5199r();
        }
    }

    /* JADX INFO: renamed from: I2.T$i */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PromoViewModel.this.m5199r();
        }
    }

    /* JADX INFO: renamed from: I2.T$j */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.T$j$a */
        /* JADX INFO: compiled from: PromoViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PromoViewModel f4107e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PromotionCampaign f4108i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PromoViewModel promoViewModel, PromotionCampaign promotionCampaign) {
                super(0);
                this.f4107e = promoViewModel;
                this.f4108i = promotionCampaign;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                PromotionConfig promotionConfig = (PromotionConfig) this.f4107e.promotionConfigurationHolder.m1363a();
                this.f4107e.promotionConfigurationHolder.m1367e(new PromotionConfig(this.f4108i, promotionConfig != null ? promotionConfig.getBannerClosed() : false));
                this.f4107e.m5198q();
            }
        }

        public j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PromoViewModel.this.singleThread.mo34931d(new a(PromoViewModel.this, PromoViewModel.this.promotionManager.mo10268a()));
        }
    }

    /* JADX INFO: renamed from: I2.T$k */
    /* JADX INFO: compiled from: PromoViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PromoViewModel.this.uiSettingsManager.mo32973M5(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromoViewModel(Links links, PlusManager plusManager, SettingsManager settingsManager, UiSettingsManager uiSettingsManager, Bus bus, PromotionManager promotionManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(promotionManager, "promotionManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.links = links;
        this.plusManager = plusManager;
        this.settingsManager = settingsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.bus = bus;
        this.promotionManager = promotionManager;
        this.threading = threading;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.promotionConfigurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b(NotificationCompat.CATEGORY_PROMO);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        this.promotionConfigurationHolder = new OptionalHolder<>(null, 1, null);
        arrayList.add(bus.mo35002b(Reflection.m34216b(PlusStateChanged.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final void m5197p(PlusStateChanged event) {
        this.singleThread.mo34931d(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m5198q() {
        this.promotionConfigurationLiveData.postValue(this.promotionConfigurationHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m5199r() {
        d dVar;
        ExtTrialInfo extTrialInfo;
        PlusState plusStateM7019a = PlusManager.b.m7019a(this.plusManager, PlusManager.a.b.C10939a.f5927a, null, 2, null);
        if ((plusStateM7019a instanceof PlusState.t) || (plusStateM7019a instanceof PlusState.BlockedLicense) || (plusStateM7019a instanceof PlusState.BlockedTrial) || (plusStateM7019a instanceof PlusState.a) || (plusStateM7019a instanceof PlusState.ExpiredTrial)) {
            dVar = d.FreeTrialUnavailable;
        } else if (plusStateM7019a instanceof PlusState.ExpiredLicense) {
            dVar = d.ExpiredLicenseOrSubscription;
        } else {
            boolean z9 = plusStateM7019a instanceof PlusState.Free;
            if (z9 || (plusStateM7019a instanceof PlusState.d)) {
                PlusState.Free free = z9 ? (PlusState.Free) plusStateM7019a : null;
                dVar = (free == null || (extTrialInfo = free.getExtTrialInfo()) == null || !Intrinsics3.m34262b(extTrialInfo.getAvailable(), Boolean.TRUE)) ? d.FreeTrialUnavailable : d.FreeTrialAvailable;
            } else if ((plusStateM7019a instanceof PlusState.Trial) || (plusStateM7019a instanceof PlusState.CachedTrial)) {
                dVar = d.Trial;
            } else {
                if (!(plusStateM7019a instanceof PlusState.PaidSubscription) && !(plusStateM7019a instanceof PlusState.CachedPaid) && !(plusStateM7019a instanceof PlusState.PastDueSubscription) && !(plusStateM7019a instanceof PlusState.PaidLicense)) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar = d.Paid;
            }
        }
        this.configurationLiveData.postValue(new b.Config(dVar, plusStateM7019a, this.links.mo1616F(PlusStateExtensions2.m28748a(plusStateM7019a), this.settingsManager.mo14248I4(), this.settingsManager.mo14258P3()), this.links.mo1661r(this.settingsManager.mo14248I4(), NotificationCompat.CATEGORY_PROMO), this.links.mo1613C(), this.links.mo1623M(this.settingsManager.mo14248I4(), NotificationCompat.CATEGORY_PROMO), this.links.mo1647f()));
    }

    /* JADX INFO: renamed from: k */
    public final LicenseActivationState m5200k(String key) {
        Intrinsics3.m34267g(key, "key");
        return (LicenseActivationState) this.singleThread.mo34949b(new e(key));
    }

    /* JADX INFO: renamed from: l */
    public final CheckLicenseActivationState m5201l(ActivationStrategy strategy) {
        Intrinsics3.m34267g(strategy, "strategy");
        return (CheckLicenseActivationState) this.singleThread.mo34949b(new f(strategy));
    }

    /* JADX INFO: renamed from: m */
    public final void m5202m() {
        this.singleThread.mo34931d(new g());
    }

    /* JADX INFO: renamed from: n */
    public final RealTimeLiveData<b> m5203n() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: o */
    public final RealTimeLiveData<OptionalHolder<PromotionConfig>> m5204o() {
        return this.promotionConfigurationLiveData;
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: s */
    public final void m5205s() {
        if (!this.needShowCheckLicenseDialog) {
            this.singleThread.mo34931d(new i());
        } else {
            this.needShowCheckLicenseDialog = false;
            this.configurationLiveData.setValue(b.C10917b.f4096a);
        }
    }

    /* JADX INFO: renamed from: t */
    public final void m5206t() {
        this.threading.getBackground().mo34931d(new j());
    }

    /* JADX INFO: renamed from: u */
    public final void m5207u() {
        this.needShowCheckLicenseDialog = true;
    }

    /* JADX INFO: renamed from: v */
    public final void m5208v() {
        this.singleThread.mo34931d(new k());
    }
}
