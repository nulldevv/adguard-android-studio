package lowered.androidx.viewpager.widget;

/** androidx.viewpager.widget.ViewPager$PagerObserver */
public final class ViewPager$PagerObserver {
    /** Landroidx/viewpager/widget/ViewPager; */
    public Object this$0;

    /** <init>(Landroidx/viewpager/widget/ViewPager;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.viewpager.widget.ViewPager$PagerObserver) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.ViewPager$PagerObserver) self).this$0;
        ((api.androidx.viewpager.widget.ViewPager) o0).dataSetChanged();
        return;
    }

    /** onInvalidated()V */
    public static void onInvalidated(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.viewpager.widget.ViewPager$PagerObserver) self).this$0;
        ((api.androidx.viewpager.widget.ViewPager) o0).dataSetChanged();
        return;
    }
}
