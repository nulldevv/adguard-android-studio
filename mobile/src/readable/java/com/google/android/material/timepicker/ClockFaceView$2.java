package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat;
import com.google.android.material.R.id;

/** ClockFaceView.java */
class ClockFaceView$2 extends AccessibilityDelegateCompat {
    final ClockFaceView this$0;

    public ClockFaceView$2(ClockFaceView this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        int number = (Integer)view.getTag(id.material_value_index);
        if (number > 0) {
            accessibilityNodeInfoCompat.setTraversalAfter((View)ClockFaceView.access$200(this.this$0).get(number - 1));
        }

        accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(0, 1, number, 1, false, view.isSelected()));
        accessibilityNodeInfoCompat.setClickable(true);
        accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLICK);
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        if (number == 16) {
            long number2 = SystemClock.uptimeMillis();
            view.getHitRect(ClockFaceView.access$300(this.this$0));
            float amount = ClockFaceView.access$300(this.this$0).centerX();
            float amount2 = ClockFaceView.access$300(this.this$0).centerY();
            ClockFaceView.access$000(this.this$0).onTouchEvent(MotionEvent.obtain(number2, number2, 0, amount, amount2, 0));
            ClockFaceView.access$000(this.this$0).onTouchEvent(MotionEvent.obtain(number2, number2, 1, amount, amount2, 0));
            return true;
        } else {
            return super.performAccessibilityAction(view, number, bundle);
        }
    }
}
