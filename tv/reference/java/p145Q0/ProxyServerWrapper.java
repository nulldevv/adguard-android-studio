package p145Q0;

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
import p003A2.CloseableExtensions;
import p016B6.InterfaceC0107a;
import p036E.FilteringLogManager;
import p041E4.Scp343;
import p041E4.ShellResult;
import p045F.FirewallManager;
import p063H.HttpsFilteringState;
import p118N0.PermissionsChecker;
import p118N0.ProtectionManager;
import p154R0.FileDescriptorProtector;
import p197V7.StringNumberConversions;
import p199W0.StatisticsManager;
import p260c1.IPv6RoutingStrategy;
import p260c1.RoutingManager;
import p309g.ProxyServerStartStatusExtensions;
import p340j0.ProcessInfoProvider;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p379n.BatteryManager;
import p381n1.ConnectionIdFinderHolder;
import p381n1.VpnSocketProtectorHolder;
import p399p.BrowsersManager;
import p402p2.JavaExecutorServiceView2;
import p402p2.Threading;
import p419r.ConnectionsManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Ref2;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Q0.c, reason: use source file name */
/* JADX INFO: compiled from: ProxyServerWrapper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 @2\u00020\u0001:\u0002YZB\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0015\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0000¢\u0006\u0004\b.\u0010/J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J%\u00109\u001a\u0002002\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0017\u0010;\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b;\u0010,J7\u0010@\u001a\u00020?2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010<\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010>\u001a\u00020=2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b@\u0010AR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010O\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0014\u0010R\u001a\u00020P8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010QR\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0013\u0010X\u001a\u0004\u0018\u00010U8F¢\u0006\u0006\u001a\u0004\bV\u0010W¨\u0006["}, m19802d2 = {"LQ0/c;", "Ljava/io/Closeable;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lc1/g;", "ipv6RoutingStrategy", "Lr/c;", "connectionsManager", "Lj0/a;", "processInfoProvider", "Lp/a;", "browsersManager", "Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "proxyServerConfiguration", "LH/i;", "httpsFilteringState", "LN0/f;", "permissionsChecker", "LE/l;", "filteringLogManager", "LW0/d;", "statisticsManager", "LF/x;", "firewallManager", "Lc1/h;", "routingManager", "Ln/a;", "batteryManager", "LN0/g;", "protectionManager", "Ln1/l;", "socketProtectorHolder", "Ln1/c;", "connectionIdFinderHolder", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lcom/adguard/android/storage/RoutingMode;Lc1/g;Lr/c;Lj0/a;Lp/a;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LH/i;LN0/f;LE/l;LW0/d;LF/x;Lc1/h;Ln/a;LN0/g;Ln1/l;Ln1/c;Lp2/M;)V", "Ljava/net/InetSocketAddress;", "addressToStart", "", "N", "(Ljava/net/InetSocketAddress;)Z", "Lcom/adguard/filter/NativeNetworkFilter;", "m", "()Lcom/adguard/filter/NativeNetworkFilter;", "Lm6/E;", "close", "()V", "", "sessionId", "", "requestId", "", "message", "J", "(JS[B)V", "S", "iPv6RoutingStrategy", "LQ0/a;", "eventsListener", "Lcom/adguard/corelibs/proxy/ProxyServer;", "o", "(Lcom/adguard/android/storage/RoutingMode;Lc1/g;Lcom/adguard/corelibs/proxy/ProxyServerConfig;LQ0/a;Lc1/h;)Lcom/adguard/corelibs/proxy/ProxyServer;", "e", "Landroid/content/Context;", IntegerTokenConverter.CONVERTER_KEY, "Ln1/l;", "j", "Lcom/adguard/corelibs/proxy/ProxyServer;", "proxyServer", "", "k", "Ljava/lang/Object;", "sync", "l", "Z", "started", "Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ExecutorService;", "eventsSingleThread", "n", "LQ0/a;", "", "B", "()Ljava/lang/Integer;", "listenPort", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ProxyServerWrapper implements Closeable {

    /* JADX INFO: renamed from: p */
    public static final int f4646p = Math.max(2, Runtime.getRuntime().availableProcessors() / 2);

    /* JADX INFO: renamed from: q */
    public static final Logger2 f4647q = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ProxyServerWrapper.class));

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

    /* JADX INFO: renamed from: Q0.c$b */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0017\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001e\u0010\u001cR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m19802d2 = {"LQ0/c$b;", "Lcom/adguard/corelibs/proxy/ProxyServer;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "workersNum", "Lcom/adguard/corelibs/proxy/ProxyServerConfig;", "proxyServerConfig", "Lcom/adguard/corelibs/proxy/ProxyServerListener;", "listener", "Ljava/util/concurrent/ExecutorService;", "listenerExecutor", "LR0/a;", "socketProtector", "Lkotlin/Function1;", "Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "Lm6/E;", "processStartStatus", "<init>", "(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LR0/a;Lkotlin/jvm/functions/Function1;)V", "", "listenAddr", "listenPort", "start", "([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "fd", "", "protectSocket", "(I)Z", "serverFd", "prepareServerFd", "e", "LR0/a;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends ProxyServer {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final FileDescriptorProtector socketProtector;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Function1<ProxyServer.StartStatus, Unit> processStartStatus;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Context context, int i9, ProxyServerConfig proxyServerConfig, ProxyServerListener listener, ExecutorService listenerExecutor, FileDescriptorProtector socketProtector, Function1<? super ProxyServer.StartStatus, Unit> processStartStatus) {
            super(context, i9, proxyServerConfig, listener, listenerExecutor);
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(proxyServerConfig, "proxyServerConfig");
            Intrinsics.m19859f(listener, "listener");
            Intrinsics.m19859f(listenerExecutor, "listenerExecutor");
            Intrinsics.m19859f(socketProtector, "socketProtector");
            Intrinsics.m19859f(processStartStatus, "processStartStatus");
            this.socketProtector = socketProtector;
            this.processStartStatus = processStartStatus;
        }

        @Override // com.adguard.corelibs.proxy.ProxyServer
        public boolean prepareServerFd(int serverFd) {
            return this.socketProtector.mo5693b(serverFd);
        }

        @Override // com.adguard.corelibs.proxy.ProxyServer
        public boolean protectSocket(int fd) {
            return this.socketProtector.mo5692a(fd);
        }

        @Override // com.adguard.corelibs.proxy.ProxyServer
        public ProxyServer.StartStatus start(byte[] listenAddr, int listenPort) {
            ProxyServer.StartStatus startStatusStart = super.start(listenAddr, listenPort);
            Function1<ProxyServer.StartStatus, Unit> function1 = this.processStartStatus;
            Intrinsics.m19856c(startStatusStart);
            function1.invoke(startStatusStart);
            return startStatusStart;
        }
    }

    /* JADX INFO: renamed from: Q0.c$c */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4657a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f4658b;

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
            f4657a = iArr;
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
            f4658b = iArr2;
        }
    }

    /* JADX INFO: renamed from: Q0.c$d */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;", "startStatus", "Lm6/E;", "b", "(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<ProxyServer.StartStatus, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RoutingMode f4659e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ IPv6RoutingStrategy f4660i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref2 f4661j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(RoutingMode routingMode, IPv6RoutingStrategy iPv6RoutingStrategy, Ref2 ref2) {
            super(1);
            this.f4659e = routingMode;
            this.f4660i = iPv6RoutingStrategy;
            this.f4661j = ref2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m5337c(String it) {
            Intrinsics.m19859f(it, "it");
            ProxyServerWrapper.f4647q.debug("Enabling SELinux result is " + it);
        }

        /* JADX INFO: renamed from: b */
        public final void m5338b(ProxyServer.StartStatus startStatus) {
            Intrinsics.m19859f(startStatus, "startStatus");
            if (this.f4659e == RoutingMode.AutoProxy && this.f4660i == IPv6RoutingStrategy.RouteUsingTransparentProxy) {
                ProxyServerWrapper.f4647q.debug("Restoring SELinux after transparent proxy start. Start status is '" + startStatus + "'");
                Logger2 logger2 = ProxyServerWrapper.f4647q;
                Ref2 ref2 = this.f4661j;
                try {
                    Scp343.f979a.m1164c(new String[]{"echo " + ref2.f16744e + " > /sys/fs/selinux/enforce"}, new ShellResult.c() { // from class: Q0.d
                        @Override // p041E4.ShellResult.c
                        /* JADX INFO: renamed from: a */
                        public final void mo1174a(String str) {
                            ProxyServerWrapper.d.m5337c(str);
                        }
                    });
                } catch (Throwable th) {
                    logger2.error("Failed to restore SELinux 'enforced' state", th);
                }
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProxyServer.StartStatus startStatus) {
            m5338b(startStatus);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: Q0.c$e */
    /* JADX INFO: compiled from: ProxyServerWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final e f4662e = new e();

        public e() {
            super(0);
        }

        /* JADX INFO: renamed from: b */
        public static final void m5340b(String it) {
            Intrinsics.m19859f(it, "it");
            ProxyServerWrapper.f4647q.debug("Disabling SELinux result is " + it);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProxyServerWrapper.f4647q.debug("Disabling SELinux");
            Logger2 logger2 = ProxyServerWrapper.f4647q;
            try {
                Scp343.f979a.m1164c(new String[]{"echo 0 > /sys/fs/selinux/enforce"}, new ShellResult.c() { // from class: Q0.e
                    @Override // p041E4.ShellResult.c
                    /* JADX INFO: renamed from: a */
                    public final void mo1174a(String str) {
                        ProxyServerWrapper.e.m5340b(str);
                    }
                });
            } catch (Throwable th) {
                logger2.error("Failed to disable SELinux 'enforced' state", th);
            }
        }
    }

    public ProxyServerWrapper(Context context, RoutingMode routingMode, IPv6RoutingStrategy ipv6RoutingStrategy, ConnectionsManager connectionsManager, ProcessInfoProvider processInfoProvider, BrowsersManager browsersManager, ProxyServerConfig proxyServerConfiguration, HttpsFilteringState httpsFilteringState, PermissionsChecker permissionsChecker, FilteringLogManager filteringLogManager, StatisticsManager statisticsManager, FirewallManager firewallManager, RoutingManager routingManager, BatteryManager batteryManager, ProtectionManager protectionManager, VpnSocketProtectorHolder socketProtectorHolder, ConnectionIdFinderHolder connectionIdFinderHolder, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(routingMode, "routingMode");
        Intrinsics.m19859f(ipv6RoutingStrategy, "ipv6RoutingStrategy");
        Intrinsics.m19859f(connectionsManager, "connectionsManager");
        Intrinsics.m19859f(processInfoProvider, "processInfoProvider");
        Intrinsics.m19859f(browsersManager, "browsersManager");
        Intrinsics.m19859f(proxyServerConfiguration, "proxyServerConfiguration");
        Intrinsics.m19859f(permissionsChecker, "permissionsChecker");
        Intrinsics.m19859f(filteringLogManager, "filteringLogManager");
        Intrinsics.m19859f(statisticsManager, "statisticsManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(routingManager, "routingManager");
        Intrinsics.m19859f(batteryManager, "batteryManager");
        Intrinsics.m19859f(protectionManager, "protectionManager");
        Intrinsics.m19859f(socketProtectorHolder, "socketProtectorHolder");
        Intrinsics.m19859f(connectionIdFinderHolder, "connectionIdFinderHolder");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.socketProtectorHolder = socketProtectorHolder;
        this.sync = new Object();
        this.eventsSingleThread = JavaExecutorServiceView2.m23080a(threading.mo22973b("proxy-server"));
        ProxyServerEventsListener proxyServerEventsListener = new ProxyServerEventsListener(routingMode, connectionsManager, processInfoProvider, browsersManager, httpsFilteringState, permissionsChecker, filteringLogManager, statisticsManager, firewallManager, batteryManager, protectionManager, connectionIdFinderHolder);
        this.proxyServer = m5335o(routingMode, ipv6RoutingStrategy, proxyServerConfiguration, proxyServerEventsListener, routingManager);
        this.eventsListener = proxyServerEventsListener;
    }

    /* JADX INFO: renamed from: u */
    public static final void m5329u(Ref2 seLinuxEnforced, String it) {
        Intrinsics.m19859f(seLinuxEnforced, "$seLinuxEnforced");
        Intrinsics.m19859f(it, "it");
        Integer numM7120m = StringNumberConversions.m7120m(it);
        int iIntValue = numM7120m != null ? numM7120m.intValue() : 0;
        seLinuxEnforced.f16744e = iIntValue;
        f4647q.debug("SELinux is " + (iIntValue == 1 ? "enforced" : "not enforced"));
    }

    /* JADX INFO: renamed from: B */
    public final Integer m5330B() {
        ProxyServerProperties runtimeProperties;
        ProxyServer proxyServer = this.proxyServer;
        if (proxyServer == null || (runtimeProperties = proxyServer.getRuntimeProperties()) == null) {
            return null;
        }
        return Integer.valueOf(runtimeProperties.getProxyListenPort());
    }

    /* JADX INFO: renamed from: J */
    public final void m5331J(long sessionId, short requestId, byte[] message) {
        Intrinsics.m19859f(message, "message");
        Logger2 logger2 = f4647q;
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
    public final boolean m5332N(InetSocketAddress addressToStart) {
        boolean zM5333S;
        Intrinsics.m19859f(addressToStart, "addressToStart");
        synchronized (this.sync) {
            zM5333S = m5333S(addressToStart);
            this.started = zM5333S;
        }
        return zM5333S;
    }

    /* JADX INFO: renamed from: S */
    public final boolean m5333S(InetSocketAddress addressToStart) {
        String strM15001a;
        Logger2 logger2 = f4647q;
        logger2.info("Request 'start a proxy server' received");
        ProxyServer proxyServer = this.proxyServer;
        if (proxyServer == null) {
            logger2.info("Can't start proxy server, it has not been created");
            return false;
        }
        try {
            ProxyServer.StartStatus startStatusStart = proxyServer.start(addressToStart.getAddress().getAddress(), addressToStart.getPort());
            if (startStatusStart == null || (strM15001a = ProxyServerStartStatusExtensions.m15001a(startStatusStart)) == null) {
                strM15001a = "Unknown";
            }
            logger2.info("The proxy server start status: " + strM15001a);
            int i9 = startStatusStart == null ? -1 : c.f4657a[startStatusStart.ordinal()];
            if (i9 == -1 || i9 == 2 || i9 == 3) {
                return false;
            }
            CoreLibs.refreshNetworkParams(this.context);
            logger2.info("Proxy server is started successfully");
            return true;
        } catch (Exception e9) {
            f4647q.error("The error occurred while starting a proxy server on the " + addressToStart + " address", e9);
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.sync) {
            this.started = false;
            Logger2 logger2 = f4647q;
            logger2.info("Request 'close a proxy server' received");
            try {
                ProxyServer proxyServer = this.proxyServer;
                if (proxyServer != null) {
                    CloseableExtensions.m84a(proxyServer);
                }
                this.proxyServer = null;
                this.eventsListener = null;
                this.eventsSingleThread.shutdown();
                logger2.info("Proxy server is stopped successfully");
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                this.proxyServer = null;
                this.eventsListener = null;
                this.eventsSingleThread.shutdown();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final NativeNetworkFilter m5334m() {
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
                                Unit unit = Unit.f18551a;
                                p496y6.Closeable.m26207a(proxyFilterOpenProxyFilter, null);
                                if (nativeNetworkFilterCloneNetworkFilter == null) {
                                    throw new IllegalStateException("Required value was null.".toString());
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                try {
                                    throw th2;
                                } catch (Throwable th4) {
                                    p496y6.Closeable.m26207a(proxyFilterOpenProxyFilter, th2);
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

    /* JADX INFO: renamed from: o */
    public final ProxyServer m5335o(RoutingMode routingMode, IPv6RoutingStrategy iPv6RoutingStrategy, ProxyServerConfig proxyServerConfiguration, ProxyServerEventsListener eventsListener, RoutingManager routingManager) {
        FileDescriptorProtector cVar;
        final Ref2 ref2 = new Ref2();
        ref2.f16744e = 1;
        if (routingMode == RoutingMode.AutoProxy) {
            Logger2 logger2 = f4647q;
            try {
                Scp343.f979a.m1164c(new String[]{"cat /sys/fs/selinux/enforce"}, new ShellResult.c() { // from class: Q0.b
                    @Override // p041E4.ShellResult.c
                    /* JADX INFO: renamed from: a */
                    public final void mo1174a(String str) {
                        ProxyServerWrapper.m5329u(ref2, str);
                    }
                });
            } catch (Throwable th) {
                logger2.error("Failed to get SELinux 'enforced' state", th);
            }
        }
        d dVar = new d(routingMode, iPv6RoutingStrategy, ref2);
        int i9 = c.f4658b[routingMode.ordinal()];
        if (i9 == 1) {
            cVar = new FileDescriptorProtector.c(this.socketProtectorHolder, 0L, 2, null);
        } else if (i9 == 2) {
            cVar = new FileDescriptorProtector.b();
        } else {
            if (i9 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            cVar = new FileDescriptorProtector.a(routingManager, iPv6RoutingStrategy, e.f4662e);
        }
        return new b(this.context, f4646p, proxyServerConfiguration, eventsListener, this.eventsSingleThread, cVar, dVar);
    }
}
