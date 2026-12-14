package lowered.com.google.android.material.resources;

/** com.google.android.material.resources.MaterialAttributes */
public final class MaterialAttributes {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** resolve(Landroid/content/Context;I)Landroid/util/TypedValue; */
    public static Object resolve(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i1 = 1;
                    iA0 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(arg2, o0, i1);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** resolveBoolean(Landroid/content/Context;IZ)Z */
    public static int resolveBoolean(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.resources.MaterialAttributes.resolve(arg1, arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg2 = ((api.android.util.TypedValue) arg1).type;
                    i0 = 18;
                    if (arg2 != i0) { block = 5; continue; }
                case 2:
                    iA0 = ((api.android.util.TypedValue) arg1).data;
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    arg3 = 1;
                    block = 5; continue;
                case 4:
                    arg3 = 0;
                    oA2 = null;
                case 5:
                    return arg3;
            }
        }
    }

    /** resolveBooleanOrThrow(Landroid/content/Context;ILjava/lang/String;)Z */
    public static int resolveBooleanOrThrow(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA0 = api.com.google.android.material.resources.MaterialAttributes.resolveOrThrow(arg1, arg2, arg3);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** resolveDimension(Landroid/content/Context;II)I */
    public static int resolveDimension(Object arg1, int arg2, int arg3) throws Throwable {
        Object oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = api.com.google.android.material.resources.MaterialAttributes.resolve(arg1, arg2);
                    if (oA1 == null) { block = 5; continue; }
                case 1:
                    i0 = ((api.android.util.TypedValue) oA1).type;
                    i1 = 5;
                    if (i0 == i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getDisplayMetrics();
                    iA0 = Float.floatToRawIntBits(((api.android.util.TypedValue) oA1).getDimension(arg1));
                case 4:
                    iA0 = (int) Float.intBitsToFloat(iA0);
                    return iA0;
                case 5:
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    iA0 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(arg3));
                    block = 4; continue;
            }
        }
    }

    /** resolveInteger(Landroid/content/Context;II)I */
    public static int resolveInteger(Object arg1, int arg2, int arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = api.com.google.android.material.resources.MaterialAttributes.resolve(arg1, arg2);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.android.util.TypedValue) arg1).type;
                    i0 = 16;
                    if (arg2 != i0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.android.util.TypedValue) arg1).data;
                case 3:
                    return arg3;
            }
        }
    }

    /** resolveMinimumAccessibleTouchTarget(Landroid/content/Context;)I */
    public static int resolveMinimumAccessibleTouchTarget(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        i0 = api.com.google.android.material.R$attr.minTouchTargetSize;
        i1 = api.com.google.android.material.R$dimen.mtrl_min_touch_target_size;
        iA0 = api.com.google.android.material.resources.MaterialAttributes.resolveDimension(arg1, i0, i1);
        return iA0;
    }

    /** resolveOrThrow(Landroid/content/Context;ILjava/lang/String;)I */
    public static int resolveOrThrow(Object arg1, int arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.android.material.resources.MaterialAttributes.resolveTypedValueOrThrow(arg1, arg2, arg3);
        iA0 = ((api.android.util.TypedValue) arg1).data;
        return iA0;
    }

    /** resolveOrThrow(Landroid/view/View;I)I */
    public static int resolveOrThrow$2(Object arg1, int arg2) throws Throwable {
        int iA0 = 0;
        arg1 = api.com.google.android.material.resources.MaterialAttributes.resolveTypedValueOrThrow(arg1, arg2);
        iA0 = ((api.android.util.TypedValue) arg1).data;
        return iA0;
    }

    /** resolveTypedValueOrThrow(Landroid/content/Context;ILjava/lang/String;)Landroid/util/TypedValue; */
    public static Object resolveTypedValueOrThrow(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.android.material.resources.MaterialAttributes.resolve(arg1, arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.res.Resources) arg1).getResourceName(arg2);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg1};
                    oA1 = "%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).";
                    arg1 = api.java.lang.String.format(oA1, arg1);
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** resolveTypedValueOrThrow(Landroid/view/View;I)Landroid/util/TypedValue; */
    public static Object resolveTypedValueOrThrow$2(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.view.View) arg1).getContext();
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.java.lang.Class) arg1).getCanonicalName();
        arg1 = api.com.google.android.material.resources.MaterialAttributes.resolveTypedValueOrThrow(o0, arg2, arg1);
        return arg1;
    }
}
