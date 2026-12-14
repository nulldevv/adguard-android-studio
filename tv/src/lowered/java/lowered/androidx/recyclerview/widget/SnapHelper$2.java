package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.SnapHelper$2 */
public final class SnapHelper$2 {
    /** Landroidx/recyclerview/widget/SnapHelper; */
    public Object this$0;

    /** <init>(Landroidx/recyclerview/widget/SnapHelper;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.SnapHelper$2) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.LinearSmoothScroller) self).$init(arg2);
        return;
    }

    /** calculateSpeedPerPixel(Landroid/util/DisplayMetrics;)F */
    public static float calculateSpeedPerPixel(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        iA1 = ((api.android.util.DisplayMetrics) arg1).densityDpi;
        iA1 = Float.floatToRawIntBits((float) iA1);
        i0 = 0x42c80000;
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(iA1));
        return Float.intBitsToFloat(i0);
    }

    /** onTargetFound(Landroid/view/View;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/recyclerview/widget/RecyclerView$SmoothScroller$Action;)V */
    public static void onTargetFound(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.androidx.recyclerview.widget.SnapHelper$2) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.SnapHelper) arg2).mRecyclerView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) o0).getLayoutManager();
                    arg1 = ((api.androidx.recyclerview.widget.SnapHelper) arg2).calculateDistanceToFinalSnap(o0, arg1);
                    iA2 = 0;
                    arg2 = null;
                    iA2 = ((int[]) arg1)[iA2];
                    i0 = 1;
                    iA1 = ((int[]) arg1)[i0];
                    i0 = api.java.lang.Math.abs(iA2);
                    i1 = api.java.lang.Math.abs(iA1);
                    i0 = api.java.lang.Math.max(i0, i1);
                    i0 = ((api.androidx.recyclerview.widget.LinearSmoothScroller) self).calculateTimeForDeceleration(i0);
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.recyclerview.widget.LinearSmoothScroller) self).mDecelerateInterpolator;
                    ((api.androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action) arg3).update(iA2, iA1, i0, o1);
                case 4:
                    return;
            }
        }
    }
}
