package com.google.android.material.datepicker;

import android.content.Context;
import android.util.DisplayMetrics;
import androidx.recyclerview.widget.LinearSmoothScroller;

/** SmoothCalendarLayoutManager.java */
class SmoothCalendarLayoutManager$1 extends LinearSmoothScroller {
    final SmoothCalendarLayoutManager this$0;

    public SmoothCalendarLayoutManager$1(SmoothCalendarLayoutManager this$0, Context context) {
        super(context);
        this.this$0 = this$0;
    }

    public float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
        return 100.0F / displayMetrics.densityDpi;
    }
}
