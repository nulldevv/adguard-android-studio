package lowered.androidx.drawerlayout.widget;

/** androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate */
public final class DrawerLayout$AccessibilityDelegate {
    /** Landroid/graphics/Rect; */
    public Object mTmpRect;
    /** Landroidx/drawerlayout/widget/DrawerLayout; */
    public Object this$0;

    /** <init>(Landroidx/drawerlayout/widget/DrawerLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        arg1 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) arg1).$init();
        ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).mTmpRect = arg1;
        return;
    }

    /** addChildrenForAccessibility(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroid/view/ViewGroup;)V */
    public static void addChildrenForAccessibility(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.ViewGroup) arg2).getChildCount();
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    o2 = ((api.android.view.ViewGroup) arg2).getChildAt(i1);
                    i3 = api.androidx.drawerlayout.widget.DrawerLayout.includeChildForAccessibility(o2);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).addChild(o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** copyNodeInfoNoChildren(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void copyNodeInfoNoChildren(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).mTmpRect;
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
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isFocused();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setFocused(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isAccessibilityFocused();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setAccessibilityFocused(i0);
        i0 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).isSelected();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setSelected(i0);
        iA2 = ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).getActions();
        ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).addAction(iA2);
        return;
    }

    /** dispatchPopulateAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)Z */
    public static int dispatchPopulateAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.view.accessibility.AccessibilityEvent) arg2).getEventType();
                    i1 = 32;
                    if (i0 != i1) { block = 5; continue; }
                case 1:
                    arg1 = ((api.android.view.accessibility.AccessibilityRecord) arg2).getText();
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).this$0;
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) arg2).findVisibleDrawer();
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).this$0;
                    iA2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).getDrawerViewAbsoluteGravity(arg2);
                    o0 = ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).this$0;
                    arg2 = ((api.androidx.drawerlayout.widget.DrawerLayout) o0).getDrawerTitle(iA2);
                    if (arg2 == null) { block = 4; continue; }
                case 3:
                    ((api.java.util.List) arg1).add(arg2);
                case 4:
                    iA1 = 1;
                    return iA1;
                case 5:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$dispatchPopulateAccessibilityEvent(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityEvent(arg1, arg2);
        arg1 = "androidx.drawerlayout.widget.DrawerLayout";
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
                    i0 = api.androidx.drawerlayout.widget.DrawerLayout.CAN_HIDE_DESCENDANTS;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    block = 5; continue;
                case 2:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain$2(arg2);
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, o0);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setSource(arg1);
                    o1 = api.androidx.core.view.ViewCompat.getParentForAccessibility(arg1);
                    i2 = (o1 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o1 = bridge.Runtime.cast(o1, api.android.view.View.class);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setParent(o1);
                case 4:
                    ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).copyNodeInfoNoChildren(arg2, o0);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) o0).recycle();
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    ((api.androidx.drawerlayout.widget.DrawerLayout$AccessibilityDelegate) self).addChildrenForAccessibility(arg2, arg1);
                case 5:
                    arg1 = "androidx.drawerlayout.widget.DrawerLayout";
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setClassName(arg1);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setFocusable(iA1);
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setFocused(iA1);
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_FOCUS;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).removeAction(arg1);
                    arg1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_CLEAR_FOCUS;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).removeAction(arg1);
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
                    i0 = api.androidx.drawerlayout.widget.DrawerLayout.CAN_HIDE_DESCENDANTS;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = api.androidx.drawerlayout.widget.DrawerLayout.includeChildForAccessibility(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onRequestSendAccessibilityEvent(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
