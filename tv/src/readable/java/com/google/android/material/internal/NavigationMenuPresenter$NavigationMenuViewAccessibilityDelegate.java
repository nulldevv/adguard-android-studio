package com.google.android.material.internal;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$CollectionInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewAccessibilityDelegate;

/** NavigationMenuPresenter.java */
class NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate extends RecyclerViewAccessibilityDelegate {
    final NavigationMenuPresenter this$0;

    public NavigationMenuPresenter$NavigationMenuViewAccessibilityDelegate(NavigationMenuPresenter this$0, RecyclerView recyclerView) {
        super(recyclerView);
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat$CollectionInfoCompat.obtain(this.this$0.adapter.getRowCount(), 1, false));
    }
}
