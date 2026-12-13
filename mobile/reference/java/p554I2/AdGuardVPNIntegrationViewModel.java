package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.AdGuardVPNIntegrationFragment;
import com.adguard.android.storage.UpdateChannel;
import com.adguard.kit.integration.WorkState;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p032D1.Links;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p243Y2.AppStoreDetector;
import p262a1.SettingsManager;
import p319e3.IntegrationInfo;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.MarketRedirectFallback;
import p343g5.RealTimeLiveData;
import p372j1.UiSettingsManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p415n0.ProtectionFunctionalityState;
import p488t7.InterfaceC10177a;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.e, reason: use source file name */
/* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 72\u00020\u0001:\u0003>%'B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0014J\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020!2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R#\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000201000/8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e0/8\u0006¢\u0006\f\n\u0004\b#\u00103\u001a\u0004\b7\u00105R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000201008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u00109R\u0014\u0010=\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010<¨\u0006?"}, m34209d2 = {"LI2/e;", "LM5/a;", "Ln0/b;", "integrationManager", "Lj1/c;", "uiSettingsManager", "La1/a;", "settingsManager", "LD1/h;", "links", "LY2/c;", "appStoreDetector", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Ln0/b;Lj1/c;La1/a;LD1/h;LY2/c;LJ3/t;Lm3/N;)V", "Le7/E;", "n", "()V", "", "state", "o", "(Z)V", "Lz/e;", "currentPage", "l", "(Lz/e;)V", "m", "LI2/e$c;", IntegerTokenConverter.CONVERTER_KEY, "()LI2/e$c;", "", "channelName", "h", "(Ljava/lang/String;)Ljava/lang/String;", "b", "Ln0/b;", "c", "Lj1/c;", DateTokenConverter.CONVERTER_KEY, "La1/a;", "e", "LD1/h;", "f", "LY2/c;", "Lg5/l;", "LC5/b;", "LI2/e$b;", "g", "Lg5/l;", "j", "()Lg5/l;", "integrationStateLiveData", "k", "uiEffectLiveData", "LC5/b;", "holder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardVPNIntegrationViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: l */
    public static final Logger2 f4610l = LoggerFactory.f756a.m1215b(Reflection.m34216b(AdGuardVPNIntegrationFragment.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final AppStoreDetector appStoreDetector;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<b>> integrationStateLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final RealTimeLiveData<c> uiEffectLiveData;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<b> holder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.e$b */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u0082\u0001\t\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"LI2/e$b;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "LI2/e$b$a;", "LI2/e$b$b;", "LI2/e$b$c;", "LI2/e$b$d;", "LI2/e$b$e;", "LI2/e$b$f;", "LI2/e$b$g;", "LI2/e$b$h;", "LI2/e$b$i;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {

        /* JADX INFO: renamed from: I2.e$b$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LI2/e$b$a;", "LI2/e$b;", "Lcom/adguard/android/storage/UpdateChannel;", "updateChanel", "<init>", "(Lcom/adguard/android/storage/UpdateChannel;)V", "a", "Lcom/adguard/android/storage/UpdateChannel;", "getUpdateChanel", "()Lcom/adguard/android/storage/UpdateChannel;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final UpdateChannel updateChanel;

            public a(UpdateChannel updateChanel) {
                Intrinsics3.m34267g(updateChanel, "updateChanel");
                this.updateChanel = updateChanel;
            }
        }

        /* JADX INFO: renamed from: I2.e$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$b;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10924b implements b {

            /* JADX INFO: renamed from: a */
            public static final C10924b f4621a = new C10924b();
        }

        /* JADX INFO: renamed from: I2.e$b$c */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$c;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements b {

            /* JADX INFO: renamed from: a */
            public static final c f4622a = new c();
        }

        /* JADX INFO: renamed from: I2.e$b$d */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$d;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d implements b {

            /* JADX INFO: renamed from: a */
            public static final d f4623a = new d();
        }

        /* JADX INFO: renamed from: I2.e$b$e */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$e;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e implements b {

            /* JADX INFO: renamed from: a */
            public static final e f4624a = new e();
        }

        /* JADX INFO: renamed from: I2.e$b$f */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$f;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class f implements b {

            /* JADX INFO: renamed from: a */
            public static final f f4625a = new f();
        }

        /* JADX INFO: renamed from: I2.e$b$g */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$g;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class g implements b {

            /* JADX INFO: renamed from: a */
            public static final g f4626a = new g();
        }

        /* JADX INFO: renamed from: I2.e$b$h */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI2/e$b$h;", "LI2/e$b;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class h implements b {

            /* JADX INFO: renamed from: a */
            public static final h f4627a = new h();
        }

        /* JADX INFO: renamed from: I2.e$b$i */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LI2/e$b$i;", "LI2/e$b;", "Lcom/adguard/android/storage/UpdateChannel;", "updateChanel", "<init>", "(Lcom/adguard/android/storage/UpdateChannel;)V", "a", "Lcom/adguard/android/storage/UpdateChannel;", "getUpdateChanel", "()Lcom/adguard/android/storage/UpdateChannel;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class i implements b {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final UpdateChannel updateChanel;

            public i(UpdateChannel updateChanel) {
                Intrinsics3.m34267g(updateChanel, "updateChanel");
                this.updateChanel = updateChanel;
            }
        }
    }

    /* JADX INFO: renamed from: I2.e$c */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LI2/e$c;", "", "a", "b", "LI2/e$c$a;", "LI2/e$c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: I2.e$c$a, reason: from toString */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LI2/e$c$a;", "LI2/e$c;", "", "packageName", "Lg5/d;", "fallback", "<init>", "(Ljava/lang/String;Lg5/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lg5/d;", "()Lg5/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: I2.e$c$b, reason: from toString */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"LI2/e$c$b;", "LI2/e$c;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: I2.e$d */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4632a;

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
            f4632a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.e$e */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: I2.e$e$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f4634a;

            static {
                int[] iArr = new int[WorkState.values().length];
                try {
                    iArr[WorkState.CollectiveWork.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[WorkState.OnlyAdGuardVpnWork.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f4634a = iArr;
            }
        }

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
            b iVar;
            AdGuardVPNIntegrationViewModel.f4610l.info("Request 'provide' integration state received");
            ProtectionFunctionalityState protectionFunctionalityStateMo35325u8 = AdGuardVPNIntegrationViewModel.this.integrationManager.mo35325u8();
            IntegrationInfo integrationInfoM35323d5 = AdGuardVPNIntegrationViewModel.this.integrationManager.m35323d5();
            if (integrationInfoM35323d5 instanceof IntegrationInfo.d) {
                WorkState workState = protectionFunctionalityStateMo35325u8 != null ? protectionFunctionalityStateMo35325u8.getWorkState() : null;
                int i10 = workState == null ? -1 : a.f4634a[workState.ordinal()];
                if (i10 != 1) {
                    iVar = i10 != 2 ? b.f.f4625a : b.e.f4624a;
                } else {
                    iVar = b.d.f4623a;
                }
            } else if (integrationInfoM35323d5 instanceof IntegrationInfo.c) {
                iVar = b.c.f4622a;
            } else if (integrationInfoM35323d5 instanceof IntegrationInfo.a) {
                iVar = new b.a(AdGuardVPNIntegrationViewModel.this.settingsManager.mo14280k2());
            } else if ((integrationInfoM35323d5 instanceof IntegrationInfo.g) || (integrationInfoM35323d5 instanceof IntegrationInfo.b)) {
                iVar = b.C10924b.f4621a;
            } else if (integrationInfoM35323d5 instanceof IntegrationInfo.f) {
                iVar = b.g.f4626a;
            } else if ((integrationInfoM35323d5 instanceof IntegrationInfo.e) || (integrationInfoM35323d5 instanceof IntegrationInfo.h)) {
                iVar = new b.i(AdGuardVPNIntegrationViewModel.this.settingsManager.mo14280k2());
            } else {
                if (!(integrationInfoM35323d5 instanceof IntegrationInfo.i)) {
                    throw new NoWhenBranchMatchedException();
                }
                iVar = b.h.f4627a;
            }
            AdGuardVPNIntegrationViewModel.this.holder.m1367e(iVar);
            AdGuardVPNIntegrationViewModel.this.m5633j().postValue(AdGuardVPNIntegrationViewModel.this.holder);
        }
    }

    /* JADX INFO: renamed from: I2.e$f */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4636i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(boolean z9) {
            super(0);
            this.f4636i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdGuardVPNIntegrationViewModel.this.integrationManager.mo35324p4(this.f4636i);
            if (this.f4636i && !AdGuardVPNIntegrationViewModel.this.uiSettingsManager.mo33005l0()) {
                AdGuardVPNIntegrationViewModel.this.uiSettingsManager.mo33001ha(true);
            }
            AdGuardVPNIntegrationViewModel.this.m5637n();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdGuardVPNIntegrationViewModel(IntegrationManager integrationManager, UiSettingsManager uiSettingsManager, SettingsManager settingsManager, Links links, AppStoreDetector appStoreDetector, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(appStoreDetector, "appStoreDetector");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.integrationManager = integrationManager;
        this.uiSettingsManager = uiSettingsManager;
        this.settingsManager = settingsManager;
        this.links = links;
        this.appStoreDetector = appStoreDetector;
        this.integrationStateLiveData = new RealTimeLiveData<>();
        this.uiEffectLiveData = new RealTimeLiveData<>();
        this.holder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("adguard-vpn-integration-view-model");
    }

    /* JADX INFO: renamed from: h */
    public final String m5631h(String channelName) {
        return this.links.mo1640b0("adguard_vpn_integration_screen", channelName, String.valueOf(this.appStoreDetector.mo13790a()));
    }

    /* JADX INFO: renamed from: i */
    public final c m5632i() {
        UpdateChannel updateChannelMo14280k2 = this.settingsManager.mo14280k2();
        int i10 = d.f4632a[updateChannelMo14280k2.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return new c.RedirectToMarket("com.adguard.vpn", new MarketRedirectFallback.CustomTab(m5631h(updateChannelMo14280k2.getChannelName()), null, false, 6, null));
        }
        if (i10 == 3) {
            return new c.RedirectToWebSite(m5631h(updateChannelMo14280k2.getChannelName()));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j */
    public final RealTimeLiveData<OptionalHolder<b>> m5633j() {
        return this.integrationStateLiveData;
    }

    /* JADX INFO: renamed from: k */
    public final RealTimeLiveData<c> m5634k() {
        return this.uiEffectLiveData;
    }

    /* JADX INFO: renamed from: l */
    public final void m5635l(EventRefererPage currentPage) {
        Intrinsics3.m34267g(currentPage, "currentPage");
        m7880a(EventName2.InstallVpnClick, currentPage);
        this.uiEffectLiveData.postValue(m5632i());
    }

    /* JADX INFO: renamed from: m */
    public final void m5636m() {
        this.uiEffectLiveData.postValue(m5632i());
    }

    /* JADX INFO: renamed from: n */
    public final void m5637n() {
        this.singleThread.mo34931d(new e());
    }

    /* JADX INFO: renamed from: o */
    public final void m5638o(boolean state) {
        this.singleThread.mo34931d(new f(state));
    }
}
