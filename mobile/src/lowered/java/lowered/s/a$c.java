package lowered.s;

/** s.a$c */
public final class a$c {
    /** Ls/f; */
    public Object c;
    /** Lcom/adguard/android/storage/RoutingMode; */
    public Object d;

    /** <init>(Ls/f;Lcom/adguard/android/storage/RoutingMode;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suspiciousApp";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.s.d.UnsupportedBrowsers;
                    o1 = ((api.s.f) arg1).a();
                    o2 = "]";
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "; routing mode=[";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(arg2);
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    if (o3 != null) { block = 3; continue; }
                case 2:
                    o3 = "";
                case 3:
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Conflict for browser package name=[";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    i2 = 0;
                    o2 = null;
                    ((api.s.a) self).$init(o0, o1, o2);
                    ((api.s.a$c) self).c = arg1;
                    ((api.s.a$c) self).d = arg2;
                    return;
            }
        }
    }

    /** <init>(Ls/f;Lcom/adguard/android/storage/RoutingMode;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.s.a$c) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** c()Lcom/adguard/android/storage/RoutingMode; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s.a$c) self).d;
        return o0;
    }

    /** d()Ls/f; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.s.a$c) self).c;
        return o0;
    }
}
