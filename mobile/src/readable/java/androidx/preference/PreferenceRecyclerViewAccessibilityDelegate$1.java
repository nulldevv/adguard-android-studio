package androidx.preference;

import android.os.Bundle;
import android.view.View;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView$Adapter;

/** PreferenceRecyclerViewAccessibilityDelegate.java */
class PreferenceRecyclerViewAccessibilityDelegate$1 extends AccessibilityDelegateCompat {
    final PreferenceRecyclerViewAccessibilityDelegate this$0;

    public PreferenceRecyclerViewAccessibilityDelegate$1(PreferenceRecyclerViewAccessibilityDelegate this$0) {
        this.this$0 = this$0;
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.this$0.mDefaultItemDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        int childAdapterPosition = this.this$0.mRecyclerView.getChildAdapterPosition(view);
        RecyclerView$Adapter adapter = this.this$0.mRecyclerView.getAdapter();
        if (adapter instanceof PreferenceGroupAdapter) {
            Preference preference = ((PreferenceGroupAdapter)adapter).getItem(childAdapterPosition);
            if (preference != null) {
                preference.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoCompat);
            }
        }
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        return this.this$0.mDefaultItemDelegate.performAccessibilityAction(view, number, bundle);
    }
}
