package lowered.Z8;

/** SegmentPool.kt (Z8.p) */
public final class SegmentPool {
    /** LZ8/p; */
    public static Object a;
    public static int MAX_SIZE;
    /** LZ8/o; */
    public static Object LOCK;
    public static int HASH_BUCKET_COUNT;
    /** [Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object[] hashBuckets;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z8.SegmentPool.$allocate();
                    ((api.Z8.SegmentPool) o0).$init();
                    api.Z8.SegmentPool.a = o0;
                    i0 = 0x10000;
                    api.Z8.SegmentPool.MAX_SIZE = i0;
                    o0 = api.Z8.Segment.$allocate();
                    i7 = 0;
                    o7 = null;
                    o2 = new byte[i7];
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = o0;
                    ((api.Z8.Segment) o1).$init(o2, i3, i4, i5, i6);
                    api.Z8.SegmentPool.LOCK = o0;
                    o0 = api.java.lang.Runtime.getRuntime();
                    i0 = ((api.java.lang.Runtime) o0).availableProcessors();
                    i0 = i0 * 2;
                    i0 = i0 + -1;
                    i0 = api.java.lang.Integer.highestOneBit(i0);
                    api.Z8.SegmentPool.HASH_BUCKET_COUNT = i0;
                    o1 = new api.java.util.concurrent.atomic.AtomicReference[i0];
                case 1:
                    if (i7 >= i0) { block = 3; continue; }
                case 2:
                    o2 = api.java.util.concurrent.atomic.AtomicReference.$allocate();
                    ((api.java.util.concurrent.atomic.AtomicReference) o2).$init();
                    ((Object[]) o1)[i7] = o2;
                    i7 = i7 + 1;
                    block = 1; continue;
                case 3:
                    api.Z8.SegmentPool.hashBuckets = o1;
                    return;
            }
        }
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(LZ8/o;)V */
    public static void b(Object segment) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "segment";
                    api.kotlin.jvm.internal.Intrinsics.g(segment, o0);
                    o0 = ((api.Z8.Segment) segment).f;
                    if (o0 != null) { block = 12; continue; }
                case 1:
                    o0 = ((api.Z8.Segment) segment).g;
                    if (o0 != null) { block = 12; continue; }
                case 2:
                    i0 = ((api.Z8.Segment) segment).d;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = api.Z8.SegmentPool.a;
                    o0 = ((api.Z8.SegmentPool) o0).a();
                    o1 = api.Z8.SegmentPool.LOCK;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o2 = bridge.Runtime.cast(o2, api.Z8.Segment.class);
                    if (o2 != o1) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    i1 = 0;
                    o1 = null;
                    if (o2 == null) { block = 8; continue; }
                case 7:
                    i3 = ((api.Z8.Segment) o2).c;
                    block = 9; continue;
                case 8:
                    i3 = i1;
                case 9:
                    i4 = api.Z8.SegmentPool.MAX_SIZE;
                    if (i3 < i4) { block = 11; continue; }
                case 10:
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o2);
                    return;
                case 11:
                    ((api.Z8.Segment) segment).f = o2;
                    ((api.Z8.Segment) segment).b = i1;
                    i3 = i3 + 8192;
                    ((api.Z8.Segment) segment).c = i3;
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(segment);
                    return;
                case 12:
                    segment = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) segment).$init(o0);
                    throw (Throwable) segment;
            }
        }
    }

    /** c()LZ8/o; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.Z8.SegmentPool.a;
                    o0 = ((api.Z8.SegmentPool) o0).a();
                    o1 = api.Z8.SegmentPool.LOCK;
                    o2 = ((api.java.util.concurrent.atomic.AtomicReference) o0).getAndSet(o1);
                    o2 = bridge.Runtime.cast(o2, api.Z8.Segment.class);
                    if (o2 != o1) { block = 2; continue; }
                case 1:
                    o0 = api.Z8.Segment.$allocate();
                    ((api.Z8.Segment) o0).$init();
                    return o0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o1);
                    o0 = api.Z8.Segment.$allocate();
                    ((api.Z8.Segment) o0).$init();
                    return o0;
                case 4:
                    o3 = ((api.Z8.Segment) o2).f;
                    ((api.java.util.concurrent.atomic.AtomicReference) o0).set(o3);
                    ((api.Z8.Segment) o2).f = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.Z8.Segment) o2).c = i0;
                    return o2;
            }
        }
    }

    /** a()Ljava/util/concurrent/atomic/AtomicReference; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        long l0 = 0L, l2 = 0L, l4 = 0L;
        o0 = api.java.lang.Thread.currentThread();
        l0 = ((api.java.lang.Thread) o0).getId();
        i2 = api.Z8.SegmentPool.HASH_BUCKET_COUNT;
        l2 = (long) i2;
        l4 = 1L;
        l2 = l2 - l4;
        l0 = l0 & l2;
        i0 = (int) l0;
        o1 = api.Z8.SegmentPool.hashBuckets;
        o0 = ((Object[]) o1)[i0];
        return o0;
    }
}
