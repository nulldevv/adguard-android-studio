package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$State;
import androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action;

/** PagerSnapHelper.java */
class PagerSnapHelper$1 extends LinearSmoothScroller {
    final PagerSnapHelper this$0;

    public PagerSnapHelper$1(PagerSnapHelper this$0, Context context) {
        super(context);
        this.this$0 = this$0;
    }

    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0F / displayMetrics.densityDpi;
    }

    public int calculateTimeForScrolling(int number) {
        return Math.min(100, super.calculateTimeForScrolling(number));
    }

    public void onTargetFound(View view, RecyclerView$State state, RecyclerView$SmoothScroller$Action action) {
        PagerSnapHelper pagerSnapHelper = this.this$0;
        int[] indices = pagerSnapHelper.calculateDistanceToFinalSnap(pagerSnapHelper.mRecyclerView.getLayoutManager(), view);
        int number = indices[0];
        int number2 = indices[1];
        int number3 = this.calculateTimeForDeceleration(Math.max(Math.abs(number), Math.abs(number2)));
        if (number3 > 0) {
            action.update(number, number2, number3, super.mDecelerateInterpolator);
        }
    }
}
