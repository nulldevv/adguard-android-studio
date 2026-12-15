package lowered.n4;

/** Timeline.kt (n4.m) */
public final class Timeline {
    /** Ljava/util/List; */
    public Object entries;
    /** Ln4/n; */
    public Object newestPoint;

    /** <init>(Ljava/util/List;)V */
    public static void initialize(Object self, Object entries) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "entries";
                    api.kotlin.jvm.internal.Intrinsics.g(entries, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.n4.Timeline) self).entries = entries;
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(entries, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    entries = ((api.java.lang.Iterable) entries).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) entries).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) entries).next();
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o1).c();
                    o1 = bridge.Runtime.cast(o1, api.n4.TimelinePoint.class);
                    i1 = ((api.n4.TimelinePoint) o1).b();
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    entries = api.f7.q.c0(o0);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, entries);
                    if (iA1 == 0) { block = 10; continue; }
                case 4:
                    entries = api.f7.q.R0(o0);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, entries);
                    if (iA1 == 0) { block = 9; continue; }
                case 5:
                    entries = ((api.n4.Timeline) self).entries;
                    entries = api.f7.q.n0(entries);
                    entries = bridge.Runtime.cast(entries, api.e7.Tuples$n.class);
                    if (entries == null) { block = 7; continue; }
                case 6:
                    entries = ((api.e7.Tuples$n) entries).c();
                    entries = bridge.Runtime.cast(entries, api.n4.TimelinePoint.class);
                    block = 8; continue;
                case 7:
                    iA1 = 0;
                    entries = null;
                case 8:
                    ((api.n4.Timeline) self).newestPoint = entries;
                    return;
                case 9:
                    entries = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) entries).$init();
                    o1 = "Timeline points must be declared newest first, got ";
                    ((api.java.lang.StringBuilder) entries).append(o1);
                    ((api.java.lang.StringBuilder) entries).append$2(o0);
                    entries = ((api.java.lang.StringBuilder) entries).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    entries = ((api.java.lang.Object) entries).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(entries);
                    throw (Throwable) o0;
                case 10:
                    entries = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) entries).$init();
                    o1 = "Timeline point ids must be unique, got ";
                    ((api.java.lang.StringBuilder) entries).append(o1);
                    ((api.java.lang.StringBuilder) entries).append$2(o0);
                    entries = ((api.java.lang.StringBuilder) entries).$toString();
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    entries = ((api.java.lang.Object) entries).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(entries);
                    throw (Throwable) o0;
            }
        }
    }

    /** <init>([Le7/n;)V */
    public static void initialize$2(Object self, Object entries) throws Throwable {
        Object o0 = null;
        o0 = "entries";
        api.kotlin.jvm.internal.Intrinsics.g(entries, o0);
        entries = api.f7.i.y0(entries);
        ((api.n4.Timeline) self).$init(entries);
        return;
    }

    /** a()Ln4/n; */
    public static Object getNewestPoint(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.n4.Timeline) self).newestPoint;
        return o0;
    }

    /** b(I)Ljava/util/List; */
    public static Object b(Object self, int fromPointId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.Timeline) self).entries;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.n4.TimelinePoint.class);
                    i3 = ((api.n4.TimelinePoint) o3).b();
                    if (fromPointId > i3) { block = 4; continue; }
                case 3:
                    ((api.java.util.ArrayList) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = api.f7.q.y0(o1);
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    if (o0 == null) { block = 8; continue; }
                case 5:
                    o0 = ((api.e7.Tuples$n) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.n4.TimelinePoint.class);
                    if (o0 == null) { block = 8; continue; }
                case 6:
                    i0 = ((api.n4.TimelinePoint) o0).b();
                    if (i0 != fromPointId) { block = 8; continue; }
                case 7:
                    fromPointId = 1;
                    oA1 = api.f7.q.e0(o1, fromPointId);
                    oA1 = api.f7.q.K0(oA1);
                    return oA1;
                case 8:
                    fromPointId = 0;
                    oA1 = null;
                    return oA1;
            }
        }
    }

    /** c(I)Ln4/n; */
    public static Object c(Object self, int id) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.n4.Timeline) self).entries;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o3 = ((api.e7.Tuples$n) o3).c();
                    o3 = bridge.Runtime.cast(o3, api.n4.TimelinePoint.class);
                    i3 = ((api.n4.TimelinePoint) o3).b();
                    if (i3 != id) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    oA1 = ((api.e7.Tuples$n) o1).c();
                    o2 = oA1;
                    o2 = bridge.Runtime.cast(o2, api.n4.TimelinePoint.class);
                case 7:
                    return o2;
            }
        }
    }
}
