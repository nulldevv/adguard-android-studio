package lowered.androidx.viewpager.widget;

/** androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate */
public final class ViewPager$MyAccessibilityDelegate {
    /** Landroidx/viewpager/widget/ViewPager; */
    public Object this$0;

    /** <init>(Landroidx/viewpager/widget/ViewPager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0 = arg1;
        ((api.androidx.core.view.AccessibilityDelegateCompat) self).$init();
        return;
    }

    /** canScroll()Z */
    public static int canScroll(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    o0 = ((api.androidx.viewpager.widget.ViewPager) o0).mAdapter;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.viewpager.widget.PagerAdapter) o0).getCount();
                    i1 = 1;
                    if (i0 <= i1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    return i1;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/View;Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityEvent(arg1, arg2);
                    arg1 = api.androidx.viewpager.widget.ViewPager.class;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.android.view.accessibility.AccessibilityRecord) arg2).setClassName(arg1);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).canScroll();
                    ((api.android.view.accessibility.AccessibilityRecord) arg2).setScrollable(iA1);
                    iA1 = ((api.android.view.accessibility.AccessibilityEvent) arg2).getEventType();
                    i0 = 4096;
                    if (iA1 != i0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    arg1 = ((api.androidx.viewpager.widget.ViewPager) arg1).mAdapter;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA1 = ((api.androidx.viewpager.widget.PagerAdapter) arg1).getCount();
                    ((api.android.view.accessibility.AccessibilityRecord) arg2).setItemCount(iA1);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).mCurItem;
                    ((api.android.view.accessibility.AccessibilityRecord) arg2).setFromIndex(iA1);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).mCurItem;
                    ((api.android.view.accessibility.AccessibilityRecord) arg2).setToIndex(iA1);
                case 3:
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/View;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2);
                    arg1 = api.androidx.viewpager.widget.ViewPager.class;
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setClassName(arg1);
                    iA1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).canScroll();
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).setScrollable(iA1);
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    i0 = 1;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).canScrollHorizontally(i0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 4096;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(iA1);
                case 2:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    i0 = -1;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).canScrollHorizontally(i0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 8192;
                    ((api.androidx.core.view.accessibility.AccessibilityNodeInfoCompat) arg2).addAction(iA1);
                case 4:
                    return;
            }
        }
    }

    /** performAccessibilityAction(Landroid/view/View;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.androidx.core.view.AccessibilityDelegateCompat) self).$parent$performAccessibilityAction(arg1, arg2, arg3);
                    iA3 = 1;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return iA3;
                case 2:
                    iA1 = 4096;
                    i0 = 0;
                    o0 = null;
                    if (arg2 == iA1) { block = 8; continue; }
                case 3:
                    iA1 = 8192;
                    if (arg2 == iA1) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    arg2 = -1;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).canScrollHorizontally(arg2);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    arg2 = ((api.androidx.viewpager.widget.ViewPager) arg1).mCurItem;
                    arg2 = arg2 - iA3;
                    ((api.androidx.viewpager.widget.ViewPager) arg1).setCurrentItem(arg2);
                    return iA3;
                case 7:
                    return i0;
                case 8:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    iA1 = ((api.androidx.viewpager.widget.ViewPager) arg1).canScrollHorizontally(iA3);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.androidx.viewpager.widget.ViewPager$MyAccessibilityDelegate) self).this$0;
                    arg2 = ((api.androidx.viewpager.widget.ViewPager) arg1).mCurItem;
                    arg2 = arg2 + iA3;
                    ((api.androidx.viewpager.widget.ViewPager) arg1).setCurrentItem(arg2);
                    return iA3;
                case 10:
                    return i0;
            }
        }
    }
}
