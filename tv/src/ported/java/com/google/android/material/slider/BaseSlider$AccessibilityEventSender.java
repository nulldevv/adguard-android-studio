package com.google.android.material.slider;

/** BaseSlider.java */
class BaseSlider$AccessibilityEventSender implements Runnable {
    final com.google.android.material.slider.BaseSlider this$0;
    int virtualViewId;

    private BaseSlider$AccessibilityEventSender(com.google.android.material.slider.BaseSlider baseSlider) {
        this.this$0 = baseSlider;
        this.virtualViewId = -1;
    }

    public BaseSlider$AccessibilityEventSender(com.google.android.material.slider.BaseSlider baseSlider, com.google.android.material.slider.BaseSlider$1 item) {
        this(baseSlider);
    }

    public void run() {
        com.google.android.material.slider.BaseSlider baseSlider = this.this$0;
        com.google.android.material.slider.BaseSlider$AccessibilityHelper accessibilityHelper = com.google.android.material.slider.BaseSlider.access$200(baseSlider);
        int value = this.virtualViewId;
        ((androidx.customview.widget.ExploreByTouchHelper) accessibilityHelper).sendEventForVirtualView(value, 4);
    }

    public void setVirtualViewId(int value) {
        this.virtualViewId = value;
    }
}
