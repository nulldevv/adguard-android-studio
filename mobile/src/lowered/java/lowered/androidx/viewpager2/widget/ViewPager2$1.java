package lowered.androidx.viewpager2.widget;

/** androidx.viewpager2.widget.ViewPager2$1 */
public final class ViewPager2$1 {
    /** Landroidx/viewpager2/widget/ViewPager2; */
    public Object this$0;

    /** <init>(Landroidx/viewpager2/widget/ViewPager2;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.viewpager2.widget.ViewPager2$1) self).this$0 = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.viewpager2.widget.ViewPager2$DataSetChangeObserver) self).$init(arg1);
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2$1) self).this$0;
        i1 = 1;
        ((api.androidx.viewpager2.widget.ViewPager2) o0).mCurrentItemDirty = i1;
        o0 = ((api.androidx.viewpager2.widget.ViewPager2) o0).mScrollEventAdapter;
        ((api.androidx.viewpager2.widget.ScrollEventAdapter) o0).notifyDataSetChangeHappened();
        return;
    }
}
