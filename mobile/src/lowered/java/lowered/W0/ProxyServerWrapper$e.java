package lowered.W0;

/** ProxyServerWrapper.kt (W0.c$e) */
public final class ProxyServerWrapper$e {
    /** LW0/c$e; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.W0.ProxyServerWrapper$e.$allocate();
        ((api.W0.ProxyServerWrapper$e) o0).$init();
        api.W0.ProxyServerWrapper$e.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(i0);
        return;
    }

    /** a(Ljava/lang/String;)V */
    public static void a(Object arg1) throws Throwable {
        api.W0.ProxyServerWrapper$e.b(arg1);
        return;
    }

    /** b(Ljava/lang/String;)V */
    public static void b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "it";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.W0.ProxyServerWrapper.i();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Disabling SELinux result is ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.C3.Logger) o0).debug(arg1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.W0.ProxyServerWrapper$e) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.W0.ProxyServerWrapper.i();
                    o1 = "Disabling SELinux";
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = api.W0.ProxyServerWrapper.i();
                case 1:
                    try {
                        o1 = api.I5.Scp343.a;
                        o2 = "echo 0 > /sys/fs/selinux/enforce";
                        o2 = new api.java.lang.String[] {(api.java.lang.String) o2};
                        o3 = api.W0.e.$allocate();
                        ((api.W0.e) o3).$init();
                        ((api.I5.Scp343) o1).d(o2, o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = caughtError;
                    o2 = "Failed to disable SELinux \'enforced\' state";
                    ((api.C3.Logger) o0).error(o2, o1);
                case 4:
                    return;
            }
        }
    }
}
