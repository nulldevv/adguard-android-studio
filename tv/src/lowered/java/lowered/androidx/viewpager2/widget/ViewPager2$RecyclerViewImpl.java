package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl */
public final class ViewPager2$RecyclerViewImpl {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.RecyclerView) self).$init(arg2);
        return;
    }

    /** getAccessibilityClassName()Ljava/lang/CharSequence; */
    public static Object getAccessibilityClassName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mAccessibilityProvider;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).handlesRvGetAccessibilityClassName();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mAccessibilityProvider;
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onRvGetAccessibilityClassName();
                    return o0;
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView) self).$parent$getAccessibilityClassName();
                    return o0;
            }
        }
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
        i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mCurrentItem;
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setFromIndex(i0);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
        i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mCurrentItem;
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setToIndex(i0);
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mAccessibilityProvider;
        ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) o0).onRvInitializeAccessibilityEvent(arg1);
        return;
    }

    /** onInterceptTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onInterceptTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).isUserInputEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).$parent$onInterceptTouchEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$RecyclerViewImpl) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).isUserInputEnabled();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.androidx.recyclerview.widget.RecyclerView) self).$parent$onTouchEvent(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }
}
