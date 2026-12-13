package p113L2;

import androidx.core.app.NotificationCompat;
import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.kit.integration.WorkState;
import java.util.ArrayList;
import java.util.List;
import p026C5.OptionalHolder;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p191T0.StateInfo;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p415n0.ProtectionFunctionalityState;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L2.a, reason: use source file name */
/* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u000202B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0014J\u001b\u0010\u001b\u001a\u00020\u00122\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0014J\r\u0010\u001e\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u0014J\u0017\u0010!\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00122\u0006\u0010 \u001a\u00020#H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00122\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R#\u0010=\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020807068\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR$\u0010J\u001a\u0012\u0012\u0004\u0012\u00020F0Ej\b\u0012\u0004\u0012\u00020F`G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010I¨\u0006K"}, m34209d2 = {"LL2/a;", "Landroidx/lifecycle/ViewModel;", "Ly/c;", "dnsFilteringManager", "Ln0/b;", "integrationManager", "LI0/d;", "outboundProxyManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Ly/c;Ln0/b;LI0/d;Lw3/f;LY0/c;Lm3/e;Lm3/N;)V", "Le7/E;", "q", "()V", "onCleared", "r", "p", "", "", "upstreams", "t", "(Ljava/util/List;)V", "s", "k", "Ln0/b$c;", NotificationCompat.CATEGORY_EVENT, "m", "(Ln0/b$c;)V", "Lw3/e;", "n", "(Lw3/e;)V", "LT0/i;", "stateInfo", "o", "(LT0/i;)V", "a", "Ly/c;", "b", "Ln0/b;", "c", "LI0/d;", DateTokenConverter.CONVERTER_KEY, "Lw3/f;", "e", "LY0/c;", "f", "Lm3/e;", "Lg5/l;", "LC5/b;", "LL2/a$d;", "g", "Lg5/l;", "l", "()Lg5/l;", "liveData", "Lm3/L;", "h", "Lm3/L;", "singleThread", IntegerTokenConverter.CONVERTER_KEY, "LC5/b;", "configurationHolder", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "j", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomaticDnsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> liveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: L2.a$a */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<IntegrationManager.c, Unit> {
        public a(Object obj) {
            super(1, obj, AutomaticDnsViewModel.class, "onNewCoreFunctionalityStateBundleReceived", "onNewCoreFunctionalityStateBundleReceived(Lcom/adguard/android/management/integration/IntegrationManager$NewCoreFunctionalityStateBundleReceivedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7502b(IntegrationManager.c p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AutomaticDnsViewModel) this.receiver).m7495m(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.c cVar) {
            m7502b(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.a$b */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public b(Object obj) {
            super(1, obj, AutomaticDnsViewModel.class, "onPrivateDnsConflictEvent", "onPrivateDnsConflictEvent(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7503b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AutomaticDnsViewModel) this.receiver).m7496n(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m7503b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.a$c */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public c(Object obj) {
            super(1, obj, AutomaticDnsViewModel.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7504b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((AutomaticDnsViewModel) this.receiver).m7497o(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m7504b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.a$d, reason: from toString */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b!\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000b\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010'\u001a\u0004\b%\u0010)R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010'\u001a\u0004\b,\u0010)R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b+\u0010)R\u0017\u0010\u000e\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u0010'\u001a\u0004\b&\u0010)R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u001f\u00100\u001a\u0004\b\u001d\u00101¨\u00062"}, m34209d2 = {"LL2/a$d;", "", "LL2/a$e;", "systemUpstreams", "", "", "outboundProxyUpstreams", "defaultOutboundProxyUpstreams", "", "integrationOrOutboundProxyEnabled", "selected", "dnsModuleEnabled", "privateDnsEnabled", "manualProxyEnabled", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "LX4/a;", "colorStrategy", "<init>", "(LL2/a$e;Ljava/util/List;Ljava/util/List;ZZZZZZLI0/c;LX4/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LL2/a$e;", "k", "()LL2/a$e;", "b", "Ljava/util/List;", "g", "()Ljava/util/List;", "c", DateTokenConverter.CONVERTER_KEY, "Z", "e", "()Z", IntegerTokenConverter.CONVERTER_KEY, "f", "h", "j", "LI0/c;", "()LI0/c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final e systemUpstreams;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> outboundProxyUpstreams;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> defaultOutboundProxyUpstreams;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean integrationOrOutboundProxyEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean selected;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean dnsModuleEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(e systemUpstreams, List<String> outboundProxyUpstreams, List<String> defaultOutboundProxyUpstreams, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, OutboundProxy outboundProxy, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(systemUpstreams, "systemUpstreams");
            Intrinsics3.m34267g(outboundProxyUpstreams, "outboundProxyUpstreams");
            Intrinsics3.m34267g(defaultOutboundProxyUpstreams, "defaultOutboundProxyUpstreams");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.systemUpstreams = systemUpstreams;
            this.outboundProxyUpstreams = outboundProxyUpstreams;
            this.defaultOutboundProxyUpstreams = defaultOutboundProxyUpstreams;
            this.integrationOrOutboundProxyEnabled = z9;
            this.selected = z10;
            this.dnsModuleEnabled = z11;
            this.privateDnsEnabled = z12;
            this.manualProxyEnabled = z13;
            this.fakeDnsEnabled = z14;
            this.selectedProxy = outboundProxy;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b */
        public final List<String> m7506b() {
            return this.defaultOutboundProxyUpstreams;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDnsModuleEnabled() {
            return this.dnsModuleEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFakeDnsEnabled() {
            return this.fakeDnsEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIntegrationOrOutboundProxyEnabled() {
            return this.integrationOrOutboundProxyEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.systemUpstreams, configuration.systemUpstreams) && Intrinsics3.m34262b(this.outboundProxyUpstreams, configuration.outboundProxyUpstreams) && Intrinsics3.m34262b(this.defaultOutboundProxyUpstreams, configuration.defaultOutboundProxyUpstreams) && this.integrationOrOutboundProxyEnabled == configuration.integrationOrOutboundProxyEnabled && this.selected == configuration.selected && this.dnsModuleEnabled == configuration.dnsModuleEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.fakeDnsEnabled == configuration.fakeDnsEnabled && Intrinsics3.m34262b(this.selectedProxy, configuration.selectedProxy) && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        /* JADX INFO: renamed from: g */
        public final List<String> m7511g() {
            return this.outboundProxyUpstreams;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.systemUpstreams.hashCode() * 31) + this.outboundProxyUpstreams.hashCode()) * 31) + this.defaultOutboundProxyUpstreams.hashCode()) * 31) + Boolean.hashCode(this.integrationOrOutboundProxyEnabled)) * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.dnsModuleEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled)) * 31;
            OutboundProxy outboundProxy = this.selectedProxy;
            return ((iHashCode + (outboundProxy == null ? 0 : outboundProxy.hashCode())) * 31) + this.colorStrategy.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final e getSystemUpstreams() {
            return this.systemUpstreams;
        }

        public String toString() {
            return "Configuration(systemUpstreams=" + this.systemUpstreams + ", outboundProxyUpstreams=" + this.outboundProxyUpstreams + ", defaultOutboundProxyUpstreams=" + this.defaultOutboundProxyUpstreams + ", integrationOrOutboundProxyEnabled=" + this.integrationOrOutboundProxyEnabled + ", selected=" + this.selected + ", dnsModuleEnabled=" + this.dnsModuleEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ", selectedProxy=" + this.selectedProxy + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: L2.a$e */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"LL2/a$e;", "", "a", "b", "LL2/a$e$a;", "LL2/a$e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface e {

        /* JADX INFO: renamed from: L2.a$e$a, reason: from toString */
        /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"LL2/a$e$a;", "LL2/a$e;", "", "", "upstreams", "<init>", "(Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Addresses implements e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final List<String> upstreams;

            public Addresses(List<String> upstreams) {
                Intrinsics3.m34267g(upstreams, "upstreams");
                this.upstreams = upstreams;
            }

            /* JADX INFO: renamed from: a */
            public final List<String> m7516a() {
                return this.upstreams;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Addresses) && Intrinsics3.m34262b(this.upstreams, ((Addresses) other).upstreams);
            }

            public int hashCode() {
                return this.upstreams.hashCode();
            }

            public String toString() {
                return "Addresses(upstreams=" + this.upstreams + ")";
            }
        }

        /* JADX INFO: renamed from: L2.a$e$b */
        /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LL2/a$e$b;", "LL2/a$e;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b implements e {

            /* JADX INFO: renamed from: a */
            public static final b f6444a = new b();

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 1689497427;
            }

            public String toString() {
                return "SystemResolver";
            }
        }
    }

    /* JADX INFO: renamed from: L2.a$f */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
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
            OutboundProxy outboundProxyMo4578h5;
            if (AutomaticDnsViewModel.this.outboundProxyManager.mo4575f0() && (outboundProxyMo4578h5 = AutomaticDnsViewModel.this.outboundProxyManager.mo4578h5()) != null) {
                outboundProxyMo4578h5.getSettings().m4552n(false);
                AutomaticDnsViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
                AutomaticDnsViewModel.this.m7492q();
            }
        }
    }

    /* JADX INFO: renamed from: L2.a$g */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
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
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    /* JADX INFO: renamed from: L2.a$h */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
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
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    /* JADX INFO: renamed from: L2.a$i */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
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
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    /* JADX INFO: renamed from: L2.a$j */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {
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
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    /* JADX INFO: renamed from: L2.a$k */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: L2.a$k$a */
        /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f6451a;

            static {
                int[] iArr = new int[WorkState.values().length];
                try {
                    iArr[WorkState.CollectiveWork.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f6451a = iArr;
            }
        }

        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Code duplicated, block: B:38:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:40:0x00d3  */
        /* JADX WARN: Code duplicated, block: B:46:0x00e6  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            WorkState workState;
            boolean z9;
            OutboundProxy.Settings settings;
            OutboundProxy.Settings settings2;
            OutboundProxy outboundProxyMo4578h5 = AutomaticDnsViewModel.this.outboundProxyManager.mo4578h5();
            boolean z10 = false;
            boolean z11 = outboundProxyMo4578h5 != null && (settings2 = outboundProxyMo4578h5.getSettings()) != null && settings2.getFakeDnsEnabled() && AutomaticDnsViewModel.this.outboundProxyManager.mo4575f0();
            boolean z12 = AutomaticDnsViewModel.this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
            boolean z13 = !(PrivateDnsConflictManager.a.m39504a(AutomaticDnsViewModel.this.privateDnsConflictManager, false, 1, null) instanceof PrivateDnsConflict.None);
            boolean zMo40089d2 = AutomaticDnsViewModel.this.dnsFilteringManager.mo40089d2();
            OptionalHolder optionalHolder = AutomaticDnsViewModel.this.configurationHolder;
            e addresses = AutomaticDnsViewModel.this.dnsFilteringManager.mo40028C5() ? e.b.f6444a : new e.Addresses(DnsFilteringManager.a.m40143a(AutomaticDnsViewModel.this.dnsFilteringManager, true, false, 2, null));
            List<String> listMo40102i2 = AutomaticDnsViewModel.this.dnsFilteringManager.mo40102i2();
            List<String> listMo40110l4 = AutomaticDnsViewModel.this.dnsFilteringManager.mo40110l4();
            OutboundProxy outboundProxyMo4578h6 = AutomaticDnsViewModel.this.outboundProxyManager.mo4578h5();
            if (outboundProxyMo4578h6 == null || (settings = outboundProxyMo4578h6.getSettings()) == null) {
                ProtectionFunctionalityState protectionFunctionalityStateMo35325u8 = AutomaticDnsViewModel.this.integrationManager.mo35325u8();
                workState = protectionFunctionalityStateMo35325u8 != null ? protectionFunctionalityStateMo35325u8.getWorkState() : null;
                if (workState == null && a.f6451a[workState.ordinal()] == 1) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            } else {
                if (!AutomaticDnsViewModel.this.outboundProxyManager.mo4575f0() || settings.getProxyMode() != OutboundProxyMode.SOCKS5) {
                    settings = null;
                }
                if (settings != null) {
                    z9 = settings.getFilterDnsRequests() && settings.getUdpThroughSocks5Enabled();
                } else {
                    ProtectionFunctionalityState protectionFunctionalityStateMo35325u9 = AutomaticDnsViewModel.this.integrationManager.mo35325u8();
                    if (protectionFunctionalityStateMo35325u9 != null) {
                    }
                    if (workState == null) {
                        z9 = false;
                    } else {
                        z9 = true;
                    }
                }
            }
            boolean z14 = AutomaticDnsViewModel.this.dnsFilteringManager.mo40034D7() == null;
            if (!z11 && !z12 && !z13 && zMo40089d2) {
                z10 = true;
            }
            optionalHolder.m1367e(new Configuration(addresses, listMo40102i2, listMo40110l4, z9, z14, zMo40089d2, z13, z12, z11, outboundProxyMo4578h5, ViewColorStrategyExtensions.m13529j(z10)));
            AutomaticDnsViewModel.this.m7494l().postValue(AutomaticDnsViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: L2.a$l */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomaticDnsViewModel.this.dnsFilteringManager.mo40080Z9(null);
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    /* JADX INFO: renamed from: L2.a$m */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<Unit> {
        public m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomaticDnsViewModel.this.dnsFilteringManager.mo40053L6(true);
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    /* JADX INFO: renamed from: L2.a$n */
    /* JADX INFO: compiled from: AutomaticDnsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List<String> f6455i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(List<String> list) {
            super(0);
            this.f6455i = list;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomaticDnsViewModel.this.dnsFilteringManager.mo40072U2(this.f6455i);
            AutomaticDnsViewModel.this.m7492q();
        }
    }

    public AutomaticDnsViewModel(DnsFilteringManager dnsFilteringManager, IntegrationManager integrationManager, OutboundProxyManager outboundProxyManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.integrationManager = integrationManager;
        this.outboundProxyManager = outboundProxyManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.bus = bus;
        this.liveData = new RealTimeLiveData<>();
        this.singleThread = threading.mo34954b("automatic-dns-view-model");
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(IntegrationManager.c.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new b(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new c(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public final void m7492q() {
        this.singleThread.mo34931d(new k());
    }

    /* JADX INFO: renamed from: k */
    public final void m7493k() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: l */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m7494l() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: m */
    public final void m7495m(IntegrationManager.c event) {
        this.singleThread.mo34931d(new g());
    }

    /* JADX INFO: renamed from: n */
    public final void m7496n(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new h());
    }

    /* JADX INFO: renamed from: o */
    public final void m7497o(StateInfo stateInfo) {
        this.singleThread.mo34931d(new i());
    }

    @Override // androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final void m7498p() {
        this.singleThread.mo34931d(new j());
    }

    /* JADX INFO: renamed from: r */
    public final void m7499r() {
        this.singleThread.mo34931d(new l());
    }

    /* JADX INFO: renamed from: s */
    public final void m7500s() {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: t */
    public final void m7501t(List<String> upstreams) {
        Intrinsics3.m34267g(upstreams, "upstreams");
        this.singleThread.mo34931d(new n(upstreams));
    }
}
