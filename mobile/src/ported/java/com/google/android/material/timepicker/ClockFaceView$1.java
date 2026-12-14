package com.google.android.material.timepicker;

/** ClockFaceView.java */
class ClockFaceView$1 implements android.view.ViewTreeObserver.OnPreDrawListener {
    final com.google.android.material.timepicker.ClockFaceView this$0;

    public ClockFaceView$1(com.google.android.material.timepicker.ClockFaceView clockFaceView) {
        this.this$0 = clockFaceView;
    }

    public boolean onPreDraw() {
        com.google.android.material.timepicker.ClockFaceView clockFaceView = this.this$0;
        boolean flag = ((android.view.View) clockFaceView).isShown();
        if (flag) {
            com.google.android.material.timepicker.ClockFaceView clockFaceView2 = this.this$0;
            android.view.ViewTreeObserver viewTreeObserver = ((android.view.View) clockFaceView2).getViewTreeObserver();
            viewTreeObserver.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
            com.google.android.material.timepicker.ClockFaceView clockFaceView3 = this.this$0;
            int value = ((android.view.View) clockFaceView3).getHeight();
            int value2 = (value / 2);
            com.google.android.material.timepicker.ClockFaceView clockFaceView4 = this.this$0;
            com.google.android.material.timepicker.ClockHandView clockHandView = com.google.android.material.timepicker.ClockFaceView.access$000(clockFaceView4);
            int value3 = clockHandView.getSelectorRadius();
            int value4 = (value2 - value3);
            com.google.android.material.timepicker.ClockFaceView clockFaceView5 = this.this$0;
            int value5 = com.google.android.material.timepicker.ClockFaceView.access$100(clockFaceView5);
            int value6 = (value4 - value5);
            com.google.android.material.timepicker.ClockFaceView clockFaceView6 = this.this$0;
            clockFaceView6.setRadius(value6);
            return true;
        }
        return true;
    }
}
