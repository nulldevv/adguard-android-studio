package p153P2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.preferences.catalog.BlockingModeType;
import com.adguard.android.storage.RoutingMode;
import com.adguard.dnslibs.proxy.DnsProxySettings;
import java.util.ArrayList;
import p026C5.OptionalHolder;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p530x5.Countable;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P2.a, reason: use source file name */
/* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001-B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b&\u0010%J#\u0010)\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u00152\n\b\u0002\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R#\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020504038\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u000205048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010;R\u0014\u0010?\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010>R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010@R$\u0010E\u001a\u0012\u0012\u0004\u0012\u00020B0Aj\b\u0012\u0004\u0012\u00020B`C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010D¨\u0006F"}, m34209d2 = {"LP2/a;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ly/c;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "h", "(Lw3/e;)V", "onCleared", "()V", "Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;", "blockingModeType", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "blockingMode", "m", "(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;)V", "", "address", "n", "(Ljava/lang/String;)V", "o", "", "code", "l", "(I)Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V", "f", "Lw3/c;", "privateDnsState", "j", "(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lw3/c;)V", "a", "Ly/c;", "b", "Lw3/f;", "c", "LY0/c;", DateTokenConverter.CONVERTER_KEY, "Lm3/e;", "Lg5/l;", "LC5/b;", "LP2/a$b;", "e", "Lg5/l;", "g", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesBlockingModeViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public BlockingModeType blockingModeType;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: P2.a$a */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, LowLevelPreferencesBlockingModeViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m9451b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LowLevelPreferencesBlockingModeViewModel) this.receiver).m9441h(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m9451b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: P2.a$b, reason: from toString */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b%\u0010#R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b&\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b \u0010\u0012R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b$\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001e\u0010(\u001a\u0004\b\u001c\u0010)¨\u0006*"}, m34209d2 = {"LP2/a$b;", "", "Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;", "blockingModeType", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "selectedBlockingMode", "", "dnsProtectionEnabled", "manualProxyEnabled", "privateDnsEnabled", "", "customBlockingIpv4", "customBlockingIpv6", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZZZLjava/lang/String;Ljava/lang/String;LX4/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;", "()Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;", "b", "Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "h", "()Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;", "c", "Z", "e", "()Z", DateTokenConverter.CONVERTER_KEY, "f", "g", "Ljava/lang/String;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final BlockingModeType blockingModeType;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final DnsProxySettings.BlockingMode selectedBlockingMode;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String customBlockingIpv4;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final String customBlockingIpv6;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(BlockingModeType blockingModeType, DnsProxySettings.BlockingMode selectedBlockingMode, boolean z9, boolean z10, boolean z11, String customBlockingIpv4, String customBlockingIpv6, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(blockingModeType, "blockingModeType");
            Intrinsics3.m34267g(selectedBlockingMode, "selectedBlockingMode");
            Intrinsics3.m34267g(customBlockingIpv4, "customBlockingIpv4");
            Intrinsics3.m34267g(customBlockingIpv6, "customBlockingIpv6");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.blockingModeType = blockingModeType;
            this.selectedBlockingMode = selectedBlockingMode;
            this.dnsProtectionEnabled = z9;
            this.manualProxyEnabled = z10;
            this.privateDnsEnabled = z11;
            this.customBlockingIpv4 = customBlockingIpv4;
            this.customBlockingIpv6 = customBlockingIpv6;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final BlockingModeType getBlockingModeType() {
            return this.blockingModeType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getCustomBlockingIpv4() {
            return this.customBlockingIpv4;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getCustomBlockingIpv6() {
            return this.customBlockingIpv6;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.blockingModeType == configuration.blockingModeType && this.selectedBlockingMode == configuration.selectedBlockingMode && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && Intrinsics3.m34262b(this.customBlockingIpv4, configuration.customBlockingIpv4) && Intrinsics3.m34262b(this.customBlockingIpv6, configuration.customBlockingIpv6) && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final DnsProxySettings.BlockingMode getSelectedBlockingMode() {
            return this.selectedBlockingMode;
        }

        public int hashCode() {
            return (((((((((((((this.blockingModeType.hashCode() * 31) + this.selectedBlockingMode.hashCode()) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + this.customBlockingIpv4.hashCode()) * 31) + this.customBlockingIpv6.hashCode()) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(blockingModeType=" + this.blockingModeType + ", selectedBlockingMode=" + this.selectedBlockingMode + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", customBlockingIpv4=" + this.customBlockingIpv4 + ", customBlockingIpv6=" + this.customBlockingIpv6 + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: P2.a$c */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f8172a;

        static {
            int[] iArr = new int[BlockingModeType.values().length];
            try {
                iArr[BlockingModeType.AdBlockRules.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BlockingModeType.HostsRules.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f8172a = iArr;
        }
    }

    /* JADX INFO: renamed from: P2.a$d */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BlockingModeType f8174i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(BlockingModeType blockingModeType) {
            super(0);
            this.f8174i = blockingModeType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBlockingModeViewModel.this.dnsFilteringManager.mo40053L6(true);
            LowLevelPreferencesBlockingModeViewModel.m9442k(LowLevelPreferencesBlockingModeViewModel.this, this.f8174i, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: P2.a$e */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f8176i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f8176i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            BlockingModeType blockingModeType = LowLevelPreferencesBlockingModeViewModel.this.blockingModeType;
            if (blockingModeType == null) {
                return;
            }
            LowLevelPreferencesBlockingModeViewModel.this.m9446j(blockingModeType, this.f8176i.getConflict());
        }
    }

    /* JADX INFO: renamed from: P2.a$f */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BlockingModeType f8178i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(BlockingModeType blockingModeType) {
            super(0);
            this.f8178i = blockingModeType;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBlockingModeViewModel.this.blockingModeType = this.f8178i;
            LowLevelPreferencesBlockingModeViewModel.m9442k(LowLevelPreferencesBlockingModeViewModel.this, this.f8178i, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: P2.a$g */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BlockingModeType f8179e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ LowLevelPreferencesBlockingModeViewModel f8180i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DnsProxySettings.BlockingMode f8181j;

        /* JADX INFO: renamed from: P2.a$g$a */
        /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f8182a;

            static {
                int[] iArr = new int[BlockingModeType.values().length];
                try {
                    iArr[BlockingModeType.AdBlockRules.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[BlockingModeType.HostsRules.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f8182a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(BlockingModeType blockingModeType, LowLevelPreferencesBlockingModeViewModel lowLevelPreferencesBlockingModeViewModel, DnsProxySettings.BlockingMode blockingMode) {
            super(0);
            this.f8179e = blockingModeType;
            this.f8180i = lowLevelPreferencesBlockingModeViewModel;
            this.f8181j = blockingMode;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int i10 = a.f8182a[this.f8179e.ordinal()];
            if (i10 == 1) {
                this.f8180i.dnsFilteringManager.mo40091e1(this.f8181j);
            } else if (i10 == 2) {
                this.f8180i.dnsFilteringManager.mo40115n0(this.f8181j);
            }
            LowLevelPreferencesBlockingModeViewModel.m9442k(this.f8180i, this.f8179e, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: P2.a$h */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8184i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(0);
            this.f8184i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBlockingModeViewModel.this.dnsFilteringManager.mo40047K7(this.f8184i);
        }
    }

    /* JADX INFO: renamed from: P2.a$i */
    /* JADX INFO: compiled from: LowLevelPreferencesBlockingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f8186i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str) {
            super(0);
            this.f8186i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesBlockingModeViewModel.this.dnsFilteringManager.mo40104ia(this.f8186i);
        }
    }

    public LowLevelPreferencesBlockingModeViewModel(DnsFilteringManager dnsFilteringManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("low-level-settings-blocking-mode");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public final void m9441h(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new e(event));
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ void m9442k(LowLevelPreferencesBlockingModeViewModel lowLevelPreferencesBlockingModeViewModel, BlockingModeType blockingModeType, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            privateDnsConflict = null;
        }
        lowLevelPreferencesBlockingModeViewModel.m9446j(blockingModeType, privateDnsConflict);
    }

    /* JADX INFO: renamed from: f */
    public final void m9443f(BlockingModeType blockingMode) {
        Intrinsics3.m34267g(blockingMode, "blockingMode");
        this.singleThread.mo34931d(new d(blockingMode));
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m9444g() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final void m9445i(BlockingModeType blockingMode) {
        Intrinsics3.m34267g(blockingMode, "blockingMode");
        this.singleThread.mo34931d(new f(blockingMode));
    }

    /* JADX INFO: renamed from: j */
    public final void m9446j(BlockingModeType blockingModeType, PrivateDnsConflict privateDnsState) {
        boolean z9;
        DnsProxySettings.BlockingMode blockingModeMo40044J1;
        boolean z10 = false;
        boolean z11 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        if (privateDnsState == null) {
            privateDnsState = PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null);
        }
        if (privateDnsState instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else {
            if (!(privateDnsState instanceof PrivateDnsConflict.Detected)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = true;
        }
        int i10 = c.f8172a[blockingModeType.ordinal()];
        if (i10 == 1) {
            blockingModeMo40044J1 = this.dnsFilteringManager.mo40044J1();
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            blockingModeMo40044J1 = this.dnsFilteringManager.mo40112m3();
        }
        DnsProxySettings.BlockingMode blockingMode = blockingModeMo40044J1;
        String strMo40074W = this.dnsFilteringManager.mo40074W();
        String strMo40025B = this.dnsFilteringManager.mo40025B();
        if (zMo40089d2 && !z9 && !z11) {
            z10 = true;
        }
        this.configurationHolder.m1367e(new Configuration(blockingModeType, blockingMode, zMo40089d2, z11, z9, strMo40074W, strMo40025B, ViewColorStrategyExtensions.m13529j(z10)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: l */
    public final BlockingModeType m9447l(int code) {
        BlockingModeType blockingModeType = (BlockingModeType) Countable.a.ofOrNull$default(BlockingModeType.INSTANCE, code, null, 2, null);
        return blockingModeType == null ? BlockingModeType.AdBlockRules : blockingModeType;
    }

    /* JADX INFO: renamed from: m */
    public final void m9448m(BlockingModeType blockingModeType, DnsProxySettings.BlockingMode blockingMode) {
        Intrinsics3.m34267g(blockingModeType, "blockingModeType");
        Intrinsics3.m34267g(blockingMode, "blockingMode");
        this.singleThread.mo34931d(new g(blockingModeType, this, blockingMode));
    }

    /* JADX INFO: renamed from: n */
    public final void m9449n(String address) {
        Intrinsics3.m34267g(address, "address");
        WorkExecutor2.m34992a(this.singleThread, new h(address)).m35048c();
    }

    /* JADX INFO: renamed from: o */
    public final void m9450o(String address) {
        Intrinsics3.m34267g(address, "address");
        WorkExecutor2.m34992a(this.singleThread, new i(address)).m35048c();
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }
}
