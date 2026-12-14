package lowered.o2;

/** o2.c0 */
public final class c0 {
    /** LC3/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = "settings-catalog-writes";
        o1 = ((api.C3.q) o1).a(o2);
        ((api.C3.a) o0).$init(o1);
        api.o2.c0.a = o0;
        return;
    }

    /** a(Lo2/N0;Lo2/A0;Lo2/z0;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "outcome";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    i0 = (arg1 instanceof api.o2.N0$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    api.o2.c0.b(arg3, arg2, arg1);
                    block = 10; continue;
                case 2:
                    i0 = (arg1 instanceof api.o2.N0$b ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    api.o2.c0.b(arg3, arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.N0$b.class);
                    arg1 = ((api.o2.N0$b) arg1).a();
                    ((api.o2.z0) arg3).d(arg1);
                    block = 10; continue;
                case 4:
                    i0 = (arg1 instanceof api.o2.N0$c ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    api.o2.c0.b(arg3, arg2, arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.N0$c.class);
                    arg1 = ((api.o2.N0$c) arg1).a();
                    ((api.o2.z0) arg3).d(arg1);
                    block = 10; continue;
                case 6:
                    i0 = (arg1 instanceof api.o2.N0$d ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.o2.N0$d.class);
                    arg1 = ((api.o2.N0$d) arg1).a();
                    o0 = api.o2.c0$a.$allocate();
                    ((api.o2.c0$a) o0).$init(arg2, arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    block = 10; continue;
                case 8:
                    i0 = (arg1 instanceof api.o2.N0$e ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.o2.c0.a;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The setting ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg2);
                    o2 = " could not be written";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = arg1;
                    o2 = bridge.Runtime.cast(o2, api.o2.N0$e.class);
                    o2 = ((api.o2.N0$e) o2).a();
                    ((api.C3.a) o0).warn(o1, o2);
                    api.o2.c0.b(arg3, arg2, arg1);
                case 10:
                    return;
            }
        }
    }

    /** b(Lo2/z0;Lo2/A0;Lo2/N0;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "host";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "key";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "outcome";
        api.kotlin.jvm.internal.p.g(arg3, o0);
        arg1 = ((api.o2.z0) arg1).g();
        o0 = api.o2.E0.$allocate();
        ((api.o2.E0) o0).$init(arg2, arg3);
        arg2 = api.o2.E0.class;
        arg2 = api.kotlin.jvm.internal.H.b(arg2);
        ((api.m3.e) arg1).a(arg2, o0);
        return;
    }

    /** c(Lo2/t0$f;Lo2/A0;ZLo2/z0;)V */
    public static void c(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "key";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "host";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    o0 = ((api.o2.z0) arg4).j();
                    o0 = ((api.o2.l) o0).b();
                    ((api.o2.j) o0).b(arg2);
                    o0 = ((api.o2.z0) arg4).j();
                    o0 = ((api.o2.l) o0).a();
                    o0 = ((api.o2.h) o0).b(arg2, arg3);
                    arg1 = ((api.o2.t0$f) arg1).a();
                    oA2 = api.java.lang.Boolean.valueOf(arg3);
                    arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(oA2, arg4);
                    arg1 = bridge.Runtime.cast(arg1, api.o2.N0.class);
                    arg3 = (arg1 instanceof api.o2.N0$d ? 1 : 0);
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA2 = api.o2.N0$d.$allocate();
                    o1 = api.o2.c0$b.$allocate();
                    ((api.o2.c0$b) o1).$init(arg1, arg4, arg2, o0);
                    ((api.o2.N0$d) oA2).$init(o1);
                    api.o2.c0.a(oA2, arg2, arg4);
                    block = 3; continue;
                case 2:
                    oA2 = ((api.o2.z0) arg4).j();
                    oA2 = ((api.o2.l) oA2).a();
                    ((api.o2.h) oA2).a(arg2, o0);
                    api.o2.c0.a(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** d(Lt7/a;)Lo2/N0; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "write";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = api.o2.N0$d.$allocate();
        o1 = api.o2.c0$c.$allocate();
        ((api.o2.c0$c) o1).$init(arg1);
        ((api.o2.N0$d) o0).$init(o1);
        return o0;
    }
}
