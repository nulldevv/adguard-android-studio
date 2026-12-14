package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.ActivityChooserView$InnerLayout */
public final class ActivityChooserView$InnerLayout {
    /** [I */
    public static int[] TINT_ATTRS;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0x10100d4;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ActivityChooserView$InnerLayout.TINT_ATTRS = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        ((api.android.widget.LinearLayout) self).$init(arg1, arg2);
        o0 = api.androidx.appcompat.widget.ActivityChooserView$InnerLayout.TINT_ATTRS;
        arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0);
        iA2 = 0;
        arg2 = null;
        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDrawable(iA2);
        ((api.android.view.View) self).setBackgroundDrawable(arg2);
        ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
        return;
    }
}
