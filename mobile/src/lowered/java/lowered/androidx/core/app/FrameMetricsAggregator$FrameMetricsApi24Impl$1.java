package lowered.androidx.core.app;

/** androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1 */
public final class FrameMetricsAggregator$FrameMetricsApi24Impl$1 {
    /** Landroidx/core/app/FrameMetricsAggregator$FrameMetricsApi24Impl; */
    public Object this$0;

    /** <init>(Landroidx/core/app/FrameMetricsAggregator$FrameMetricsApi24Impl;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0 = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** onFrameMetricsAvailable(Landroid/view/Window;Landroid/view/FrameMetrics;I)V */
    public static void onFrameMetricsAvailable(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o1 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l0 = 0L, l3 = 0L, l4 = 0L, l5 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    i0 = 1;
                    arg3 = arg3 & i0;
                    i1 = 0;
                    o1 = null;
                    i2 = 8;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i1];
                    l3 = ((api.android.view.FrameMetrics) arg2).getMetric(i2);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l3);
                case 2:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    i3 = 2;
                    arg3 = arg3 & i3;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i0];
                    l4 = ((api.android.view.FrameMetrics) arg2).getMetric(i0);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l4);
                case 4:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    i0 = 4;
                    arg3 = arg3 & i0;
                    i4 = 3;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i3];
                    l5 = ((api.android.view.FrameMetrics) arg2).getMetric(i4);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l5);
                case 6:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    arg3 = arg3 & i2;
                    if (arg3 == 0) { block = 8; continue; }
                case 7:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i4];
                    l4 = ((api.android.view.FrameMetrics) arg2).getMetric(i0);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l4);
                case 8:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    arg3 = arg3 & 16;
                    i4 = 5;
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i0];
                    l5 = ((api.android.view.FrameMetrics) arg2).getMetric(i4);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l5);
                case 10:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    arg3 = arg3 & 64;
                    i0 = 7;
                    i5 = 6;
                    if (arg3 == 0) { block = 12; continue; }
                case 11:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i5];
                    l6 = ((api.android.view.FrameMetrics) arg2).getMetric(i0);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l6);
                case 12:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    arg3 = arg3 & 32;
                    if (arg3 == 0) { block = 14; continue; }
                case 13:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i4];
                    l4 = ((api.android.view.FrameMetrics) arg2).getMetric(i5);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l4);
                case 14:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    arg3 = arg3 & 128;
                    if (arg3 == 0) { block = 16; continue; }
                case 15:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i0];
                    l0 = ((api.android.view.FrameMetrics) arg2).getMetric(i1);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l0);
                case 16:
                    arg1 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl$1) self).this$0;
                    arg3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mTrackingFlags;
                    arg3 = arg3 & 256;
                    if (arg3 == 0) { block = 18; continue; }
                case 17:
                    oA3 = ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).mMetrics;
                    oA3 = ((Object[]) oA3)[i2];
                    l0 = ((api.android.view.FrameMetrics) arg2).getMetric(i3);
                    ((api.androidx.core.app.FrameMetricsAggregator$FrameMetricsApi24Impl) arg1).addDurationItem(oA3, l0);
                case 18:
                    return;
            }
        }
    }
}
