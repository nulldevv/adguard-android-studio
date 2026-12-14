package lowered.androidx.viewpager.widget;

/** androidx.viewpager.widget.PagerTitleStrip$PageListener */
public final class PagerTitleStrip$PageListener {
    public int mScrollState;
    /** Landroidx/viewpager/widget/PagerTitleStrip; */
    public Object this$0;

    /** <init>(Landroidx/viewpager/widget/PagerTitleStrip;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onAdapterChanged(Landroidx/viewpager/widget/ViewPager;Landroidx/viewpager/widget/PagerAdapter;Landroidx/viewpager/widget/PagerAdapter;)V */
    public static void onAdapterChanged(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
        ((api.androidx.viewpager.widget.PagerTitleStrip) arg1).updateAdapter(arg2, arg3);
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    o1 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPager;
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o1).getCurrentItem();
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) o2).mPager;
                    o2 = ((api.androidx.viewpager.widget.ViewPager) o2).getAdapter();
                    ((api.androidx.viewpager.widget.PagerTitleStrip) o0).updateText(i1, o2);
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    i1 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTitleStrip) o0).mLastKnownPositionOffset);
                    i2 = 0;
                    o2 = null;
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    if (i3 < 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = i2;
                case 3:
                    o2 = ((api.androidx.viewpager.widget.PagerTitleStrip) o0).mPager;
                    i2 = ((api.androidx.viewpager.widget.ViewPager) o2).getCurrentItem();
                    i3 = 1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) o0).updateTextPositions(i2, Float.intBitsToFloat(i1), i3);
                    return;
            }
        }
    }

    /** onPageScrollStateChanged(I)V */
    public static void onPageScrollStateChanged(Object self, int arg1) throws Throwable {
        ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).mScrollState = arg1;
        return;
    }

    /** onPageScrolled(IFI)V */
    public static void onPageScrolled(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, oA3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = 0x3f000000;
                    arg3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(arg3));
                    if (arg3 <= 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 + 1;
                case 2:
                    oA3 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) oA3).updateTextPositions(arg1, Float.intBitsToFloat(bits2), i0);
                    return;
            }
        }
    }

    /** onPageSelected(I)V */
    public static void onPageSelected(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).mScrollState;
                    if (arg1 != 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    o0 = ((api.androidx.viewpager.widget.PagerTitleStrip) oA1).mPager;
                    i0 = ((api.androidx.viewpager.widget.ViewPager) o0).getCurrentItem();
                    o1 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    o1 = ((api.androidx.viewpager.widget.PagerTitleStrip) o1).mPager;
                    o1 = ((api.androidx.viewpager.widget.ViewPager) o1).getAdapter();
                    ((api.androidx.viewpager.widget.PagerTitleStrip) oA1).updateText(i0, o1);
                    oA1 = ((api.androidx.viewpager.widget.PagerTitleStrip$PageListener) self).this$0;
                    i0 = Float.floatToRawIntBits(((api.androidx.viewpager.widget.PagerTitleStrip) oA1).mLastKnownPositionOffset);
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i2 < 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = i1;
                case 4:
                    o1 = ((api.androidx.viewpager.widget.PagerTitleStrip) oA1).mPager;
                    i1 = ((api.androidx.viewpager.widget.ViewPager) o1).getCurrentItem();
                    i2 = 1;
                    ((api.androidx.viewpager.widget.PagerTitleStrip) oA1).updateTextPositions(i1, Float.intBitsToFloat(i0), i2);
                case 5:
                    return;
            }
        }
    }
}
