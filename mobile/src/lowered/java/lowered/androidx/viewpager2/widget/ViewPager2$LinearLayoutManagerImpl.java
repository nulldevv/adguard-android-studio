package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl */
public final class ViewPager2$LinearLayoutManagerImpl {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$init(arg2);
        return;
    }

    /** calculateExtraLayoutSpace(Landroidx/recyclerview/widget/RecyclerView$State;[I)V */
    public static void calculateExtraLayoutSpace(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).getOffscreenPageLimit();
                    i1 = -1;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.recyclerview.widget.LinearLayoutManager) self).$parent$calculateExtraLayoutSpace(arg1, arg2);
                    return;
                case 2:
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) self).this$0;
                    iA1 = ((api.androidx.viewpager2.widget.ViewPager2) arg1).getPageSize();
                    iA1 = iA1 * i0;
                    i0 = 0;
                    o0 = null;
                    ((int[]) arg2)[i0] = iA1;
                    i0 = 1;
                    ((int[]) arg2)[i0] = iA1;
                    return;
            }
        }
    }

    /** onInitializeAccessibilityNodeInfo(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;Landroidx/core/view/accessibility/AccessibilityNodeInfoCompat;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$onInitializeAccessibilityNodeInfo(arg1, arg2, arg3);
        arg1 = ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) self).this$0;
        arg1 = ((api.androidx.viewpager2.widget.ViewPager2) arg1).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) arg1).onLmInitializeAccessibilityNodeInfo(arg3);
        return;
    }

    /** performAccessibilityAction(Landroidx/recyclerview/widget/RecyclerView$Recycler;Landroidx/recyclerview/widget/RecyclerView$State;ILandroid/os/Bundle;)Z */
    public static int performAccessibilityAction(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mAccessibilityProvider;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).handlesLmPerformAccessibilityAction(arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2$LinearLayoutManagerImpl) self).this$0;
                    arg1 = ((api.androidx.viewpager2.widget.ViewPager2) arg1).mAccessibilityProvider;
                    iA1 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) arg1).onLmPerformAccessibilityAction(arg3);
                    return iA1;
                case 2:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) self).$parent$performAccessibilityAction(arg1, arg2, arg3, arg4);
                    return iA1;
            }
        }
    }

    /** requestChildRectangleOnScreen(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;Landroid/graphics/Rect;ZZ)Z */
    public static int requestChildRectangleOnScreen(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }
}
