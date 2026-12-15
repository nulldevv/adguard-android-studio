package com.google.android.material.appbar;

import android.view.View;
import android.widget.ScrollView;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.android.material.appbar.AppBarLayout$BaseBehavior;

/** AppBarLayout.java */
class AppBarLayout$BaseBehavior$2 extends AccessibilityDelegateCompat {
    final AppBarLayout$BaseBehavior this$0;

    public AppBarLayout$BaseBehavior$2(AppBarLayout$BaseBehavior this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setScrollable(AppBarLayout$BaseBehavior.access$000(this.this$0));
        accessibilityNodeInfoCompat.setClassName(ScrollView.class.getName());
    }
}
