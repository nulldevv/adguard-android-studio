package androidx.core.view;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.AccessibilityDelegate;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat;
import java.util.List;

/** AccessibilityDelegateCompat.java */
final class AccessibilityDelegateCompat$AccessibilityDelegateAdapter extends AccessibilityDelegate {
    final AccessibilityDelegateCompat mCompat;

    public AccessibilityDelegateCompat$AccessibilityDelegateAdapter(AccessibilityDelegateCompat mCompat) {
        this.mCompat = mCompat;
    }

    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.mCompat.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProviderCompat accessibilityNodeProvider = this.mCompat.getAccessibilityNodeProvider(view);
        AccessibilityNodeProvider accessibilityNodeProvider2;
        if (accessibilityNodeProvider != null) {
            accessibilityNodeProvider2 = (AccessibilityNodeProvider)accessibilityNodeProvider.getProvider();
        } else {
            accessibilityNodeProvider2 = null;
        }

        return accessibilityNodeProvider2;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mCompat.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
        accessibilityNodeInfoCompat.setScreenReaderFocusable(ViewCompat.isScreenReaderFocusable(view));
        accessibilityNodeInfoCompat.setHeading(ViewCompat.isAccessibilityHeading(view));
        accessibilityNodeInfoCompat.setPaneTitle(ViewCompat.getAccessibilityPaneTitle(view));
        accessibilityNodeInfoCompat.setStateDescription(ViewCompat.getStateDescription(view));
        this.mCompat.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
        accessibilityNodeInfoCompat.addSpansToExtras(accessibilityNodeInfo.getText(), view);
        List actionList = AccessibilityDelegateCompat.getActionList(view);

        for (int index = 0; index < actionList.size(); index++) {
            accessibilityNodeInfoCompat.addAction((AccessibilityNodeInfoCompat$AccessibilityActionCompat)actionList.get(index));
        }
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mCompat.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.mCompat.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        return this.mCompat.performAccessibilityAction(view, number, bundle);
    }

    public void sendAccessibilityEvent(View view, int number) {
        this.mCompat.sendAccessibilityEvent(view, number);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.mCompat.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
