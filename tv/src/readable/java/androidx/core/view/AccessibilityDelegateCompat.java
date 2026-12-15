package androidx.core.view;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.View.AccessibilityDelegate;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeProvider;
import androidx.core.R.id;
import androidx.core.view.AccessibilityDelegateCompat$AccessibilityDelegateAdapter;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityNodeProviderCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;

public class AccessibilityDelegateCompat {
    private static final AccessibilityDelegate DEFAULT_DELEGATE = new AccessibilityDelegate();
    private final AccessibilityDelegate mBridge;
    private final AccessibilityDelegate mOriginalDelegate;

    public AccessibilityDelegateCompat() {
        this(DEFAULT_DELEGATE);
    }

    public AccessibilityDelegateCompat(AccessibilityDelegate mOriginalDelegate) {
        this.mOriginalDelegate = mOriginalDelegate;
        this.mBridge = new AccessibilityDelegateCompat$AccessibilityDelegateAdapter(this);
    }

    public static List getActionList(View view) {
        List list = (List)view.getTag(id.tag_accessibility_actions);
        List list2 = list;
        if (list == null) {
            list2 = Collections.emptyList();
        }

        return list2;
    }

    private boolean isSpanStillValid(ClickableSpan clickableSpan, View view) {
        if (clickableSpan != null) {
            ClickableSpan[] clickableSpans = AccessibilityNodeInfoCompat.getClickableSpans(view.createAccessibilityNodeInfo().getText());

            for (int index = 0; clickableSpans != null && index < clickableSpans.length; index++) {
                if (clickableSpan.equals(clickableSpans[index])) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean performClickableSpanAction(int number, View view) {
        SparseArray sparseArray = (SparseArray)view.getTag(id.tag_accessibility_clickable_spans);
        if (sparseArray != null) {
            WeakReference weakReference = (WeakReference)sparseArray.get(number);
            if (weakReference != null) {
                ClickableSpan clickableSpan = (ClickableSpan)weakReference.get();
                if (this.isSpanStillValid(clickableSpan, view)) {
                    clickableSpan.onClick(view);
                    return true;
                }
            }
        }

        return false;
    }

    public boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public AccessibilityNodeProviderCompat getAccessibilityNodeProvider(View view) {
        AccessibilityNodeProvider accessibilityNodeProvider = this.mOriginalDelegate.getAccessibilityNodeProvider(view);
        return accessibilityNodeProvider != null ? new AccessibilityNodeProviderCompat(accessibilityNodeProvider) : null;
    }

    public AccessibilityDelegate getBridge() {
        return this.mBridge;
    }

    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        this.mOriginalDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat.unwrap());
    }

    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.mOriginalDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public boolean performAccessibilityAction(View view, int number, Bundle bundle) {
        List list = getActionList(view);
        boolean flag = false;
        int number2 = 0;

        boolean flag2;
        while (true) {
            flag2 = flag;
            if (number2 >= list.size()) {
                break;
            }

            AccessibilityNodeInfoCompat$AccessibilityActionCompat accessibilityActionCompat = (AccessibilityNodeInfoCompat$AccessibilityActionCompat)list.get(number2);
            if (accessibilityActionCompat.getId() == number) {
                flag2 = accessibilityActionCompat.perform(view, bundle);
                break;
            }

            number2++;
        }

        flag = flag2;
        if (!flag2) {
            flag = this.mOriginalDelegate.performAccessibilityAction(view, number, bundle);
        }

        flag2 = flag;
        if (!flag) {
            flag2 = flag;
            if (number == id.accessibility_action_clickable_span) {
                flag2 = flag;
                if (bundle != null) {
                    flag2 = this.performClickableSpanAction(bundle.getInt("ACCESSIBILITY_CLICKABLE_SPAN_ID", -1), view);
                }
            }
        }

        return flag2;
    }

    public void sendAccessibilityEvent(View view, int number) {
        this.mOriginalDelegate.sendAccessibilityEvent(view, number);
    }

    public void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.mOriginalDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
