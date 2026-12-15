package lowered.Q0;

/** ProxyServerWrapper.kt (Q0.c$d) */
public final class ProxyServerWrapper$d {
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object e;
    /** Lc1/g; */
    public Object i;
    /** Lkotlin/jvm/internal/E; */
    public Object j;

    /** <init>(Lcom/adguard/android/storage/RoutingMode;Lc1/g;Lkotlin/jvm/internal/E;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.Q0.ProxyServerWrapper$d) self).e = arg1;
        ((api.Q0.ProxyServerWrapper$d) self).i = arg2;
        ((api.Q0.ProxyServerWrapper$d) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object arg1) throws Throwable {
        api.Q0.ProxyServerWrapper$d.c(arg1);
        return;
    }

    /** c(Ljava/lang/String;)V */
    public static void c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.Q0.ProxyServerWrapper.i();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Enabling SELinux result is ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.Logger) o0).debug(arg1);
        return;
    }

    /** b(Lcom/adguard/corelibs/proxy/ProxyServer$StartStatus;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "startStatus";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.Q0.ProxyServerWrapper$d) self).e;
                    o1 = api.com.adguard.android.storage.RoutingMode.AutoProxy;
                    if (o0 != o1) { block = 7; continue; }
                case 1:
                    o0 = ((api.Q0.ProxyServerWrapper$d) self).i;
                    o1 = api.c1.IPv6RoutingStrategy.RouteUsingTransparentProxy;
                    if (o0 == o1) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = api.Q0.ProxyServerWrapper.i();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Restoring SELinux after transparent proxy start. Start status is \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = "\'";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(arg1);
                    arg1 = api.Q0.ProxyServerWrapper.i();
                    o0 = ((api.Q0.ProxyServerWrapper$d) self).j;
                case 4:
                    try {
                        o1 = api.E4.Scp343.a;
                        i0 = ((api.kotlin.jvm.internal.Ref$E) o0).e;
                        o2 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o2).$init();
                        o3 = "echo ";
                        ((api.java.lang.StringBuilder) o2).append(o3);
                        ((api.java.lang.StringBuilder) o2).append(i0);
                        o0 = " > /sys/fs/selinux/enforce";
                        ((api.java.lang.StringBuilder) o2).append(o0);
                        o0 = ((api.java.lang.StringBuilder) o2).$toString();
                        o0 = new api.java.lang.String[] {(api.java.lang.String) o0};
                        o2 = api.Q0.d.$allocate();
                        ((api.Q0.d) o2).$init();
                        ((api.E4.Scp343) o1).c(o0, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = "Failed to restore SELinux \'enforced\' state";
                    ((api.F2.Logger) arg1).error(o1, o0);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.corelibs.proxy.ProxyServer$StartStatus.class);
        ((api.Q0.ProxyServerWrapper$d) self).b(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
