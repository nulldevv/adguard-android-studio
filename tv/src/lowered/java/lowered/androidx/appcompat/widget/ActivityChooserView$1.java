package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserView$1 */
public final class ActivityChooserView$1 {
    /** Landroidx/appcompat/widget/ActivityChooserView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActivityChooserView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView$1) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.database.DataSetObserver) self).$parent$onChanged();
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$1) self).this$0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) o0).mAdapter;
        ((api.android.widget.BaseAdapter) o0).notifyDataSetChanged();
        return;
    }

    /** onInvalidated()V */
    public static void onInvalidated(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.database.DataSetObserver) self).$parent$onInvalidated();
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$1) self).this$0;
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView) o0).mAdapter;
        ((api.android.widget.BaseAdapter) o0).notifyDataSetInvalidated();
        return;
    }
}
