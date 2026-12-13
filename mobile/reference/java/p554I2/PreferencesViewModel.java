package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.https.HttpsFilteringMode;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.storage.Theme;
import p020C.ExtensionsManager;
import p032D1.Links;
import p060G.FilteringLogManager;
import p070H.FirewallManager;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p110L.StorageImpExManager;
import p126M5.TelemetryViewModel;
import p141O0.PrivateBrowserManager;
import p161Q0.ProcessManager;
import p241Y0.ProtectionSettingsManager;
import p251Z0.SamsungPayManager;
import p262a1.SettingsManager;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p371j0.CollectRequisiteImportResult;
import p372j1.UiSettingsManager;
import p394l1.VpnSettingsManager;
import p403m.AutomationManager;
import p404m0.ImpExSettingsByLinkManager;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.P, reason: use source file name */
/* JADX INFO: compiled from: PreferencesViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001yB¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b,\u0010-J\u000f\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00100J\u000f\u00102\u001a\u00020.H\u0002¢\u0006\u0004\b2\u00100J\u000f\u00103\u001a\u00020.H\u0002¢\u0006\u0004\b3\u00100J\u000f\u00104\u001a\u00020.H\u0002¢\u0006\u0004\b4\u00100J\u000f\u00105\u001a\u00020.H\u0002¢\u0006\u0004\b5\u00100J\u000f\u00106\u001a\u00020.H\u0002¢\u0006\u0004\b6\u00100J\u000f\u00107\u001a\u00020.H\u0002¢\u0006\u0004\b7\u00100J\u000f\u00108\u001a\u00020.H\u0002¢\u0006\u0004\b8\u00100J\u000f\u00109\u001a\u00020.H\u0002¢\u0006\u0004\b9\u00100J\u000f\u0010:\u001a\u00020.H\u0002¢\u0006\u0004\b:\u00100J\u000f\u0010;\u001a\u00020.H\u0002¢\u0006\u0004\b;\u00100J\u000f\u0010<\u001a\u00020.H\u0002¢\u0006\u0004\b<\u00100J\u000f\u0010=\u001a\u00020.H\u0002¢\u0006\u0004\b=\u00100J\u000f\u0010>\u001a\u00020.H\u0002¢\u0006\u0004\b>\u00100J\u000f\u0010?\u001a\u00020.H\u0002¢\u0006\u0004\b?\u00100J\r\u0010@\u001a\u00020.¢\u0006\u0004\b@\u00100J\r\u0010B\u001a\u00020A¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020.¢\u0006\u0004\bD\u00100J\r\u0010E\u001a\u00020A¢\u0006\u0004\bE\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR\u001d\u0010r\u001a\b\u0012\u0004\u0012\u00020m0l8\u0006¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\bp\u0010qR\u001d\u0010u\u001a\b\u0012\u0004\u0012\u00020s0l8\u0006¢\u0006\f\n\u0004\b:\u0010o\u001a\u0004\bt\u0010qR\u0014\u0010x\u001a\u00020v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010w¨\u0006z"}, m34209d2 = {"LI2/P;", "LM5/a;", "LJ/i;", "httpsFilteringManager", "LL/q;", "storageImpExManager", "LQ0/a;", "processManager", "LZ0/a;", "samsungPayManager", "LH/x;", "firewallManager", "La1/a;", "settingsManager", "Lm/b;", "automationManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LC/d;", "extensionsManager", "Ly/c;", "dnsFilteringManager", "LI0/d;", "outboundProxyManager", "LY0/c;", "protectionSettingsManager", "Ll1/a;", "vpnSettingsManager", "Lj1/c;", "uiSettingsManager", "Lx/a;", "distributionManager", "LD1/h;", "links", "Lm0/b;", "impExSettingsByLinkManager", "LG/n;", "filteringLogManager", "LO0/a;", "privateBrowserManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LJ/i;LL/q;LQ0/a;LZ0/a;LH/x;La1/a;Lm/b;Lcom/adguard/android/management/filtering/a;LC/d;Ly/c;LI0/d;LY0/c;Ll1/a;Lj1/c;Lx/a;LD1/h;Lm0/b;LG/n;LO0/a;LJ3/t;Lm3/N;)V", "Le7/E;", "E", "()V", "C", "A", "I", "z", "H", "x", "D", "J", "P", "v", "w", "O", "y", "B", "K", "L", "", "F", "()Ljava/lang/String;", "M", "N", "b", "LJ/i;", "c", "LL/q;", DateTokenConverter.CONVERTER_KEY, "LQ0/a;", "e", "LZ0/a;", "f", "LH/x;", "g", "La1/a;", "h", "Lm/b;", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/management/filtering/a;", "j", "LC/d;", "k", "Ly/c;", "l", "LI0/d;", "m", "LY0/c;", "n", "Ll1/a;", "o", "Lj1/c;", "p", "Lx/a;", "q", "LD1/h;", "r", "Lm0/b;", "s", "LG/n;", "t", "LO0/a;", "Lg5/l;", "Lj0/b;", "u", "Lg5/l;", "getCollectDataToImportResultLiveData", "()Lg5/l;", "collectDataToImportResultLiveData", "LI2/P$a;", "G", "configurationLiveData", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreferencesViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final StorageImpExManager storageImpExManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final ImpExSettingsByLinkManager impExSettingsByLinkManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final PrivateBrowserManager privateBrowserManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final RealTimeLiveData<CollectRequisiteImportResult> collectDataToImportResultLiveData;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final RealTimeLiveData<Configuration> configurationLiveData;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.P$a, reason: from toString */
    /* JADX INFO: compiled from: PreferencesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"LI2/P$a;", "", "Lcom/adguard/android/storage/Theme;", "currentTheme", "", "currentHighContrastTheme", "<init>", "(Lcom/adguard/android/storage/Theme;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/Theme;", "b", "()Lcom/adguard/android/storage/Theme;", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Theme currentTheme;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean currentHighContrastTheme;

        public Configuration(Theme currentTheme, boolean z9) {
            Intrinsics3.m34267g(currentTheme, "currentTheme");
            this.currentTheme = currentTheme;
            this.currentHighContrastTheme = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getCurrentHighContrastTheme() {
            return this.currentHighContrastTheme;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Theme getCurrentTheme() {
            return this.currentTheme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.currentTheme == configuration.currentTheme && this.currentHighContrastTheme == configuration.currentHighContrastTheme;
        }

        public int hashCode() {
            return (this.currentTheme.hashCode() * 31) + Boolean.hashCode(this.currentHighContrastTheme);
        }

        public String toString() {
            return "Configuration(currentTheme=" + this.currentTheme + ", currentHighContrastTheme=" + this.currentHighContrastTheme + ")";
        }
    }

    /* JADX INFO: renamed from: I2.P$b */
    /* JADX INFO: compiled from: PreferencesViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4061a;

        static {
            int[] iArr = new int[FilterGroup.values().length];
            try {
                iArr[FilterGroup.Custom.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f4061a = iArr;
        }
    }

    /* JADX INFO: renamed from: I2.P$c */
    /* JADX INFO: compiled from: PreferencesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesViewModel.this.m5162G().postValue(new Configuration(PreferencesViewModel.this.settingsManager.mo14271e(), PreferencesViewModel.this.settingsManager.mo14249J3()));
        }
    }

    /* JADX INFO: renamed from: I2.P$d */
    /* JADX INFO: compiled from: PreferencesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PreferencesViewModel.this.m5160E();
            PreferencesViewModel.this.m5158C();
            PreferencesViewModel.this.m5156A();
            PreferencesViewModel.this.m5164I();
            PreferencesViewModel.this.m5176z();
            PreferencesViewModel.this.m5163H();
            PreferencesViewModel.this.m5174x();
            PreferencesViewModel.this.m5159D();
            PreferencesViewModel.this.m5165J();
            PreferencesViewModel.this.m5171P();
            PreferencesViewModel.this.m5172v();
            PreferencesViewModel.this.m5173w();
            PreferencesViewModel.this.m5170O();
            PreferencesViewModel.this.m5175y();
            PreferencesViewModel.this.m5157B();
            PreferencesViewModel.this.m5166K();
        }
    }

    /* JADX INFO: renamed from: I2.P$e */
    /* JADX INFO: compiled from: PreferencesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<String> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            PreferencesViewModel.this.links.mo1631U();
            return PreferencesViewModel.this.impExSettingsByLinkManager.mo34860d(PreferencesViewModel.this.links.mo1631U());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferencesViewModel(HttpsFilteringManager httpsFilteringManager, StorageImpExManager storageImpExManager, ProcessManager processManager, SamsungPayManager samsungPayManager, FirewallManager firewallManager, SettingsManager settingsManager, AutomationManager automationManager, FilteringManager filteringManager, ExtensionsManager extensionsManager, DnsFilteringManager dnsFilteringManager, OutboundProxyManager outboundProxyManager, ProtectionSettingsManager protectionSettingsManager, VpnSettingsManager vpnSettingsManager, UiSettingsManager uiSettingsManager, DistributionManager distributionManager, Links links, ImpExSettingsByLinkManager impExSettingsByLinkManager, FilteringLogManager filteringLogManager, PrivateBrowserManager privateBrowserManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(storageImpExManager, "storageImpExManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(impExSettingsByLinkManager, "impExSettingsByLinkManager");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(privateBrowserManager, "privateBrowserManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.httpsFilteringManager = httpsFilteringManager;
        this.storageImpExManager = storageImpExManager;
        this.processManager = processManager;
        this.samsungPayManager = samsungPayManager;
        this.firewallManager = firewallManager;
        this.settingsManager = settingsManager;
        this.automationManager = automationManager;
        this.filteringManager = filteringManager;
        this.extensionsManager = extensionsManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.uiSettingsManager = uiSettingsManager;
        this.distributionManager = distributionManager;
        this.links = links;
        this.impExSettingsByLinkManager = impExSettingsByLinkManager;
        this.filteringLogManager = filteringLogManager;
        this.privateBrowserManager = privateBrowserManager;
        this.collectDataToImportResultLiveData = new RealTimeLiveData<>();
        this.configurationLiveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("preferences-view-model");
    }

    /* JADX INFO: renamed from: A */
    public final void m5156A() {
        this.extensionsManager.mo1032Ka();
    }

    /* JADX INFO: renamed from: B */
    public final void m5157B() {
        this.filteringLogManager.mo3548N6();
    }

    /* JADX INFO: renamed from: C */
    public final void m5158C() {
        for (FilterGroup filterGroup : FilterGroup.getEntries()) {
            if (b.f4061a[filterGroup.ordinal()] == 1) {
                this.filteringManager.mo16508V3();
            } else {
                this.filteringManager.mo16552ja(filterGroup);
                this.filteringManager.mo16498Q4(filterGroup);
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m5159D() {
        this.firewallManager.mo4110a5();
    }

    /* JADX INFO: renamed from: E */
    public final void m5160E() {
        this.settingsManager.mo14299x7();
        this.settingsManager.mo14296t7();
        this.settingsManager.mo14298x4();
        this.settingsManager.mo14281k6();
        this.settingsManager.mo14260T5();
        this.settingsManager.mo14238B9();
        this.settingsManager.mo14261W3();
        this.settingsManager.mo14287o5();
        this.settingsManager.mo14252L7();
        this.settingsManager.mo14288o8();
        this.settingsManager.mo14242E9();
        this.settingsManager.mo14286la();
        this.settingsManager.mo14285l8();
        this.settingsManager.mo14244H5();
        this.automationManager.mo34834F9();
        this.automationManager.mo34840b9();
        this.uiSettingsManager.mo32976Pa();
        this.uiSettingsManager.mo33020u6();
        this.uiSettingsManager.mo32958D6();
        this.uiSettingsManager.mo32989Y5();
        this.uiSettingsManager.mo32984Wa();
        this.uiSettingsManager.mo32975P6();
        this.uiSettingsManager.mo33003i6();
    }

    /* JADX INFO: renamed from: F */
    public final String m5161F() {
        return this.storageImpExManager.mo7331a();
    }

    /* JADX INFO: renamed from: G */
    public final RealTimeLiveData<Configuration> m5162G() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: H */
    public final void m5163H() {
        this.httpsFilteringManager.mo6565T4();
        this.httpsFilteringManager.mo6590u7(HttpsFilteringMode.AllExceptDomainsFromList);
        this.httpsFilteringManager.mo6590u7(HttpsFilteringMode.OnlyDomainsFromList);
        this.httpsFilteringManager.mo6578i7().m35048c();
        this.httpsFilteringManager.mo6571Y6();
        this.httpsFilteringManager.mo6579j8();
        this.httpsFilteringManager.mo6588ta();
        this.httpsFilteringManager.mo6585s7();
    }

    /* JADX INFO: renamed from: I */
    public final void m5164I() {
        this.dnsFilteringManager.mo40131s4();
        this.dnsFilteringManager.mo40121o6();
        this.dnsFilteringManager.mo40052L4();
        this.dnsFilteringManager.mo40120o4();
        this.dnsFilteringManager.mo40029C6();
        this.dnsFilteringManager.mo40082a6();
        this.dnsFilteringManager.mo40031Ca();
        this.dnsFilteringManager.mo40100h8();
        this.dnsFilteringManager.mo40078X3();
        this.dnsFilteringManager.mo40037E5();
        this.dnsFilteringManager.mo40024A7();
        this.dnsFilteringManager.mo40108j4();
        this.dnsFilteringManager.mo40068S3();
        this.dnsFilteringManager.mo40064Q8();
        this.dnsFilteringManager.mo40030C8();
        this.dnsFilteringManager.mo40083ab();
        this.dnsFilteringManager.mo40116n4();
        this.dnsFilteringManager.mo40090d6();
        this.dnsFilteringManager.mo40098g8();
        this.dnsFilteringManager.mo40042I5();
        this.dnsFilteringManager.mo40048K8();
        this.dnsFilteringManager.mo40141z9();
        this.dnsFilteringManager.mo40109ka();
        this.httpsFilteringManager.mo6570Xa();
        this.httpsFilteringManager.mo6584p9();
        this.httpsFilteringManager.mo6589u4();
        this.filteringManager.mo16465B5();
        this.outboundProxyManager.mo4581n6();
        this.protectionSettingsManager.mo13729x8();
        this.protectionSettingsManager.mo13731y5();
        this.protectionSettingsManager.mo13713i9();
        this.protectionSettingsManager.mo13727w6();
        this.protectionSettingsManager.mo13702Ya();
        this.protectionSettingsManager.mo13678Ba();
        this.protectionSettingsManager.mo13700X8();
        this.protectionSettingsManager.mo13685La();
        this.protectionSettingsManager.mo13691Q9();
        this.protectionSettingsManager.mo13694S9();
        this.protectionSettingsManager.mo13688O4();
        this.protectionSettingsManager.mo13708d4();
        this.protectionSettingsManager.mo13693Ra();
        this.protectionSettingsManager.mo13689O7();
        this.protectionSettingsManager.mo13697U9();
        this.protectionSettingsManager.mo13680F7();
        this.vpnSettingsManager.mo34327ya();
        this.vpnSettingsManager.mo34308G4();
        this.vpnSettingsManager.mo34311W4();
        this.vpnSettingsManager.mo34320q9();
        this.vpnSettingsManager.mo34312W6();
        this.vpnSettingsManager.mo34314ga();
        this.vpnSettingsManager.mo34321t8();
        this.uiSettingsManager.mo32999ea();
        this.distributionManager.mo39730f();
        this.samsungPayManager.mo13950S5();
    }

    /* JADX INFO: renamed from: J */
    public final void m5165J() {
        this.outboundProxyManager.mo4577f6().m35048c();
        this.outboundProxyManager.mo4563Ea();
        this.outboundProxyManager.mo4561C4();
        this.outboundProxyManager.mo4566Ma();
    }

    /* JADX INFO: renamed from: K */
    public final void m5166K() {
        this.privateBrowserManager.mo9093k5();
        this.privateBrowserManager.mo9086V6();
    }

    /* JADX INFO: renamed from: L */
    public final void m5167L() {
        this.singleThread.mo34931d(new c());
    }

    /* JADX INFO: renamed from: M */
    public final void m5168M() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: N */
    public final String m5169N() {
        return (String) WorkExecutor2.m34992a(this.singleThread, new e()).m35048c();
    }

    /* JADX INFO: renamed from: O */
    public final void m5170O() {
        this.filteringManager.mo16533f5();
    }

    /* JADX INFO: renamed from: P */
    public final void m5171P() {
        this.filteringManager.mo16570q5();
        this.filteringManager.mo16494O8();
    }

    /* JADX INFO: renamed from: v */
    public final void m5172v() {
        this.filteringManager.mo16575rb();
        this.filteringManager.mo16584u9();
    }

    /* JADX INFO: renamed from: w */
    public final void m5173w() {
        this.filteringManager.mo16569pb();
    }

    /* JADX INFO: renamed from: x */
    public final void m5174x() {
        this.filteringManager.mo16511X4().m35048c();
        this.filteringManager.mo16577s9().m35048c();
    }

    /* JADX INFO: renamed from: y */
    public final void m5175y() {
        this.filteringManager.mo16503R9();
    }

    /* JADX INFO: renamed from: z */
    public final void m5176z() {
        this.dnsFilteringManager.mo40094f7();
        this.dnsFilteringManager.mo40055M3();
        this.dnsFilteringManager.mo40096g5();
        this.dnsFilteringManager.mo40139wa();
        this.dnsFilteringManager.mo40032D0();
    }
}
