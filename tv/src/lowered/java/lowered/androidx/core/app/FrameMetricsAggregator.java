package lowered.androidx.core.app;

/** androidx.core.app.FrameMetricsAggregator */
public final class FrameMetricsAggregator {
    public static final int ANIMATION_DURATION = 256;
    public static final int ANIMATION_INDEX = 8;
    public static final int COMMAND_DURATION = 32;
    public static final int COMMAND_INDEX = 5;
    public static final int DELAY_DURATION = 128;
    public static final int DELAY_INDEX = 7;
    public static final int DRAW_DURATION = 8;
    public static final int DRAW_INDEX = 3;
    public static final int EVERY_DURATION = 511;
    public static final int INPUT_DURATION = 2;
    public static final int INPUT_INDEX = 1;
    public static final int LAST_INDEX = 8;
    public static final int LAYOUT_MEASURE_DURATION = 4;
    public static final int LAYOUT_MEASURE_INDEX = 2;
    public static final int SWAP_DURATION = 64;
    public static final int SWAP_INDEX = 6;
    public static final int SYNC_DURATION = 16;
    public static final int SYNC_INDEX = 4;
    public static final int TOTAL_DURATION = 1;
    public static int TOTAL_INDEX;
    /** Landroidx/core/app/FrameMetricsAggregator$FrameMetricsBaseImpl; */
    public Object mInstance;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.core.app.FrameMetricsAggregator) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl.$allocate();
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) o0).$init(arg1);
        ((api.androidx.core.app.FrameMetricsAggregator) self).mInstance = o0;
        return;
    }

    /** add(Landroid/app/Activity;)V */
    public static void add(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator) self).mInstance;
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl) o0).add(arg1);
        return;
    }

    /** getMetrics()[Landroid/util/SparseIntArray; */
    public static Object getMetrics(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator) self).mInstance;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl) o0).getMetrics();
        return o0;
    }

    /** remove(Landroid/app/Activity;)[Landroid/util/SparseIntArray; */
    public static Object remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator) self).mInstance;
        arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl) o0).remove(arg1);
        return arg1;
    }

    /** reset()[Landroid/util/SparseIntArray; */
    public static Object reset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator) self).mInstance;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl) o0).reset();
        return o0;
    }

    /** stop()[Landroid/util/SparseIntArray; */
    public static Object stop(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator) self).mInstance;
        o0 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsBaseImpl) o0).stop();
        return o0;
    }
}
