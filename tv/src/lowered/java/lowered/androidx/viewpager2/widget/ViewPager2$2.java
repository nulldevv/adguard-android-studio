package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$2 */
public final class ViewPager2$2 {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$2) self).this$0 = arg1;
        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) self).$init();
        return;
    }

    /** onPageScrollStateChanged(I)V */
    public static void onPageScrollStateChanged(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != 0) { block = 2; continue; }
                case 1:
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2$2) self).this$0;
                    ((api.androidx.viewpager2.widget.ViewPager2) oA1).updateCurrentItem();
                case 2:
                    return;
            }
        }
    }

    /** onPageSelected(I)V */
    public static void onPageSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager2.widget.ViewPager2$2) self).this$0;
                    i1 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mCurrentItem;
                    if (i1 == arg1) { block = 2; continue; }
                case 1:
                    ((api.androidx.viewpager2.widget.ViewPager2) o0).mCurrentItem = arg1;
                    oA1 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mAccessibilityProvider;
                    ((api.androidx.viewpager2.widget.ViewPager2$AccessibilityProvider) oA1).onSetNewCurrentItem();
                case 2:
                    return;
            }
        }
    }
}
