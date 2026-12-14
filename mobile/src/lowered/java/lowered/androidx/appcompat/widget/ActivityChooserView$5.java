package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserView$5 */
public final class ActivityChooserView$5 {
    /** Landroidx/appcompat/widget/ActivityChooserView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/ActivityChooserView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.ActivityChooserView$5) self).this$0 = arg1;
        ((api.android.database.DataSetObserver) self).$init();
        return;
    }

    /** onChanged()V */
    public static void onChanged(Object self) throws Throwable {
        Object o0 = null;
        ((api.android.database.DataSetObserver) self).$parent$onChanged();
        o0 = ((api.androidx.appcompat.widget.ActivityChooserView$5) self).this$0;
        ((api.androidx.appcompat.widget.ActivityChooserView) o0).updateAppearance();
        return;
    }
}
