package lowered.o2;

/** o2.o0 */
public final class o0 {
    /** Ljava/util/Map; */
    public static Object a;
    /** Lo2/q0; */
    public static Object b;
    /** Ljava/util/Map; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i4 = 0;
        o0 = api.o2.A0$d.$allocate();
        o1 = api.o2.K0.RootExit;
        ((api.o2.A0$d) o0).$init(o1);
        o1 = api.o2.q0$b.a;
        o0 = api.e7.t.a(o0, o1);
        o2 = api.o2.A0$d.$allocate();
        o3 = api.o2.K0.RootAdguardProducts;
        ((api.o2.A0$d) o2).$init(o3);
        o3 = api.o2.q0$a.$allocate();
        i4 = api.e.e.E1;
        ((api.o2.q0$a) o3).$init(i4);
        o2 = api.e7.t.a(o2, o3);
        o3 = api.o2.A0$d.$allocate();
        o4 = api.o2.K0.AutomationPinCode;
        ((api.o2.A0$d) o3).$init(o4);
        o3 = api.e7.t.a(o3, o1);
        o4 = api.o2.A0$d.$allocate();
        o5 = api.o2.K0.HttpsFilteredWebsitesAllowlist;
        ((api.o2.A0$d) o4).$init(o5);
        o4 = api.e7.t.a(o4, o1);
        o5 = api.o2.A0$d.$allocate();
        o6 = api.o2.K0.HttpsFilteredWebsitesBlocklist;
        ((api.o2.A0$d) o5).$init(o6);
        o1 = api.e7.t.a(o5, o1);
        o0 = new api.e7.n[] {(api.e7.n) o0, (api.e7.n) o2, (api.e7.n) o3, (api.e7.n) o4, (api.e7.n) o1};
        o0 = api.f7.L.k(o0);
        api.o2.o0.a = o0;
        o0 = api.o2.q0$a.$allocate();
        i1 = api.e.e.j0;
        ((api.o2.q0$a) o0).$init(i1);
        api.o2.o0.b = o0;
        o0 = api.o2.A0$d.$allocate();
        o1 = api.o2.K0.ProxyServer;
        ((api.o2.A0$d) o0).$init(o1);
        i1 = 2;
        o1 = api.java.lang.Integer.valueOf(i1);
        o0 = api.e7.t.a(o0, o1);
        o0 = api.f7.L.e(o0);
        api.o2.o0.c = o0;
        return;
    }

    /** a(Lo2/y0;)Lo2/q0; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.o0.a;
                    arg1 = ((api.o2.y0) arg1).e();
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.q0.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.o2.o0.b;
                case 2:
                    return arg1;
            }
        }
    }

    /** b(Lo2/y0;)I */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.o2.o0.c;
                    arg1 = ((api.o2.y0) arg1).e();
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    block = 3; continue;
                case 2:
                    iA0 = -1;
                case 3:
                    return iA0;
            }
        }
    }

    /** c(Lo2/y0;)I */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.o2.y0) arg1).b();
                    arg1 = ((api.o2.v0) arg1).c();
                    o0 = api.o2.C0.a;
                    o0 = ((api.o2.C0) o0).k();
                    iA0 = api.kotlin.jvm.internal.p.b(arg1, o0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 3;
                    block = 3; continue;
                case 2:
                    iA0 = 2;
                case 3:
                    return iA0;
            }
        }
    }
}
