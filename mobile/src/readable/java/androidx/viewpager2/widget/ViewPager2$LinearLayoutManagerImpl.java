package androidx.viewpager2.widget;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$Recycler;
import androidx.recyclerview.widget.RecyclerView$State;

/** ViewPager2.java */
class ViewPager2$LinearLayoutManagerImpl extends LinearLayoutManager {
    final ViewPager2 this$0;

    public ViewPager2$LinearLayoutManagerImpl(ViewPager2 this$0, Context context) {
        super(context);
        this.this$0 = this$0;
    }

    public void calculateExtraLayoutSpace(RecyclerView$State state, int[] indices) {
        int offscreenPageLimit = this.this$0.getOffscreenPageLimit();
        if (offscreenPageLimit == -1) {
            super.calculateExtraLayoutSpace(state, indices);
        } else {
            offscreenPageLimit = this.this$0.getPageSize() * offscreenPageLimit;
            indices[0] = offscreenPageLimit;
            indices[1] = offscreenPageLimit;
        }
    }

    public void onInitializeAccessibilityNodeInfo(RecyclerView$Recycler recycler, RecyclerView$State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        super.onInitializeAccessibilityNodeInfo(recycler, state, accessibilityNodeInfoCompat);
        this.this$0.mAccessibilityProvider.onLmInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
    }

    public boolean performAccessibilityAction(RecyclerView$Recycler recycler, RecyclerView$State state, int number, Bundle bundle) {
        return this.this$0.mAccessibilityProvider.handlesLmPerformAccessibilityAction(number)
            ? this.this$0.mAccessibilityProvider.onLmPerformAccessibilityAction(number)
            : super.performAccessibilityAction(recycler, state, number, bundle);
    }

    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean flag, boolean flag2) {
        return false;
    }
}
