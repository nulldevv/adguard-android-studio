package com.google.android.material.datepicker;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView$State;

/** MaterialCalendar.java */
class MaterialCalendar$2 extends SmoothCalendarLayoutManager {
    final MaterialCalendar this$0;
    final int val$orientation;

    public MaterialCalendar$2(MaterialCalendar this$0, Context context, int number, boolean flag, int val$orientation) {
        super(context, number, flag);
        this.this$0 = this$0;
        this.val$orientation = val$orientation;
    }

    public void calculateExtraLayoutSpace(RecyclerView$State state, int[] indices) {
        if (this.val$orientation == 0) {
            indices[0] = MaterialCalendar.access$000(this.this$0).getWidth();
            indices[1] = MaterialCalendar.access$000(this.this$0).getWidth();
        } else {
            indices[0] = MaterialCalendar.access$000(this.this$0).getHeight();
            indices[1] = MaterialCalendar.access$000(this.this$0).getHeight();
        }
    }
}
