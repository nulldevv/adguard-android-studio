package lowered.androidx.viewpager2.widget;

/** ViewPager2.java (androidx.viewpager2.widget.ViewPager2$3) */
public final class ViewPager2$3 {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$3) self).this$0 = arg1;
        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) self).$init();
        return;
    }

    /** onPageSelected(I)V */
    public static void onPageSelected(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$3) self).this$0;
                    ((api.android.view.View) oA1).clearFocus();
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$3) self).this$0;
                    arg1 = ((api.android.view.View) oA1).hasFocus();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$3) self).this$0;
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2) oA1).mRecyclerView;
                    i0 = 2;
                    ((api.android.view.View) oA1).requestFocus(i0);
                case 2:
                    return;
            }
        }
    }
}
