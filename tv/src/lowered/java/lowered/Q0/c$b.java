package lowered.Q0;

/** Q0.c$b */
public final class c$b {
    /** LR0/a; */
    public Object e;
    /** Lkotlin/jvm/functions/Function1; */
    public Object i;

    /** <init>(Landroid/content/Context;ILcom/adguard/corelibs/proxy/ProxyServerConfig;Lcom/adguard/corelibs/proxy/ProxyServerListener;Ljava/util/concurrent/ExecutorService;LR0/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "proxyServerConfig";
        api.kotlin.jvm.internal.p.f(arg3, o0);
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg4, o0);
        o0 = "listenerExecutor";
        api.kotlin.jvm.internal.p.f(arg5, o0);
        o0 = "socketProtector";
        api.kotlin.jvm.internal.p.f(arg6, o0);
        o0 = "processStartStatus";
        api.kotlin.jvm.internal.p.f(arg7, o0);
        ((api.com.adguard.corelibs.proxy.ProxyServer) self).$init(arg1, arg2, arg3, arg4, arg5);
        ((api.Q0.c$b) self).e = arg6;
        ((api.Q0.c$b) self).i = arg7;
        return;
    }

    /** prepareServerFd(I)Z */
    public static int prepareServerFd(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q0.c$b) self).e;
        arg1 = ((api.R0.a) o0).b(arg1);
        return arg1;
    }

    /** protectSocket(I)Z */
    public static int protectSocket(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.Q0.c$b) self).e;
        arg1 = ((api.R0.a) o0).a(arg1);
        return arg1;
    }

    /** start([BI)Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus; */
    public static Object start(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        arg1 = ((api.com.adguard.corelibs.proxy.ProxyServer) self).$parent$start(arg1, arg2);
        oA2 = ((api.Q0.c$b) self).i;
        api.kotlin.jvm.internal.p.c(arg1);
        ((api.kotlin.jvm.functions.Function1) oA2).invoke(arg1);
        return arg1;
    }
}
