package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.PageTransformerAdapter */
public final class PageTransformerAdapter {
    /** Landroidx/recyclerview/widget/LinearLayoutManager; */
    public Object mLayoutManager;
    /** Landroidx/viewpager2/widget/ViewPager2$PageTransformer; */
    public Object mPageTransformer;

    /** <init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.ViewPager2$OnPageChangeCallback) self).$init();
        ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mLayoutManager = arg1;
        return;
    }

    /** getPageTransformer()Landroidx/viewpager2/widget/ViewPager2$PageTransformer; */
    public static Object getPageTransformer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mPageTransformer;
        return o0;
    }

    /** onPageScrollStateChanged(I)V */
    public static void onPageScrollStateChanged(Object self, int arg1) throws Throwable {
        return;
    }

    /** onPageScrolled(IFI)V */
    public static void onPageScrolled(Object self, int arg1, float arg2, int arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA3 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mPageTransformer;
                    if (oA3 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    bits2 = Float.floatToRawIntBits(-Float.intBitsToFloat(bits2));
                    arg3 = 0;
                    oA3 = null;
                case 3:
                    o0 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
                    if (arg3 >= i0) { block = 7; continue; }
                case 4:
                    o0 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mLayoutManager;
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildAt(arg3);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mLayoutManager;
                    i1 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o1).getPosition(o0);
                    i1 = i1 - arg1;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(bits2));
                    o2 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mPageTransformer;
                    ((api.androidx.viewpager2.widget.ViewPager2$PageTransformer) o2).transformPage(o0, Float.intBitsToFloat(i1));
                    arg3 = arg3 + 1;
                    block = 3; continue;
                case 6:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    oA2 = api.java.util.Locale.US;
                    oA3 = api.java.lang.Integer.valueOf(arg3);
                    o0 = ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mLayoutManager;
                    i0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) o0).getChildCount();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    oA3 = new api.java.lang.Object[] {(api.java.lang.Object) oA3, (api.java.lang.Object) o0};
                    o0 = "LayoutManager returned a null child at pos %d/%d while transforming pages";
                    oA2 = api.java.lang.String.format(oA2, o0, oA3);
                    ((api.java.lang.IllegalStateException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 7:
                    return;
            }
        }
    }

    /** onPageSelected(I)V */
    public static void onPageSelected(Object self, int arg1) throws Throwable {
        return;
    }

    /** setPageTransformer(Landroidx/viewpager2/widget/ViewPager2$PageTransformer;)V */
    public static void setPageTransformer(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager2.widget.PageTransformerAdapter) self).mPageTransformer = arg1;
        return;
    }
}
