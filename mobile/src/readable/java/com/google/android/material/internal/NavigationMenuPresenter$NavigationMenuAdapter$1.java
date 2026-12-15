package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionItemInfoCompat;
import com.google.android.material.internal.NavigationMenuPresenter$NavigationMenuAdapter;

/** NavigationMenuPresenter.java */
class NavigationMenuPresenter$NavigationMenuAdapter$1 extends AccessibilityDelegateCompat {
    final NavigationMenuPresenter$NavigationMenuAdapter this$1;
    final boolean val$isHeader;
    final int val$position;

    public NavigationMenuPresenter$NavigationMenuAdapter$1(NavigationMenuPresenter$NavigationMenuAdapter this$1, int val$position, boolean val$isHeader) {
        this.this$1 = this$1;
        this.val$position = val$position;
        this.val$isHeader = val$isHeader;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCollectionItemInfo(
            AccessibilityNodeInfoCompat$CollectionItemInfoCompat.obtain(NavigationMenuPresenter$NavigationMenuAdapter.access$100(this.this$1, this.val$position), 1, 1, 1, this.val$isHeader, view.isSelected())
        );
    }
}
