package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$PagerSnapHelperImpl */
public final class ViewPager2$PagerSnapHelperImpl {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$PagerSnapHelperImpl) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.PagerSnapHelper) self).$init();
        return;
    }

    /** findSnapView(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)Landroid/view/View; */
    public static Object findSnapView(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$PagerSnapHelperImpl) self).this$0;
                    i0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).isFakeDragging();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.androidx.recyclerview.widget.PagerSnapHelper) self).$parent$findSnapView(arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
