package com.google.android.material.timepicker;

/** TimePickerView.java */
class TimePickerView$3 implements android.view.View.OnTouchListener {
    final com.google.android.material.timepicker.TimePickerView this$0;
    final android.view.GestureDetector val$gestureDetector;

    public TimePickerView$3(com.google.android.material.timepicker.TimePickerView timePickerView, android.view.GestureDetector gestureDetector) {
        this.this$0 = timePickerView;
        this.val$gestureDetector = gestureDetector;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        android.widget.Checkable checkable = (android.widget.Checkable) view;
        boolean flag = checkable.isChecked();
        if (!flag) {
            return false;
        }
        android.view.GestureDetector gestureDetector = this.val$gestureDetector;
        return gestureDetector.onTouchEvent(motionEvent);
    }
}
