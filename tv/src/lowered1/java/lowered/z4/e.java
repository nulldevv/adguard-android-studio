package lowered.z4;

/** z4.e */
public final class e {
    /** Lz4/e$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** Ls3/d; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.z4.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.z4.e$a) o0).$init(o1);
        api.z4.e.b = o0;
        o0 = api.F2.q.a;
        o1 = api.z4.e.class;
        o1 = api.kotlin.jvm.internal.G.b(o1);
        o0 = ((api.F2.q) o0).b(o1);
        api.z4.e.c = o0;
        return;
    }

    /** <init>(Ls3/d;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z4.e) self).a = arg1;
        return;
    }

    /** a(Lo3/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dumpDir";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.z4.e) self).a;
                    i0 = ((api.o3.a) o0).r(arg1);
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = ((api.z4.e) self).a;
                    i0 = ((api.o3.a) o0).t(arg1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o0 = ((api.z4.e) self).a;
                    arg1 = ((api.o3.a) o0).c(arg1);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    i2 = 2;
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.o3.c.class);
                    o3 = ((api.o3.c) o3).c();
                    o4 = "adguard_dump";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = api.V7.o.K(o3, o4, i5, i2, o6);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    o4 = ".hprof";
                    i2 = api.V7.o.w(o3, o4, i5, i2, o6);
                    if (i2 == 0) { block = 4; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 4; continue;
                case 8:
                    iA1 = ((api.java.util.List) o0).size();
                    if (iA1 > i2) { block = 10; continue; }
                case 9:
                    return;
                case 10:
                    arg1 = api.z4.e$b.$allocate();
                    ((api.z4.e$b) arg1).$init();
                    arg1 = api.n6.q.S0(o0, arg1);
                    i0 = ((api.java.util.List) arg1).size();
                    i0 = i0 - i2;
                    arg1 = api.n6.q.U0(arg1, i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.o3.c.class);
                    o1 = ((api.z4.e) self).a;
                    i1 = ((api.o3.a) o1).m(o0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.z4.e.c;
                    o0 = ((api.o3.c) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleted old hprof file: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).info(o0);
                    block = 11; continue;
                case 14:
                    o1 = api.z4.e.c;
                    o0 = ((api.o3.c) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to delete hprof file: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.n) o1).warn(o0);
                    block = 11; continue;
                case 15:
                    return;
                case 16:
                    o0 = api.z4.e.c;
                    arg1 = ((api.o3.c) arg1).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Dump directory does not exist or is not a directory: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.n) o0).warn(arg1);
                    return;
            }
        }
    }
}
