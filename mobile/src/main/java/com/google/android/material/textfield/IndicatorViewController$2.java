package com.google.android.material.textfield;

import android.view.View;
import android.view.View.AccessibilityDelegate;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;

/** IndicatorViewController.java */
class IndicatorViewController$2 extends AccessibilityDelegate {
    final IndicatorViewController this$0;

    public IndicatorViewController$2(IndicatorViewController this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        EditText editText = IndicatorViewController.access$300(this.this$0).getEditText();
        if (editText != null) {
            accessibilityNodeInfo.setLabeledBy(editText);
        }
    }
}
