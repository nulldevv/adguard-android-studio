package lowered.androidx.customview.widget;

/** androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider */
public final class ExploreByTouchHelper$MyNodeProvider {
    /** Landroidx/customview/widget/ExploreByTouchHelper; */
    public Object this$0;

    /** <init>(Landroidx/customview/widget/ExploreByTouchHelper;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) self).this$0 = arg1;
        ((api.androidx.core.view.accessibility.AccessibilityNodeProviderCompat) self).$init();
        return;
    }

    /** createAccessibilityNodeInfo(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object createAccessibilityNodeInfo(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) self).this$0;
        oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).obtainAccessibilityNodeInfo(arg1);
        oA1 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat.obtain$2(oA1);
        return oA1;
    }

    /** findFocus(I)Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat; */
    public static Object findFocus(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 2;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) self).this$0;
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) oA1).mAccessibilityFocusedVirtualViewId;
                    block = 3; continue;
                case 2:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) self).this$0;
                    arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) oA1).mKeyboardFocusedVirtualViewId;
                case 3:
                    i0 = -2147483648;
                    if (arg1 != i0) { block = 5; continue; }
                case 4:
                    arg1 = 0;
                    oA1 = null;
                    return oA1;
                case 5:
                    oA1 = ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) self).createAccessibilityNodeInfo(arg1);
                    return oA1;
            }
        }
    }

    /** performAction(IILandroid/os/Bundle;)Z */
    public static int performAction(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.customview.widget.ExploreByTouchHelper$MyNodeProvider) self).this$0;
        arg1 = ((api.androidx.customview.widget.ExploreByTouchHelper) o0).performAction(arg1, arg2, arg3);
        return arg1;
    }
}
