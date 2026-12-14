package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.CircularProgressIndicatorSpec */
public final class CircularProgressIndicatorSpec {
    public int indicatorDirection;
    public int indicatorInset;
    public int indicatorSize;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.circularProgressIndicatorStyle;
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.progressindicator.CircularProgressIndicator.DEF_STYLE_RES;
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i8 = 0, iA1 = 0;
        ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) self).$init(arg1, arg2, arg3, arg4);
        o0 = ((api.android.content.Context) arg1).getResources();
        i1 = api.com.google.android.material.R$dimen.mtrl_progress_circular_size_medium;
        i0 = ((api.android.content.res.Resources) o0).getDimensionPixelSize(i1);
        o1 = ((api.android.content.Context) arg1).getResources();
        i2 = api.com.google.android.material.R$dimen.mtrl_progress_circular_inset_medium;
        i1 = ((api.android.content.res.Resources) o1).getDimensionPixelSize(i2);
        o4 = api.com.google.android.material.R$styleable.CircularProgressIndicator;
        i8 = 0;
        o8 = null;
        o7 = new int[i8];
        o2 = arg1;
        o3 = arg2;
        i5 = arg3;
        i6 = arg4;
        arg2 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o2, o3, o4, i5, i6, o7);
        arg3 = api.com.google.android.material.R$styleable.CircularProgressIndicator_indicatorSize;
        arg3 = api.com.google.android.material.resources.MaterialResources.getDimensionPixelSize(arg1, arg2, arg3, i0);
        arg4 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) self).trackThickness;
        arg4 = arg4 * 2;
        arg3 = api.java.lang.Math.max(arg3, arg4);
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) self).indicatorSize = arg3;
        arg3 = api.com.google.android.material.R$styleable.CircularProgressIndicator_indicatorInset;
        iA1 = api.com.google.android.material.resources.MaterialResources.getDimensionPixelSize(arg1, arg2, arg3, i1);
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) self).indicatorInset = iA1;
        iA1 = api.com.google.android.material.R$styleable.CircularProgressIndicator_indicatorDirectionCircular;
        iA1 = ((api.android.content.res.TypedArray) arg2).getInt(iA1, i8);
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) self).indicatorDirection = iA1;
        ((api.android.content.res.TypedArray) arg2).recycle();
        ((api.com.google.android.material.progressindicator.CircularProgressIndicatorSpec) self).validateSpec();
        return;
    }

    /** validateSpec()V */
    public static void validateSpec(Object self) throws Throwable {
        return;
    }
}
