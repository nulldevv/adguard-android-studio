package lowered.com.google.android.material.progressindicator;

/** com.google.android.material.progressindicator.LinearProgressIndicatorSpec */
public final class LinearProgressIndicatorSpec {
    public boolean drawHorizontallyInverse;
    public int indeterminateAnimationType;
    public int indicatorDirection;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.R$attr.linearProgressIndicatorStyle;
        ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.progressindicator.LinearProgressIndicator.DEF_STYLE_RES;
        ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA3 = null;
        int i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) self).$init(arg1, arg2, arg3, arg4);
                    o2 = api.com.google.android.material.R$styleable.LinearProgressIndicator;
                    i3 = api.com.google.android.material.R$attr.linearProgressIndicatorStyle;
                    i4 = api.com.google.android.material.progressindicator.LinearProgressIndicator.DEF_STYLE_RES;
                    arg3 = 0;
                    oA3 = null;
                    o5 = new int[arg3];
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = api.com.google.android.material.internal.ThemeEnforcement.obtainStyledAttributes(o0, o1, o2, i3, i4, o5);
                    iA2 = api.com.google.android.material.R$styleable.LinearProgressIndicator_indeterminateAnimationType;
                    arg4 = 1;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg4);
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).indeterminateAnimationType = iA2;
                    iA2 = api.com.google.android.material.R$styleable.LinearProgressIndicator_indicatorDirectionLinear;
                    iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg3);
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).indicatorDirection = iA2;
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).validateSpec();
                    iA1 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).indicatorDirection;
                    if (iA1 != arg4) { block = 2; continue; }
                case 1:
                    arg3 = arg4;
                case 2:
                    ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).drawHorizontallyInverse = arg3;
                    return;
            }
        }
    }

    /** validateSpec()V */
    public static void validateSpec(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.progressindicator.LinearProgressIndicatorSpec) self).indeterminateAnimationType;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) self).trackCornerRadius;
                    if (i0 > 0) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.google.android.material.progressindicator.BaseProgressIndicatorSpec) self).indicatorColors;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    i1 = 3;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Contiguous indeterminate animation must be used with 3 or more indicator colors.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "Rounded corners are not supported in contiguous indeterminate animation.";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    return;
            }
        }
    }
}
