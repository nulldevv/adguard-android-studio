package lowered.androidx.slidingpanelayout.widget;

/** androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate */
public final class SlidingPaneLayout$AccessibilityDelegate {
    /** Landroid/graphics/Rect; */
    public Object mTmpRect;
    /** Landroidx/slidingpanelayout/widget/SlidingPaneLayout; */
    public Object this$0;

    /** <init>(Landroidx/slidingpanelayout/widget/SlidingPaneLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).mTmpRect = arg1;
        return;
    }

    /** copyNodeInfoNoChildren(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void copyNodeInfoNoChildren(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).mTmpRect;
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getBoundsInScreen(o0);
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setBoundsInScreen(o0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isVisibleToUser();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setVisibleToUser(i0);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getPackageName();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setPackageName(o0);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getClassName();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setClassName(o0);
        o0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getContentDescription();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setContentDescription(o0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isEnabled();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setEnabled(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isClickable();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setClickable(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isFocusable();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setFocusable(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isFocused();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setFocused(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isAccessibilityFocused();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setAccessibilityFocused(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isSelected();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setSelected(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isLongClickable();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setLongClickable(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getActions();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).addAction(i0);
        iA2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getMovementGranularities();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setMovementGranularities(iA2);
        return;
    }

    /** filter(Landroid/view/View;)Z */
    public static int filter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).this$0;
        iA1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout) o0).isDimmed(arg1);
        return iA1;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityEvent(arg1, arg2);
        arg1 = "androidx.slidingpanelayout.widget.SlidingPaneLayout";
        ((api.android.view.accessibility.AccessibilityRecord) arg2).setClassName(arg1);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain$2(arg2);
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, o0);
                    ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).copyNodeInfoNoChildren(arg2, o0);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).recycle();
                    o0 = "androidx.slidingpanelayout.widget.SlidingPaneLayout";
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setClassName(o0);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setSource(arg1);
                    arg1 = api.androidx.core.view.ViewCompat.getParentForAccessibility(arg1);
                    i0 = (arg1 instanceof api.android.view.View ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setParent(arg1);
                case 2:
                    arg1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).this$0;
                    iA1 = ((api.android.view.ViewGroup) arg1).getChildCount();
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 >= iA1) { block = 8; continue; }
                case 4:
                    o1 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).this$0;
                    o1 = ((api.android.view.ViewGroup) o1).getChildAt(i0);
                    i2 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).filter(o1);
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    i2 = ((api.android.view.View) o1).getVisibility();
                    if (i2 != 0) { block = 7; continue; }
                case 6:
                    i2 = 1;
                    api.androidx.core.view.ViewCompat.setImportantForAccessibility(o1, i2);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addChild(o1);
                case 7:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 8:
                    return;
            }
        }
    }

    /** onRequestSendAccessibilityEvent(Landroid/view/ViewGroup;Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int onRequestSendAccessibilityEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.slidingpanelayout.widget.SlidingPaneLayout$AccessibilityDelegate) self).filter(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onRequestSendAccessibilityEvent(arg1, arg2, arg3);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }
}
