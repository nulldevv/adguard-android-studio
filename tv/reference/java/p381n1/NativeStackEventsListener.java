package p381n1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.tcpip.ConnectionRequestResult;
import com.adguard.corelibs.tcpip.NativeTcpIpStackListener;
import com.adguard.corelibs.tcpip.TcpIpConnectionInfo;
import com.adguard.filter.NativeFilterRule;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p016B6.InterfaceC0107a;
import p023C4.C0173e;
import p036E.FilteringLogManager;
import p045F.AbstractC0313A;
import p045F.AbstractC0337v;
import p045F.AbstractC0338w;
import p045F.FirewallManager;
import p118N0.NetworkRule;
import p118N0.PermissionsChecker;
import p199W0.StatisticsManager;
import p201W2.ExcludedApps;
import p309g.ConnectionInfoExtensions;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p419r.ConnectionsManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n1.h, reason: use source file name */
/* JADX INFO: compiled from: NativeStackEventsListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 C2\u00020\u0001:\u000236BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010\u001bJ\u0017\u0010$\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010\u001eJ'\u0010%\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010\"J?\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J?\u00102\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b2\u00101J?\u00103\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b3\u00101J1\u00106\u001a\u0004\u0018\u00010/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J)\u00108\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b8\u00109J7\u0010;\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010.\u001a\u00020-2\u0006\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b;\u0010<J/\u0010=\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020*2\u0006\u0010)\u001a\u00020*2\u0006\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b=\u0010>J'\u0010?\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020-2\u0006\u0010'\u001a\u00020&2\u0006\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010C\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\bC\u0010\"J\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bD\u0010\u001eJ\u0017\u0010E\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bE\u0010FJ+\u0010H\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010G\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010KR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010LR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010MR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010NR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010OR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010PR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010QR8\u0010V\u001a&\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u00060\u0015j\u0002`S0Rj\u0012\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u00060\u0015j\u0002`S`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010UR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010YR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020[0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010Y¨\u0006]"}, m19802d2 = {"Ln1/h;", "Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;", "Lr/c;", "connectionsManager", "Ln1/b;", "connectionFilter", "", "LN0/b;", "networkRules", "LN0/f;", "permissionsChecker", "LW2/a;", "bypassQuicPackageExclusions", "LE/l;", "filteringLogManager", "LF/x;", "firewallManager", "LW0/d;", "statisticsManager", "<init>", "(Lr/c;Ln1/b;Ljava/util/List;LN0/f;LW2/a;LE/l;LF/x;LW0/d;)V", "", "id", "Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;", "info", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "onTcpConnectRequest", "(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "Lm6/E;", "onTcpClosed", "(J)V", "bytesSent", "bytesReceived", "onTcpStatistics", "(JJJ)V", "onUdpConnectRequest", "onUdpClosed", "onUdpStatistics", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "Ljava/net/InetSocketAddress;", "destAddress", "", "destAddressAsString", "packageName", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "connectionInfo", "Ln1/i;", "e", "(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ln1/i;", DateTokenConverter.CONVERTER_KEY, "a", "", "throughOutboundProxy", "b", "(JLjava/lang/String;Ljava/lang/String;Z)Ln1/i;", "c", "(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ln1/i;", "strategy", "h", "(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ln1/i;)V", "m", "(JLjava/lang/String;Ljava/lang/String;Ln1/i;)V", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ln1/i;)V", "j", "(JLcom/adguard/corelibs/network/Protocol;)V", "l", "k", "g", "(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "remoteAddress", "f", "(Ljava/util/List;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)LN0/b;", "Lr/c;", "Ln1/b;", "Ljava/util/List;", "LN0/f;", "LW2/a;", "LE/l;", "LF/x;", "LW0/d;", "Ljava/util/HashMap;", "Lcom/adguard/android/management/statistics/StatisticsId;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "connectionIdsWithStatisticsIds", "Ljava/util/concurrent/ConcurrentHashMap;", "Ln1/h$b;", "Ljava/util/concurrent/ConcurrentHashMap;", "connectionIdsWithStatistics", "Lcom/adguard/filter/NativeFilterRule;", "whitelistedByRuleConnectionUIDs", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NativeStackEventsListener implements NativeTcpIpStackListener {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f18708m = LoggerFactory.f1319a.m1582b(Reflection.m19809b(NativeStackEventsListener.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConnectionsManager connectionsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConnectionFilter connectionFilter;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final List<NetworkRule> networkRules;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final PermissionsChecker permissionsChecker;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ExcludedApps bypassQuicPackageExclusions;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HashMap<Long, Long> connectionIdsWithStatisticsIds;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, TrafficStatistic> connectionIdsWithStatistics;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, NativeFilterRule> whitelistedByRuleConnectionUIDs;

    /* JADX INFO: renamed from: n1.h$b, reason: from toString */
    /* JADX INFO: compiled from: NativeStackEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m19802d2 = {"Ln1/h$b;", "", "", "sent", "received", "<init>", "(JJ)V", "a", "()J", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", DateTokenConverter.CONVERTER_KEY, "f", "(J)V", "c", "e", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class TrafficStatistic {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long sent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long received;

        public TrafficStatistic(long j9, long j10) {
            this.sent = j9;
            this.received = j10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final long getSent() {
            return this.sent;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final long getReceived() {
            return this.received;
        }

        /* JADX INFO: renamed from: c */
        public final long m21817c() {
            return this.received;
        }

        /* JADX INFO: renamed from: d */
        public final long m21818d() {
            return this.sent;
        }

        /* JADX INFO: renamed from: e */
        public final void m21819e(long j9) {
            this.received = j9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrafficStatistic)) {
                return false;
            }
            TrafficStatistic trafficStatistic = (TrafficStatistic) other;
            return this.sent == trafficStatistic.sent && this.received == trafficStatistic.received;
        }

        /* JADX INFO: renamed from: f */
        public final void m21820f(long j9) {
            this.sent = j9;
        }

        public int hashCode() {
            return (Long.hashCode(this.sent) * 31) + Long.hashCode(this.received);
        }

        public String toString() {
            return "TrafficStatistic(sent=" + this.sent + ", received=" + this.received + ")";
        }
    }

    /* JADX INFO: renamed from: n1.h$c */
    /* JADX INFO: compiled from: NativeStackEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f18722e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Protocol f18723i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StrategiesForNativeStack f18724j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f18725k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConnectionInfo f18726l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j9, Protocol protocol, StrategiesForNativeStack strategiesForNativeStack, String str, ConnectionInfo connectionInfo) {
            super(0);
            this.f18722e = j9;
            this.f18723i = protocol;
            this.f18724j = strategiesForNativeStack;
            this.f18725k = str;
            this.f18726l = connectionInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'Connect request': id=" + this.f18722e + " proto=" + this.f18723i + " strategy=" + this.f18724j.getRequestResult().getResultType() + " reason=[" + this.f18724j.getReason() + "] destAddress=" + this.f18725k + " connectionInfo=" + ConnectionInfoExtensions.m14995b(this.f18726l);
        }
    }

    public NativeStackEventsListener(ConnectionsManager connectionsManager, ConnectionFilter connectionFilter, List<NetworkRule> networkRules, PermissionsChecker permissionsChecker, ExcludedApps bypassQuicPackageExclusions, FilteringLogManager filteringLogManager, FirewallManager firewallManager, StatisticsManager statisticsManager) {
        Intrinsics.m19859f(connectionsManager, "connectionsManager");
        Intrinsics.m19859f(connectionFilter, "connectionFilter");
        Intrinsics.m19859f(networkRules, "networkRules");
        Intrinsics.m19859f(permissionsChecker, "permissionsChecker");
        Intrinsics.m19859f(bypassQuicPackageExclusions, "bypassQuicPackageExclusions");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        this.connectionsManager = connectionsManager;
        this.connectionFilter = connectionFilter;
        this.networkRules = networkRules;
        this.permissionsChecker = permissionsChecker;
        this.bypassQuicPackageExclusions = bypassQuicPackageExclusions;
        this.filteringLogManager = filteringLogManager;
        this.firewallManager = firewallManager;
        this.statisticsManager = statisticsManager;
        this.connectionIdsWithStatisticsIds = new HashMap<>();
        this.connectionIdsWithStatistics = new ConcurrentHashMap<>();
        this.whitelistedByRuleConnectionUIDs = new ConcurrentHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final StrategiesForNativeStack m21802a(long id, Protocol protocol, InetSocketAddress destAddress, String destAddressAsString, String packageName, ConnectionInfo connectionInfo) {
        boolean zM4316d = this.permissionsChecker.m4316d(connectionInfo.getUid());
        if (Intrinsics.m19854a(packageName, "com.adguard.dns")) {
            StrategiesForNativeStack strategiesForNativeStackM21804c = m21804c(destAddress, protocol, zM4316d);
            return strategiesForNativeStackM21804c == null ? StrategiesForNativeStack.g.f18732c : strategiesForNativeStackM21804c;
        }
        if (this.permissionsChecker.m4315c(connectionInfo.getUid())) {
            return new StrategiesForNativeStack.m(zM4316d);
        }
        AbstractC0313A abstractC0313AMo1386a1 = this.firewallManager.mo1386a1(connectionInfo.getUid());
        if (abstractC0313AMo1386a1 instanceof AbstractC0338w) {
            return new StrategiesForNativeStack.j(connectionInfo.getUid(), (AbstractC0338w) abstractC0313AMo1386a1);
        }
        if (this.permissionsChecker.m4313a(connectionInfo.getUid(), ConnectionInfoExtensions.m14994a(connectionInfo))) {
            return new StrategiesForNativeStack.a(zM4316d);
        }
        if (connectionInfo.getDstAddress() == null) {
            return new StrategiesForNativeStack.i(zM4316d);
        }
        StrategiesForNativeStack strategiesForNativeStackM21803b = m21803b(id, destAddressAsString, packageName, zM4316d);
        if (strategiesForNativeStackM21803b != null) {
            return strategiesForNativeStackM21803b;
        }
        StrategiesForNativeStack strategiesForNativeStackM21804c2 = m21804c(destAddress, protocol, zM4316d);
        return strategiesForNativeStackM21804c2 != null ? strategiesForNativeStackM21804c2 : new StrategiesForNativeStack.k(zM4316d);
    }

    /* JADX INFO: renamed from: b */
    public final StrategiesForNativeStack m21803b(long id, String destAddress, String packageName, boolean throughOutboundProxy) {
        NativeFilterRule nativeFilterRuleM21763f = this.connectionFilter.m21763f(destAddress, packageName);
        if (nativeFilterRuleM21763f == null) {
            return null;
        }
        if (nativeFilterRuleM21763f.isBlockingRule()) {
            return new StrategiesForNativeStack.d(nativeFilterRuleM21763f);
        }
        this.whitelistedByRuleConnectionUIDs.put(Long.valueOf(id), nativeFilterRuleM21763f);
        return new StrategiesForNativeStack.h(nativeFilterRuleM21763f, throughOutboundProxy);
    }

    /* JADX INFO: renamed from: c */
    public final StrategiesForNativeStack m21804c(InetSocketAddress destAddress, Protocol protocol, boolean throughOutboundProxy) {
        NetworkRule networkRuleM21807f = m21807f(this.networkRules, destAddress, protocol);
        if ((networkRuleM21807f != null ? networkRuleM21807f.getAction() : null) != NetworkRule.a.Redirect) {
            return null;
        }
        ConnectionRequestResult connectionRequestResultRedirect = ConnectionRequestResult.redirect(networkRuleM21807f.getRedirectAddress(), !throughOutboundProxy);
        Intrinsics.m19858e(connectionRequestResultRedirect, "redirect(...)");
        return new StrategiesForNativeStack.f(connectionRequestResultRedirect);
    }

    /* JADX INFO: renamed from: d */
    public final StrategiesForNativeStack m21805d(long id, Protocol protocol, InetSocketAddress destAddress, String destAddressAsString, String packageName, ConnectionInfo connectionInfo) {
        return !this.connectionsManager.m23659n(1) ? StrategiesForNativeStack.l.f18736c : m21802a(id, protocol, destAddress, destAddressAsString, packageName, connectionInfo);
    }

    /* JADX INFO: renamed from: e */
    public final StrategiesForNativeStack m21806e(long id, Protocol protocol, InetSocketAddress destAddress, String destAddressAsString, String packageName, ConnectionInfo connectionInfo) {
        if (!this.connectionsManager.m23659n(1)) {
            return StrategiesForNativeStack.l.f18736c;
        }
        boolean z9 = protocol == Protocol.UDP && destAddress.getPort() == 443;
        boolean zM4316d = this.permissionsChecker.m4316d(connectionInfo.getUid());
        Protocol protocol2 = Protocol.GQUIC;
        if (protocol == protocol2 || z9) {
            AbstractC0313A abstractC0313AMo1386a1 = this.firewallManager.mo1386a1(connectionInfo.getUid());
            if (abstractC0313AMo1386a1 instanceof AbstractC0338w) {
                return new StrategiesForNativeStack.j(connectionInfo.getUid(), (AbstractC0338w) abstractC0313AMo1386a1);
            }
            if (abstractC0313AMo1386a1 instanceof AbstractC0337v) {
                return new StrategiesForNativeStack.e(packageName, zM4316d);
            }
            if (abstractC0313AMo1386a1 == null) {
                if (this.firewallManager.mo1387c1(connectionInfo.getUid())) {
                    return new StrategiesForNativeStack.e(packageName, zM4316d);
                }
                if (this.bypassQuicPackageExclusions.m7306a().containsKey(packageName)) {
                    return new StrategiesForNativeStack.e(packageName, zM4316d);
                }
                if (protocol == protocol2) {
                    return StrategiesForNativeStack.b.f18729c;
                }
                if (z9) {
                    return StrategiesForNativeStack.c.f18730c;
                }
            }
        } else if (protocol == Protocol.IQUIC && this.bypassQuicPackageExclusions.m7306a().containsKey(packageName)) {
            AbstractC0313A abstractC0313AMo1386a2 = this.firewallManager.mo1386a1(connectionInfo.getUid());
            if (abstractC0313AMo1386a2 instanceof AbstractC0338w) {
                return new StrategiesForNativeStack.j(connectionInfo.getUid(), (AbstractC0338w) abstractC0313AMo1386a2);
            }
            if ((abstractC0313AMo1386a2 instanceof AbstractC0337v) || abstractC0313AMo1386a2 == null) {
                return new StrategiesForNativeStack.e(packageName, zM4316d);
            }
            throw new NoWhenBranchMatchedException();
        }
        return m21802a(id, protocol, destAddress, destAddressAsString, packageName, connectionInfo);
    }

    /* JADX INFO: renamed from: f */
    public final NetworkRule m21807f(List<NetworkRule> list, InetSocketAddress inetSocketAddress, Protocol protocol) {
        Object next;
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        int port = inetSocketAddress.getPort();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            Intrinsics.m19856c(hostAddress);
            if (((NetworkRule) next).m4293a(hostAddress, port, protocol)) {
                return (NetworkRule) next;
            }
        }
        next = null;
        return (NetworkRule) next;
    }

    /* JADX INFO: renamed from: g */
    public final ConnectionInfo m21808g(TcpIpConnectionInfo info) {
        if (info.getRemoteAddress().getPort() == 53) {
            return new ConnectionInfo(info.getLocalAddress(), info.getRemoteAddress(), 0, "com.adguard.dns");
        }
        ConnectionsManager connectionsManager = this.connectionsManager;
        InetSocketAddress localAddress = info.getLocalAddress();
        Intrinsics.m19858e(localAddress, "getLocalAddress(...)");
        InetSocketAddress remoteAddress = info.getRemoteAddress();
        Protocol protocol = info.getProtocol();
        Intrinsics.m19858e(protocol, "getProtocol(...)");
        ConnectionInfo connectionInfoM23652f = connectionsManager.m23652f(localAddress, remoteAddress, protocol);
        if (connectionInfoM23652f == null) {
            f18708m.mo1497l("Can't detect connection info [" + info + "], using System instead");
            connectionInfoM23652f = this.connectionsManager.m23648b(info.getLocalAddress(), info.getRemoteAddress());
        }
        return info.getProtocol() == Protocol.UDP ? new ConnectionInfo(info.getLocalAddress(), info.getRemoteAddress(), connectionInfoM23652f.getUid(), connectionInfoM23652f.getAppName()) : connectionInfoM23652f;
    }

    /* JADX INFO: renamed from: h */
    public final void m21809h(long id, Protocol protocol, String destAddress, ConnectionInfo connectionInfo, StrategiesForNativeStack strategy) {
        f18708m.mo1493e(new c(id, protocol, strategy, destAddress, connectionInfo));
    }

    /* JADX INFO: renamed from: i */
    public final void m21810i(ConnectionInfo connectionInfo, Protocol protocol, StrategiesForNativeStack strategy) {
        if (strategy instanceof StrategiesForNativeStack.j) {
            this.filteringLogManager.m1061q2(connectionInfo, protocol, ((StrategiesForNativeStack.j) strategy).getFirewallBlockingStrategy());
            return;
        }
        if (strategy instanceof StrategiesForNativeStack.d) {
            this.filteringLogManager.m1062r2(connectionInfo, ((StrategiesForNativeStack.d) strategy).getFilterRule(), protocol);
        } else if (strategy instanceof StrategiesForNativeStack.b) {
            this.filteringLogManager.m1057l2(connectionInfo, protocol);
        } else if (strategy instanceof StrategiesForNativeStack.c) {
            this.filteringLogManager.m1057l2(connectionInfo, protocol);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m21811j(long id, Protocol protocol) {
        ConnectionInfo connectionInfoM23657l;
        if (this.connectionsManager.m23660o(id) && (connectionInfoM23657l = this.connectionsManager.m23657l(id)) != null) {
            TrafficStatistic trafficStatistic = this.connectionIdsWithStatistics.get(Long.valueOf(id));
            if (trafficStatistic == null) {
                trafficStatistic = new TrafficStatistic(0L, 0L);
            }
            long sent = trafficStatistic.getSent();
            long received = trafficStatistic.getReceived();
            NativeFilterRule nativeFilterRule = this.whitelistedByRuleConnectionUIDs.get(Long.valueOf(id));
            if (nativeFilterRule != null) {
                this.filteringLogManager.m1064t2(connectionInfoM23657l, protocol, nativeFilterRule, sent, received);
            } else {
                nativeFilterRule = null;
            }
            if (nativeFilterRule == null) {
                this.filteringLogManager.m1063s2(connectionInfoM23657l, protocol, sent, received);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m21812k(long id) {
        this.connectionsManager.m23663r(id);
        this.connectionsManager.m23651e(1);
        this.connectionIdsWithStatistics.remove(Long.valueOf(id));
        this.whitelistedByRuleConnectionUIDs.remove(Long.valueOf(id));
        synchronized (this.connectionIdsWithStatisticsIds) {
            Long lRemove = this.connectionIdsWithStatisticsIds.remove(Long.valueOf(id));
            if (lRemove != null) {
                StatisticsManager statisticsManager = this.statisticsManager;
                Intrinsics.m19856c(lRemove);
                statisticsManager.m7274A(lRemove.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m21813l(long id, long bytesSent, long bytesReceived) {
        try {
            long jMax = Math.max(0L, bytesSent);
            long jMax2 = Math.max(0L, bytesReceived);
            if (jMax == 0 && jMax2 == 0) {
                return;
            }
            TrafficStatistic trafficStatisticPutIfAbsent = this.connectionIdsWithStatistics.putIfAbsent(Long.valueOf(id), new TrafficStatistic(0L, 0L));
            if (trafficStatisticPutIfAbsent != null) {
                trafficStatisticPutIfAbsent.m21820f(trafficStatisticPutIfAbsent.m21818d() + jMax);
                trafficStatisticPutIfAbsent.m21819e(trafficStatisticPutIfAbsent.m21817c() + jMax2);
            }
            if (this.connectionsManager.m23661p(id)) {
                return;
            }
            synchronized (this.connectionIdsWithStatisticsIds) {
                Long l9 = this.connectionIdsWithStatisticsIds.get(Long.valueOf(id));
                if (l9 == null) {
                    return;
                }
                Intrinsics.m19856c(l9);
                this.statisticsManager.m7286N(l9.longValue(), jMax, jMax2);
                Unit unit = Unit.f18551a;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m21814m(long id, String packageName, String destAddress, StrategiesForNativeStack strategy) {
        synchronized (this.connectionIdsWithStatisticsIds) {
            try {
                if (strategy instanceof StrategiesForNativeStack.d) {
                    this.connectionIdsWithStatisticsIds.put(Long.valueOf(id), Long.valueOf(this.statisticsManager.m7283J(packageName, destAddress, (24 & 4) != 0 ? 0L : 1L, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : 0L, (24 & 64) != 0 ? 0L : 0L)));
                } else if ((strategy instanceof StrategiesForNativeStack.g) || (strategy instanceof StrategiesForNativeStack.e) || (strategy instanceof StrategiesForNativeStack.m) || (strategy instanceof StrategiesForNativeStack.a) || (strategy instanceof StrategiesForNativeStack.i) || (strategy instanceof StrategiesForNativeStack.h) || (strategy instanceof StrategiesForNativeStack.k)) {
                    this.connectionIdsWithStatisticsIds.put(Long.valueOf(id), Long.valueOf(this.statisticsManager.m7282I(packageName, destAddress)));
                } else if (!(strategy instanceof StrategiesForNativeStack.b) && !(strategy instanceof StrategiesForNativeStack.c) && !(strategy instanceof StrategiesForNativeStack.j) && !(strategy instanceof StrategiesForNativeStack.l) && !(strategy instanceof StrategiesForNativeStack.f)) {
                    throw new NoWhenBranchMatchedException();
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onTcpClosed(long id) {
        Logger2 logger2 = f18708m;
        try {
            logger2.debug("'TCP connect closed': id=" + id);
            m21811j(id, Protocol.TCP);
            m21812k(id);
        } catch (Throwable th) {
            logger2.error("'TCP connect closed': id=" + id + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public ConnectionRequestResult onTcpConnectRequest(long id, TcpIpConnectionInfo info) {
        Intrinsics.m19859f(info, "info");
        ConnectionRequestResult connectionRequestResult = ConnectionRequestResult.BYPASS;
        Logger2 logger2 = f18708m;
        try {
            Protocol protocol = Protocol.TCP;
            ConnectionInfo connectionInfoM21808g = m21808g(info);
            String strM14994a = ConnectionInfoExtensions.m14994a(connectionInfoM21808g);
            C0173e c0173e = C0173e.f493n;
            InetSocketAddress remoteAddress = info.getRemoteAddress();
            Intrinsics.m19858e(remoteAddress, "getRemoteAddress(...)");
            String strM651t = c0173e.m651t(remoteAddress);
            InetSocketAddress remoteAddress2 = info.getRemoteAddress();
            Intrinsics.m19858e(remoteAddress2, "getRemoteAddress(...)");
            StrategiesForNativeStack strategiesForNativeStackM21805d = m21805d(id, protocol, remoteAddress2, strM651t, strM14994a, connectionInfoM21808g);
            this.connectionsManager.m23665t(id, connectionInfoM21808g, strategiesForNativeStackM21805d.getRequestResult());
            m21809h(id, protocol, strM651t, connectionInfoM21808g, strategiesForNativeStackM21805d);
            m21814m(id, strM14994a, strM651t, strategiesForNativeStackM21805d);
            m21810i(connectionInfoM21808g, protocol, strategiesForNativeStackM21805d);
            return strategiesForNativeStackM21805d.getRequestResult();
        } catch (Throwable th) {
            logger2.error("'Connect request': id=" + id + " protocol=" + Protocol.TCP + ", unexpected exception", th);
            Intrinsics.m19856c(connectionRequestResult);
            return connectionRequestResult;
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onTcpStatistics(long id, long bytesSent, long bytesReceived) {
        Logger2 logger2 = f18708m;
        try {
            logger2.debug("'TCP statistics': id=" + id + " sent=" + bytesSent + " received=" + bytesReceived);
            m21813l(id, bytesSent, bytesReceived);
        } catch (Throwable th) {
            logger2.error("'TCP statistics': id=" + id + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onUdpClosed(long id) {
        Logger2 logger2 = f18708m;
        try {
            logger2.debug("'UDP connect closed': id=" + id);
            m21811j(id, Protocol.UDP);
            m21812k(id);
        } catch (Throwable th) {
            logger2.error("'UDP connect closed': id=" + id + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public ConnectionRequestResult onUdpConnectRequest(long id, TcpIpConnectionInfo info) {
        Intrinsics.m19859f(info, "info");
        ConnectionRequestResult connectionRequestResult = ConnectionRequestResult.BYPASS;
        Logger2 logger2 = f18708m;
        try {
            Protocol protocol = info.getProtocol();
            ConnectionInfo connectionInfoM21808g = m21808g(info);
            String strM14994a = ConnectionInfoExtensions.m14994a(connectionInfoM21808g);
            C0173e c0173e = C0173e.f493n;
            InetSocketAddress remoteAddress = info.getRemoteAddress();
            Intrinsics.m19858e(remoteAddress, "getRemoteAddress(...)");
            String strM651t = c0173e.m651t(remoteAddress);
            Intrinsics.m19856c(protocol);
            InetSocketAddress remoteAddress2 = info.getRemoteAddress();
            Intrinsics.m19858e(remoteAddress2, "getRemoteAddress(...)");
            StrategiesForNativeStack strategiesForNativeStackM21806e = m21806e(id, protocol, remoteAddress2, strM651t, strM14994a, connectionInfoM21808g);
            this.connectionsManager.m23665t(id, connectionInfoM21808g, strategiesForNativeStackM21806e.getRequestResult());
            m21809h(id, protocol, strM651t, connectionInfoM21808g, strategiesForNativeStackM21806e);
            m21814m(id, strM14994a, strM651t, strategiesForNativeStackM21806e);
            m21810i(connectionInfoM21808g, protocol, strategiesForNativeStackM21806e);
            return strategiesForNativeStackM21806e.getRequestResult();
        } catch (Throwable th) {
            logger2.error("'Connect request': id=" + id + " protocol=" + info.getProtocol() + ", unexpected exception", th);
            Intrinsics.m19856c(connectionRequestResult);
            return connectionRequestResult;
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onUdpStatistics(long id, long bytesSent, long bytesReceived) {
        Logger2 logger2 = f18708m;
        try {
            logger2.debug("'UDP statistics': id=" + id + " sent=" + bytesSent + " received=" + bytesReceived);
            m21813l(id, bytesSent, bytesReceived);
        } catch (Throwable th) {
            logger2.error("'UDP statistics': id=" + id + ", unexpected exception", th);
        }
    }
}
