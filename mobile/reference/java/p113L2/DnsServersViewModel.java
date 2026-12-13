package p113L2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.dns.DnsServersListFragment;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.network.OutboundProxyMode;
import com.adguard.dnslibs.proxy.DnsStamp;
import com.adguard.kit.integration.WorkState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p074H3.DnsServersManager;
import p081I0.OutboundProxy;
import p081I0.OutboundProxyManager;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.FeaturedDnsServer;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p139N8.StringsJVM;
import p191T0.StateInfo;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p241Y0.ProtectionSettingsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p415n0.IntegrationManager;
import p415n0.ProtectionFunctionalityState;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict;
import p517w3.PrivateDnsConflict2;
import p517w3.PrivateDnsConflictManager;
import p534y.DnsFilteringManager;
import p534y.DnsServerExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: L2.f, reason: use source file name */
/* JADX INFO: compiled from: DnsServersViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 x2\u00020\u0001:\u0004UWY[BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J#\u0010)\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010(\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u00020\u00182\n\b\u0002\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u0010\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\"\u0018\u000100*\u00020\u00022\u0006\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u0004\u0018\u00010\"*\u00020\u00022\u0006\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00107\u001a\u0004\u0018\u000106*\u00020\u00022\u0006\u0010/\u001a\u00020&H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\u0018H\u0014¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u0018¢\u0006\u0004\b;\u0010:J\r\u0010<\u001a\u00020\u0018¢\u0006\u0004\b<\u0010:J\u0015\u0010>\u001a\u00020\u00182\u0006\u0010=\u001a\u000201¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020\u0018¢\u0006\u0004\b@\u0010:J\r\u0010A\u001a\u00020\u0018¢\u0006\u0004\bA\u0010:J\u0015\u0010C\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\"¢\u0006\u0004\bC\u0010%J\u0015\u0010F\u001a\u00020D2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u001d\u0010I\u001a\u00020\u00182\u0006\u0010B\u001a\u00020\"2\u0006\u0010H\u001a\u00020D¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u0004\u0018\u00010&2\u0006\u0010K\u001a\u00020&¢\u0006\u0004\bL\u0010MJ\u0015\u0010N\u001a\u0002062\u0006\u0010/\u001a\u00020&¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0018¢\u0006\u0004\bP\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010\\R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R#\u0010f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020a0`0_8\u0006¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010m\u001a\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010lR\u001a\u0010q\u001a\b\u0012\u0004\u0012\u00020D0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR$\u0010w\u001a\u0012\u0012\u0004\u0012\u00020s0rj\b\u0012\u0004\u0012\u00020s`t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006y"}, m34209d2 = {"LL2/f;", "LM5/a;", "Ly/c;", "dnsFilteringManager", "LH3/d;", "dnsServersManager", "Lw3/f;", "privateDnsConflictManager", "LY0/c;", "protectionSettingsManager", "Ln0/b;", "integrationManager", "LI0/d;", "outboundProxyManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Ly/c;LH3/d;Lw3/f;LY0/c;Ln0/b;LI0/d;Lm3/e;LJ3/t;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "x", "(Lw3/e;)V", "Ln0/b$c;", "w", "(Ln0/b$c;)V", "LT0/i;", "stateInfo", "y", "(LT0/i;)V", "LI3/b;", "dnsServer", "G", "(LI3/b;)V", "", "scheme", "upstream", "p", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lw3/c;", "privateDnsConflict", "A", "(Lw3/c;)V", "dnsServerAddress", "Le7/n;", "LI3/a;", "u", "(Ly/c;Ljava/lang/String;)Le7/n;", "t", "(Ly/c;Ljava/lang/String;)LI3/b;", "LL2/f$f;", "s", "(Ly/c;Ljava/lang/String;)LL2/f$f;", "onCleared", "()V", "z", "K", "provider", "F", "(LI3/a;)V", "I", "J", "server", "H", "", "id", "C", "(I)I", "position", "D", "(LI3/b;I)V", "stamp", "q", "(Ljava/lang/String;)Ljava/lang/String;", "E", "(Ljava/lang/String;)LL2/f$f;", "r", "b", "Ly/c;", "c", "LH3/d;", DateTokenConverter.CONVERTER_KEY, "Lw3/f;", "e", "LY0/c;", "f", "Ln0/b;", "g", "LI0/d;", "h", "Lm3/e;", "Lg5/l;", "LC5/b;", "LL2/f$e;", IntegerTokenConverter.CONVERTER_KEY, "Lg5/l;", "v", "()Lg5/l;", "configurationLiveData", "j", "LC5/b;", "configurationHolder", "Lm3/L;", "k", "Lm3/L;", "singleThread", "", "l", "Ljava/util/List;", "adGuardDnsProvidersIds", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "subscriptions", "n", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsServersViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: o */
    public static final Logger2 f6598o = LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsServersListFragment.class));

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DnsServersManager dnsServersManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PrivateDnsConflictManager privateDnsConflictManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final List<Integer> adGuardDnsProvidersIds;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: L2.f$a */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, DnsServersViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7661b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsServersViewModel) this.receiver).m7642x(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m7661b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.f$b */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public b(Object obj) {
            super(1, obj, DnsServersViewModel.class, "onProtectionStateInfoChanged", "onProtectionStateInfoChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7662b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsServersViewModel) this.receiver).m7643y(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m7662b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.f$c */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<IntegrationManager.c, Unit> {
        public c(Object obj) {
            super(1, obj, DnsServersViewModel.class, "onNewCoreFunctionalityStateBundleReceived", "onNewCoreFunctionalityStateBundleReceived(Lcom/adguard/android/management/integration/IntegrationManager$NewCoreFunctionalityStateBundleReceivedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m7663b(IntegrationManager.c p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsServersViewModel) this.receiver).m7641w(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(IntegrationManager.c cVar) {
            m7663b(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: L2.f$e, reason: from toString */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001Bs\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\u0006\u0010\u000f\u001a\u00020\n\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010!R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b%\u0010+R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010+R\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b.\u0010+R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010*\u001a\u0004\b,\u0010+R\u0017\u0010\u000f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b)\u0010+R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b'\u00102\u001a\u0004\b\"\u00103¨\u00064"}, m34209d2 = {"LL2/f$e;", "", "", "LI3/a;", "adGuardProviders", "popularProviders", "LI3/b;", "customServers", "LL2/f$g;", "selectedServer", "", "dnsProtectionEnabled", "privateDnsEnabled", "manualProxyEnabled", "integrationOrOutboundProxyEnabled", "fakeDnsEnabled", "LI0/c;", "selectedProxy", "LX4/a;", "colorStrategy", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;LL2/f$g;ZZZZZLI0/c;LX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "()Ljava/util/List;", "b", "h", "c", DateTokenConverter.CONVERTER_KEY, "LL2/f$g;", "k", "()LL2/f$g;", "e", "Z", "()Z", "f", IntegerTokenConverter.CONVERTER_KEY, "g", "j", "LI0/c;", "()LI0/c;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DnsProvider> adGuardProviders;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<DnsProvider> popularProviders;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final List<DnsServer> customServers;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final g selectedServer;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean dnsProtectionEnabled;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final boolean privateDnsEnabled;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean manualProxyEnabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        public final boolean integrationOrOutboundProxyEnabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public final boolean fakeDnsEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public final OutboundProxy selectedProxy;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(List<DnsProvider> adGuardProviders, List<DnsProvider> popularProviders, List<? extends DnsServer> customServers, g selectedServer, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, OutboundProxy outboundProxy, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(adGuardProviders, "adGuardProviders");
            Intrinsics3.m34267g(popularProviders, "popularProviders");
            Intrinsics3.m34267g(customServers, "customServers");
            Intrinsics3.m34267g(selectedServer, "selectedServer");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.adGuardProviders = adGuardProviders;
            this.popularProviders = popularProviders;
            this.customServers = customServers;
            this.selectedServer = selectedServer;
            this.dnsProtectionEnabled = z9;
            this.privateDnsEnabled = z10;
            this.manualProxyEnabled = z11;
            this.integrationOrOutboundProxyEnabled = z12;
            this.fakeDnsEnabled = z13;
            this.selectedProxy = outboundProxy;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a */
        public final List<DnsProvider> m7664a() {
            return this.adGuardProviders;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: c */
        public final List<DnsServer> m7666c() {
            return this.customServers;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getDnsProtectionEnabled() {
            return this.dnsProtectionEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getFakeDnsEnabled() {
            return this.fakeDnsEnabled;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.adGuardProviders, configuration.adGuardProviders) && Intrinsics3.m34262b(this.popularProviders, configuration.popularProviders) && Intrinsics3.m34262b(this.customServers, configuration.customServers) && Intrinsics3.m34262b(this.selectedServer, configuration.selectedServer) && this.dnsProtectionEnabled == configuration.dnsProtectionEnabled && this.privateDnsEnabled == configuration.privateDnsEnabled && this.manualProxyEnabled == configuration.manualProxyEnabled && this.integrationOrOutboundProxyEnabled == configuration.integrationOrOutboundProxyEnabled && this.fakeDnsEnabled == configuration.fakeDnsEnabled && Intrinsics3.m34262b(this.selectedProxy, configuration.selectedProxy) && this.colorStrategy == configuration.colorStrategy;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final boolean getIntegrationOrOutboundProxyEnabled() {
            return this.integrationOrOutboundProxyEnabled;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getManualProxyEnabled() {
            return this.manualProxyEnabled;
        }

        /* JADX INFO: renamed from: h */
        public final List<DnsProvider> m7671h() {
            return this.popularProviders;
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.adGuardProviders.hashCode() * 31) + this.popularProviders.hashCode()) * 31) + this.customServers.hashCode()) * 31) + this.selectedServer.hashCode()) * 31) + Boolean.hashCode(this.dnsProtectionEnabled)) * 31) + Boolean.hashCode(this.privateDnsEnabled)) * 31) + Boolean.hashCode(this.manualProxyEnabled)) * 31) + Boolean.hashCode(this.integrationOrOutboundProxyEnabled)) * 31) + Boolean.hashCode(this.fakeDnsEnabled)) * 31;
            OutboundProxy outboundProxy = this.selectedProxy;
            return ((iHashCode + (outboundProxy == null ? 0 : outboundProxy.hashCode())) * 31) + this.colorStrategy.hashCode();
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getPrivateDnsEnabled() {
            return this.privateDnsEnabled;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final OutboundProxy getSelectedProxy() {
            return this.selectedProxy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final g getSelectedServer() {
            return this.selectedServer;
        }

        public String toString() {
            return "Configuration(adGuardProviders=" + this.adGuardProviders + ", popularProviders=" + this.popularProviders + ", customServers=" + this.customServers + ", selectedServer=" + this.selectedServer + ", dnsProtectionEnabled=" + this.dnsProtectionEnabled + ", privateDnsEnabled=" + this.privateDnsEnabled + ", manualProxyEnabled=" + this.manualProxyEnabled + ", integrationOrOutboundProxyEnabled=" + this.integrationOrOutboundProxyEnabled + ", fakeDnsEnabled=" + this.fakeDnsEnabled + ", selectedProxy=" + this.selectedProxy + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: L2.f$f */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m34209d2 = {"LL2/f$f;", "", "a", "b", "c", "LL2/f$f$a;", "LL2/f$f$b;", "LL2/f$f$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface f {

        /* JADX INFO: renamed from: L2.f$f$a */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LL2/f$f$a;", "LL2/f$f;", "LI3/b;", "server", "<init>", "(LI3/b;)V", "a", "LI3/b;", "()LI3/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements f {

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

        /* JADX INFO: renamed from: L2.f$f$b */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LL2/f$f$b;", "LL2/f$f;", "LI3/a;", "provider", "<init>", "(LI3/a;)V", "a", "LI3/a;", "()LI3/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements f {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final DnsProvider provider;

            public b(DnsProvider provider) {
                Intrinsics3.m34267g(provider, "provider");
                this.provider = provider;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final DnsProvider getProvider() {
                return this.provider;
            }
        }

        /* JADX INFO: renamed from: L2.f$f$c */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LL2/f$f$c;", "LL2/f$f;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements f {

            /* JADX INFO: renamed from: a */
            public static final c f6624a = new c();
        }
    }

    /* JADX INFO: renamed from: L2.f$g */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, m34209d2 = {"LL2/f$g;", "", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LL2/f$g$a;", "LL2/f$g$b;", "LL2/f$g$c;", "LL2/f$g$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface g {

        /* JADX INFO: renamed from: L2.f$g$a */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LL2/f$g$a;", "LL2/f$g;", "", "selectedServerId", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int selectedServerId;

            public a(int i10) {
                this.selectedServerId = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getSelectedServerId() {
                return this.selectedServerId;
            }
        }

        /* JADX INFO: renamed from: L2.f$g$b */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LL2/f$g$b;", "LL2/f$g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements g {

            /* JADX INFO: renamed from: a */
            public static final b f6626a = new b();
        }

        /* JADX INFO: renamed from: L2.f$g$c */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LL2/f$g$c;", "LL2/f$g;", "", "selectedServerId", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c implements g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int selectedServerId;

            public c(int i10) {
                this.selectedServerId = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getSelectedServerId() {
                return this.selectedServerId;
            }
        }

        /* JADX INFO: renamed from: L2.f$g$d */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"LL2/f$g$d;", "LL2/f$g;", "", "selectedServerId", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d implements g {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final int selectedServerId;

            public d(int i10) {
                this.selectedServerId = i10;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final int getSelectedServerId() {
                return this.selectedServerId;
            }
        }
    }

    /* JADX INFO: renamed from: L2.f$h */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class h {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f6629a;

        static {
            int[] iArr = new int[WorkState.values().length];
            try {
                iArr[WorkState.CollectiveWork.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f6629a = iArr;
        }
    }

    /* JADX INFO: renamed from: L2.f$i */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<OptionalHolder<String>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f6630e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersViewModel f6631i;

        /* JADX INFO: renamed from: L2.f$i$a */
        /* JADX INFO: compiled from: DnsServersViewModel.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f6632a;

            static {
                int[] iArr = new int[DnsStamp.ProtoType.values().length];
                try {
                    iArr[DnsStamp.ProtoType.PLAIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DnsStamp.ProtoType.DNSCRYPT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DnsStamp.ProtoType.DOH.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[DnsStamp.ProtoType.TLS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[DnsStamp.ProtoType.DOQ.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f6632a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, DnsServersViewModel dnsServersViewModel) {
            super(0);
            this.f6630e = str;
            this.f6631i = dnsServersViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<String> invoke() {
            Logger2 logger2 = DnsServersViewModel.f6598o;
            String serverAddr = this.f6630e;
            DnsServersViewModel dnsServersViewModel = this.f6631i;
            String str = null;
            try {
                DnsStamp dnsStamp = DnsStamp.parse(serverAddr);
                DnsStamp.ProtoType proto = dnsStamp != null ? dnsStamp.getProto() : null;
                int i10 = proto == null ? -1 : a.f6632a[proto.ordinal()];
                if (i10 == 1) {
                    serverAddr = dnsStamp.getServerAddr();
                } else if (i10 != 2) {
                    if (i10 == 3) {
                        serverAddr = dnsServersViewModel.m7653p("https://", dnsStamp.getProviderName() + dnsStamp.getPath());
                    } else if (i10 == 4) {
                        serverAddr = dnsServersViewModel.m7653p("tls://", dnsStamp.getProviderName());
                    } else {
                        if (i10 != 5) {
                            throw new IllegalArgumentException("Invalid proto type " + dnsServersViewModel);
                        }
                        serverAddr = dnsServersViewModel.m7653p("quic://", dnsStamp.getProviderName());
                    }
                }
                str = serverAddr;
            } catch (Throwable th) {
                logger2.error("Failed to parse SDNS stamp " + serverAddr, th);
            }
            return new OptionalHolder<>(str);
        }
    }

    /* JADX INFO: renamed from: L2.f$j */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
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
            OutboundProxy outboundProxyMo4578h5;
            if (DnsServersViewModel.this.outboundProxyManager.mo4575f0() && (outboundProxyMo4578h5 = DnsServersViewModel.this.outboundProxyManager.mo4578h5()) != null) {
                outboundProxyMo4578h5.getSettings().m4552n(false);
                DnsServersViewModel.this.outboundProxyManager.mo4562E7(outboundProxyMo4578h5, true);
                DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: L2.f$k */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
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
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$l */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PrivateDnsConflict2 f6636i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(PrivateDnsConflict2 privateDnsConflict2) {
            super(0);
            this.f6636i = privateDnsConflict2;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.this.m7626A(this.f6636i.getConflict());
        }
    }

    /* JADX INFO: renamed from: L2.f$m */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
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
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$n */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<Unit> {
        public n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$o */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f6640i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(int i10) {
            super(0);
            this.f6640i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            List<DnsServer> listMo40056N1 = DnsServersViewModel.this.dnsFilteringManager.mo40056N1();
            int i10 = this.f6640i;
            Iterator<DnsServer> it = listMo40056N1.iterator();
            int i11 = 0;
            while (it.hasNext()) {
                if (it.next().getId() == i10) {
                    DnsServersViewModel.this.dnsFilteringManager.mo40118n8(this.f6640i);
                    return Integer.valueOf(i11);
                }
                i11++;
            }
            i11 = -1;
            DnsServersViewModel.this.dnsFilteringManager.mo40118n8(this.f6640i);
            return Integer.valueOf(i11);
        }
    }

    /* JADX INFO: renamed from: L2.f$p */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f6642i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f6643j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(DnsServer dnsServer, int i10) {
            super(0);
            this.f6642i = dnsServer;
            this.f6643j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.this.dnsFilteringManager.mo40045J6(this.f6642i, this.f6643j);
        }
    }

    /* JADX INFO: renamed from: L2.f$q */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LL2/f$f;", "a", "()LL2/f$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class q extends Lambda implements InterfaceC10177a<f> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f6644e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersViewModel f6645i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(String str, DnsServersViewModel dnsServersViewModel) {
            super(0);
            this.f6644e = str;
            this.f6645i = dnsServersViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f invoke() {
            DnsServersViewModel.f6598o.info("Receive 'select dns server with address' request with address " + this.f6644e);
            DnsServersViewModel dnsServersViewModel = this.f6645i;
            f fVarM7656s = dnsServersViewModel.m7656s(dnsServersViewModel.dnsFilteringManager, this.f6644e);
            if (fVarM7656s != null) {
                return fVarM7656s;
            }
            DnsServersViewModel dnsServersViewModel2 = this.f6645i;
            Tuples tuplesM7658u = dnsServersViewModel2.m7658u(dnsServersViewModel2.dnsFilteringManager, this.f6644e);
            if (tuplesM7658u != null) {
                DnsServersViewModel dnsServersViewModel3 = this.f6645i;
                String str = this.f6644e;
                dnsServersViewModel3.m7648G((DnsServer) tuplesM7658u.m27667d());
                DnsServersViewModel.f6598o.info("Server with address: " + str + " was selected from providers");
                return new f.b((DnsProvider) tuplesM7658u.m27666c());
            }
            DnsServersViewModel dnsServersViewModel4 = this.f6645i;
            DnsServer dnsServerM7657t = dnsServersViewModel4.m7657t(dnsServersViewModel4.dnsFilteringManager, this.f6644e);
            if (dnsServerM7657t == null) {
                DnsServersViewModel.f6598o.info("Server with address: " + this.f6644e + " wasn't selected. Server with this name not found");
                return f.c.f6624a;
            }
            DnsServersViewModel dnsServersViewModel5 = this.f6645i;
            String str2 = this.f6644e;
            dnsServersViewModel5.m7649H(dnsServerM7657t);
            DnsServersViewModel.f6598o.info("Server with address: " + str2 + " was selected from custom servers");
            return new f.a(dnsServerM7657t);
        }
    }

    /* JADX INFO: renamed from: L2.f$r */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsProvider f6646e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersViewModel f6647i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(DnsProvider dnsProvider, DnsServersViewModel dnsServersViewModel) {
            super(0);
            this.f6646e = dnsProvider;
            this.f6647i = dnsServersViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f6646e.getId() == 10000) {
                this.f6647i.dnsFilteringManager.mo40080Z9(null);
            } else {
                FeaturedDnsServer featuredDnsServerM4374l = this.f6647i.dnsServersManager.m4374l(this.f6646e, this.f6647i.dnsServersManager.m4373k());
                if (featuredDnsServerM4374l != null) {
                    this.f6647i.dnsFilteringManager.mo40080Z9(featuredDnsServerM4374l);
                }
            }
            DnsServersViewModel.m7627B(this.f6647i, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$s */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServer f6649i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(DnsServer dnsServer) {
            super(0);
            this.f6649i = dnsServer;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.this.dnsFilteringManager.mo40080Z9(this.f6649i);
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$t */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class t extends Lambda implements InterfaceC10177a<Unit> {
        public t() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.this.dnsFilteringManager.mo40080Z9(null);
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$u */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class u extends Lambda implements InterfaceC10177a<Unit> {
        public u() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.this.dnsFilteringManager.mo40080Z9(null);
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX INFO: renamed from: L2.f$v */
    /* JADX INFO: compiled from: DnsServersViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class v extends Lambda implements InterfaceC10177a<Unit> {
        public v() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersViewModel.this.dnsFilteringManager.mo40053L6(true);
            DnsServersViewModel.m7627B(DnsServersViewModel.this, null, 1, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DnsServersViewModel(DnsFilteringManager dnsFilteringManager, DnsServersManager dnsServersManager, PrivateDnsConflictManager privateDnsConflictManager, ProtectionSettingsManager protectionSettingsManager, IntegrationManager integrationManager, OutboundProxyManager outboundProxyManager, Bus bus, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(dnsServersManager, "dnsServersManager");
        Intrinsics3.m34267g(privateDnsConflictManager, "privateDnsConflictManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.dnsServersManager = dnsServersManager;
        this.privateDnsConflictManager = privateDnsConflictManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.integrationManager = integrationManager;
        this.outboundProxyManager = outboundProxyManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("dns-servers-view-model");
        this.adGuardDnsProvidersIds = Collections4.m28627p(10001, 10005, 10028);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), false, false, true, new a(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new b(this)));
        arrayList.add(bus.mo35002b(Reflection.m34216b(IntegrationManager.c.class), false, false, true, new c(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:73:0x0148  */
    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    /* JADX WARN: Code duplicated, block: B:81:0x0163  */
    /* JADX INFO: renamed from: A */
    public final void m7626A(PrivateDnsConflict privateDnsConflict) {
        boolean z9;
        g cVar;
        WorkState workState;
        boolean z10;
        OutboundProxy.Settings settings;
        OutboundProxy.Settings settings2;
        List<DnsProvider> listMo40135u3 = this.dnsFilteringManager.mo40135u3();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listMo40135u3.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (true ^ ((DnsProvider) next).m6259g().isEmpty()) {
                arrayList.add(next);
            }
        }
        PrivateDnsConflict privateDnsConflictM39504a = privateDnsConflict == null ? PrivateDnsConflictManager.a.m39504a(this.privateDnsConflictManager, false, 1, null) : privateDnsConflict;
        if (privateDnsConflictM39504a instanceof PrivateDnsConflict.None) {
            z9 = false;
        } else {
            if (!(privateDnsConflictM39504a instanceof PrivateDnsConflict.Detected)) {
                throw new NoWhenBranchMatchedException();
            }
            z9 = true;
        }
        DnsServer dnsServerMo40034D7 = this.dnsFilteringManager.mo40034D7();
        if (dnsServerMo40034D7 != null) {
            cVar = this.dnsFilteringManager.mo40124ob(dnsServerMo40034D7) ? new g.c(dnsServerMo40034D7.getId()) : DnsServerExtensions.m40250a(dnsServerMo40034D7, this.adGuardDnsProvidersIds, this.dnsFilteringManager.mo40135u3()) ? new g.a(dnsServerMo40034D7.getId()) : new g.d(dnsServerMo40034D7.getId());
        } else {
            cVar = g.b.f6626a;
        }
        OutboundProxy outboundProxyMo4578h5 = this.outboundProxyManager.mo4578h5();
        boolean z11 = outboundProxyMo4578h5 != null && (settings2 = outboundProxyMo4578h5.getSettings()) != null && settings2.getFakeDnsEnabled() && this.outboundProxyManager.mo4575f0();
        boolean z12 = this.protectionSettingsManager.mo13726w3() == RoutingMode.ManualProxy;
        boolean zMo40089d2 = this.dnsFilteringManager.mo40089d2();
        OptionalHolder<Configuration> optionalHolder = this.configurationHolder;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (this.adGuardDnsProvidersIds.contains(Integer.valueOf(((DnsProvider) obj).getId()))) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (!this.adGuardDnsProvidersIds.contains(Integer.valueOf(((DnsProvider) obj2).getId()))) {
                arrayList3.add(obj2);
            }
        }
        List<DnsServer> listMo40056N1 = this.dnsFilteringManager.mo40056N1();
        OutboundProxy outboundProxyMo4578h6 = this.outboundProxyManager.mo4578h5();
        if (outboundProxyMo4578h6 == null || (settings = outboundProxyMo4578h6.getSettings()) == null) {
            ProtectionFunctionalityState protectionFunctionalityStateMo35325u8 = this.integrationManager.mo35325u8();
            workState = protectionFunctionalityStateMo35325u8 != null ? protectionFunctionalityStateMo35325u8.getWorkState() : null;
            if (workState == null && h.f6629a[workState.ordinal()] == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            if (!this.outboundProxyManager.mo4575f0() || settings.getProxyMode() != OutboundProxyMode.SOCKS5) {
                settings = null;
            }
            if (settings != null) {
                z10 = settings.getFilterDnsRequests() && settings.getUdpThroughSocks5Enabled();
            } else {
                ProtectionFunctionalityState protectionFunctionalityStateMo35325u9 = this.integrationManager.mo35325u8();
                if (protectionFunctionalityStateMo35325u9 != null) {
                }
                if (workState == null) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            }
        }
        optionalHolder.m1367e(new Configuration(arrayList2, arrayList3, listMo40056N1, cVar, zMo40089d2, z9, z12, z10, z11, outboundProxyMo4578h5, ViewColorStrategyExtensions.m13529j((z11 || z12 || z9 || !zMo40089d2) ? false : true)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: B */
    public static /* synthetic */ void m7627B(DnsServersViewModel dnsServersViewModel, PrivateDnsConflict privateDnsConflict, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            privateDnsConflict = null;
        }
        dnsServersViewModel.m7626A(privateDnsConflict);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final void m7641w(IntegrationManager.c event) {
        this.singleThread.mo34931d(new k());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final void m7642x(PrivateDnsConflict2 event) {
        this.singleThread.mo34931d(new l(event));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public final void m7643y(StateInfo stateInfo) {
        this.singleThread.mo34931d(new m());
    }

    /* JADX INFO: renamed from: C */
    public final int m7644C(int id) {
        return ((Number) WorkExecutor2.m34992a(this.singleThread, new o(id)).m35048c()).intValue();
    }

    /* JADX INFO: renamed from: D */
    public final void m7645D(DnsServer server, int position) {
        Intrinsics3.m34267g(server, "server");
        WorkExecutor2.m34992a(this.singleThread, new p(server, position)).m35048c();
    }

    /* JADX INFO: renamed from: E */
    public final f m7646E(String dnsServerAddress) {
        Intrinsics3.m34267g(dnsServerAddress, "dnsServerAddress");
        return (f) WorkExecutor2.m34992a(this.singleThread, new q(dnsServerAddress, this)).m35048c();
    }

    /* JADX INFO: renamed from: F */
    public final void m7647F(DnsProvider provider) {
        Intrinsics3.m34267g(provider, "provider");
        this.singleThread.mo34931d(new r(provider, this));
    }

    /* JADX INFO: renamed from: G */
    public final void m7648G(DnsServer dnsServer) {
        DnsProvider dnsProviderMo40062P9 = this.dnsFilteringManager.mo40062P9(dnsServer);
        if (dnsProviderMo40062P9 != null) {
            this.dnsFilteringManager.mo40070T8(dnsProviderMo40062P9.getId(), dnsServer.getType());
        }
        this.dnsFilteringManager.mo40080Z9(dnsServer);
        m7660z();
    }

    /* JADX INFO: renamed from: H */
    public final void m7649H(DnsServer server) {
        Intrinsics3.m34267g(server, "server");
        this.singleThread.mo34931d(new s(server));
    }

    /* JADX INFO: renamed from: I */
    public final void m7650I() {
        this.singleThread.mo34931d(new t());
    }

    /* JADX INFO: renamed from: J */
    public final void m7651J() {
        WorkExecutor2.m34992a(this.singleThread, new u()).m35048c();
    }

    /* JADX INFO: renamed from: K */
    public final void m7652K() {
        this.singleThread.mo34931d(new v());
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
    }

    /* JADX INFO: renamed from: p */
    public final String m7653p(String scheme, String upstream) {
        if (scheme == null) {
            throw new IllegalArgumentException("Proto is empty");
        }
        if (upstream != null) {
            if (!StringsJVM.m8988K(upstream, scheme, false, 2, null)) {
                upstream = scheme + upstream;
            }
            if (upstream != null) {
                return upstream;
            }
        }
        throw new IllegalArgumentException("Upstream is empty");
    }

    /* JADX INFO: renamed from: q */
    public final String m7654q(String stamp) {
        Intrinsics3.m34267g(stamp, "stamp");
        return (String) ((OptionalHolder) this.singleThread.mo34949b(new i(stamp, this))).m1363a();
    }

    /* JADX INFO: renamed from: r */
    public final void m7655r() {
        this.singleThread.mo34931d(new j());
    }

    /* JADX INFO: renamed from: s */
    public final f m7656s(DnsFilteringManager dnsFilteringManager, String str) {
        List<String> listM6263d;
        Object next;
        DnsServer dnsServerMo40034D7 = dnsFilteringManager.mo40034D7();
        if (dnsServerMo40034D7 != null && (listM6263d = dnsServerMo40034D7.m6263d()) != null && listM6263d.contains(str)) {
            if (dnsFilteringManager.mo40124ob(dnsServerMo40034D7)) {
                f6598o.info("Custom DNS server with address " + str + " already selected");
                return new f.a(dnsServerMo40034D7);
            }
            Iterator<T> it = dnsFilteringManager.mo40135u3().iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<FeaturedDnsServer> listM6259g = ((DnsProvider) next).m6259g();
                if (!(listM6259g instanceof Collection) || !listM6259g.isEmpty()) {
                    Iterator<T> it2 = listM6259g.iterator();
                    while (it2.hasNext()) {
                        if (((FeaturedDnsServer) it2.next()).getId() == dnsServerMo40034D7.getId()) {
                            break loop0;
                        }
                    }
                }
            }
            DnsProvider dnsProvider = (DnsProvider) next;
            if (dnsProvider != null) {
                f6598o.info("DNS server with address " + str + " for provider with id: " + dnsProvider.getId() + " already selected");
                return new f.b(dnsProvider);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    public final DnsServer m7657t(DnsFilteringManager dnsFilteringManager, String str) {
        Object next;
        Iterator<T> it = dnsFilteringManager.mo40056N1().iterator();
        while (it.hasNext()) {
            next = it.next();
            List<String> listM6263d = ((DnsServer) next).m6263d();
            if (listM6263d != null && listM6263d.contains(str)) {
                return (DnsServer) next;
            }
        }
        next = null;
        return (DnsServer) next;
    }

    /* JADX INFO: renamed from: u */
    public final Tuples<DnsProvider, DnsServer> m7658u(DnsFilteringManager dnsFilteringManager, String str) {
        DnsProvider dnsProvider;
        FeaturedDnsServer featuredDnsServer;
        Iterator<T> it = dnsFilteringManager.mo40135u3().iterator();
        do {
            Object obj = null;
            if (!it.hasNext()) {
                return null;
            }
            dnsProvider = (DnsProvider) it.next();
            for (Object obj2 : dnsProvider.m6259g()) {
                List<String> listM6263d = ((FeaturedDnsServer) obj2).m6263d();
                if (listM6263d != null && listM6263d.contains(str)) {
                    obj = obj2;
                    break;
                }
            }
            featuredDnsServer = (FeaturedDnsServer) obj;
        } while (featuredDnsServer == null);
        return Tuples3.m27680a(dnsProvider, featuredDnsServer);
    }

    /* JADX INFO: renamed from: v */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m7659v() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: z */
    public final void m7660z() {
        this.singleThread.mo34931d(new n());
    }
}
