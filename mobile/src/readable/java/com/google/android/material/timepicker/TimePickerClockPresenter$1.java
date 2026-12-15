package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** TimePickerClockPresenter.java */
class TimePickerClockPresenter$1 extends ClickActionDelegate {
    final TimePickerClockPresenter this$0;

    public TimePickerClockPresenter$1(TimePickerClockPresenter this$0, Context context, int number) {
        super(context, number);
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContentDescription(
            view.getResources()
                .getString(
                    TimePickerClockPresenter.access$000(this.this$0).getHourContentDescriptionResId(),
                    new Object[]{String.valueOf(TimePickerClockPresenter.access$000(this.this$0).getHourForDisplay())}
                )
        );
    }
}
