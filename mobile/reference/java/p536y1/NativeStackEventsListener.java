package p536y1;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogManager;
import p066G5.C0661e;
import p070H.AbstractC0687A;
import p070H.AbstractC0711v;
import p070H.AbstractC0712w;
import p070H.FirewallManager;
import p191T0.NetworkRule;
import p191T0.PermissionsChecker;
import p194T3.ExcludedApps;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.ConnectionInfoExtensions;
import p480t.ConnectionsManager;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y1.h, reason: use source file name */
/* JADX INFO: compiled from: NativeStackEventsListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000 C2\u00020\u0001:\u000236BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010!\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b#\u0010\u001bJ\u0017\u0010$\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b$\u0010\u001eJ'\u0010%\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010\"J?\u00100\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J?\u00102\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b2\u00101J?\u00103\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b3\u00101J1\u00106\u001a\u0004\u0018\u00010/2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010)\u001a\u00020*2\u0006\u0010,\u001a\u00020*2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b6\u00107J)\u00108\u001a\u0004\u0018\u00010/2\u0006\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\u0006\u00105\u001a\u000204H\u0002¢\u0006\u0004\b8\u00109J7\u0010;\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020*2\u0006\u0010.\u001a\u00020-2\u0006\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b;\u0010<J/\u0010=\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010,\u001a\u00020*2\u0006\u0010)\u001a\u00020*2\u0006\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b=\u0010>J'\u0010?\u001a\u00020\u001c2\u0006\u0010.\u001a\u00020-2\u0006\u0010'\u001a\u00020&2\u0006\u0010:\u001a\u00020/H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010A\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bA\u0010BJ'\u0010C\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\bC\u0010\"J\u0017\u0010D\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bD\u0010\u001eJ\u0017\u0010E\u001a\u00020-2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\bE\u0010FJ+\u0010H\u001a\u0004\u0018\u00010\u0007*\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010G\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\bH\u0010IR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010JR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010KR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010LR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010MR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010NR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010OR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010PR\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010QR8\u0010V\u001a&\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u00060\u0015j\u0002`S0Rj\u0012\u0012\u0004\u0012\u00020\u0015\u0012\b\u0012\u00060\u0015j\u0002`S`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010UR \u0010Z\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020X0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010YR \u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020[0W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010Y¨\u0006]"}, m34209d2 = {"Ly1/h;", "Lcom/adguard/corelibs/tcpip/NativeTcpIpStackListener;", "Lt/c;", "connectionsManager", "Ly1/b;", "connectionFilter", "", "LT0/b;", "networkRules", "LT0/f;", "permissionsChecker", "LT3/a;", "bypassQuicPackageExclusions", "LG/n;", "filteringLogManager", "LH/x;", "firewallManager", "Lc1/n;", "statisticsManager", "<init>", "(Lt/c;Ly1/b;Ljava/util/List;LT0/f;LT3/a;LG/n;LH/x;Lc1/n;)V", "", "id", "Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;", "info", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "onTcpConnectRequest", "(JLcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "Le7/E;", "onTcpClosed", "(J)V", "bytesSent", "bytesReceived", "onTcpStatistics", "(JJJ)V", "onUdpConnectRequest", "onUdpClosed", "onUdpStatistics", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "Ljava/net/InetSocketAddress;", "destAddress", "", "destAddressAsString", "packageName", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "connectionInfo", "Ly1/i;", "e", "(JLcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;)Ly1/i;", DateTokenConverter.CONVERTER_KEY, "a", "", "throughOutboundProxy", "b", "(JLjava/lang/String;Ljava/lang/String;Z)Ly1/i;", "c", "(Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;Z)Ly1/i;", "strategy", "h", "(JLcom/adguard/corelibs/network/Protocol;Ljava/lang/String;Lcom/adguard/corelibs/proxy/ConnectionInfo;Ly1/i;)V", "m", "(JLjava/lang/String;Ljava/lang/String;Ly1/i;)V", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/network/Protocol;Ly1/i;)V", "j", "(JLcom/adguard/corelibs/network/Protocol;)V", "l", "k", "g", "(Lcom/adguard/corelibs/tcpip/TcpIpConnectionInfo;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "remoteAddress", "f", "(Ljava/util/List;Ljava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)LT0/b;", "Lt/c;", "Ly1/b;", "Ljava/util/List;", "LT0/f;", "LT3/a;", "LG/n;", "LH/x;", "Lc1/n;", "Ljava/util/HashMap;", "Lcom/adguard/android/management/statistics/StatisticsId;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "connectionIdsWithStatisticsIds", "Ljava/util/concurrent/ConcurrentHashMap;", "Ly1/h$b;", "Ljava/util/concurrent/ConcurrentHashMap;", "connectionIdsWithStatistics", "Lcom/adguard/filter/NativeFilterRule;", "whitelistedByRuleConnectionUIDs", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NativeStackEventsListener implements NativeTcpIpStackListener {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f41996m = LoggerFactory.f756a.m1215b(Reflection.m34216b(NativeStackEventsListener.class));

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

    /* JADX INFO: renamed from: y1.h$b, reason: from toString */
    /* JADX INFO: compiled from: NativeStackEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\b\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0018\u0010\b\"\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, m34209d2 = {"Ly1/h$b;", "", "", "sent", "received", "<init>", "(JJ)V", "a", "()J", "b", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", DateTokenConverter.CONVERTER_KEY, "f", "(J)V", "c", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class TrafficStatistic {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public long sent;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public long received;

        public TrafficStatistic(long j10, long j11) {
            this.sent = j10;
            this.received = j11;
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
        public final long m40332c() {
            return this.received;
        }

        /* JADX INFO: renamed from: d */
        public final long m40333d() {
            return this.sent;
        }

        /* JADX INFO: renamed from: e */
        public final void m40334e(long j10) {
            this.received = j10;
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
        public final void m40335f(long j10) {
            this.sent = j10;
        }

        public int hashCode() {
            return (Long.hashCode(this.sent) * 31) + Long.hashCode(this.received);
        }

        public String toString() {
            return "TrafficStatistic(sent=" + this.sent + ", received=" + this.received + ")";
        }
    }

    /* JADX INFO: renamed from: y1.h$c */
    /* JADX INFO: compiled from: NativeStackEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f42010e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Protocol f42011i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ StrategiesForNativeStack f42012j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f42013k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConnectionInfo f42014l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j10, Protocol protocol, StrategiesForNativeStack strategiesForNativeStack, String str, ConnectionInfo connectionInfo) {
            super(0);
            this.f42010e = j10;
            this.f42011i = protocol;
            this.f42012j = strategiesForNativeStack;
            this.f42013k = str;
            this.f42014l = connectionInfo;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'Connect request': id=" + this.f42010e + " proto=" + this.f42011i + " strategy=" + this.f42012j.getRequestResult().getResultType() + " reason=[" + this.f42012j.getReason() + "] destAddress=" + this.f42013k + " connectionInfo=" + ConnectionInfoExtensions.m28732b(this.f42014l);
        }
    }

    public NativeStackEventsListener(ConnectionsManager connectionsManager, ConnectionFilter connectionFilter, List<NetworkRule> networkRules, PermissionsChecker permissionsChecker, ExcludedApps bypassQuicPackageExclusions, FilteringLogManager filteringLogManager, FirewallManager firewallManager, StatisticsManager statisticsManager) {
        Intrinsics3.m34267g(connectionsManager, "connectionsManager");
        Intrinsics3.m34267g(connectionFilter, "connectionFilter");
        Intrinsics3.m34267g(networkRules, "networkRules");
        Intrinsics3.m34267g(permissionsChecker, "permissionsChecker");
        Intrinsics3.m34267g(bypassQuicPackageExclusions, "bypassQuicPackageExclusions");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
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
    public final StrategiesForNativeStack m40317a(long id, Protocol protocol, InetSocketAddress destAddress, String destAddressAsString, String packageName, ConnectionInfo connectionInfo) {
        boolean zM11220d = this.permissionsChecker.m11220d(connectionInfo.getUid());
        if (Intrinsics3.m34262b(packageName, "com.adguard.dns")) {
            StrategiesForNativeStack strategiesForNativeStackM40319c = m40319c(destAddress, protocol, zM11220d);
            return strategiesForNativeStackM40319c == null ? StrategiesForNativeStack.g.f42020c : strategiesForNativeStackM40319c;
        }
        if (this.permissionsChecker.m11219c(connectionInfo.getUid())) {
            return new StrategiesForNativeStack.m(zM11220d);
        }
        AbstractC0687A abstractC0687AMo4109Z6 = this.firewallManager.mo4109Z6(connectionInfo.getUid());
        if (abstractC0687AMo4109Z6 instanceof AbstractC0712w) {
            return new StrategiesForNativeStack.j(connectionInfo.getUid(), (AbstractC0712w) abstractC0687AMo4109Z6);
        }
        if (this.permissionsChecker.m11217a(connectionInfo.getUid(), ConnectionInfoExtensions.m28731a(connectionInfo))) {
            return new StrategiesForNativeStack.a(zM11220d);
        }
        if (connectionInfo.getDstAddress() == null) {
            return new StrategiesForNativeStack.i(zM11220d);
        }
        StrategiesForNativeStack strategiesForNativeStackM40318b = m40318b(id, destAddressAsString, packageName, zM11220d);
        if (strategiesForNativeStackM40318b != null) {
            return strategiesForNativeStackM40318b;
        }
        StrategiesForNativeStack strategiesForNativeStackM40319c2 = m40319c(destAddress, protocol, zM11220d);
        return strategiesForNativeStackM40319c2 != null ? strategiesForNativeStackM40319c2 : new StrategiesForNativeStack.k(zM11220d);
    }

    /* JADX INFO: renamed from: b */
    public final StrategiesForNativeStack m40318b(long id, String destAddress, String packageName, boolean throughOutboundProxy) {
        NativeFilterRule nativeFilterRuleM40278f = this.connectionFilter.m40278f(destAddress, packageName);
        if (nativeFilterRuleM40278f == null) {
            return null;
        }
        if (nativeFilterRuleM40278f.isBlockingRule()) {
            return new StrategiesForNativeStack.d(nativeFilterRuleM40278f);
        }
        this.whitelistedByRuleConnectionUIDs.put(Long.valueOf(id), nativeFilterRuleM40278f);
        return new StrategiesForNativeStack.h(nativeFilterRuleM40278f, throughOutboundProxy);
    }

    /* JADX INFO: renamed from: c */
    public final StrategiesForNativeStack m40319c(InetSocketAddress destAddress, Protocol protocol, boolean throughOutboundProxy) {
        NetworkRule networkRuleM40322f = m40322f(this.networkRules, destAddress, protocol);
        if ((networkRuleM40322f != null ? networkRuleM40322f.getAction() : null) != NetworkRule.a.Redirect) {
            return null;
        }
        ConnectionRequestResult connectionRequestResultRedirect = ConnectionRequestResult.redirect(networkRuleM40322f.getRedirectAddress(), !throughOutboundProxy);
        Intrinsics3.m34266f(connectionRequestResultRedirect, "redirect(...)");
        return new StrategiesForNativeStack.f(connectionRequestResultRedirect);
    }

    /* JADX INFO: renamed from: d */
    public final StrategiesForNativeStack m40320d(long id, Protocol protocol, InetSocketAddress destAddress, String destAddressAsString, String packageName, ConnectionInfo connectionInfo) {
        return !this.connectionsManager.m38003n(1) ? StrategiesForNativeStack.l.f42024c : m40317a(id, protocol, destAddress, destAddressAsString, packageName, connectionInfo);
    }

    /* JADX INFO: renamed from: e */
    public final StrategiesForNativeStack m40321e(long id, Protocol protocol, InetSocketAddress destAddress, String destAddressAsString, String packageName, ConnectionInfo connectionInfo) {
        if (!this.connectionsManager.m38003n(1)) {
            return StrategiesForNativeStack.l.f42024c;
        }
        boolean z9 = protocol == Protocol.UDP && destAddress.getPort() == 443;
        boolean zM11220d = this.permissionsChecker.m11220d(connectionInfo.getUid());
        Protocol protocol2 = Protocol.GQUIC;
        if (protocol == protocol2 || z9) {
            AbstractC0687A abstractC0687AMo4109Z6 = this.firewallManager.mo4109Z6(connectionInfo.getUid());
            if (abstractC0687AMo4109Z6 instanceof AbstractC0712w) {
                return new StrategiesForNativeStack.j(connectionInfo.getUid(), (AbstractC0712w) abstractC0687AMo4109Z6);
            }
            if (abstractC0687AMo4109Z6 instanceof AbstractC0711v) {
                return new StrategiesForNativeStack.e(packageName, zM11220d);
            }
            if (abstractC0687AMo4109Z6 == null) {
                if (this.firewallManager.mo4118m7(connectionInfo.getUid())) {
                    return new StrategiesForNativeStack.e(packageName, zM11220d);
                }
                if (this.bypassQuicPackageExclusions.m11477a().containsKey(packageName)) {
                    return new StrategiesForNativeStack.e(packageName, zM11220d);
                }
                if (protocol == protocol2) {
                    return StrategiesForNativeStack.b.f42017c;
                }
                if (z9) {
                    return StrategiesForNativeStack.c.f42018c;
                }
            }
        } else if (protocol == Protocol.IQUIC && this.bypassQuicPackageExclusions.m11477a().containsKey(packageName)) {
            AbstractC0687A abstractC0687AMo4109Z7 = this.firewallManager.mo4109Z6(connectionInfo.getUid());
            if (abstractC0687AMo4109Z7 instanceof AbstractC0712w) {
                return new StrategiesForNativeStack.j(connectionInfo.getUid(), (AbstractC0712w) abstractC0687AMo4109Z7);
            }
            if ((abstractC0687AMo4109Z7 instanceof AbstractC0711v) || abstractC0687AMo4109Z7 == null) {
                return new StrategiesForNativeStack.e(packageName, zM11220d);
            }
            throw new NoWhenBranchMatchedException();
        }
        return m40317a(id, protocol, destAddress, destAddressAsString, packageName, connectionInfo);
    }

    /* JADX INFO: renamed from: f */
    public final NetworkRule m40322f(List<NetworkRule> list, InetSocketAddress inetSocketAddress, Protocol protocol) {
        Object next;
        String hostAddress = inetSocketAddress.getAddress().getHostAddress();
        int port = inetSocketAddress.getPort();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            next = it.next();
            Intrinsics3.m34264d(hostAddress);
            if (((NetworkRule) next).m11197a(hostAddress, port, protocol)) {
                return (NetworkRule) next;
            }
        }
        next = null;
        return (NetworkRule) next;
    }

    /* JADX INFO: renamed from: g */
    public final ConnectionInfo m40323g(TcpIpConnectionInfo info) {
        if (info.getRemoteAddress().getPort() == 53) {
            return new ConnectionInfo(info.getLocalAddress(), info.getRemoteAddress(), 0, "com.adguard.dns");
        }
        ConnectionsManager connectionsManager = this.connectionsManager;
        InetSocketAddress localAddress = info.getLocalAddress();
        Intrinsics3.m34266f(localAddress, "getLocalAddress(...)");
        InetSocketAddress remoteAddress = info.getRemoteAddress();
        Protocol protocol = info.getProtocol();
        Intrinsics3.m34266f(protocol, "getProtocol(...)");
        ConnectionInfo connectionInfoM37996f = connectionsManager.m37996f(localAddress, remoteAddress, protocol);
        if (connectionInfoM37996f == null) {
            f41996m.mo1130n("Can't detect connection info [" + info + "], using System instead");
            connectionInfoM37996f = this.connectionsManager.m37992b(info.getLocalAddress(), info.getRemoteAddress());
        }
        return info.getProtocol() == Protocol.UDP ? new ConnectionInfo(info.getLocalAddress(), info.getRemoteAddress(), connectionInfoM37996f.getUid(), connectionInfoM37996f.getAppName()) : connectionInfoM37996f;
    }

    /* JADX INFO: renamed from: h */
    public final void m40324h(long id, Protocol protocol, String destAddress, ConnectionInfo connectionInfo, StrategiesForNativeStack strategy) {
        f41996m.mo1123d(new c(id, protocol, strategy, destAddress, connectionInfo));
    }

    /* JADX INFO: renamed from: i */
    public final void m40325i(ConnectionInfo connectionInfo, Protocol protocol, StrategiesForNativeStack strategy) {
        if (strategy instanceof StrategiesForNativeStack.j) {
            this.filteringLogManager.m3593dc(connectionInfo, protocol, ((StrategiesForNativeStack.j) strategy).getFirewallBlockingStrategy());
            return;
        }
        if (strategy instanceof StrategiesForNativeStack.d) {
            this.filteringLogManager.m3594ec(connectionInfo, ((StrategiesForNativeStack.d) strategy).getFilterRule(), protocol);
        } else if (strategy instanceof StrategiesForNativeStack.b) {
            this.filteringLogManager.m3589Yb(connectionInfo, protocol);
        } else if (strategy instanceof StrategiesForNativeStack.c) {
            this.filteringLogManager.m3589Yb(connectionInfo, protocol);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m40326j(long id, Protocol protocol) {
        ConnectionInfo connectionInfoM38001l;
        if (this.connectionsManager.m38004o(id) && (connectionInfoM38001l = this.connectionsManager.m38001l(id)) != null) {
            TrafficStatistic trafficStatistic = this.connectionIdsWithStatistics.get(Long.valueOf(id));
            if (trafficStatistic == null) {
                trafficStatistic = new TrafficStatistic(0L, 0L);
            }
            long sent = trafficStatistic.getSent();
            long received = trafficStatistic.getReceived();
            NativeFilterRule nativeFilterRule = this.whitelistedByRuleConnectionUIDs.get(Long.valueOf(id));
            if (nativeFilterRule != null) {
                this.filteringLogManager.m3596gc(connectionInfoM38001l, protocol, nativeFilterRule, sent, received);
            } else {
                nativeFilterRule = null;
            }
            if (nativeFilterRule == null) {
                this.filteringLogManager.m3595fc(connectionInfoM38001l, protocol, sent, received);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m40327k(long id) {
        this.connectionsManager.m38007r(id);
        this.connectionsManager.m37995e(1);
        this.connectionIdsWithStatistics.remove(Long.valueOf(id));
        this.whitelistedByRuleConnectionUIDs.remove(Long.valueOf(id));
        synchronized (this.connectionIdsWithStatisticsIds) {
            Long lRemove = this.connectionIdsWithStatisticsIds.remove(Long.valueOf(id));
            if (lRemove != null) {
                StatisticsManager statisticsManager = this.statisticsManager;
                Intrinsics3.m34264d(lRemove);
                statisticsManager.m16131L(lRemove.longValue());
            }
        }
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m40328l(long id, long bytesSent, long bytesReceived) {
        try {
            long jMax = Math.max(0L, bytesSent);
            long jMax2 = Math.max(0L, bytesReceived);
            if (jMax == 0 && jMax2 == 0) {
                return;
            }
            TrafficStatistic trafficStatisticPutIfAbsent = this.connectionIdsWithStatistics.putIfAbsent(Long.valueOf(id), new TrafficStatistic(0L, 0L));
            if (trafficStatisticPutIfAbsent != null) {
                trafficStatisticPutIfAbsent.m40335f(trafficStatisticPutIfAbsent.m40333d() + jMax);
                trafficStatisticPutIfAbsent.m40334e(trafficStatisticPutIfAbsent.m40332c() + jMax2);
            }
            if (this.connectionsManager.m38005p(id)) {
                return;
            }
            synchronized (this.connectionIdsWithStatisticsIds) {
                Long l10 = this.connectionIdsWithStatisticsIds.get(Long.valueOf(id));
                if (l10 == null) {
                    return;
                }
                Intrinsics3.m34264d(l10);
                this.statisticsManager.m16149e0(l10.longValue(), jMax, jMax2);
                Unit unit = Unit.f31232a;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m40329m(long id, String packageName, String destAddress, StrategiesForNativeStack strategy) {
        synchronized (this.connectionIdsWithStatisticsIds) {
            try {
                if (strategy instanceof StrategiesForNativeStack.d) {
                    this.connectionIdsWithStatisticsIds.put(Long.valueOf(id), Long.valueOf(this.statisticsManager.m16146a0(packageName, destAddress, (24 & 4) != 0 ? 0L : 1L, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : 0L, (24 & 64) != 0 ? 0L : 0L)));
                } else if ((strategy instanceof StrategiesForNativeStack.g) || (strategy instanceof StrategiesForNativeStack.e) || (strategy instanceof StrategiesForNativeStack.m) || (strategy instanceof StrategiesForNativeStack.a) || (strategy instanceof StrategiesForNativeStack.i) || (strategy instanceof StrategiesForNativeStack.h) || (strategy instanceof StrategiesForNativeStack.k)) {
                    this.connectionIdsWithStatisticsIds.put(Long.valueOf(id), Long.valueOf(this.statisticsManager.m16145Z(packageName, destAddress)));
                } else if (!(strategy instanceof StrategiesForNativeStack.b) && !(strategy instanceof StrategiesForNativeStack.c) && !(strategy instanceof StrategiesForNativeStack.j) && !(strategy instanceof StrategiesForNativeStack.l) && !(strategy instanceof StrategiesForNativeStack.f)) {
                    throw new NoWhenBranchMatchedException();
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onTcpClosed(long id) {
        Logger2 logger2 = f41996m;
        try {
            logger2.debug("'TCP connect closed': id=" + id);
            m40326j(id, Protocol.TCP);
            m40327k(id);
        } catch (Throwable th) {
            logger2.error("'TCP connect closed': id=" + id + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public ConnectionRequestResult onTcpConnectRequest(long id, TcpIpConnectionInfo info) {
        Intrinsics3.m34267g(info, "info");
        ConnectionRequestResult connectionRequestResult = ConnectionRequestResult.BYPASS;
        Logger2 logger2 = f41996m;
        try {
            Protocol protocol = Protocol.TCP;
            ConnectionInfo connectionInfoM40323g = m40323g(info);
            String strM28731a = ConnectionInfoExtensions.m28731a(connectionInfoM40323g);
            C0661e c0661e = C0661e.f2609n;
            InetSocketAddress remoteAddress = info.getRemoteAddress();
            Intrinsics3.m34266f(remoteAddress, "getRemoteAddress(...)");
            String strM3783z = c0661e.m3783z(remoteAddress);
            InetSocketAddress remoteAddress2 = info.getRemoteAddress();
            Intrinsics3.m34266f(remoteAddress2, "getRemoteAddress(...)");
            StrategiesForNativeStack strategiesForNativeStackM40320d = m40320d(id, protocol, remoteAddress2, strM3783z, strM28731a, connectionInfoM40323g);
            this.connectionsManager.m38009t(id, connectionInfoM40323g, strategiesForNativeStackM40320d.getRequestResult());
            m40324h(id, protocol, strM3783z, connectionInfoM40323g, strategiesForNativeStackM40320d);
            m40329m(id, strM28731a, strM3783z, strategiesForNativeStackM40320d);
            m40325i(connectionInfoM40323g, protocol, strategiesForNativeStackM40320d);
            return strategiesForNativeStackM40320d.getRequestResult();
        } catch (Throwable th) {
            logger2.error("'Connect request': id=" + id + " protocol=" + Protocol.TCP + ", unexpected exception", th);
            Intrinsics3.m34264d(connectionRequestResult);
            return connectionRequestResult;
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onTcpStatistics(long id, long bytesSent, long bytesReceived) {
        Logger2 logger2 = f41996m;
        try {
            logger2.debug("'TCP statistics': id=" + id + " sent=" + bytesSent + " received=" + bytesReceived);
            m40328l(id, bytesSent, bytesReceived);
        } catch (Throwable th) {
            logger2.error("'TCP statistics': id=" + id + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onUdpClosed(long id) {
        Logger2 logger2 = f41996m;
        try {
            logger2.debug("'UDP connect closed': id=" + id);
            m40326j(id, Protocol.UDP);
            m40327k(id);
        } catch (Throwable th) {
            logger2.error("'UDP connect closed': id=" + id + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public ConnectionRequestResult onUdpConnectRequest(long id, TcpIpConnectionInfo info) {
        Intrinsics3.m34267g(info, "info");
        ConnectionRequestResult connectionRequestResult = ConnectionRequestResult.BYPASS;
        Logger2 logger2 = f41996m;
        try {
            Protocol protocol = info.getProtocol();
            ConnectionInfo connectionInfoM40323g = m40323g(info);
            String strM28731a = ConnectionInfoExtensions.m28731a(connectionInfoM40323g);
            C0661e c0661e = C0661e.f2609n;
            InetSocketAddress remoteAddress = info.getRemoteAddress();
            Intrinsics3.m34266f(remoteAddress, "getRemoteAddress(...)");
            String strM3783z = c0661e.m3783z(remoteAddress);
            Intrinsics3.m34264d(protocol);
            InetSocketAddress remoteAddress2 = info.getRemoteAddress();
            Intrinsics3.m34266f(remoteAddress2, "getRemoteAddress(...)");
            StrategiesForNativeStack strategiesForNativeStackM40321e = m40321e(id, protocol, remoteAddress2, strM3783z, strM28731a, connectionInfoM40323g);
            this.connectionsManager.m38009t(id, connectionInfoM40323g, strategiesForNativeStackM40321e.getRequestResult());
            m40324h(id, protocol, strM3783z, connectionInfoM40323g, strategiesForNativeStackM40321e);
            m40329m(id, strM28731a, strM3783z, strategiesForNativeStackM40321e);
            m40325i(connectionInfoM40323g, protocol, strategiesForNativeStackM40321e);
            return strategiesForNativeStackM40321e.getRequestResult();
        } catch (Throwable th) {
            logger2.error("'Connect request': id=" + id + " protocol=" + info.getProtocol() + ", unexpected exception", th);
            Intrinsics3.m34264d(connectionRequestResult);
            return connectionRequestResult;
        }
    }

    @Override // com.adguard.corelibs.tcpip.NativeTcpIpStackListener
    public void onUdpStatistics(long id, long bytesSent, long bytesReceived) {
        Logger2 logger2 = f41996m;
        try {
            logger2.debug("'UDP statistics': id=" + id + " sent=" + bytesSent + " received=" + bytesReceived);
            m40328l(id, bytesSent, bytesReceived);
        } catch (Throwable th) {
            logger2.error("'UDP statistics': id=" + id + ", unexpected exception", th);
        }
    }
}
