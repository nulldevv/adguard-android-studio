package p145Q0;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.BeforeRequestEvent;
import com.adguard.corelibs.proxy.BrowserApiRequestEvent;
import com.adguard.corelibs.proxy.CertificateEvent;
import com.adguard.corelibs.proxy.ConnectionClosedEvent;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.proxy.CookieModifiedEvent;
import com.adguard.corelibs.proxy.DnsMessageEvent;
import com.adguard.corelibs.proxy.FilterAction;
import com.adguard.corelibs.proxy.HtmlElementRemovedEvent;
import com.adguard.corelibs.proxy.ProxyServerListener;
import com.adguard.corelibs.proxy.RequestProcessedEvent;
import com.adguard.corelibs.proxy.TlsInfoEvent;
import com.adguard.filter.NativeFilterRule;
import java.net.InetSocketAddress;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p016B6.InterfaceC0107a;
import p036E.FilteringLogManager;
import p045F.AbstractC0313A;
import p045F.AbstractC0338w;
import p045F.FirewallManager;
import p063H.HttpsFilteringState;
import p118N0.PermissionsChecker;
import p118N0.ProtectionManager;
import p197V7.StringsJVM;
import p199W0.StatisticsManager;
import p309g.ConnectionInfoExtensions;
import p340j0.ProcessInfoProvider;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p379n.BatteryManager;
import p381n1.ConnectionIdFinderHolder;
import p399p.BrowsersManager;
import p419r.ConnectionsManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q0.a, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerEventsListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0081\u00012\u00020\u0001:\u0001QBi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010$\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010'\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020(2\u0006\u0010'\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u0002052\u0006\u0010'\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020(2\u0006\u0010'\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020(2\u0006\u0010'\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010CJ'\u0010H\u001a\u00020(2\u0006\u0010'\u001a\u00020;2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020(2\u0006\u0010'\u001a\u00020.2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010M\u001a\u00020F2\u0006\u0010\"\u001a\u00020!2\b\u0010L\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020!2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ#\u0010T\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!0S2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bT\u0010UJ!\u0010V\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bV\u0010WJ!\u0010X\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bX\u0010WJ)\u0010Z\u001a\u00020#2\u0006\u0010Y\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010]\u001a\u0002052\u0006\u0010'\u001a\u0002042\u0006\u0010\\\u001a\u000205H\u0002¢\u0006\u0004\b]\u0010^J!\u0010b\u001a\u00020a2\u0006\u0010_\u001a\u00020#2\b\u0010`\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bg\u0010hR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010jR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010kR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010lR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010mR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010nR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010oR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010pR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010qR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010rR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010sR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR \u0010y\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020D0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR \u0010{\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020+0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010xR1\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!0|j\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!`}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0082\u0001"}, m19802d2 = {"LQ0/a;", "Lcom/adguard/corelibs/proxy/ProxyServerListener;", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lr/c;", "connectionsManager", "Lj0/a;", "processInfoProvider", "Lp/a;", "browsersManager", "LH/i;", "httpsFilteringState", "LN0/f;", "permissionsChecker", "LE/l;", "filteringLogManager", "LW0/d;", "statisticsManager", "LF/x;", "firewallManager", "Ln/a;", "batteryManager", "LN0/g;", "protectionManager", "Ln1/c;", "connectionIdFinderHolder", "<init>", "(Lcom/adguard/android/storage/RoutingMode;Lr/c;Lj0/a;Lp/a;LH/i;LN0/f;LE/l;LW0/d;LF/x;Ln/a;LN0/g;Ln1/c;)V", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "Ljava/net/InetSocketAddress;", "clientAddress", "serverLocalAddress", "", "sessionId", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "onNewConnection", "(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "onConnectionClosed", "(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V", "Lcom/adguard/corelibs/proxy/BeforeRequestEvent;", "onBeforeRequest", "(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "onRequestProcessed", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V", "Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;", "onBrowserApiRequest", "(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V", "Lcom/adguard/corelibs/proxy/CertificateEvent;", "Lcom/adguard/corelibs/proxy/CertificateEvent$Action;", "onCertificate", "(Lcom/adguard/corelibs/proxy/CertificateEvent;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "onTlsInfo", "(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V", "Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;", "onHtmlElementRemoved", "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent;", "onCookieModified", "(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V", "Lcom/adguard/corelibs/proxy/DnsMessageEvent;", "onDnsMessage", "(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V", "LQ0/f;", "sessionInfo", "", "packageName", "j", "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LQ0/f;Ljava/lang/String;)V", "k", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LQ0/f;)V", "serverAddress", "c", "(JLjava/lang/String;)Ljava/lang/String;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "appliedRules", "a", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J", "", DateTokenConverter.CONVERTER_KEY, "(J)Ljava/util/Map;", "g", "(JLjava/net/InetSocketAddress;)J", "h", "id", "e", "(JLjava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "defaultAction", "f", "(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;", "connectionInfo", "destination", "LQ0/g;", "b", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LQ0/g;", "", "uid", "", IntegerTokenConverter.CONVERTER_KEY, "(I)Z", "Lcom/adguard/android/storage/RoutingMode;", "Lr/c;", "Lj0/a;", "Lp/a;", "LH/i;", "LN0/f;", "LE/l;", "LW0/d;", "LF/x;", "Ln/a;", "LN0/g;", "l", "Ln1/c;", "Ljava/util/concurrent/ConcurrentHashMap;", "m", "Ljava/util/concurrent/ConcurrentHashMap;", "sessions", "n", "beforeRequestEvents", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "o", "Ljava/util/HashMap;", "syntheticIdsWithStatisticsIds", "p", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProxyServerEventsListener implements ProxyServerListener {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f4596q = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ProxyServerEventsListener.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final RoutingMode routingMode;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ConnectionsManager connectionsManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ProcessInfoProvider processInfoProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final BrowsersManager browsersManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpsFilteringState httpsFilteringState;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PermissionsChecker permissionsChecker;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final FilteringLogManager filteringLogManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final StatisticsManager statisticsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final BatteryManager batteryManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ProtectionManager protectionManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final ConnectionIdFinderHolder connectionIdFinderHolder;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, SessionInfo> sessions;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final ConcurrentHashMap<Long, BeforeRequestEvent> beforeRequestEvents;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final HashMap<String, Long> syntheticIdsWithStatisticsIds;

    /* JADX INFO: renamed from: Q0.a$b */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4612a;

        static {
            int[] iArr = new int[RoutingMode.values().length];
            try {
                iArr[RoutingMode.LocalVpn.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RoutingMode.AutoProxy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RoutingMode.ManualProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f4612a = iArr;
        }
    }

    /* JADX INFO: renamed from: Q0.a$c */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BeforeRequestEvent f4613e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SessionInfo f4614i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BeforeRequestEvent beforeRequestEvent, SessionInfo sessionInfo) {
            super(0);
            this.f4613e = beforeRequestEvent;
            this.f4614i = sessionInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            BeforeRequestEvent beforeRequestEvent = this.f4613e;
            long j9 = beforeRequestEvent.requestId;
            long j10 = beforeRequestEvent.sessionId;
            long connectionId = this.f4614i.getConnectionId();
            BeforeRequestEvent beforeRequestEvent2 = this.f4613e;
            return "'Before request': requestId=" + j9 + " sessionId=" + j10 + " connectionId=" + connectionId + " url=" + beforeRequestEvent2.url + " host=" + beforeRequestEvent2.host;
        }
    }

    /* JADX INFO: renamed from: Q0.a$d */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CertificateEvent f4615e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CertificateEvent.Action f4616i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CertificateEvent certificateEvent, CertificateEvent.Action action) {
            super(0);
            this.f4615e = certificateEvent;
            this.f4616i = action;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            CertificateEvent certificateEvent = this.f4615e;
            return "'On certificate': sessionId=" + certificateEvent.sessionId + " type=" + certificateEvent.type + " action=" + this.f4616i + " domain=" + certificateEvent.domain;
        }
    }

    /* JADX INFO: renamed from: Q0.a$e */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SessionInfo f4617e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionClosedEvent f4618i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SessionInfo sessionInfo, ConnectionClosedEvent connectionClosedEvent) {
            super(0);
            this.f4617e = sessionInfo;
            this.f4618i = connectionClosedEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            Protocol protocol = this.f4617e.getProtocol();
            long j9 = this.f4618i.f10648id;
            long connectionId = this.f4617e.getConnectionId();
            FilterAction filterAction = this.f4617e.getFilterAction();
            String strM14994a = ConnectionInfoExtensions.m14994a(this.f4617e.getConnectionInfo());
            ConnectionClosedEvent connectionClosedEvent = this.f4618i;
            return "'Connection closed': protocol=" + protocol + " sessionId=" + j9 + " connectionId=" + connectionId + " action=" + filterAction + " packageName=" + strM14994a + " sent=" + connectionClosedEvent.bytesSent + " received=" + connectionClosedEvent.bytesReceived + " requestsStarted=" + this.f4617e.getRequestsStarted() + " requestsProcessed=" + this.f4617e.getRequestsProcessed();
        }
    }

    /* JADX INFO: renamed from: Q0.a$f */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class f extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f4619e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4620i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j9, long j10) {
            super(0);
            this.f4619e = j9;
            this.f4620i = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'Cookie modified': requestId=" + this.f4619e + " sessionId=" + this.f4620i;
        }
    }

    /* JADX INFO: renamed from: Q0.a$g */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class g extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f4621e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4622i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j9, long j10) {
            super(0);
            this.f4621e = j9;
            this.f4622i = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'Cookie modified': requestId=" + this.f4621e + " sessionId=" + this.f4622i + ", the 'before request' event not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: Q0.a$h */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class h extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f4623e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4624i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j9, long j10) {
            super(0);
            this.f4623e = j9;
            this.f4624i = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'Cookie modified': requestId=" + this.f4623e + " sessionId=" + this.f4624i + ", the session not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: Q0.a$i */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class i extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsMessageEvent f4625e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(DnsMessageEvent dnsMessageEvent) {
            super(0);
            this.f4625e = dnsMessageEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            DnsMessageEvent dnsMessageEvent = this.f4625e;
            long j9 = dnsMessageEvent.sessionId;
            short s9 = dnsMessageEvent.requestId;
            String string = Arrays.toString(dnsMessageEvent.message);
            Intrinsics.m19858e(string, "toString(...)");
            return "'DnsMessage': sessionId=" + j9 + " requestId=" + ((int) s9) + " message=" + string;
        }
    }

    /* JADX INFO: renamed from: Q0.a$j */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class j extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsMessageEvent f4626e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DnsMessageEvent dnsMessageEvent) {
            super(0);
            this.f4626e = dnsMessageEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            DnsMessageEvent dnsMessageEvent = this.f4626e;
            long j9 = dnsMessageEvent.sessionId;
            short s9 = dnsMessageEvent.requestId;
            String string = Arrays.toString(dnsMessageEvent.message);
            Intrinsics.m19858e(string, "toString(...)");
            return "'DnsMessage': sessionId=" + j9 + " requestId=" + ((int) s9) + " message=" + string + ", the message not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: Q0.a$k */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class k extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsMessageEvent f4627e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DnsMessageEvent dnsMessageEvent) {
            super(0);
            this.f4627e = dnsMessageEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            DnsMessageEvent dnsMessageEvent = this.f4627e;
            Long lValueOf = dnsMessageEvent != null ? Long.valueOf(dnsMessageEvent.sessionId) : null;
            DnsMessageEvent dnsMessageEvent2 = this.f4627e;
            Short shValueOf = dnsMessageEvent2 != null ? Short.valueOf(dnsMessageEvent2.requestId) : null;
            DnsMessageEvent dnsMessageEvent3 = this.f4627e;
            String string = Arrays.toString(dnsMessageEvent3 != null ? dnsMessageEvent3.message : null);
            Intrinsics.m19858e(string, "toString(...)");
            return "'DnsMessage': sessionId=" + lValueOf + " requestId=" + shValueOf + " message=" + string + ", the session not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: Q0.a$l */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class l extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f4628e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4629i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HtmlElementRemovedEvent f4630j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j9, long j10, HtmlElementRemovedEvent htmlElementRemovedEvent) {
            super(0);
            this.f4628e = j9;
            this.f4629i = j10;
            this.f4630j = htmlElementRemovedEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'HTML element removed': sessionId=" + this.f4628e + " requestId=" + this.f4629i + ", htmlElement=[" + this.f4630j.htmlElement + "]";
        }
    }

    /* JADX INFO: renamed from: Q0.a$m */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class m extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f4631e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4632i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j9, long j10) {
            super(0);
            this.f4631e = j9;
            this.f4632i = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'HTML element removed': requestId=" + this.f4631e + " sessionId=" + this.f4632i + ", the 'before request' event not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: Q0.a$n */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class n extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f4633e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4634i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j9, long j10) {
            super(0);
            this.f4633e = j9;
            this.f4634i = j10;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'HTML element removed': requestId=" + this.f4633e + " sessionId=" + this.f4634i + ", the session not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: Q0.a$o */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class o extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Protocol f4635e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f4636i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f4637j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ StrategiesForProxyServer f4638k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConnectionInfo f4639l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Protocol protocol, long j9, long j10, StrategiesForProxyServer strategiesForProxyServer, ConnectionInfo connectionInfo) {
            super(0);
            this.f4635e = protocol;
            this.f4636i = j9;
            this.f4637j = j10;
            this.f4638k = strategiesForProxyServer;
            this.f4639l = connectionInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'New connection': protocol=" + this.f4635e + " sessionId=" + this.f4636i + " connectionId=" + this.f4637j + " strategy=" + this.f4638k.getFilterAction() + " throughOutboundProxy=" + this.f4638k.getThroughOutboundProxy() + " reason=[" + this.f4638k.getReason() + "] destination=" + this.f4639l.getDstAddress() + " connectionInfo=" + ConnectionInfoExtensions.m14995b(this.f4639l);
        }
    }

    /* JADX INFO: renamed from: Q0.a$p */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class p extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RequestProcessedEvent f4640e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(RequestProcessedEvent requestProcessedEvent) {
            super(0);
            this.f4640e = requestProcessedEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            RequestProcessedEvent requestProcessedEvent = this.f4640e;
            return "'Request processed': requestId=" + requestProcessedEvent.requestId + " sessionId=" + requestProcessedEvent.sessionId + " isOutboundProxyUsed=" + requestProcessedEvent.outboundProxyUsed + ", protocol=" + requestProcessedEvent.protocol + " statistics is 0, nothing to post, dest address is null & proto is not HTTP1";
        }
    }

    /* JADX INFO: renamed from: Q0.a$q */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class q extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RequestProcessedEvent f4641e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SessionInfo f4642i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(RequestProcessedEvent requestProcessedEvent, SessionInfo sessionInfo) {
            super(0);
            this.f4641e = requestProcessedEvent;
            this.f4642i = sessionInfo;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            RequestProcessedEvent requestProcessedEvent = this.f4641e;
            return "'Request processed': requestId=" + requestProcessedEvent.requestId + " sessionId=" + requestProcessedEvent.sessionId + " isOutboundProxyUsed=" + requestProcessedEvent.outboundProxyUsed + " connectionId=" + this.f4642i.getConnectionId() + " ";
        }
    }

    /* JADX INFO: renamed from: Q0.a$r */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class r extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TlsInfoEvent f4643e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(TlsInfoEvent tlsInfoEvent) {
            super(0);
            this.f4643e = tlsInfoEvent;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            TlsInfoEvent tlsInfoEvent = this.f4643e;
            return "'Tls Info': sessionId=" + (tlsInfoEvent != null ? Long.valueOf(tlsInfoEvent.sessionId) : null) + ", the session not found, do nothing";
        }
    }

    public ProxyServerEventsListener(RoutingMode routingMode, ConnectionsManager connectionsManager, ProcessInfoProvider processInfoProvider, BrowsersManager browsersManager, HttpsFilteringState httpsFilteringState, PermissionsChecker permissionsChecker, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, FirewallManager firewallManager, BatteryManager batteryManager, ProtectionManager protectionManager, ConnectionIdFinderHolder connectionIdFinderHolder) {
        Intrinsics.m19859f(routingMode, "routingMode");
        Intrinsics.m19859f(connectionsManager, "connectionsManager");
        Intrinsics.m19859f(processInfoProvider, "processInfoProvider");
        Intrinsics.m19859f(browsersManager, "browsersManager");
        Intrinsics.m19859f(permissionsChecker, "permissionsChecker");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(batteryManager, "batteryManager");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(connectionIdFinderHolder, "connectionIdFinderHolder");
        this.routingMode = routingMode;
        this.connectionsManager = connectionsManager;
        this.processInfoProvider = processInfoProvider;
        this.browsersManager = browsersManager;
        this.httpsFilteringState = httpsFilteringState;
        this.permissionsChecker = permissionsChecker;
        this.filteringLogManager = filteringLogManager;
        this.statisticsManager = statisticsManager;
        this.firewallManager = firewallManager;
        this.batteryManager = batteryManager;
        this.protectionManager = protectionManager;
        this.connectionIdFinderHolder = connectionIdFinderHolder;
        this.sessions = new ConcurrentHashMap<>();
        this.beforeRequestEvents = new ConcurrentHashMap<>();
        this.syntheticIdsWithStatisticsIds = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final long m5316a(RequestProcessedEvent.AppliedRules appliedRules) {
        NativeFilterRule nativeFilterRule = appliedRules.url;
        long j9 = (nativeFilterRule == null || nativeFilterRule.isWhitelist) ? 0L : 1L;
        NativeFilterRule[] nativeFilterRuleArr = appliedRules.csp;
        long length = j9 + ((long) (nativeFilterRuleArr != null ? nativeFilterRuleArr.length : 0));
        NativeFilterRule[] nativeFilterRuleArr2 = appliedRules.replace;
        return length + ((long) (nativeFilterRuleArr2 != null ? nativeFilterRuleArr2.length : 0));
    }

    /* JADX INFO: renamed from: b */
    public final StrategiesForProxyServer m5317b(ConnectionInfo connectionInfo, InetSocketAddress destination) {
        if (destination == null && this.routingMode != RoutingMode.ManualProxy) {
            return StrategiesForProxyServer.b.f4677d;
        }
        AbstractC0313A abstractC0313AMo1386a1 = this.firewallManager.mo1386a1(connectionInfo.getUid());
        if (abstractC0313AMo1386a1 instanceof AbstractC0338w) {
            return new StrategiesForProxyServer.c(connectionInfo.getUid(), (AbstractC0338w) abstractC0313AMo1386a1);
        }
        boolean zM4316d = this.permissionsChecker.m4316d(connectionInfo.getUid());
        if (this.permissionsChecker.m4315c(connectionInfo.getUid())) {
            return new StrategiesForProxyServer.g(zM4316d);
        }
        if (this.permissionsChecker.m4313a(connectionInfo.getUid(), ConnectionInfoExtensions.m14994a(connectionInfo))) {
            return new StrategiesForProxyServer.a(zM4316d);
        }
        if (m5324i(connectionInfo.getUid())) {
            return !this.connectionsManager.m23659n(2) ? StrategiesForProxyServer.f.f4680d : new StrategiesForProxyServer.e(zM4316d);
        }
        return new StrategiesForProxyServer.d(zM4316d);
    }

    /* JADX INFO: renamed from: c */
    public final String m5318c(long sessionId, String serverAddress) {
        return sessionId + "_" + serverAddress;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, Long> m5319d(long sessionId) {
        HashMap<String, Long> map = this.syntheticIdsWithStatisticsIds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            if (StringsJVM.m7134K(entry.getKey(), sessionId + "_", false, 2, null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final ConnectionInfo m5320e(long id, InetSocketAddress clientAddress, Protocol protocol) {
        ConnectionInfo connectionInfoM23657l;
        int i9 = b.f4612a[this.routingMode.ordinal()];
        if (i9 == 1) {
            connectionInfoM23657l = this.connectionsManager.m23657l(id);
        } else if (i9 == 2) {
            connectionInfoM23657l = ConnectionsManager.m23646h(this.connectionsManager, clientAddress, null, protocol, false, 8, null);
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            connectionInfoM23657l = this.connectionsManager.m23653g(clientAddress, null, protocol, true);
        }
        return connectionInfoM23657l == null ? this.connectionsManager.m23648b(clientAddress, null) : connectionInfoM23657l;
    }

    /* JADX INFO: renamed from: f */
    public final CertificateEvent.Action m5321f(CertificateEvent event, CertificateEvent.Action defaultAction) {
        ConnectionInfo connectionInfo;
        SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
        String appName = (sessionInfo == null || (connectionInfo = sessionInfo.getConnectionInfo()) == null) ? null : connectionInfo.getAppName();
        if (appName != null) {
            return (event.type == CertificateEvent.Type.UNKNOWN_CA && this.browsersManager.m22897a(appName)) ? CertificateEvent.Action.IGNORE : defaultAction;
        }
        f4596q.mo1497l("Can't find a session with id " + event.sessionId + ", returning the default action");
        return defaultAction;
    }

    /* JADX INFO: renamed from: g */
    public final long m5322g(long sessionId, InetSocketAddress clientAddress) {
        if (this.routingMode != RoutingMode.LocalVpn) {
            return sessionId;
        }
        Function1<InetSocketAddress, Long> function1M21765a = this.connectionIdFinderHolder.m21765a();
        long jLongValue = function1M21765a != null ? function1M21765a.invoke(clientAddress).longValue() : 0L;
        if (jLongValue != 0) {
            return jLongValue;
        }
        f4596q.mo1497l("Cannot resolve TCP connection ID for session " + sessionId + " in the VPN mode, using the session ID instead");
        return sessionId;
    }

    /* JADX INFO: renamed from: h */
    public final long m5323h(long sessionId, InetSocketAddress clientAddress) {
        if (this.routingMode != RoutingMode.LocalVpn) {
            return sessionId;
        }
        Function1<InetSocketAddress, Long> function1M21766b = this.connectionIdFinderHolder.m21766b();
        long jLongValue = function1M21766b != null ? function1M21766b.invoke(clientAddress).longValue() : 0L;
        if (jLongValue != 0) {
            return jLongValue;
        }
        f4596q.mo1497l("Cannot resolve UDP connection ID for session " + sessionId + " in the VPN mode, using the session ID instead");
        return sessionId;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m5324i(int uid) {
        HttpsFilteringState httpsFilteringState = this.httpsFilteringState;
        if (httpsFilteringState == null || !httpsFilteringState.m2053c()) {
            return false;
        }
        return this.permissionsChecker.m4314b(uid);
    }

    /* JADX INFO: renamed from: j */
    public final void m5325j(HtmlElementRemovedEvent event, SessionInfo sessionInfo, String packageName) {
        NativeFilterRule nativeFilterRule = event.filterRule;
        if (nativeFilterRule == null || nativeFilterRule.isWhitelist) {
            return;
        }
        synchronized (this.syntheticIdsWithStatisticsIds) {
            try {
                String strM5318c = m5318c(sessionInfo.getSessionId(), null);
                Long l9 = this.syntheticIdsWithStatisticsIds.get(strM5318c);
                if (l9 == null) {
                    this.syntheticIdsWithStatisticsIds.put(strM5318c, Long.valueOf(this.statisticsManager.m7283J(packageName, null, (24 & 4) != 0 ? 0L : 1L, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : 0L, (24 & 64) != 0 ? 0L : 0L)));
                } else {
                    this.statisticsManager.m7287O(l9.longValue(), null, (SyslogConstants.LOG_CLOCK & 4) != 0 ? 0L : 1L, (SyslogConstants.LOG_CLOCK & 8) != 0 ? 0L : 0L, (SyslogConstants.LOG_CLOCK & 16) != 0 ? 1L : 0L, (SyslogConstants.LOG_CLOCK & 32) != 0 ? 0L : 0L, (SyslogConstants.LOG_CLOCK & 64) != 0 ? 0L : 0L);
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m5326k(RequestProcessedEvent event, SessionInfo sessionInfo) {
        RequestProcessedEvent.AppliedRules appliedRules = event.appliedRules;
        Intrinsics.m19858e(appliedRules, "appliedRules");
        long jM5316a = m5316a(appliedRules);
        long j9 = event.safebrowsingHit ? 1L : 0L;
        String str = event.host;
        String strM5318c = m5318c(sessionInfo.getSessionId(), str);
        synchronized (this.syntheticIdsWithStatisticsIds) {
            try {
                Long l9 = this.syntheticIdsWithStatisticsIds.get(strM5318c);
                if (l9 == null) {
                    this.syntheticIdsWithStatisticsIds.put(strM5318c, Long.valueOf(this.statisticsManager.m7283J(ConnectionInfoExtensions.m14994a(sessionInfo.getConnectionInfo()), str, (24 & 4) != 0 ? 0L : jM5316a, (24 & 8) != 0 ? 0L : j9, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : event.bytesSent, (24 & 64) != 0 ? 0L : event.bytesReceived)));
                } else {
                    this.statisticsManager.m7287O(l9.longValue(), str, jM5316a, j9, 1L, event.bytesSent, event.bytesReceived);
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onBeforeRequest(BeforeRequestEvent event) {
        Intrinsics.m19859f(event, "event");
        Logger2 logger2 = f4596q;
        try {
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
            if (sessionInfo != null) {
                Intrinsics.m19856c(sessionInfo);
                this.beforeRequestEvents.put(Long.valueOf(event.requestId), event);
                sessionInfo.m5355o(sessionInfo.getRequestsStarted() + 1);
                logger2.mo1493e(new c(event, sessionInfo));
                return;
            }
            logger2.mo1497l("'Before request': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", can't find a session, do nothing");
        } catch (Throwable th) {
            logger2.error("'Before request': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onBrowserApiRequest(BrowserApiRequestEvent event) {
        if (event != null) {
            this.batteryManager.m21739k(event);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public CertificateEvent.Action onCertificate(CertificateEvent event) {
        Intrinsics.m19859f(event, "event");
        CertificateEvent.Action action = CertificateEvent.Action.ADD_EXCEPTION;
        Logger2 logger2 = f4596q;
        try {
            CertificateEvent.Action actionM5321f = m5321f(event, action);
            logger2.mo1493e(new d(event, actionM5321f));
            return actionM5321f;
        } catch (Throwable th) {
            logger2.error("'On certificate': sessionId=" + event.sessionId + ", unexpected exception", th);
            return action;
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onConnectionClosed(ConnectionClosedEvent event) {
        Intrinsics.m19859f(event, "event");
        Logger2 logger2 = f4596q;
        try {
            SessionInfo sessionInfoRemove = this.sessions.remove(Long.valueOf(event.f10648id));
            if (sessionInfoRemove == null) {
                logger2.mo1497l("'Connection closed': sessionId=" + event.f10648id + ", can't find a session, do nothing");
                return;
            }
            Intrinsics.m19856c(sessionInfoRemove);
            this.connectionsManager.m23651e(2);
            synchronized (this.syntheticIdsWithStatisticsIds) {
                try {
                    Map<String, Long> mapM5319d = m5319d(event.f10648id);
                    this.statisticsManager.m7275B(mapM5319d.values());
                    Iterator<T> it = mapM5319d.keySet().iterator();
                    while (it.hasNext()) {
                        this.syntheticIdsWithStatisticsIds.remove((String) it.next());
                    }
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            f4596q.mo1493e(new e(sessionInfoRemove, event));
        } catch (Throwable th2) {
            logger2.error("'Connection closed': sessionId=" + event.f10648id + ", unexpected exception", th2);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onCookieModified(CookieModifiedEvent event) {
        Intrinsics.m19859f(event, "event");
        Logger2 logger2 = f4596q;
        try {
            long j9 = event.requestId;
            long j10 = event.sessionId;
            BeforeRequestEvent beforeRequestEvent = this.beforeRequestEvents.get(Long.valueOf(j9));
            if (beforeRequestEvent == null) {
                logger2.mo1496k(new g(j9, j10));
                return;
            }
            Intrinsics.m19856c(beforeRequestEvent);
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(j10));
            if (sessionInfo == null) {
                logger2.mo1496k(new h(j9, j10));
                return;
            }
            Intrinsics.m19856c(sessionInfo);
            this.filteringLogManager.m1055j2(event, beforeRequestEvent, ConnectionInfoExtensions.m14994a(sessionInfo.getConnectionInfo()));
            logger2.mo1493e(new f(j9, j10));
        } catch (Throwable th) {
            logger2.error("'Cookie modified': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onDnsMessage(DnsMessageEvent event) {
        Logger2 logger2 = f4596q;
        try {
            if (event == null) {
                logger2.mo1496k(new k(event));
                return;
            }
            long j9 = event.sessionId;
            byte[] bArr = event.message;
            if (bArr == null) {
                logger2.mo1496k(new j(event));
                return;
            }
            Intrinsics.m19856c(bArr);
            this.protectionManager.m4429v0(j9, event.requestId, bArr);
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(j9));
            if (sessionInfo != null) {
                sessionInfo.m5353m(event);
            }
            logger2.mo1493e(new i(event));
        } catch (Throwable th) {
            Short shValueOf = event != null ? Short.valueOf(event.requestId) : null;
            Long lValueOf = event != null ? Long.valueOf(event.sessionId) : null;
            String string = Arrays.toString(event != null ? event.message : null);
            Intrinsics.m19858e(string, "toString(...)");
            logger2.error("'DnsMessage': requestId=" + shValueOf + " sessionId=" + lValueOf + " message=" + string + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onHtmlElementRemoved(HtmlElementRemovedEvent event) {
        Intrinsics.m19859f(event, "event");
        Logger2 logger2 = f4596q;
        try {
            long j9 = event.requestId;
            long j10 = event.sessionId;
            BeforeRequestEvent beforeRequestEvent = this.beforeRequestEvents.get(Long.valueOf(j9));
            if (beforeRequestEvent == null) {
                logger2.mo1496k(new m(j9, j10));
                return;
            }
            Intrinsics.m19856c(beforeRequestEvent);
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(j10));
            if (sessionInfo == null) {
                logger2.mo1496k(new n(j9, j10));
                return;
            }
            Intrinsics.m19856c(sessionInfo);
            String strM14994a = ConnectionInfoExtensions.m14994a(sessionInfo.getConnectionInfo());
            m5325j(event, sessionInfo, strM14994a);
            if (event.htmlElement != null) {
                this.filteringLogManager.m1058m2(event, beforeRequestEvent, strM14994a);
            }
            logger2.mo1493e(new l(j10, j9, event));
        } catch (Throwable th) {
            logger2.error("'HTML element removed': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public ConnectionInfo onNewConnection(Protocol protocol, InetSocketAddress clientAddress, InetSocketAddress serverLocalAddress, long sessionId) {
        Intrinsics.m19859f(protocol, "protocol");
        Intrinsics.m19859f(serverLocalAddress, "serverLocalAddress");
        Logger2 logger2 = f4596q;
        try {
            long jM5322g = protocol == Protocol.TCP ? m5322g(sessionId, clientAddress) : m5323h(sessionId, clientAddress);
            ConnectionInfo connectionInfoM5320e = m5320e(jM5322g, clientAddress, protocol);
            StrategiesForProxyServer strategiesForProxyServerM5317b = m5317b(connectionInfoM5320e, connectionInfoM5320e.getDstAddress());
            connectionInfoM5320e.setFilterAction(strategiesForProxyServerM5317b.getFilterAction());
            connectionInfoM5320e.setForceDirectConnection(!strategiesForProxyServerM5317b.getThroughOutboundProxy());
            this.sessions.put(Long.valueOf(sessionId), new SessionInfo(protocol, sessionId, jM5322g, connectionInfoM5320e, strategiesForProxyServerM5317b.getFilterAction()));
            logger2.mo1493e(new o(protocol, sessionId, jM5322g, strategiesForProxyServerM5317b, connectionInfoM5320e));
            return connectionInfoM5320e;
        } catch (Throwable th) {
            logger2.error("'New connection': sessionId=" + sessionId + ", unexpected exception", th);
            return this.connectionsManager.m23648b(clientAddress, null);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onRequestProcessed(RequestProcessedEvent event) {
        Intrinsics.m19859f(event, "event");
        Logger2 logger2 = f4596q;
        try {
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
            if (sessionInfo == null) {
                logger2.mo1497l("'Request processed': requestId=" + event.requestId + " sessionId=" + event.sessionId + " isOutboundProxyUsed=" + event.outboundProxyUsed + ", can't find a session, do nothing");
                return;
            }
            Intrinsics.m19856c(sessionInfo);
            if (event.remoteAddress == null && event.protocol != Protocol.HTTP1) {
                logger2.mo1496k(new p(event));
                return;
            }
            SessionInfo sessionInfo2 = this.sessions.get(Long.valueOf(event.sessionId));
            TlsInfoEvent tlsInfoEvent = sessionInfo2 != null ? sessionInfo2.getTlsInfoEvent() : null;
            sessionInfo.m5354n(sessionInfo.getRequestsProcessed() + 1);
            sessionInfo.m5352l(sessionInfo.getBytesSent() + event.bytesSent);
            sessionInfo.m5351k(sessionInfo.getBytesReceived() + event.bytesReceived);
            m5326k(event, sessionInfo);
            this.filteringLogManager.m1060p2(event, tlsInfoEvent);
            if (this.beforeRequestEvents.remove(Long.valueOf(event.requestId)) == null) {
                logger2.mo1497l("'Request processed': requestId=" + event.requestId + ", the 'before request' event not found, nothing to remove");
            }
            logger2.mo1493e(new q(event, sessionInfo));
        } catch (Throwable th) {
            logger2.error("'Request processed': requestId=" + event.requestId + " sessionId=" + event.sessionId + " isOutboundProxyUsed=" + event.outboundProxyUsed + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onTlsInfo(TlsInfoEvent event) {
        Logger2 logger2 = f4596q;
        try {
            if (event == null) {
                logger2.mo1496k(new r(event));
                return;
            }
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
            if (sessionInfo != null) {
                sessionInfo.m5356p(event);
            }
            logger2.debug("'Tls Info': sessionId=" + event.sessionId);
        } catch (Throwable th) {
            logger2.error("'Tls Info': sessionId=" + (event != null ? Long.valueOf(event.sessionId) : null) + ", unexpected exception", th);
        }
    }
}
