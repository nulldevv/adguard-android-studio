package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider */
public final class ViewPager2$BasicAccessibilityProvider {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider) self).this$0 = arg1;
        i0 = 0;
        o0 = null;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) self).$init(arg1, o0);
        return;
    }

    /** handlesLmPerformAccessibilityAction(I)Z */
    public static int handlesLmPerformAccessibilityAction(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8192;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    i0 = 4096;
                    if (arg1 != i0) { block = 4; continue; }
                case 2:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider) self).this$0;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) oA1).isUserInputEnabled();
                    if (arg1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** handlesRvGetAccessibilityClassName()Z */
    public static int handlesRvGetAccessibilityClassName(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** onLmInitializeAccessibilityNodeInfo(Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onLmInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).isUserInputEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_BACKWARD;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).removeAction(o0);
                    o0 = api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat$AccessibilityActionCompat.ACTION_SCROLL_FORWARD;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).removeAction(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg1).setScrollable(i0);
                case 2:
                    return;
            }
        }
    }

    /** onLmPerformAccessibilityAction(I)Z */
    public static int onLmPerformAccessibilityAction(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider) self).handlesLmPerformAccessibilityAction(arg1);
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA1 = null;
                    return arg1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** onRvGetAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object onRvGetAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$BasicAccessibilityProvider) self).handlesRvGetAccessibilityClassName();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "androidx.viewpager.widget.ViewPager";
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
