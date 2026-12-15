package com.google.android.material.datepicker;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.R.string;

/** MaterialCalendar.java */
class MaterialCalendar$6 extends AccessibilityDelegateCompat {
    final MaterialCalendar this$0;

    public MaterialCalendar$6(MaterialCalendar this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        String string2;
        if (MaterialCalendar.access$500(this.this$0).getVisibility() == 0) {
            string2 = this.this$0.getString(string.mtrl_picker_toggle_to_year_selection);
        } else {
            string2 = this.this$0.getString(string.mtrl_picker_toggle_to_day_selection);
        }

        accessibilityNodeInfoCompat.setHintText(string2);
    }
}
