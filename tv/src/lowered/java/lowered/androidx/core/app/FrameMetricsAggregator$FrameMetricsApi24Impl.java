package lowered.androidx.core.app;

/** FrameMetricsAggregator.java (androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) */
public final class FrameMetricsAggregator$FrameMetricsApi24Impl {
    public static final int NANOS_PER_MS = 1000000;
    public static final int NANOS_ROUNDING_VALUE = 500000;
    /** Landroid/os/Handler; */
    public static Object sHandler;
    /** Landroid/os/HandlerThread; */
    public static Object sHandlerThread;
    /** Ljava/util/ArrayList; */
    public Object mActivities;
    /** Landroid/view/Window$OnFrameMetricsAvailableListener; */
    public Object mListener;
    /** [Landroid/util/SparseIntArray; */
    public Object[] mMetrics;
    public int mTrackingFlags;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl) self).$init();
        i0 = 9;
        o0 = new api.android.util.SparseIntArray[i0];
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities = o0;
        o0 = api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1.$allocate();
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) o0).$init(self);
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mListener = o0;
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mTrackingFlags = arg1;
        return;
    }

    /** add(Landroid/app/Activity;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.sHandlerThread;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.os.HandlerThread.$allocate();
                    o1 = "FrameMetricsAggregator";
                    ((api.android.os.HandlerThread) o0).$init(o1);
                    api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.sHandlerThread = o0;
                    ((api.java.lang.Thread) o0).start();
                    o0 = api.android.os.Handler.$allocate();
                    o1 = api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.sHandlerThread;
                    o1 = ((api.android.os.HandlerThread) o1).getLooper();
                    ((api.android.os.Handler) o0).$init(o1);
                    api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.sHandler = o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 8;
                    if (i0 > i1) { block = 8; continue; }
                case 4:
                    o1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics;
                    o2 = ((Object[]) o1)[i0];
                    if (o2 != null) { block = 7; continue; }
                case 5:
                    i2 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mTrackingFlags;
                    i3 = 1;
                    i3 = i3 << i0;
                    i2 = i2 & i3;
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.android.util.SparseIntArray.$allocate();
                    ((api.android.util.SparseIntArray) o2).$init();
                    ((Object[]) o1)[i0] = o2;
                case 7:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    o0 = ((api.android.app.Activity) arg1).getWindow();
                    o1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mListener;
                    o2 = api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.sHandler;
                    ((api.android.view.Window) o0).addOnFrameMetricsAvailableListener(o1, o2);
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities;
                    o1 = api.java.lang.ref.WeakReference.$allocate();
                    ((api.java.lang.ref.WeakReference) o1).$init(arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
            }
        }
    }

    /** addDurationItem(Landroid/util/SparseIntArray;J)V */
    public static void addDurationItem(Object self, Object arg1, long arg2) throws Throwable {
        int i0 = 0, iA2 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    l0 = 500000L;
                    l0 = l0 + arg2;
                    l2 = 1000000L;
                    l0 = l0 / l2;
                    i0 = (int) l0;
                    l1 = 0L;
                    iA2 = Long.compare(arg2, l1);
                    if (iA2 < 0) { block = 3; continue; }
                case 2:
                    iA2 = ((api.android.util.SparseIntArray) arg1).get(i0);
                    iA2 = iA2 + 1;
                    ((api.android.util.SparseIntArray) arg1).put(i0, iA2);
                case 3:
                    return;
            }
        }
    }

    /** getMetrics()[Landroid/util/SparseIntArray; */
    public static Object getMetrics(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics;
        return o0;
    }

    /** remove(Landroid/app/Activity;)[Landroid/util/SparseIntArray; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o1).get();
                    if (o2 != arg1) { block = 1; continue; }
                case 3:
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities;
                    ((api.java.util.ArrayList) o0).remove(o1);
                case 4:
                    arg1 = ((api.android.app.Activity) arg1).getWindow();
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mListener;
                    ((api.android.view.Window) arg1).removeOnFrameMetricsAvailableListener(o0);
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics;
                    return arg1;
            }
        }
    }

    /** reset()[Landroid/util/SparseIntArray; */
    public static Object reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics;
        i1 = 9;
        o1 = new api.android.util.SparseIntArray[i1];
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics = o1;
        return o0;
    }

    /** stop()[Landroid/util/SparseIntArray; */
    public static Object stop(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities;
                    i0 = ((api.java.util.ArrayList) o0).size();
                    i0 = i0 + -1;
                case 1:
                    if (i0 < 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities;
                    o1 = ((api.java.util.ArrayList) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.ref.WeakReference.class);
                    o2 = ((api.java.lang.ref.Reference) o1).get();
                    o2 = bridge.Runtime.cast(o2, api.android.app.Activity.class);
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.android.app.Activity) o2).getWindow();
                    o2 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mListener;
                    ((api.android.view.Window) o1).removeOnFrameMetricsAvailableListener(o2);
                    o1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mActivities;
                    ((api.java.util.ArrayList) o1).remove(i0);
                case 4:
                    i0 = i0 + -1;
                    block = 1; continue;
                case 5:
                    o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) self).mMetrics;
                    return o0;
            }
        }
    }
}
