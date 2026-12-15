package lowered.Q0;

/** ProxyServerWrapper.kt (Q0.c$b) */
public final class ProxyServerWrapper$b {
    /** LR0/a; */
    public Object socketProtector;
    /** Lkotlin/jvm/functions/Function1; */
    public Object processStartStatus;

    /** <init>(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LR0/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object context, int workersNum, Object proxyServerConfig, Object listener, Object listenerExecutor, Object socketProtector, Object processStartStatus) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "proxyServerConfig";
        api.kotlin.jvm.internal.Intrinsics.f(proxyServerConfig, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.Intrinsics.f(listener, o0);
        o0 = "listenerExecutor";
        api.kotlin.jvm.internal.Intrinsics.f(listenerExecutor, o0);
        o0 = "socketProtector";
        api.kotlin.jvm.internal.Intrinsics.f(socketProtector, o0);
        o0 = "processStartStatus";
        api.kotlin.jvm.internal.Intrinsics.f(processStartStatus, o0);
        ((api.com.adguard.corelibs.proxy.ProxyServer) self).$init(context, workersNum, proxyServerConfig, listener, listenerExecutor);
        ((api.Q0.ProxyServerWrapper$b) self).socketProtector = socketProtector;
        ((api.Q0.ProxyServerWrapper$b) self).processStartStatus = processStartStatus;
        return;
    }

    /** prepareServerFd(I)Z */
    public static int prepareServerFd(Object self, int serverFd) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q0.ProxyServerWrapper$b) self).socketProtector;
        serverFd = ((api.R0.FileDescriptorProtector) o0).b(serverFd);
        return serverFd;
    }

    /** protectSocket(I)Z */
    public static int protectSocket(Object self, int fd) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q0.ProxyServerWrapper$b) self).socketProtector;
        fd = ((api.R0.FileDescriptorProtector) o0).a(fd);
        return fd;
    }

    /** start([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus; */
    public static Object start(Object self, Object listenAddr, int listenPort) throws Throwable {
        Object oA2 = null;
        listenAddr = ((api.com.adguard.corelibs.proxy.ProxyServer) self).$parent$start(listenAddr, listenPort);
        oA2 = ((api.Q0.ProxyServerWrapper$b) self).processStartStatus;
        api.kotlin.jvm.internal.Intrinsics.c(listenAddr);
        ((api.kotlin.jvm.functions.Function1) oA2).invoke(listenAddr);
        return listenAddr;
    }
}
