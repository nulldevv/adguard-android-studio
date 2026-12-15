package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/** TimePickerTextInputPresenter.java */
class TimePickerTextInputPresenter$4 extends ClickActionDelegate {
    final TimePickerTextInputPresenter this$0;
    final TimeModel val$time;

    public TimePickerTextInputPresenter$4(TimePickerTextInputPresenter this$0, Context context, int number, TimeModel val$time) {
        super(context, number);
        this.this$0 = this$0;
        this.val$time = val$time;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setContentDescription(
            view.getResources().getString(this.val$time.getHourContentDescriptionResId(), new Object[]{String.valueOf(this.val$time.getHourForDisplay())})
        );
    }
}
