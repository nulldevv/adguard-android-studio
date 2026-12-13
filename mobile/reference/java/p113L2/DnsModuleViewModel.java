package p113L2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.ArrayList;
import p026C5.OptionalHolder;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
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

/* JADX INFO: renamed from: L2.d, reason: use source file name */
/* JADX INFO: compiled from: DnsModuleViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002')B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\r\u0010\"\u001a\u00020\u0014¢\u0006\u0004\b\"\u0010\u001cJ\r\u0010#\u001a\u00020\u0014¢\u0006\u0004\b#\u0010\u001cJ\u000f\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R#\u00107\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020302018\u0006¢\u0006\f\n\u0004\b#\u00104\u001a\u0004\b5\u00106R\u001a\u00109\u001a\b\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00108R\u0014\u0010<\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010;R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010@¨\u0006B"}, m34209d2 = {"LL2/d;", "LM5/a;", "Ly/c;", "dnsFilteringManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "LI0/d;", "outboundProxyManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Ly/c;Lw3/f;LY0/c;LI0/d;Lm3/e;LJ3/t;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "j", "(Lw3/e;)V", "Lw3/c;", "privateDnsState", "l", "(Lw3/c;)V", "onCleared", "()V", "", "state", "o", "(Z)V", "n", "k", "g", "LL2/d$c;", IntegerTokenConverter.CONVERTER_KEY, "()LL2/d$c;", "b", "Ly/c;", "c", "Lw3/f;", DateTokenConverter.CONVERTER_KEY, "LY0/c;", "e", "LI0/d;", "f", "Lm3/e;", "Lg5/l;", "LC5/b;", "LL2/d$b;", "Lg5/l;", "h", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsModuleViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: L2.d$a */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, DnsModuleViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7586b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsModuleViewModel) this.receiver).m7577j(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m7586b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.d$b, reason: from toString */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b \u0010\u001cR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u0019\u0010(¨\u0006)"}, m34209d2 = {"LL2/d$b;", "", "", "dnsProtectionEnabled", "dnsFilteringEnabled", "privateDnsEnabled", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "manualProxyEnabled", "LL2/d$c;", "selectedServer", "LX4/a;", "colorStrategy", "<init>", "(ZZZZLI0/c;ZLL2/d$c;LX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "c", "()Z", "b", "f", DateTokenConverter.CONVERTER_KEY, "e", "LI0/c;", "g", "()LI0/c;", "LL2/d$c;", "h", "()LL2/d$c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean dnsFilteringEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final c selectedServer;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(boolean z9, boolean z10, boolean z11, boolean z12, OutboundProxy outboundProxy, boolean z13, c selectedServer, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(selectedServer, "selectedServer");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.dnsProtectionEnabled = z9;
            this.dnsFilteringEnabled = z10;
            this.privateDnsEnabled = z11;
            this.fakeDnsEnabled = z12;
            this.selectedProxy = outboundProxy;
            this.manualProxyEnabled = z13;
            this.selectedServer = selectedServer;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getDnsFilteringEnabled() {
            return this.dnsFilteringEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFakeDnsEnabled() {
            return this.fakeDnsEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.dnsFilteringEnabled == configuration.dnsFilteringEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && this.fakeDnsEnabled == configuration.fakeDnsEnabled && Intrinsics3.m34262b(this.selectedProxy, configuration.selectedProxy) && this.manualProxyEnabled == configuration.manualProxyEnabled && Intrinsics3.m34262b(this.selectedServer, configuration.selectedServer) && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }

        /* JADX INFO: renamed from: h, reason: from getter */
        public final c getSelectedServer() {
            return this.selectedServer;
        }

        public int hashCode() {
            int iHashCode = ((((((Boolean.hashCode(this.dnsProtectionEnabled) * 31) + Boolean.hashCode(this.dnsFilteringEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled)) * 31;
            OutboundProxy outboundProxy = this.selectedProxy;
            return ((((((iHashCode + (outboundProxy == null ? 0 : outboundProxy.hashCode())) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + this.selectedServer.hashCode()) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", dnsFilteringEnabled=" + this.dnsFilteringEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ", selectedProxy=" + this.selectedProxy + ", manualProxyEnabled=" + this.manualProxyEnabled + ", selectedServer=" + this.selectedServer + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: L2.d$c */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"LL2/d$c;", "", "a", "b", "c", "LL2/d$c$a;", "LL2/d$c$b;", "LL2/d$c$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface c {

        /* JADX INFO: renamed from: L2.d$c$a */
        /* JADX INFO: compiled from: DnsModuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LL2/d$c$a;", "LL2/d$c;", "LI3/b;", "server", "<init>", "(LI3/b;)V", "a", "LI3/b;", "()LI3/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            public a(DnsServer server) {
                Intrinsics3.m34267g(server, "server");
                this.server = server;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DnsServer getServer() {
                return this.server;
            }
        }

        /* JADX INFO: renamed from: L2.d$c$b */
        /* JADX INFO: compiled from: DnsModuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m34209d2 = {"LL2/d$c$b;", "LL2/d$c;", "LI3/b;", "server", "LI3/a;", "dnsProvider", "<init>", "(LI3/b;LI3/a;)V", "a", "LI3/b;", "b", "()LI3/b;", "LI3/a;", "()LI3/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsServer server;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            public final DnsProvider dnsProvider;

            public b(DnsServer server, DnsProvider dnsProvider) {
                Intrinsics3.m34267g(server, "server");
                Intrinsics3.m34267g(dnsProvider, "dnsProvider");
                this.server = server;
                this.dnsProvider = dnsProvider;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DnsProvider getDnsProvider() {
                return this.dnsProvider;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final DnsServer getServer() {
                return this.server;
            }
        }

        /* JADX INFO: renamed from: L2.d$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsModuleViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LL2/d$c$c;", "LL2/d$c;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C10953c implements c {

            /* JADX INFO: renamed from: a */
            public static final C10953c f6553a = new C10953c();
        }
    }

    /* JADX INFO: renamed from: L2.d$d */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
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
            OutboundProxy outboundProxyMo4578h5;
            if (DnsModuleViewModel.this.outboundProxyManager.mo4575f0() && (outboundProxyMo4578h5 = DnsModuleViewModel.this.outboundProxyManager.mo4578h5()) != null) {
                outboundProxyMo4578h5.getSettings().m4552n(false);
                DnsModuleViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
                DnsModuleViewModel.m7579m(DnsModuleViewModel.this, null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: L2.d$e */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f6556i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f6556i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsModuleViewModel.this.m7578l(this.f6556i.getConflict());
        }
    }

    /* JADX INFO: renamed from: L2.d$f */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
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
            DnsModuleViewModel.m7579m(DnsModuleViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.d$g */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f6559i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(boolean z9) {
            super(0);
            this.f6559i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsModuleViewModel.this.dnsFilteringManager.mo40113m5(this.f6559i);
        }
    }

    /* JADX INFO: renamed from: L2.d$h */
    /* JADX INFO: compiled from: DnsModuleViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f6561i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(boolean z9) {
            super(0);
            this.f6561i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsModuleViewModel.this.dnsFilteringManager.mo40053L6(this.f6561i);
            DnsModuleViewModel.m7579m(DnsModuleViewModel.this, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DnsModuleViewModel(DnsFilteringManager dnsFilteringManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, OutboundProxyManager outboundProxyManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.outboundProxyManager = outboundProxyManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("dns-module-view-model");
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public final void m7577j(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new e(event));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final void m7578l(PrivateDnsConflict privateDnsState) {
        boolean z9;
        OutboundProxy.Settings settings;
        boolean z10 = false;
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
        c cVarM7582i = m7582i();
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        boolean z11 = outboundProxyMo4578h5 != null && (settings = outboundProxyMo4578h5.getSettings()) != null && settings.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
        boolean z12 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        boolean zMo40103i3 = this.dnsFilteringManager.mo40103i3();
        if (!z11 && !z12 && !z9 && zMo40089d2) {
            z10 = true;
        }
        this.configurationHolder.m1367e(new Configuration(zMo40089d2, zMo40103i3, z9, z11, outboundProxyMo4578h5, z12, cVarM7582i, ViewColorStrategyExtensions.m13529j(z10)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ void m7579m(DnsModuleViewModel dnsModuleViewModel, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            privateDnsConflict = null;
        }
        dnsModuleViewModel.m7578l(privateDnsConflict);
    }

    /* JADX INFO: renamed from: g */
    public final void m7580g() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: h */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m7581h() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: i */
    public final c m7582i() {
        DnsServer dnsServerMo40034D7 = this.dnsFilteringManager.mo40034D7();
        if (dnsServerMo40034D7 == null) {
            return c.C10953c.f6553a;
        }
        if (this.dnsFilteringManager.mo40124ob(dnsServerMo40034D7)) {
            return new c.a(dnsServerMo40034D7);
        }
        DnsProvider dnsProviderMo40062P9 = this.dnsFilteringManager.mo40062P9(dnsServerMo40034D7);
        return dnsProviderMo40062P9 == null ? new c.a(dnsServerMo40034D7) : new c.b(dnsServerMo40034D7, dnsProviderMo40062P9);
    }

    /* JADX INFO: renamed from: k */
    public final void m7583k() {
        this.singleThread.mo34931d(new f());
    }

    /* JADX INFO: renamed from: n */
    public final void m7584n(boolean state) {
        this.singleThread.mo34931d(new g(state));
    }

    /* JADX INFO: renamed from: o */
    public final void m7585o(boolean state) {
        this.singleThread.mo34931d(new h(state));
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }
}
