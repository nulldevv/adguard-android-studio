package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView$State;
import androidx.recyclerview.widget.RecyclerView$SmoothScroller$Action;

/** SnapHelper.java */
class SnapHelper$2 extends LinearSmoothScroller {
    final SnapHelper this$0;

    public SnapHelper$2(SnapHelper this$0, Context context) {
        super(context);
        this.this$0 = this$0;
    }

    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0F / displayMetrics.densityDpi;
    }

    public void onTargetFound(View view, RecyclerView$State state, RecyclerView$SmoothScroller$Action action) {
        SnapHelper snapHelper = this.this$0;
        RecyclerView recyclerView = snapHelper.mRecyclerView;
        if (recyclerView != null) {
            int[] indices = snapHelper.calculateDistanceToFinalSnap(recyclerView.getLayoutManager(), view);
            int number = indices[0];
            int number2 = indices[1];
            int number3 = this.calculateTimeForDeceleration(Math.max(Math.abs(number), Math.abs(number2)));
            if (number3 > 0) {
                action.update(number, number2, number3, super.mDecelerateInterpolator);
            }
        }
    }
}
