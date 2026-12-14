package androidx.viewpager2.widget;

/** MarginPageTransformer.java */
public final class MarginPageTransformer implements androidx.viewpager2.widget.ViewPager2$PageTransformer {
    private final int mMarginPx;

    public MarginPageTransformer(int value) {
        androidx.core.util.Preconditions.checkArgumentNonnegative(value, "Margin must be non-negative");
        this.mMarginPx = value;
    }

    private androidx.viewpager2.widget.ViewPager2 requireViewPager(android.view.View view) {
        android.view.ViewParent viewParent = view.getParent();
        android.view.ViewParent viewParent2 = viewParent.getParent();
        boolean flag = viewParent instanceof androidx.recyclerview.widget.RecyclerView;
        if (!flag) {
            IllegalStateException illegalStateException = new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
            throw illegalStateException;
        }
        boolean flag2 = viewParent2 instanceof androidx.viewpager2.widget.ViewPager2;
        if (!flag2) {
            IllegalStateException illegalStateException2 = new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
            throw illegalStateException2;
        }
        return (androidx.viewpager2.widget.ViewPager2) viewParent2;
    }

    public void transformPage(android.view.View view, float value) {
        androidx.viewpager2.widget.ViewPager2 viewPager2 = this.requireViewPager(view);
        int value2 = this.mMarginPx;
        float value3 = (float) value2;
        float value4 = (value3 * value);
        int value5 = viewPager2.getOrientation();
        if (value5 != 0) {
            view.setTranslationY(value4);
            return;
        }
        boolean flag = viewPager2.isRtl();
        if (!flag) {
            view.setTranslationX(value4);
            return;
        }
        float value6 = -value4;
        view.setTranslationX(value6);
    }
}
