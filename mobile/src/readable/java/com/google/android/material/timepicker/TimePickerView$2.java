package com.google.android.material.timepicker;

import android.view.MotionEvent;
import android.view.GestureDetector.SimpleOnGestureListener;
import com.google.android.material.timepicker.TimePickerView$OnDoubleTapListener;

/** TimePickerView.java */
class TimePickerView$2 extends SimpleOnGestureListener {
    final TimePickerView this$0;

    public TimePickerView$2(TimePickerView this$0) {
        this.this$0 = this$0;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        TimePickerView$OnDoubleTapListener onDoubleTapListener = TimePickerView.access$100(this.this$0);
        if (onDoubleTapListener != null) {
            onDoubleTapListener.onDoubleTap();
            return true;
        } else {
            return false;
        }
    }
}
