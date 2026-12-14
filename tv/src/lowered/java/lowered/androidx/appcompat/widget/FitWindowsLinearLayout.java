package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.FitWindowsLinearLayout */
public final class FitWindowsLinearLayout {
    /** Landroidx/appcompat/widget/FitWindowsViewGroup$OnFitSystemWindowsListener; */
    public Object mListener;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.android.widget.LinearLayout) self).$init(arg1);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.widget.LinearLayout) self).$init(arg1, arg2);
        return;
    }

    /** fitSystemWindows(Landroid/graphics/Rect;)Z */
    public static int fitSystemWindows(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.FitWindowsLinearLayout) self).mListener;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.FitWindowsViewGroup$OnFitSystemWindowsListener) o0).onFitSystemWindows(arg1);
                case 2:
                    iA1 = ((api.android.view.View) self).$parent$fitSystemWindows(arg1);
                    return iA1;
            }
        }
    }

    /** setOnFitSystemWindowsListener(Landroidx/appcompat/widget/FitWindowsViewGroup$OnFitSystemWindowsListener;)V */
    public static void setOnFitSystemWindowsListener(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.FitWindowsLinearLayout) self).mListener = arg1;
        return;
    }
}
