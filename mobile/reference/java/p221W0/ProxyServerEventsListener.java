package p221W0;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogManager;
import p070H.AbstractC0687A;
import p070H.AbstractC0712w;
import p070H.FirewallManager;
import p090J.HttpsFilteringState;
import p139N8.StringsJVM;
import p191T0.PermissionsChecker;
import p191T0.ProtectionManager;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.ConnectionInfoExtensions;
import p426o0.ProcessInfoProvider;
import p436p.BatteryManager;
import p458r.BrowsersManager;
import p480t.ConnectionsManager;
import p488t7.InterfaceC10177a;
import p536y1.ConnectionIdFinderHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W0.a, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerEventsListener.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0088\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u0081\u00012\u00020\u0001:\u0001QBi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ1\u0010$\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020(2\u0006\u0010'\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010/\u001a\u00020(2\u0006\u0010'\u001a\u00020.H\u0016¢\u0006\u0004\b/\u00100J\u0019\u00102\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u000101H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u0002052\u0006\u0010'\u001a\u000204H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00109\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u000108H\u0016¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020(2\u0006\u0010'\u001a\u00020;H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020(2\u0006\u0010'\u001a\u00020>H\u0016¢\u0006\u0004\b?\u0010@J\u0019\u0010B\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bB\u0010CJ'\u0010H\u001a\u00020(2\u0006\u0010'\u001a\u00020;2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0002¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020(2\u0006\u0010'\u001a\u00020.2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bJ\u0010KJ!\u0010M\u001a\u00020F2\u0006\u0010\"\u001a\u00020!2\b\u0010L\u001a\u0004\u0018\u00010FH\u0002¢\u0006\u0004\bM\u0010NJ\u0017\u0010Q\u001a\u00020!2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bQ\u0010RJ#\u0010T\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!0S2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\bT\u0010UJ!\u0010V\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bV\u0010WJ!\u0010X\u001a\u00020!2\u0006\u0010\"\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bX\u0010WJ)\u0010Z\u001a\u00020#2\u0006\u0010Y\u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\bZ\u0010[J\u001f\u0010]\u001a\u0002052\u0006\u0010'\u001a\u0002042\u0006\u0010\\\u001a\u000205H\u0002¢\u0006\u0004\b]\u0010^J!\u0010b\u001a\u00020a2\u0006\u0010_\u001a\u00020#2\b\u0010`\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\bb\u0010cJ\u0017\u0010g\u001a\u00020f2\u0006\u0010e\u001a\u00020dH\u0002¢\u0006\u0004\bg\u0010hR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010iR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010jR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010kR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010lR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010mR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010nR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010oR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010pR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010qR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010rR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010sR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR \u0010y\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020D0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR \u0010{\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020+0v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010xR1\u0010\u0080\u0001\u001a\u001e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!0|j\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020!`}8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007f¨\u0006\u0082\u0001"}, m34209d2 = {"LW0/a;", "Lcom/adguard/corelibs/proxy/ProxyServerListener;", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lt/c;", "connectionsManager", "Lo0/a;", "processInfoProvider", "Lr/a;", "browsersManager", "LJ/l;", "httpsFilteringState", "LT0/f;", "permissionsChecker", "LG/n;", "filteringLogManager", "Lc1/n;", "statisticsManager", "LH/x;", "firewallManager", "Lp/a;", "batteryManager", "LT0/g;", "protectionManager", "Ly1/c;", "connectionIdFinderHolder", "<init>", "(Lcom/adguard/android/storage/RoutingMode;Lt/c;Lo0/a;Lr/a;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Lp/a;LT0/g;Ly1/c;)V", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "Ljava/net/InetSocketAddress;", "clientAddress", "serverLocalAddress", "", "sessionId", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "onNewConnection", "(Lcom/adguard/corelibs/network/Protocol;Ljava/net/InetSocketAddress;Ljava/net/InetSocketAddress;J)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "onConnectionClosed", "(Lcom/adguard/corelibs/proxy/ConnectionClosedEvent;)V", "Lcom/adguard/corelibs/proxy/BeforeRequestEvent;", "onBeforeRequest", "(Lcom/adguard/corelibs/proxy/BeforeRequestEvent;)V", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent;", "onRequestProcessed", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;)V", "Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;", "onBrowserApiRequest", "(Lcom/adguard/corelibs/proxy/BrowserApiRequestEvent;)V", "Lcom/adguard/corelibs/proxy/CertificateEvent;", "Lcom/adguard/corelibs/proxy/CertificateEvent$Action;", "onCertificate", "(Lcom/adguard/corelibs/proxy/CertificateEvent;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "onTlsInfo", "(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V", "Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;", "onHtmlElementRemoved", "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;)V", "Lcom/adguard/corelibs/proxy/CookieModifiedEvent;", "onCookieModified", "(Lcom/adguard/corelibs/proxy/CookieModifiedEvent;)V", "Lcom/adguard/corelibs/proxy/DnsMessageEvent;", "onDnsMessage", "(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V", "LW0/f;", "sessionInfo", "", "packageName", "j", "(Lcom/adguard/corelibs/proxy/HtmlElementRemovedEvent;LW0/f;Ljava/lang/String;)V", "k", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent;LW0/f;)V", "serverAddress", "c", "(JLjava/lang/String;)Ljava/lang/String;", "Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;", "appliedRules", "a", "(Lcom/adguard/corelibs/proxy/RequestProcessedEvent$AppliedRules;)J", "", DateTokenConverter.CONVERTER_KEY, "(J)Ljava/util/Map;", "g", "(JLjava/net/InetSocketAddress;)J", "h", "id", "e", "(JLjava/net/InetSocketAddress;Lcom/adguard/corelibs/network/Protocol;)Lcom/adguard/corelibs/proxy/ConnectionInfo;", "defaultAction", "f", "(Lcom/adguard/corelibs/proxy/CertificateEvent;Lcom/adguard/corelibs/proxy/CertificateEvent$Action;)Lcom/adguard/corelibs/proxy/CertificateEvent$Action;", "connectionInfo", "destination", "LW0/g;", "b", "(Lcom/adguard/corelibs/proxy/ConnectionInfo;Ljava/net/InetSocketAddress;)LW0/g;", "", "uid", "", IntegerTokenConverter.CONVERTER_KEY, "(I)Z", "Lcom/adguard/android/storage/RoutingMode;", "Lt/c;", "Lo0/a;", "Lr/a;", "LJ/l;", "LT0/f;", "LG/n;", "Lc1/n;", "LH/x;", "Lp/a;", "LT0/g;", "l", "Ly1/c;", "Ljava/util/concurrent/ConcurrentHashMap;", "m", "Ljava/util/concurrent/ConcurrentHashMap;", "sessions", "n", "beforeRequestEvents", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "o", "Ljava/util/HashMap;", "syntheticIdsWithStatisticsIds", "p", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyServerEventsListener implements ProxyServerListener {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f11321q = LoggerFactory.f756a.m1215b(Reflection.m34216b(ProxyServerEventsListener.class));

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

    /* JADX INFO: renamed from: W0.a$b */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11337a;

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
            f11337a = iArr;
        }
    }

    /* JADX INFO: renamed from: W0.a$c */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ BeforeRequestEvent f11338e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SessionInfo f11339i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(BeforeRequestEvent beforeRequestEvent, SessionInfo sessionInfo) {
            super(0);
            this.f11338e = beforeRequestEvent;
            this.f11339i = sessionInfo;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            BeforeRequestEvent beforeRequestEvent = this.f11338e;
            long j10 = beforeRequestEvent.requestId;
            long j11 = beforeRequestEvent.sessionId;
            long connectionId = this.f11339i.getConnectionId();
            BeforeRequestEvent beforeRequestEvent2 = this.f11338e;
            return "'Before request': requestId=" + j10 + " sessionId=" + j11 + " connectionId=" + connectionId + " url=" + beforeRequestEvent2.url + " host=" + beforeRequestEvent2.host;
        }
    }

    /* JADX INFO: renamed from: W0.a$d */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CertificateEvent f11340e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CertificateEvent.Action f11341i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CertificateEvent certificateEvent, CertificateEvent.Action action) {
            super(0);
            this.f11340e = certificateEvent;
            this.f11341i = action;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            CertificateEvent certificateEvent = this.f11340e;
            return "'On certificate': sessionId=" + certificateEvent.sessionId + " type=" + certificateEvent.type + " action=" + this.f11341i + " domain=" + certificateEvent.domain;
        }
    }

    /* JADX INFO: renamed from: W0.a$e */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SessionInfo f11342e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConnectionClosedEvent f11343i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SessionInfo sessionInfo, ConnectionClosedEvent connectionClosedEvent) {
            super(0);
            this.f11342e = sessionInfo;
            this.f11343i = connectionClosedEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            Protocol protocol = this.f11342e.getProtocol();
            long j10 = this.f11343i.f24964id;
            long connectionId = this.f11342e.getConnectionId();
            FilterAction filterAction = this.f11342e.getFilterAction();
            String strM28731a = ConnectionInfoExtensions.m28731a(this.f11342e.getConnectionInfo());
            ConnectionClosedEvent connectionClosedEvent = this.f11343i;
            return "'Connection closed': protocol=" + protocol + " sessionId=" + j10 + " connectionId=" + connectionId + " action=" + filterAction + " packageName=" + strM28731a + " sent=" + connectionClosedEvent.bytesSent + " received=" + connectionClosedEvent.bytesReceived + " requestsStarted=" + this.f11342e.getRequestsStarted() + " requestsProcessed=" + this.f11342e.getRequestsProcessed();
        }
    }

    /* JADX INFO: renamed from: W0.a$f */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f11344e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11345i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(long j10, long j11) {
            super(0);
            this.f11344e = j10;
            this.f11345i = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'Cookie modified': requestId=" + this.f11344e + " sessionId=" + this.f11345i;
        }
    }

    /* JADX INFO: renamed from: W0.a$g */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f11346e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11347i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(long j10, long j11) {
            super(0);
            this.f11346e = j10;
            this.f11347i = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'Cookie modified': requestId=" + this.f11346e + " sessionId=" + this.f11347i + ", the 'before request' event not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: W0.a$h */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f11348e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11349i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(long j10, long j11) {
            super(0);
            this.f11348e = j10;
            this.f11349i = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'Cookie modified': requestId=" + this.f11348e + " sessionId=" + this.f11349i + ", the session not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: W0.a$i */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class i extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsMessageEvent f11350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(DnsMessageEvent dnsMessageEvent) {
            super(0);
            this.f11350e = dnsMessageEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            DnsMessageEvent dnsMessageEvent = this.f11350e;
            long j10 = dnsMessageEvent.sessionId;
            short s10 = dnsMessageEvent.requestId;
            String string = Arrays.toString(dnsMessageEvent.message);
            Intrinsics3.m34266f(string, "toString(...)");
            return "'DnsMessage': sessionId=" + j10 + " requestId=" + ((int) s10) + " message=" + string;
        }
    }

    /* JADX INFO: renamed from: W0.a$j */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class j extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsMessageEvent f11351e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(DnsMessageEvent dnsMessageEvent) {
            super(0);
            this.f11351e = dnsMessageEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            DnsMessageEvent dnsMessageEvent = this.f11351e;
            long j10 = dnsMessageEvent.sessionId;
            short s10 = dnsMessageEvent.requestId;
            String string = Arrays.toString(dnsMessageEvent.message);
            Intrinsics3.m34266f(string, "toString(...)");
            return "'DnsMessage': sessionId=" + j10 + " requestId=" + ((int) s10) + " message=" + string + ", the message not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: W0.a$k */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsMessageEvent f11352e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(DnsMessageEvent dnsMessageEvent) {
            super(0);
            this.f11352e = dnsMessageEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            DnsMessageEvent dnsMessageEvent = this.f11352e;
            Long lValueOf = dnsMessageEvent != null ? Long.valueOf(dnsMessageEvent.sessionId) : null;
            DnsMessageEvent dnsMessageEvent2 = this.f11352e;
            Short shValueOf = dnsMessageEvent2 != null ? Short.valueOf(dnsMessageEvent2.requestId) : null;
            DnsMessageEvent dnsMessageEvent3 = this.f11352e;
            String string = Arrays.toString(dnsMessageEvent3 != null ? dnsMessageEvent3.message : null);
            Intrinsics3.m34266f(string, "toString(...)");
            return "'DnsMessage': sessionId=" + lValueOf + " requestId=" + shValueOf + " message=" + string + ", the session not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: W0.a$l */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class l extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f11353e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11354i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HtmlElementRemovedEvent f11355j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(long j10, long j11, HtmlElementRemovedEvent htmlElementRemovedEvent) {
            super(0);
            this.f11353e = j10;
            this.f11354i = j11;
            this.f11355j = htmlElementRemovedEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'HTML element removed': sessionId=" + this.f11353e + " requestId=" + this.f11354i + ", htmlElement=[" + this.f11355j.htmlElement + "]";
        }
    }

    /* JADX INFO: renamed from: W0.a$m */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f11356e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11357i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(long j10, long j11) {
            super(0);
            this.f11356e = j10;
            this.f11357i = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'HTML element removed': requestId=" + this.f11356e + " sessionId=" + this.f11357i + ", the 'before request' event not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: W0.a$n */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class n extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f11358e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11359i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(long j10, long j11) {
            super(0);
            this.f11358e = j10;
            this.f11359i = j11;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'HTML element removed': requestId=" + this.f11358e + " sessionId=" + this.f11359i + ", the session not found, do nothing";
        }
    }

    /* JADX INFO: renamed from: W0.a$o */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class o extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Protocol f11360e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ long f11361i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ long f11362j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ StrategiesForProxyServer f11363k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConnectionInfo f11364l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(Protocol protocol, long j10, long j11, StrategiesForProxyServer strategiesForProxyServer, ConnectionInfo connectionInfo) {
            super(0);
            this.f11360e = protocol;
            this.f11361i = j10;
            this.f11362j = j11;
            this.f11363k = strategiesForProxyServer;
            this.f11364l = connectionInfo;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'New connection': protocol=" + this.f11360e + " sessionId=" + this.f11361i + " connectionId=" + this.f11362j + " strategy=" + this.f11363k.getFilterAction() + " throughOutboundProxy=" + this.f11363k.getThroughOutboundProxy() + " reason=[" + this.f11363k.getReason() + "] destination=" + this.f11364l.getDstAddress() + " connectionInfo=" + ConnectionInfoExtensions.m28732b(this.f11364l);
        }
    }

    /* JADX INFO: renamed from: W0.a$p */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class p extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RequestProcessedEvent f11365e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(RequestProcessedEvent requestProcessedEvent) {
            super(0);
            this.f11365e = requestProcessedEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            RequestProcessedEvent requestProcessedEvent = this.f11365e;
            return "'Request processed': requestId=" + requestProcessedEvent.requestId + " sessionId=" + requestProcessedEvent.sessionId + " isOutboundProxyUsed=" + requestProcessedEvent.outboundProxyUsed + ", protocol=" + requestProcessedEvent.protocol + " statistics is 0, nothing to post, dest address is null & proto is not HTTP1";
        }
    }

    /* JADX INFO: renamed from: W0.a$q */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class q extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RequestProcessedEvent f11366e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SessionInfo f11367i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(RequestProcessedEvent requestProcessedEvent, SessionInfo sessionInfo) {
            super(0);
            this.f11366e = requestProcessedEvent;
            this.f11367i = sessionInfo;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            RequestProcessedEvent requestProcessedEvent = this.f11366e;
            return "'Request processed': requestId=" + requestProcessedEvent.requestId + " sessionId=" + requestProcessedEvent.sessionId + " isOutboundProxyUsed=" + requestProcessedEvent.outboundProxyUsed + " connectionId=" + this.f11367i.getConnectionId() + " ";
        }
    }

    /* JADX INFO: renamed from: W0.a$r */
    /* JADX INFO: compiled from: ProxyServerEventsListener.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class r extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TlsInfoEvent f11368e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(TlsInfoEvent tlsInfoEvent) {
            super(0);
            this.f11368e = tlsInfoEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            TlsInfoEvent tlsInfoEvent = this.f11368e;
            return "'Tls Info': sessionId=" + (tlsInfoEvent != null ? Long.valueOf(tlsInfoEvent.sessionId) : null) + ", the session not found, do nothing";
        }
    }

    public ProxyServerEventsListener(RoutingMode routingMode, ConnectionsManager connectionsManager, ProcessInfoProvider processInfoProvider, BrowsersManager browsersManager, HttpsFilteringState httpsFilteringState, PermissionsChecker permissionsChecker, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, FirewallManager firewallManager, BatteryManager batteryManager, ProtectionManager protectionManager, ConnectionIdFinderHolder connectionIdFinderHolder) {
        Intrinsics3.m34267g(routingMode, "routingMode");
        Intrinsics3.m34267g(connectionsManager, "connectionsManager");
        Intrinsics3.m34267g(processInfoProvider, "processInfoProvider");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(permissionsChecker, "permissionsChecker");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(batteryManager, "batteryManager");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(connectionIdFinderHolder, "connectionIdFinderHolder");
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
    public final long m12803a(RequestProcessedEvent.AppliedRules appliedRules) {
        NativeFilterRule nativeFilterRule = appliedRules.url;
        long j10 = (nativeFilterRule == null || nativeFilterRule.isWhitelist) ? 0L : 1L;
        NativeFilterRule[] nativeFilterRuleArr = appliedRules.csp;
        long length = j10 + ((long) (nativeFilterRuleArr != null ? nativeFilterRuleArr.length : 0));
        NativeFilterRule[] nativeFilterRuleArr2 = appliedRules.replace;
        return length + ((long) (nativeFilterRuleArr2 != null ? nativeFilterRuleArr2.length : 0));
    }

    /* JADX INFO: renamed from: b */
    public final StrategiesForProxyServer m12804b(ConnectionInfo connectionInfo, InetSocketAddress destination) {
        if (destination == null && this.routingMode != RoutingMode.ManualProxy) {
            return StrategiesForProxyServer.b.f11402d;
        }
        AbstractC0687A abstractC0687AMo4109Z6 = this.firewallManager.mo4109Z6(connectionInfo.getUid());
        if (abstractC0687AMo4109Z6 instanceof AbstractC0712w) {
            return new StrategiesForProxyServer.c(connectionInfo.getUid(), (AbstractC0712w) abstractC0687AMo4109Z6);
        }
        boolean zM11220d = this.permissionsChecker.m11220d(connectionInfo.getUid());
        if (this.permissionsChecker.m11219c(connectionInfo.getUid())) {
            return new StrategiesForProxyServer.g(zM11220d);
        }
        if (this.permissionsChecker.m11217a(connectionInfo.getUid(), ConnectionInfoExtensions.m28731a(connectionInfo))) {
            return new StrategiesForProxyServer.a(zM11220d);
        }
        if (m12811i(connectionInfo.getUid())) {
            return !this.connectionsManager.m38003n(2) ? StrategiesForProxyServer.f.f11405d : new StrategiesForProxyServer.e(zM11220d);
        }
        return new StrategiesForProxyServer.d(zM11220d);
    }

    /* JADX INFO: renamed from: c */
    public final String m12805c(long sessionId, String serverAddress) {
        return sessionId + "_" + serverAddress;
    }

    /* JADX INFO: renamed from: d */
    public final Map<String, Long> m12806d(long sessionId) {
        HashMap<String, Long> map = this.syntheticIdsWithStatisticsIds;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Long> entry : map.entrySet()) {
            if (StringsJVM.m8988K(entry.getKey(), sessionId + "_", false, 2, null)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: e */
    public final ConnectionInfo m12807e(long id, InetSocketAddress clientAddress, Protocol protocol) {
        ConnectionInfo connectionInfoM38001l;
        int i10 = b.f11337a[this.routingMode.ordinal()];
        if (i10 == 1) {
            connectionInfoM38001l = this.connectionsManager.m38001l(id);
        } else if (i10 == 2) {
            connectionInfoM38001l = ConnectionsManager.m37990h(this.connectionsManager, clientAddress, null, protocol, false, 8, null);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            connectionInfoM38001l = this.connectionsManager.m37997g(clientAddress, null, protocol, true);
        }
        return connectionInfoM38001l == null ? this.connectionsManager.m37992b(clientAddress, null) : connectionInfoM38001l;
    }

    /* JADX INFO: renamed from: f */
    public final CertificateEvent.Action m12808f(CertificateEvent event, CertificateEvent.Action defaultAction) {
        ConnectionInfo connectionInfo;
        SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
        String appName = (sessionInfo == null || (connectionInfo = sessionInfo.getConnectionInfo()) == null) ? null : connectionInfo.getAppName();
        if (appName != null) {
            return (event.type == CertificateEvent.Type.UNKNOWN_CA && this.browsersManager.m37695a(appName)) ? CertificateEvent.Action.IGNORE : defaultAction;
        }
        f11321q.mo1130n("Can't find a session with id " + event.sessionId + ", returning the default action");
        return defaultAction;
    }

    /* JADX INFO: renamed from: g */
    public final long m12809g(long sessionId, InetSocketAddress clientAddress) {
        if (this.routingMode != RoutingMode.LocalVpn) {
            return sessionId;
        }
        Function1<InetSocketAddress, Long> function1M40280a = this.connectionIdFinderHolder.m40280a();
        long jLongValue = function1M40280a != null ? function1M40280a.invoke(clientAddress).longValue() : 0L;
        if (jLongValue != 0) {
            return jLongValue;
        }
        f11321q.mo1130n("Cannot resolve TCP connection ID for session " + sessionId + " in the VPN mode, using the session ID instead");
        return sessionId;
    }

    /* JADX INFO: renamed from: h */
    public final long m12810h(long sessionId, InetSocketAddress clientAddress) {
        if (this.routingMode != RoutingMode.LocalVpn) {
            return sessionId;
        }
        Function1<InetSocketAddress, Long> function1M40281b = this.connectionIdFinderHolder.m40281b();
        long jLongValue = function1M40281b != null ? function1M40281b.invoke(clientAddress).longValue() : 0L;
        if (jLongValue != 0) {
            return jLongValue;
        }
        f11321q.mo1130n("Cannot resolve UDP connection ID for session " + sessionId + " in the VPN mode, using the session ID instead");
        return sessionId;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m12811i(int uid) {
        HttpsFilteringState httpsFilteringState = this.httpsFilteringState;
        if (httpsFilteringState == null || !httpsFilteringState.m6684e()) {
            return false;
        }
        return this.permissionsChecker.m11218b(uid);
    }

    /* JADX INFO: renamed from: j */
    public final void m12812j(HtmlElementRemovedEvent event, SessionInfo sessionInfo, String packageName) {
        NativeFilterRule nativeFilterRule = event.filterRule;
        if (nativeFilterRule == null || nativeFilterRule.isWhitelist) {
            return;
        }
        synchronized (this.syntheticIdsWithStatisticsIds) {
            try {
                String strM12805c = m12805c(sessionInfo.getSessionId(), null);
                Long l10 = this.syntheticIdsWithStatisticsIds.get(strM12805c);
                if (l10 == null) {
                    this.syntheticIdsWithStatisticsIds.put(strM12805c, Long.valueOf(this.statisticsManager.m16146a0(packageName, null, (24 & 4) != 0 ? 0L : 1L, (24 & 8) != 0 ? 0L : 0L, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : 0L, (24 & 64) != 0 ? 0L : 0L)));
                } else {
                    this.statisticsManager.m16150f0(l10.longValue(), null, (SyslogConstants.LOG_CLOCK & 4) != 0 ? 0L : 1L, (SyslogConstants.LOG_CLOCK & 8) != 0 ? 0L : 0L, (SyslogConstants.LOG_CLOCK & 16) != 0 ? 1L : 0L, (SyslogConstants.LOG_CLOCK & 32) != 0 ? 0L : 0L, (SyslogConstants.LOG_CLOCK & 64) != 0 ? 0L : 0L);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12813k(RequestProcessedEvent event, SessionInfo sessionInfo) {
        RequestProcessedEvent.AppliedRules appliedRules = event.appliedRules;
        Intrinsics3.m34266f(appliedRules, "appliedRules");
        long jM12803a = m12803a(appliedRules);
        long j10 = event.safebrowsingHit ? 1L : 0L;
        String str = event.host;
        String strM12805c = m12805c(sessionInfo.getSessionId(), str);
        synchronized (this.syntheticIdsWithStatisticsIds) {
            try {
                Long l10 = this.syntheticIdsWithStatisticsIds.get(strM12805c);
                if (l10 == null) {
                    this.syntheticIdsWithStatisticsIds.put(strM12805c, Long.valueOf(this.statisticsManager.m16146a0(ConnectionInfoExtensions.m28731a(sessionInfo.getConnectionInfo()), str, (24 & 4) != 0 ? 0L : jM12803a, (24 & 8) != 0 ? 0L : j10, (24 & 16) != 0 ? 1L : 0L, (24 & 32) != 0 ? 0L : event.bytesSent, (24 & 64) != 0 ? 0L : event.bytesReceived)));
                } else {
                    this.statisticsManager.m16150f0(l10.longValue(), str, jM12803a, j10, 1L, event.bytesSent, event.bytesReceived);
                }
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onBeforeRequest(BeforeRequestEvent event) {
        Intrinsics3.m34267g(event, "event");
        Logger2 logger2 = f11321q;
        try {
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
            if (sessionInfo != null) {
                Intrinsics3.m34264d(sessionInfo);
                this.beforeRequestEvents.put(Long.valueOf(event.requestId), event);
                sessionInfo.m12842o(sessionInfo.getRequestsStarted() + 1);
                logger2.mo1123d(new c(event, sessionInfo));
                return;
            }
            logger2.mo1130n("'Before request': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", can't find a session, do nothing");
        } catch (Throwable th) {
            logger2.error("'Before request': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onBrowserApiRequest(BrowserApiRequestEvent event) {
        if (event != null) {
            this.batteryManager.m37125s(event);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public CertificateEvent.Action onCertificate(CertificateEvent event) {
        Intrinsics3.m34267g(event, "event");
        CertificateEvent.Action action = CertificateEvent.Action.ADD_EXCEPTION;
        Logger2 logger2 = f11321q;
        try {
            CertificateEvent.Action actionM12808f = m12808f(event, action);
            logger2.mo1123d(new d(event, actionM12808f));
            return actionM12808f;
        } catch (Throwable th) {
            logger2.error("'On certificate': sessionId=" + event.sessionId + ", unexpected exception", th);
            return action;
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onConnectionClosed(ConnectionClosedEvent event) {
        Intrinsics3.m34267g(event, "event");
        Logger2 logger2 = f11321q;
        try {
            SessionInfo sessionInfoRemove = this.sessions.remove(Long.valueOf(event.f24964id));
            if (sessionInfoRemove == null) {
                logger2.mo1130n("'Connection closed': sessionId=" + event.f24964id + ", can't find a session, do nothing");
                return;
            }
            Intrinsics3.m34264d(sessionInfoRemove);
            this.connectionsManager.m37995e(2);
            synchronized (this.syntheticIdsWithStatisticsIds) {
                try {
                    Map<String, Long> mapM12806d = m12806d(event.f24964id);
                    this.statisticsManager.m16132M(mapM12806d.values());
                    Iterator<T> it = mapM12806d.keySet().iterator();
                    while (it.hasNext()) {
                        this.syntheticIdsWithStatisticsIds.remove((String) it.next());
                    }
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            f11321q.mo1123d(new e(sessionInfoRemove, event));
        } catch (Throwable th2) {
            logger2.error("'Connection closed': sessionId=" + event.f24964id + ", unexpected exception", th2);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onCookieModified(CookieModifiedEvent event) {
        Intrinsics3.m34267g(event, "event");
        Logger2 logger2 = f11321q;
        try {
            long j10 = event.requestId;
            long j11 = event.sessionId;
            BeforeRequestEvent beforeRequestEvent = this.beforeRequestEvents.get(Long.valueOf(j10));
            if (beforeRequestEvent == null) {
                logger2.mo1128k(new g(j10, j11));
                return;
            }
            Intrinsics3.m34264d(beforeRequestEvent);
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(j11));
            if (sessionInfo == null) {
                logger2.mo1128k(new h(j10, j11));
                return;
            }
            Intrinsics3.m34264d(sessionInfo);
            this.filteringLogManager.m3587Wb(event, beforeRequestEvent, ConnectionInfoExtensions.m28731a(sessionInfo.getConnectionInfo()));
            logger2.mo1123d(new f(j10, j11));
        } catch (Throwable th) {
            logger2.error("'Cookie modified': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onDnsMessage(DnsMessageEvent event) {
        Logger2 logger2 = f11321q;
        try {
            if (event == null) {
                logger2.mo1128k(new k(event));
                return;
            }
            long j10 = event.sessionId;
            byte[] bArr = event.message;
            if (bArr == null) {
                logger2.mo1128k(new j(event));
                return;
            }
            Intrinsics3.m34264d(bArr);
            this.protectionManager.m11333v0(j10, event.requestId, bArr);
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(j10));
            if (sessionInfo != null) {
                sessionInfo.m12840m(event);
            }
            logger2.mo1123d(new i(event));
        } catch (Throwable th) {
            Short shValueOf = event != null ? Short.valueOf(event.requestId) : null;
            Long lValueOf = event != null ? Long.valueOf(event.sessionId) : null;
            String string = Arrays.toString(event != null ? event.message : null);
            Intrinsics3.m34266f(string, "toString(...)");
            logger2.error("'DnsMessage': requestId=" + shValueOf + " sessionId=" + lValueOf + " message=" + string + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onHtmlElementRemoved(HtmlElementRemovedEvent event) {
        Intrinsics3.m34267g(event, "event");
        Logger2 logger2 = f11321q;
        try {
            long j10 = event.requestId;
            long j11 = event.sessionId;
            BeforeRequestEvent beforeRequestEvent = this.beforeRequestEvents.get(Long.valueOf(j10));
            if (beforeRequestEvent == null) {
                logger2.mo1128k(new m(j10, j11));
                return;
            }
            Intrinsics3.m34264d(beforeRequestEvent);
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(j11));
            if (sessionInfo == null) {
                logger2.mo1128k(new n(j10, j11));
                return;
            }
            Intrinsics3.m34264d(sessionInfo);
            String strM28731a = ConnectionInfoExtensions.m28731a(sessionInfo.getConnectionInfo());
            m12812j(event, sessionInfo, strM28731a);
            if (event.htmlElement != null) {
                this.filteringLogManager.m3590Zb(event, beforeRequestEvent, strM28731a);
            }
            logger2.mo1123d(new l(j11, j10, event));
        } catch (Throwable th) {
            logger2.error("'HTML element removed': requestId=" + event.requestId + " sessionId=" + event.sessionId + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public ConnectionInfo onNewConnection(Protocol protocol, InetSocketAddress clientAddress, InetSocketAddress serverLocalAddress, long sessionId) {
        Intrinsics3.m34267g(protocol, "protocol");
        Intrinsics3.m34267g(serverLocalAddress, "serverLocalAddress");
        Logger2 logger2 = f11321q;
        try {
            long jM12809g = protocol == Protocol.TCP ? m12809g(sessionId, clientAddress) : m12810h(sessionId, clientAddress);
            ConnectionInfo connectionInfoM12807e = m12807e(jM12809g, clientAddress, protocol);
            StrategiesForProxyServer strategiesForProxyServerM12804b = m12804b(connectionInfoM12807e, connectionInfoM12807e.getDstAddress());
            connectionInfoM12807e.setFilterAction(strategiesForProxyServerM12804b.getFilterAction());
            connectionInfoM12807e.setForceDirectConnection(!strategiesForProxyServerM12804b.getThroughOutboundProxy());
            this.sessions.put(Long.valueOf(sessionId), new SessionInfo(protocol, sessionId, jM12809g, connectionInfoM12807e, strategiesForProxyServerM12804b.getFilterAction()));
            logger2.mo1123d(new o(protocol, sessionId, jM12809g, strategiesForProxyServerM12804b, connectionInfoM12807e));
            return connectionInfoM12807e;
        } catch (Throwable th) {
            logger2.error("'New connection': sessionId=" + sessionId + ", unexpected exception", th);
            return this.connectionsManager.m37992b(clientAddress, null);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onRequestProcessed(RequestProcessedEvent event) {
        Intrinsics3.m34267g(event, "event");
        Logger2 logger2 = f11321q;
        try {
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
            if (sessionInfo == null) {
                logger2.mo1130n("'Request processed': requestId=" + event.requestId + " sessionId=" + event.sessionId + " isOutboundProxyUsed=" + event.outboundProxyUsed + ", can't find a session, do nothing");
                return;
            }
            Intrinsics3.m34264d(sessionInfo);
            if (event.remoteAddress == null && event.protocol != Protocol.HTTP1) {
                logger2.mo1128k(new p(event));
                return;
            }
            SessionInfo sessionInfo2 = this.sessions.get(Long.valueOf(event.sessionId));
            TlsInfoEvent tlsInfoEvent = sessionInfo2 != null ? sessionInfo2.getTlsInfoEvent() : null;
            sessionInfo.m12841n(sessionInfo.getRequestsProcessed() + 1);
            sessionInfo.m12839l(sessionInfo.getBytesSent() + event.bytesSent);
            sessionInfo.m12838k(sessionInfo.getBytesReceived() + event.bytesReceived);
            m12813k(event, sessionInfo);
            this.filteringLogManager.m3592cc(event, tlsInfoEvent);
            if (this.beforeRequestEvents.remove(Long.valueOf(event.requestId)) == null) {
                logger2.mo1130n("'Request processed': requestId=" + event.requestId + ", the 'before request' event not found, nothing to remove");
            }
            logger2.mo1123d(new q(event, sessionInfo));
        } catch (Throwable th) {
            logger2.error("'Request processed': requestId=" + event.requestId + " sessionId=" + event.sessionId + " isOutboundProxyUsed=" + event.outboundProxyUsed + ", unexpected exception", th);
        }
    }

    @Override // com.adguard.corelibs.proxy.ProxyServerListener
    public void onTlsInfo(TlsInfoEvent event) {
        Logger2 logger2 = f11321q;
        try {
            if (event == null) {
                logger2.mo1128k(new r(event));
                return;
            }
            SessionInfo sessionInfo = this.sessions.get(Long.valueOf(event.sessionId));
            if (sessionInfo != null) {
                sessionInfo.m12843p(event);
            }
            logger2.debug("'Tls Info': sessionId=" + event.sessionId);
        } catch (Throwable th) {
            logger2.error("'Tls Info': sessionId=" + (event != null ? Long.valueOf(event.sessionId) : null) + ", unexpected exception", th);
        }
    }
}
