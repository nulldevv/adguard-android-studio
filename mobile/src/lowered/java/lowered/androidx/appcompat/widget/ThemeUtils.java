package lowered.androidx.appcompat.widget;

/** ThemeUtils.java (androidx.appcompat.widget.ThemeUtils) */
public final class ThemeUtils {
    /** [I */
    public static int[] ACTIVATED_STATE_SET;
    /** [I */
    public static int[] CHECKED_STATE_SET;
    /** [I */
    public static int[] DISABLED_STATE_SET;
    /** [I */
    public static int[] EMPTY_STATE_SET;
    /** [I */
    public static int[] FOCUSED_STATE_SET;
    /** [I */
    public static int[] NOT_PRESSED_OR_FOCUSED_STATE_SET;
    /** [I */
    public static int[] PRESSED_STATE_SET;
    /** [I */
    public static int[] SELECTED_STATE_SET;
    public static final String TAG = "ThemeUtils";
    /** [I */
    public static int[] TEMP_ARRAY;
    /** Ljava/lang/ThreadLocal; */
    public static Object TL_TYPED_VALUE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = api.java.lang.ThreadLocal.$allocate();
        ((api.java.lang.ThreadLocal) o0).$init();
        api.androidx.appcompat.widget.ThemeUtils.TL_TYPED_VALUE = o0;
        i0 = -16842910;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET = o0;
        i0 = 0x101009c;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ThemeUtils.FOCUSED_STATE_SET = o0;
        i0 = 0x10102fe;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ThemeUtils.ACTIVATED_STATE_SET = o0;
        i0 = 0x10100a7;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ThemeUtils.PRESSED_STATE_SET = o0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ThemeUtils.CHECKED_STATE_SET = o0;
        i0 = 0x10100a1;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.ThemeUtils.SELECTED_STATE_SET = o0;
        i0 = -16842919;
        i1 = -16842908;
        o0 = new int[] {i0, i1};
        api.androidx.appcompat.widget.ThemeUtils.NOT_PRESSED_OR_FOCUSED_STATE_SET = o0;
        i0 = 0;
        o0 = null;
        o0 = new int[i0];
        api.androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET = o0;
        i0 = 1;
        o0 = new int[i0];
        api.androidx.appcompat.widget.ThemeUtils.TEMP_ARRAY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** checkAppCompatTheme(Landroid/view/View;Landroid/content/Context;)V */
    public static void checkAppCompatTheme(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.R$styleable.AppCompatTheme;
                    arg2 = ((api.android.content.Context) arg2).obtainStyledAttributes(o0);
                case 1:
                    try {
                        i0 = api.androidx.appcompat.R$styleable.AppCompatTheme_windowActionBar;
                        i0 = ((api.android.content.res.TypedArray) arg2).hasValue(i0);
                        if (i0 != 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o0 = "ThemeUtils";
                        o1 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o1).$init();
                        o2 = "View ";
                        ((api.java.lang.StringBuilder) o1).append(o2);
                        arg1 = ((api.java.lang.Object) arg1).$getClass();
                        ((api.java.lang.StringBuilder) o1).append$2(arg1);
                        arg1 = " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).";
                        ((api.java.lang.StringBuilder) o1).append(arg1);
                        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                        api.io.sentry.android.core.SentryLogcatAdapter.d(o0, arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    block = 6; continue;
                case 5:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
                case 6:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    throw (Throwable) arg1;
            }
        }
    }

    /** createDisabledStateList(II)Landroid/content/res/ColorStateList; */
    public static Object createDisabledStateList(int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA0 = null, oA1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        i0 = 2;
        o1 = new int[i0][];
        o0 = new int[i0];
        o2 = api.androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET;
        i3 = 0;
        o3 = null;
        ((Object[]) o1)[i3] = o2;
        ((int[]) o0)[i3] = arg2;
        oA1 = api.androidx.appcompat.widget.ThemeUtils.EMPTY_STATE_SET;
        i2 = 1;
        ((Object[]) o1)[i2] = oA1;
        ((int[]) o0)[i2] = arg1;
        oA0 = api.android.content.res.ColorStateList.$allocate();
        ((api.android.content.res.ColorStateList) oA0).$init(o1, o0);
        return oA0;
    }

    /** getDisabledThemeAttrColor(Landroid/content/Context;I)I */
    public static int getDisabledThemeAttrColor(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColorStateList(arg1, arg2);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.content.res.ColorStateList) o0).isStateful();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.androidx.appcompat.widget.ThemeUtils.DISABLED_STATE_SET;
                    arg2 = ((api.android.content.res.ColorStateList) o0).getDefaultColor();
                    iA0 = ((api.android.content.res.ColorStateList) o0).getColorForState(arg1, arg2);
                    return iA0;
                case 3:
                    o0 = api.androidx.appcompat.widget.ThemeUtils.getTypedValue();
                    o1 = ((api.android.content.Context) arg1).getTheme();
                    i2 = 0x1010033;
                    i3 = 1;
                    ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    i0 = Float.floatToRawIntBits(((api.android.util.TypedValue) o0).getFloat());
                    iA0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, arg2, Float.intBitsToFloat(i0));
                    return iA0;
            }
        }
    }

    /** getThemeAttrColor(Landroid/content/Context;I)I */
    public static int getThemeAttrColor(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ThemeUtils.TEMP_ARRAY;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg2;
                    arg2 = 0;
                    oA1 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, oA1, o0);
                case 1:
                    try {
                        arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getColor(i1, i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    return arg2;
                case 3:
                    oA1 = caughtError;
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    throw (Throwable) oA1;
            }
        }
    }

    /** getThemeAttrColor(Landroid/content/Context;IF)I */
    public static int getThemeAttrColor$2(Object arg1, int arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg3);
        int iA0 = 0;
        iA0 = api.androidx.appcompat.widget.ThemeUtils.getThemeAttrColor(arg1, arg2);
        arg2 = api.android.graphics.Color.alpha(iA0);
        arg2 = Float.floatToRawIntBits((float) arg2);
        arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(bits2));
        arg2 = api.java.lang.Math.round(Float.intBitsToFloat(arg2));
        iA0 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(iA0, arg2);
        return iA0;
    }

    /** getThemeAttrColorStateList(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object getThemeAttrColorStateList(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ThemeUtils.TEMP_ARRAY;
                    i1 = 0;
                    o1 = null;
                    ((int[]) o0)[i1] = arg2;
                    arg2 = 0;
                    oA1 = null;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, oA1, o0);
                case 1:
                    try {
                        oA1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getColorStateList(i1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    return oA1;
                case 3:
                    oA1 = caughtError;
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    throw (Throwable) oA1;
            }
        }
    }

    /** getTypedValue()Landroid/util/TypedValue; */
    public static Object getTypedValue() throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.widget.ThemeUtils.TL_TYPED_VALUE;
                    o1 = ((api.java.lang.ThreadLocal) o0).get();
                    o1 = bridge.Runtime.cast(o1, api.android.util.TypedValue.class);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o1).$init();
                    ((api.java.lang.ThreadLocal) o0).set(o1);
                case 2:
                    return o1;
            }
        }
    }
}
