package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$3 */
public final class ViewPager2$PageAwareAccessibilityProvider$3 {
    /** Landroidx/viewpager2/widget/ViewPager2$PageAwareAccessibilityProvider; */
    public Object this$1;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2$PageAwareAccessibilityProvider;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$3) self).this$1 = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager2.widget.ViewPager2$DataSetChangeObserver) self).$init(arg1);
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider$3) self).this$1;
        ((api.androidx.viewpager2.widget.ViewPager2$PageAwareAccessibilityProvider) o0).updatePageAccessibilityActions();
        return;
    }
}
