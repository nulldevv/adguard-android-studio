package lowered.D5;

/** HprofFileRotatorImpl.kt (D5.e) */
public final class HprofFileRotatorImpl {
    /** LD5/e$a; */
    public static Object b;
    /** LC3/n; */
    public static Object c;
    /** Lp4/d; */
    public Object fsAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.D5.HprofFileRotatorImpl$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.D5.HprofFileRotatorImpl$a) o0).$init(o1);
        api.D5.HprofFileRotatorImpl.b = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.D5.HprofFileRotatorImpl.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.D5.HprofFileRotatorImpl.c = o0;
        return;
    }

    /** <init>(Lp4/d;)V */
    public static void initialize(Object self, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.g(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.D5.HprofFileRotatorImpl) self).fsAdapter = fsAdapter;
        return;
    }

    /** a(Ll4/e;)V */
    public static void a(Object self, Object dumpDir) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "dumpDir";
                    api.kotlin.jvm.internal.Intrinsics.g(dumpDir, o0);
                    o0 = ((api.D5.HprofFileRotatorImpl) self).fsAdapter;
                    i0 = ((api.l4.FileSystemAdapter) o0).o(dumpDir);
                    if (i0 == 0) { block = 16; continue; }
                case 1:
                    o0 = ((api.D5.HprofFileRotatorImpl) self).fsAdapter;
                    i0 = ((api.l4.FileSystemAdapter) o0).i(dumpDir);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 16; continue;
                case 3:
                    o0 = ((api.D5.HprofFileRotatorImpl) self).fsAdapter;
                    dumpDir = ((api.l4.FileSystemAdapter) o0).r(dumpDir);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    dumpDir = ((api.java.lang.Iterable) dumpDir).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) dumpDir).hasNext();
                    i2 = 2;
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) dumpDir).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.l4.Url.class);
                    o3 = ((api.l4.Url) o3).c();
                    o4 = "adguard_dump";
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = api.N8.o.K(o3, o4, i5, i2, o6);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    o4 = ".hprof";
                    i2 = api.N8.o.w(o3, o4, i5, i2, o6);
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
                    dumpDir = api.D5.Comparisons$b.$allocate();
                    ((api.D5.Comparisons$b) dumpDir).$init();
                    dumpDir = api.f7.q.S0(o0, dumpDir);
                    i0 = ((api.java.util.List) dumpDir).size();
                    i0 = i0 - i2;
                    dumpDir = api.f7.q.U0(dumpDir, i0);
                    dumpDir = ((api.java.lang.Iterable) dumpDir).iterator();
                case 11:
                    i0 = ((api.java.util.Iterator) dumpDir).hasNext();
                    if (i0 == 0) { block = 15; continue; }
                case 12:
                    o0 = ((api.java.util.Iterator) dumpDir).next();
                    o0 = bridge.Runtime.cast(o0, api.l4.Url.class);
                    o1 = ((api.D5.HprofFileRotatorImpl) self).fsAdapter;
                    i1 = ((api.l4.FileSystemAdapter) o1).m(o0);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    o1 = api.D5.HprofFileRotatorImpl.c;
                    o0 = ((api.l4.Url) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Deleted old hprof file: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).info(o0);
                    block = 11; continue;
                case 14:
                    o1 = api.D5.HprofFileRotatorImpl.c;
                    o0 = ((api.l4.Url) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to delete hprof file: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).warn(o0);
                    block = 11; continue;
                case 15:
                    return;
                case 16:
                    o0 = api.D5.HprofFileRotatorImpl.c;
                    dumpDir = ((api.l4.Url) dumpDir).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Dump directory does not exist or is not a directory: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(dumpDir);
                    dumpDir = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).warn(dumpDir);
                    return;
            }
        }
    }
}
