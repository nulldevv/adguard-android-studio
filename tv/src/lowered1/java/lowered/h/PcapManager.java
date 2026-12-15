package lowered.h;

/** PcapManager.kt (h.m) */
public final class PcapManager {
    /** Lh/m$a; */
    public static Object b;
    /** LF2/n; */
    public static Object c;
    /** Lt3/a; */
    public Object fsAdapter;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.h.PcapManager$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.h.PcapManager$a) o0).$init(o1);
        api.h.PcapManager.b = o0;
        o0 = api.F2.LoggerFactory.a;
        o1 = api.h.PcapManager.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.F2.LoggerFactory) o0).b(o1);
        api.h.PcapManager.c = o0;
        return;
    }

    /** <init>(Lt3/a;)V */
    public static void initialize(Object self, Object fsAdapter) throws Throwable {
        Object o0 = null;
        o0 = "fsAdapter";
        api.kotlin.jvm.internal.Intrinsics.f(fsAdapter, o0);
        ((api.java.lang.Object) self).$init();
        ((api.h.PcapManager) self).fsAdapter = fsAdapter;
        return;
    }

    /** a()Ljava/lang/String; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.h.PcapManager) self).c();
                    o0 = api.l0.LogDataManager.q;
                    o1 = ((api.h.PcapManager) self).fsAdapter;
                    o0 = ((api.l0.LogDataManager$d) o0).e(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    l1 = api.java.lang.System.currentTimeMillis();
                    o0 = ((api.o3.Url) o0).a();
                    o3 = api.java.io.File.separator;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    ((api.java.lang.StringBuilder) o4).append(l1);
                    o0 = ".pcap";
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    return o0;
            }
        }
    }

    /** b()Ljava/util/List; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i2 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l0.LogDataManager.q;
                    o1 = ((api.h.PcapManager) self).fsAdapter;
                    o0 = ((api.l0.LogDataManager$d) o0).e(o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    return o0;
                case 2:
                    try {
                        o1 = ((api.h.PcapManager) self).fsAdapter;
                        o0 = ((api.o3.FileSystemAdapter) o1).c(o0);
                        o1 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o1).$init();
                        o0 = ((api.java.lang.Iterable) o0).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 3:
                    try {
                        i2 = ((api.java.util.Iterator) o0).hasNext();
                        if (i2 == 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o2 = ((api.java.util.Iterator) o0).next();
                        o3 = o2;
                        o3 = bridge.Runtime.cast(o3, api.o3.Url.class);
                        o3 = ((api.o3.Url) o3).c();
                        o4 = ".pcap";
                        i5 = 2;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        i3 = api.V7.o.w(o3, o4, i7, i5, o6);
                        if (i3 == 0) { block = 3; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        ((api.java.util.Collection) o1).add(o2);
                        block = 3; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        o0 = api.java.util.ArrayList.$allocate();
                        i2 = 10;
                        i2 = api.n6.q.x(o1, i2);
                        ((api.java.util.ArrayList) o0).$init(i2);
                        o1 = ((api.java.lang.Iterable) o1).iterator();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        i2 = ((api.java.util.Iterator) o1).hasNext();
                        if (i2 == 0) { block = 12; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o2 = ((api.java.util.Iterator) o1).next();
                        o2 = bridge.Runtime.cast(o2, api.o3.Url.class);
                        o2 = ((api.o3.Url) o2).a();
                        ((api.java.util.Collection) o0).add(o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    block = 8; continue;
                case 11:
                    o1 = api.h.PcapManager.c;
                    o2 = "The error occurred while getting PCAP file names";
                    ((api.F2.Logger) o1).error(o2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                case 12:
                    return o0;
            }
        }
    }

    /** c()V */
    public static void c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        long l2 = 0L, l4 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.h.PcapManager) self).b();
                    o1 = api.h.Comparisons$b.$allocate();
                    ((api.h.Comparisons$b) o1).$init();
                    o0 = api.n6.q.S0(o0, o1);
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 5;
                    if (i1 >= i2) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 4;
                    o1 = ((api.java.util.List) o0).subList(i2, i1);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.h.PcapManager) self).fsAdapter;
                    o3 = ((api.o3.FileSystemAdapter) o4).j(o3);
                    ((api.o3.FileSystemAdapter) o4).m(o3);
                    block = 3; continue;
                case 5:
                    i1 = ((api.java.util.List) o0).size();
                    o1 = ((api.java.util.List) o0).subList(i2, i1);
                    o1 = api.n6.q.d1(o1);
                    o0 = api.n6.q.D0(o0, o1);
                case 6:
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                    l2 = 0L;
                case 7:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = ((api.h.PcapManager) self).fsAdapter;
                    o4 = ((api.o3.FileSystemAdapter) o5).j(o4);
                    l4 = ((api.o3.FileSystemAdapter) o5).k(o4);
                    l2 = l2 + l4;
                    block = 7; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    l4 = 209715200L;
                    i4 = Long.compare(l2, l4);
                    if (i4 <= 0) { block = 12; continue; }
                case 11:
                    o4 = ((api.h.PcapManager) self).fsAdapter;
                    o5 = ((api.java.util.List) o0).get(i1);
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o4 = ((api.o3.FileSystemAdapter) o4).j(o5);
                    o5 = ((api.h.PcapManager) self).fsAdapter;
                    l5 = ((api.o3.FileSystemAdapter) o5).k(o4);
                    l2 = l2 - l5;
                    o5 = ((api.h.PcapManager) self).fsAdapter;
                    ((api.o3.FileSystemAdapter) o5).m(o4);
                    i1 = i1 + 1;
                    block = 10; continue;
                case 12:
                    return;
            }
        }
    }
}
