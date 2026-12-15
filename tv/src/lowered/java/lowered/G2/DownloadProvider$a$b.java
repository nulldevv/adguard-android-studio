package lowered.G2;

/** DownloadProvider.kt (G2.a$a$b) */
public final class DownloadProvider$a$b {
    public int attemptsCounter;
    /** LG2/a$a; */
    public Object c;

    /** <init>(LG2/a$a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.G2.DownloadProvider$a$b) self).c = arg1;
        ((api.S2.Methods$e) self).$init();
        iA1 = 1;
        ((api.G2.DownloadProvider$a$b) self).attemptsCounter = iA1;
        return;
    }

    /** b(I[B)V */
    public static void b(Object self, int received, Object array) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "array";
                    api.kotlin.jvm.internal.Intrinsics.f(array, o0);
                    o0 = ((api.G2.DownloadProvider$a$b) self).c;
                    i1 = api.G2.DownloadProvider$a.b(o0);
                    i1 = i1 + received;
                    api.G2.DownloadProvider$a.h(o0, i1);
                    o0 = ((api.G2.DownloadProvider$a$b) self).c;
                    o0 = api.G2.DownloadProvider$a.f(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "stream";
                    api.kotlin.jvm.internal.Intrinsics.w(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.java.io.OutputStream) o0).write(array, i1, received);
                    oA1 = ((api.G2.DownloadProvider$a$b) self).c;
                    received = api.G2.DownloadProvider$a.c(oA1);
                    if (received == 0) { block = 4; continue; }
                case 3:
                    oA1 = ((api.G2.DownloadProvider$a$b) self).c;
                    array = api.G2.DownloadProvider$a.e(oA1);
                    o0 = api.G2.DownloadProvider$a$b$g.e;
                    o1 = ((api.G2.DownloadProvider$a$b) self).c;
                    i1 = api.G2.DownloadProvider$a.b(o1);
                    l1 = Double.doubleToRawLongBits((double) i1);
                    l3 = 4607182418800017408L;
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
                    o3 = ((api.G2.DownloadProvider$a$b) self).c;
                    i3 = api.G2.DownloadProvider$a.c(o3);
                    l3 = Double.doubleToRawLongBits((double) i3);
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) / Double.longBitsToDouble(l3));
                    i3 = 100;
                    l3 = Double.doubleToRawLongBits((double) i3);
                    l1 = Double.doubleToRawLongBits(Double.longBitsToDouble(l1) * Double.longBitsToDouble(l3));
                    i1 = (int) Double.longBitsToDouble(l1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    api.G2.DownloadProvider$a.g(oA1, array, o0, o1);
                case 4:
                    return;
            }
        }
    }

    /** c(I)V */
    public static void c(Object self, int size) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G2.DownloadProvider$a$b) self).c;
                    i0 = api.G2.DownloadProvider$a.c(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.G2.DownloadProvider$a$b) self).c;
                    api.G2.DownloadProvider$a.i(o0, size);
                case 2:
                    return;
            }
        }
    }

    /** d(LS2/f;)V */
    public static void d(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(state, o0);
                    o0 = api.G2.DownloadProvider$a$b$a.a;
                    i1 = ((api.java.lang.Enum) state).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 6; continue; }
                case 1:
                    i1 = 2;
                    if (i0 == i1) { block = 5; continue; }
                case 2:
                    i1 = 3;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    ((api.G2.DownloadProvider$a$b) self).f(state);
                    block = 7; continue;
                case 4:
                    state = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 5:
                    o0 = ((api.G2.DownloadProvider$a$b) self).c;
                    o1 = api.G2.DownloadProvider$a.e(o0);
                    o2 = api.G2.DownloadProvider$a$b$h.e;
                    api.G2.DownloadProvider$a.g(o0, o1, o2, state);
                    block = 7; continue;
                case 6:
                    ((api.G2.DownloadProvider$a$b) self).e(state);
                case 7:
                    return;
            }
        }
    }

    /** e(LS2/f;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = api.G2.a.a;
        o1 = ((api.G2.DownloadProvider$a$b) self).c;
        o2 = api.G2.DownloadProvider$a$b$b.$allocate();
        o3 = api.G2.a.a();
        ((api.G2.DownloadProvider$a$b$b) o2).$init(o3);
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "Remove task from the tasks list due to the state: ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(arg1);
        o3 = ((api.java.lang.StringBuilder) o3).$toString();
        api.G2.a.d(o0, o1, o2, o3);
        o0 = api.G2.a.b();
        o1 = ((api.G2.DownloadProvider$a$b) self).c;
        i1 = ((api.G2.DownloadProvider$a) o1).getId();
        o1 = api.java.lang.Integer.valueOf(i1);
        ((api.java.util.concurrent.ConcurrentHashMap) o0).remove(o1);
        o0 = ((api.G2.DownloadProvider$a$b) self).c;
        api.G2.DownloadProvider$a.a(o0);
        o0 = ((api.G2.DownloadProvider$a$b) self).c;
        o1 = api.G2.DownloadProvider$a.e(o0);
        o2 = api.G2.DownloadProvider$a$b$c.e;
        api.G2.DownloadProvider$a.g(o0, o1, o2, arg1);
        return;
    }

    /** f(LS2/f;)V */
    public static void f(Object self, Object state) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S2.Methods$f) state).getCause();
                    o1 = api.G2.DownloadProvider$a$b$a.b;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 7; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 7; continue; }
                case 2:
                    i1 = 3;
                    if (i0 == i1) { block = 6; continue; }
                case 3:
                    i1 = 4;
                    if (i0 != i1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    state = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) state).$init();
                    throw (Throwable) state;
                case 6:
                    ((api.G2.DownloadProvider$a$b) self).e(state);
                    block = 10; continue;
                case 7:
                    o0 = api.G2.a.a;
                    o2 = ((api.G2.DownloadProvider$a$b) self).c;
                    o3 = api.G2.DownloadProvider$a$b$d.$allocate();
                    o4 = api.G2.a.a();
                    ((api.G2.DownloadProvider$a$b$d) o3).$init(o4);
                    i4 = ((api.G2.DownloadProvider$a$b) self).attemptsCounter;
                    o5 = ((api.S2.Methods$f) state).getCause();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Attempt #";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(i4);
                    o4 = " failed due to ";
                    ((api.java.lang.StringBuilder) o6).append(o4);
                    ((api.java.lang.StringBuilder) o6).append$2(o5);
                    o4 = ((api.java.lang.StringBuilder) o6).$toString();
                    api.G2.a.d(o0, o2, o3, o4);
                    i2 = ((api.G2.DownloadProvider$a$b) self).attemptsCounter;
                    i2 = i2 + i1;
                    ((api.G2.DownloadProvider$a$b) self).attemptsCounter = i2;
                    i1 = 10;
                    if (i2 < i1) { block = 9; continue; }
                case 8:
                    o1 = ((api.G2.DownloadProvider$a$b) self).c;
                    o2 = api.G2.DownloadProvider$a$b$e.$allocate();
                    o3 = api.G2.a.a();
                    ((api.G2.DownloadProvider$a$b$e) o2).$init(o3);
                    o3 = "No needs to retry downloading file";
                    api.G2.a.d(o0, o1, o2, o3);
                    ((api.G2.DownloadProvider$a$b) self).e(state);
                    block = 10; continue;
                case 9:
                    state = ((api.G2.DownloadProvider$a$b) self).c;
                    o1 = api.G2.DownloadProvider$a$b$f.$allocate();
                    o2 = api.G2.a.a();
                    ((api.G2.DownloadProvider$a$b$f) o1).$init(o2);
                    i2 = ((api.G2.DownloadProvider$a$b) self).attemptsCounter;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Wait 2000 ms before ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = " download attempt";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    api.G2.a.d(o0, state, o1, o2);
                    state = api.G2.a.c();
                    l0 = 2000L;
                    ((api.t4.Threader) state).b(l0);
                    state = ((api.G2.DownloadProvider$a$b) self).c;
                    i0 = api.G2.DownloadProvider$a.b(state);
                    api.G2.DownloadProvider$a.j(state, i0);
                case 10:
                    return;
            }
        }
    }
}
