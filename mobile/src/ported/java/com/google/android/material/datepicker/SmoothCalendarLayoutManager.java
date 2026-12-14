package com.google.android.material.datepicker;

/** SmoothCalendarLayoutManager.java */
class SmoothCalendarLayoutManager extends androidx.recyclerview.widget.LinearLayoutManager {
    private static final float MILLISECONDS_PER_INCH = 100.0f;

    public SmoothCalendarLayoutManager(android.content.Context context, int value, boolean flag) {
        super(context, value, flag);
    }

    public void smoothScrollToPosition(androidx.recyclerview.widget.RecyclerView recyclerView, androidx.recyclerview.widget.RecyclerView$State state, int value) {
        android.content.Context context = ((android.view.View) recyclerView).getContext();
        com.google.android.material.datepicker.SmoothCalendarLayoutManager$1 item = new com.google.android.material.datepicker.SmoothCalendarLayoutManager$1(this, context);
        ((androidx.recyclerview.widget.RecyclerView$SmoothScroller) item).setTargetPosition(value);
        this.startSmoothScroll((androidx.recyclerview.widget.RecyclerView$SmoothScroller) item);
    }
}
