package p221W0;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.RoutingMode;
import com.adguard.corelibs.CoreLibs;
import com.adguard.corelibs.proxy.ProxyFilter;
import com.adguard.corelibs.proxy.ProxyServer;
import com.adguard.corelibs.proxy.ProxyServerConfig;
import com.adguard.corelibs.proxy.ProxyServerListener;
import com.adguard.corelibs.proxy.ProxyServerProperties;
import com.adguard.filter.NativeNetworkFilter;
import java.io.Closeable;
import java.net.InetSocketAddress;
import java.util.concurrent.ExecutorService;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p060G.FilteringLogManager;
import p070H.FirewallManager;
import p086I5.Scp343;
import p086I5.ShellResult;
import p090J.HttpsFilteringState;
import p139N8.StringNumberConversions;
import p191T0.PermissionsChecker;
import p191T0.ProtectionManager;
import p231X0.FileDescriptorProtector;
import p288c1.StatisticsManager;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.ProxyServerStartStatusExtensions;
import p361i1.IPv6RoutingStrategy;
import p361i1.RoutingManager;
import p407m3.JavaExecutorServiceView2;
import p407m3.Threading;
import p426o0.ProcessInfoProvider;
import p436p.BatteryManager;
import p458r.BrowsersManager;
import p480t.ConnectionsManager;
import p488t7.InterfaceC10177a;
import p528x3.CloseableExtensions;
import p536y1.ConnectionIdFinderHolder;
import p536y1.VpnSocketProtectorHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W0.c, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 Y2\u00020\u0001:\u0002Z[B\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J%\u00109\u001a\u0002002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b;\u0010,J7\u0010@\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010S\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010TR\u0013\u0010X\u001a\u0004\u0018\u00010U8F¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006\\"}, m34209d2 = {"LW0/c;", "Ljava/io/Closeable;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Li1/g;", "ipv6RoutingStrategy", "Lt/c;", "connectionsManager", "Lo0/a;", "processInfoProvider", "Lr/a;", "browsersManager", "Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "proxyServerConfiguration", "LJ/l;", "httpsFilteringState", "LT0/f;", "permissionsChecker", "LG/n;", "filteringLogManager", "Lc1/n;", "statisticsManager", "LH/x;", "firewallManager", "Li1/h;", "routingManager", "Lp/a;", "batteryManager", "LT0/g;", "protectionManager", "Ly1/l;", "socketProtectorHolder", "Ly1/c;", "connectionIdFinderHolder", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lcom/adguard/android/storage/RoutingMode;Li1/g;Lt/c;Lo0/a;Lr/a;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LJ/l;LT0/f;LG/n;Lc1/n;LH/x;Li1/h;Lp/a;LT0/g;Ly1/l;Ly1/c;Lm3/N;)V", "Ljava/net/InetSocketAddress;", "addressToStart", "", "N", "(Ljava/net/InetSocketAddress;)Z", "Lcom/adguard/filter/NativeNetworkFilter;", "n", "()Lcom/adguard/filter/NativeNetworkFilter;", "Le7/E;", "close", "()V", "", "sessionId", "", "requestId", "", "message", "K", "(JS[B)V", "R", "iPv6RoutingStrategy", "LW0/a;", "eventsListener", "Lcom/adguard/corelibs/proxy/ProxyServer;", "p", "(Lcom/adguard/android/storage/RoutingMode;Li1/g;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LW0/a;Li1/h;)Lcom/adguard/corelibs/proxy/ProxyServer;", "e", "Landroid/content/Context;", IntegerTokenConverter.CONVERTER_KEY, "Ly1/l;", "j", "Lcom/adguard/corelibs/proxy/ProxyServer;", "proxyServer", "", "k", "Ljava/lang/Object;", "sync", "l", "Z", "started", "Ljava/util/concurrent/ExecutorService;", "m", "Ljava/util/concurrent/ExecutorService;", "eventsSingleThread", "LW0/a;", "", "D", "()Ljava/lang/Integer;", "listenPort", "o", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyServerWrapper implements Closeable {

    /* JADX INFO: renamed from: p */
    public static final int f11371p = Math.max(2, Runtime.getRuntime().availableProcessors() / 2);

    /* JADX INFO: renamed from: q */
    public static final Logger2 f11372q = LoggerFactory.f756a.m1215b(Reflection.m34216b(ProxyServerWrapper.class));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final VpnSocketProtectorHolder socketProtectorHolder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ProxyServer proxyServer;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean started;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ExecutorService eventsSingleThread;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ProxyServerEventsListener eventsListener;

    /* JADX INFO: renamed from: W0.c$b */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m34209d2 = {"LW0/c$b;", "Lcom/adguard/corelibs/proxy/ProxyServer;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "workersNum", "Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "proxyServerConfig", "Lcom/adguard/corelibs/proxy/ProxyServerListener;", "listener", "Ljava/util/concurrent/ExecutorService;", "listenerExecutor", "LX0/a;", "socketProtector", "Lkotlin/Function1;", "Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "Le7/E;", "processStartStatus", "<init>", "(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LX0/a;Lkotlin/jvm/functions/Function1;)V", "", "listenAddr", "listenPort", "start", "([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "fd", "", "protectSocket", "(I)Z", "serverFd", "prepareServerFd", "e", "LX0/a;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends ProxyServer {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final FileDescriptorProtector socketProtector;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Function1<ProxyServer.StartStatus, Unit> processStartStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Context context, int i10, ProxyServerConfig proxyServerConfig, ProxyServerListener listener, ExecutorService listenerExecutor, FileDescriptorProtector socketProtector, Function1<? super ProxyServer.StartStatus, Unit> processStartStatus) {
            super(context, i10, proxyServerConfig, listener, listenerExecutor);
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(proxyServerConfig, "proxyServerConfig");
            Intrinsics3.m34267g(listener, "listener");
            Intrinsics3.m34267g(listenerExecutor, "listenerExecutor");
            Intrinsics3.m34267g(socketProtector, "socketProtector");
            Intrinsics3.m34267g(processStartStatus, "processStartStatus");
            this.socketProtector = socketProtector;
            this.processStartStatus = processStartStatus;
        }

        @Override // com.adguard.corelibs.proxy.ProxyServer
        public boolean prepareServerFd(int serverFd) {
            return this.socketProtector.mo13396b(serverFd);
        }

        @Override // com.adguard.corelibs.proxy.ProxyServer
        public boolean protectSocket(int fd) {
            return this.socketProtector.mo13395a(fd);
        }

        @Override // com.adguard.corelibs.proxy.ProxyServer
        public ProxyServer.StartStatus start(byte[] listenAddr, int listenPort) {
            ProxyServer.StartStatus startStatusStart = super.start(listenAddr, listenPort);
            Function1<ProxyServer.StartStatus, Unit> function1 = this.processStartStatus;
            Intrinsics3.m34264d(startStatusStart);
            function1.invoke(startStatusStart);
            return startStatusStart;
        }
    }

    /* JADX INFO: renamed from: W0.c$c */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11382a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f11383b;

        static {
            int[] iArr = new int[ProxyServer.StartStatus.values().length];
            try {
                iArr[ProxyServer.StartStatus.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProxyServer.StartStatus.INVALID_CA_CERT_OR_KEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProxyServer.StartStatus.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11382a = iArr;
            int[] iArr2 = new int[RoutingMode.values().length];
            try {
                iArr2[RoutingMode.LocalVpn.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RoutingMode.ManualProxy.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[RoutingMode.AutoProxy.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f11383b = iArr2;
        }
    }

    /* JADX INFO: renamed from: W0.c$d */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "startStatus", "Le7/E;", "b", "(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<ProxyServer.StartStatus, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RoutingMode f11384e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IPv6RoutingStrategy f11385i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref2 f11386j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RoutingMode routingMode, IPv6RoutingStrategy iPv6RoutingStrategy, Ref2 ref2) {
            super(1);
            this.f11384e = routingMode;
            this.f11385i = iPv6RoutingStrategy;
            this.f11386j = ref2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m12824c(String it) {
            Intrinsics3.m34267g(it, "it");
            ProxyServerWrapper.f11372q.debug("Enabling SELinux result is " + it);
        }

        /* JADX INFO: renamed from: b */
        public final void m12825b(ProxyServer.StartStatus startStatus) {
            Intrinsics3.m34267g(startStatus, "startStatus");
            if (this.f11384e == RoutingMode.AutoProxy && this.f11385i == IPv6RoutingStrategy.RouteUsingTransparentProxy) {
                ProxyServerWrapper.f11372q.debug("Restoring SELinux after transparent proxy start. Start status is '" + startStatus + "'");
                Logger2 logger2 = ProxyServerWrapper.f11372q;
                Ref2 ref2 = this.f11386j;
                try {
                    Scp343.f5406a.m6355d(new String[]{"echo " + ref2.f36705e + " > /sys/fs/selinux/enforce"}, new ShellResult.c() { // from class: W0.d
                        @Override // p086I5.ShellResult.c
                        /* JADX INFO: renamed from: a */
                        public final void mo6365a(String str) {
                            ProxyServerWrapper.d.m12824c(str);
                        }
                    });
                } catch (Throwable th) {
                    logger2.error("Failed to restore SELinux 'enforced' state", th);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProxyServer.StartStatus startStatus) {
            m12825b(startStatus);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: W0.c$e */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f11387e = new e();

        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public static final void m12827b(String it) {
            Intrinsics3.m34267g(it, "it");
            ProxyServerWrapper.f11372q.debug("Disabling SELinux result is " + it);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerWrapper.f11372q.debug("Disabling SELinux");
            Logger2 logger2 = ProxyServerWrapper.f11372q;
            try {
                Scp343.f5406a.m6355d(new String[]{"echo 0 > /sys/fs/selinux/enforce"}, new ShellResult.c() { // from class: W0.e
                    @Override // p086I5.ShellResult.c
                    /* JADX INFO: renamed from: a */
                    public final void mo6365a(String str) {
                        ProxyServerWrapper.e.m12827b(str);
                    }
                });
            } catch (Throwable th) {
                logger2.error("Failed to disable SELinux 'enforced' state", th);
            }
        }
    }

    public ProxyServerWrapper(Context context, RoutingMode routingMode, IPv6RoutingStrategy ipv6RoutingStrategy, ConnectionsManager connectionsManager, ProcessInfoProvider processInfoProvider, BrowsersManager browsersManager, ProxyServerConfig proxyServerConfiguration, HttpsFilteringState httpsFilteringState, PermissionsChecker permissionsChecker, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, FirewallManager firewallManager, RoutingManager routingManager, BatteryManager batteryManager, ProtectionManager protectionManager, VpnSocketProtectorHolder socketProtectorHolder, ConnectionIdFinderHolder connectionIdFinderHolder, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(routingMode, "routingMode");
        Intrinsics3.m34267g(ipv6RoutingStrategy, "ipv6RoutingStrategy");
        Intrinsics3.m34267g(connectionsManager, "connectionsManager");
        Intrinsics3.m34267g(processInfoProvider, "processInfoProvider");
        Intrinsics3.m34267g(browsersManager, "browsersManager");
        Intrinsics3.m34267g(proxyServerConfiguration, "proxyServerConfiguration");
        Intrinsics3.m34267g(permissionsChecker, "permissionsChecker");
        Intrinsics3.m34267g(filteringLogManager, "filteringLogManager");
        Intrinsics3.m34267g(statisticsManager, "statisticsManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(routingManager, "routingManager");
        Intrinsics3.m34267g(batteryManager, "batteryManager");
        Intrinsics3.m34267g(protectionManager, "protectionManager");
        Intrinsics3.m34267g(socketProtectorHolder, "socketProtectorHolder");
        Intrinsics3.m34267g(connectionIdFinderHolder, "connectionIdFinderHolder");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.socketProtectorHolder = socketProtectorHolder;
        this.sync = new Object();
        this.eventsSingleThread = JavaExecutorServiceView2.m35063a(threading.mo34954b("proxy-server"));
        ProxyServerEventsListener proxyServerEventsListener = new ProxyServerEventsListener(routingMode, connectionsManager, processInfoProvider, browsersManager, httpsFilteringState, permissionsChecker, filteringLogManager, statisticsManager, firewallManager, batteryManager, protectionManager, connectionIdFinderHolder);
        this.proxyServer = m12822p(routingMode, ipv6RoutingStrategy, proxyServerConfiguration, proxyServerEventsListener, routingManager);
        this.eventsListener = proxyServerEventsListener;
    }

    /* JADX INFO: renamed from: v */
    public static final void m12816v(Ref2 seLinuxEnforced, String it) {
        Intrinsics3.m34267g(seLinuxEnforced, "$seLinuxEnforced");
        Intrinsics3.m34267g(it, "it");
        Integer numM8974m = StringNumberConversions.m8974m(it);
        int iIntValue = numM8974m != null ? numM8974m.intValue() : 0;
        seLinuxEnforced.f36705e = iIntValue;
        f11372q.debug("SELinux is " + (iIntValue == 1 ? "enforced" : "not enforced"));
    }

    /* JADX INFO: renamed from: D */
    public final Integer m12817D() {
        ProxyServerProperties runtimeProperties;
        ProxyServer proxyServer = this.proxyServer;
        if (proxyServer == null || (runtimeProperties = proxyServer.getRuntimeProperties()) == null) {
            return null;
        }
        return Integer.valueOf(runtimeProperties.getProxyListenPort());
    }

    /* JADX INFO: renamed from: K */
    public final void m12818K(long sessionId, short requestId, byte[] message) {
        Intrinsics3.m34267g(message, "message");
        Logger2 logger2 = f11372q;
        try {
            ProxyServer proxyServer = this.proxyServer;
            if (proxyServer != null) {
                proxyServer.handleDnsMessage(sessionId, requestId, message);
            }
        } catch (Throwable th) {
            logger2.error("Failed to handle DNS message", th);
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m12819N(InetSocketAddress addressToStart) {
        boolean zM12820R;
        Intrinsics3.m34267g(addressToStart, "addressToStart");
        synchronized (this.sync) {
            zM12820R = m12820R(addressToStart);
            this.started = zM12820R;
        }
        return zM12820R;
    }

    /* JADX INFO: renamed from: R */
    public final boolean m12820R(InetSocketAddress addressToStart) {
        String strM28750a;
        Logger2 logger2 = f11372q;
        logger2.info("Request 'start a proxy server' received");
        ProxyServer proxyServer = this.proxyServer;
        if (proxyServer == null) {
            logger2.info("Can't start proxy server, it has not been created");
            return false;
        }
        try {
            ProxyServer.StartStatus startStatusStart = proxyServer.start(addressToStart.getAddress().getAddress(), addressToStart.getPort());
            if (startStatusStart == null || (strM28750a = ProxyServerStartStatusExtensions.m28750a(startStatusStart)) == null) {
                strM28750a = "Unknown";
            }
            logger2.info("The proxy server start status: " + strM28750a);
            int i10 = startStatusStart == null ? -1 : c.f11382a[startStatusStart.ordinal()];
            if (i10 == -1 || i10 == 2 || i10 == 3) {
                return false;
            }
            CoreLibs.refreshNetworkParams(this.context);
            logger2.info("Proxy server is started successfully");
            return true;
        } catch (Exception e10) {
            f11372q.error("The error occurred while starting a proxy server on the " + addressToStart + " address", e10);
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.sync) {
            this.started = false;
            Logger2 logger2 = f11372q;
            logger2.info("Request 'close a proxy server' received");
            try {
                ProxyServer proxyServer = this.proxyServer;
                if (proxyServer != null) {
                    CloseableExtensions.m39813a(proxyServer);
                }
                this.proxyServer = null;
                this.eventsListener = null;
                this.eventsSingleThread.shutdown();
                logger2.info("Proxy server is stopped successfully");
                Unit unit = Unit.f31232a;
            } catch (Throwable th) {
                this.proxyServer = null;
                this.eventsListener = null;
                this.eventsSingleThread.shutdown();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final NativeNetworkFilter m12821n() {
        NativeNetworkFilter nativeNetworkFilterCloneNetworkFilter;
        Throwable th;
        Throwable th2;
        synchronized (this.sync) {
            try {
                if (!this.started) {
                    throw new IllegalStateException("Proxy server is not running".toString());
                }
                try {
                    ProxyServer proxyServer = this.proxyServer;
                    if (proxyServer == null) {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                    try {
                        ProxyFilter proxyFilterOpenProxyFilter = proxyServer.openProxyFilter();
                        try {
                            nativeNetworkFilterCloneNetworkFilter = proxyFilterOpenProxyFilter.cloneNetworkFilter();
                            try {
                                Unit unit = Unit.f31232a;
                                p455q7.Closeable.m37581a(proxyFilterOpenProxyFilter, null);
                                if (nativeNetworkFilterCloneNetworkFilter == null) {
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    p455q7.Closeable.m37581a(proxyFilterOpenProxyFilter, th2);
                                    throw th4;
                                }
                            }
                        } catch (Throwable th5) {
                            nativeNetworkFilterCloneNetworkFilter = null;
                            th2 = th5;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        if (nativeNetworkFilterCloneNetworkFilter != null) {
                            nativeNetworkFilterCloneNetworkFilter.close();
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    nativeNetworkFilterCloneNetworkFilter = null;
                    th = th7;
                }
            } catch (Throwable th8) {
                throw th8;
            }
        }
        return nativeNetworkFilterCloneNetworkFilter;
    }

    /* JADX INFO: renamed from: p */
    public final ProxyServer m12822p(RoutingMode routingMode, IPv6RoutingStrategy iPv6RoutingStrategy, ProxyServerConfig proxyServerConfiguration, ProxyServerEventsListener eventsListener, RoutingManager routingManager) {
        FileDescriptorProtector cVar;
        final Ref2 ref2 = new Ref2();
        ref2.f36705e = 1;
        if (routingMode == RoutingMode.AutoProxy) {
            Logger2 logger2 = f11372q;
            try {
                Scp343.f5406a.m6355d(new String[]{"cat /sys/fs/selinux/enforce"}, new ShellResult.c() { // from class: W0.b
                    @Override // p086I5.ShellResult.c
                    /* JADX INFO: renamed from: a */
                    public final void mo6365a(String str) {
                        ProxyServerWrapper.m12816v(ref2, str);
                    }
                });
            } catch (Throwable th) {
                logger2.error("Failed to get SELinux 'enforced' state", th);
            }
        }
        d dVar = new d(routingMode, iPv6RoutingStrategy, ref2);
        int i10 = c.f11383b[routingMode.ordinal()];
        if (i10 == 1) {
            cVar = new FileDescriptorProtector.c(this.socketProtectorHolder, 0L, 2, null);
        } else if (i10 == 2) {
            cVar = new FileDescriptorProtector.b();
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            cVar = new FileDescriptorProtector.a(routingManager, iPv6RoutingStrategy, e.f11387e);
        }
        return new b(this.context, f11371p, proxyServerConfiguration, eventsListener, this.eventsSingleThread, cVar, dVar);
    }
}
