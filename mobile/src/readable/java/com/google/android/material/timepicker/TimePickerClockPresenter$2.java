package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R.string;

/** TimePickerClockPresenter.java */
class TimePickerClockPresenter$2 extends ClickActionDelegate {
    final TimePickerClockPresenter this$0;

    public TimePickerClockPresenter$2(TimePickerClockPresenter this$0, Context context, int number) {
        super(context, number);
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContentDescription(
            view.getResources().getString(string.material_minute_suffix, new Object[]{String.valueOf(TimePickerClockPresenter.access$000(this.this$0).minute)})
        );
    }
}
