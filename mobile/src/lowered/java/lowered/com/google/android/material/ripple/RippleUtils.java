package lowered.com.google.android.material.ripple;

/** RippleUtils.java (com.google.android.material.ripple.RippleUtils) */
public final class RippleUtils {
    /** [I */
    public static int[] ENABLED_PRESSED_STATE_SET;
    /** [I */
    public static int[] FOCUSED_STATE_SET;
    /** [I */
    public static int[] HOVERED_FOCUSED_STATE_SET;
    /** [I */
    public static int[] HOVERED_STATE_SET;
    public static String LOG_TAG;
    /** [I */
    public static int[] PRESSED_STATE_SET;
    /** [I */
    public static int[] SELECTED_FOCUSED_STATE_SET;
    /** [I */
    public static int[] SELECTED_HOVERED_FOCUSED_STATE_SET;
    /** [I */
    public static int[] SELECTED_HOVERED_STATE_SET;
    /** [I */
    public static int[] SELECTED_PRESSED_STATE_SET;
    /** [I */
    public static int[] SELECTED_STATE_SET;
    public static final String TRANSPARENT_DEFAULT_COLOR_WARNING = "Use a non-transparent color for the default color as it will be used to finish ripple animations.";
    public static boolean USE_FRAMEWORK_RIPPLE;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = 1;
        api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE = i0;
        i0 = 0x10100a7;
        o1 = new int[] {i0};
        api.com.google.android.material.ripple.RippleUtils.PRESSED_STATE_SET = o1;
        i1 = 0x1010367;
        i2 = 0x101009c;
        o3 = new int[] {i1, i2};
        api.com.google.android.material.ripple.RippleUtils.HOVERED_FOCUSED_STATE_SET = o3;
        o3 = new int[] {i2};
        api.com.google.android.material.ripple.RippleUtils.FOCUSED_STATE_SET = o3;
        o3 = new int[] {i1};
        api.com.google.android.material.ripple.RippleUtils.HOVERED_STATE_SET = o3;
        i3 = 0x10100a1;
        o4 = new int[] {i3, i0};
        api.com.google.android.material.ripple.RippleUtils.SELECTED_PRESSED_STATE_SET = o4;
        o4 = new int[] {i3, i1, i2};
        api.com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_FOCUSED_STATE_SET = o4;
        o2 = new int[] {i3, i2};
        api.com.google.android.material.ripple.RippleUtils.SELECTED_FOCUSED_STATE_SET = o2;
        o1 = new int[] {i3, i1};
        api.com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_STATE_SET = o1;
        o1 = new int[] {i3};
        api.com.google.android.material.ripple.RippleUtils.SELECTED_STATE_SET = o1;
        i1 = 0x101009e;
        o0 = new int[] {i1, i0};
        api.com.google.android.material.ripple.RippleUtils.ENABLED_PRESSED_STATE_SET = o0;
        o0 = api.com.google.android.material.ripple.RippleUtils.class;
        o0 = ((api.java.lang.Class) o0).getSimpleName();
        api.com.google.android.material.ripple.RippleUtils.LOG_TAG = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** convertToRippleDrawableColor(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList; */
    public static Object convertToRippleDrawableColor(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    i1 = 2;
                    i2 = 1;
                    i3 = 3;
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = new int[i3][];
                    o3 = new int[i3];
                    o5 = api.com.google.android.material.ripple.RippleUtils.SELECTED_STATE_SET;
                    ((Object[]) o0)[i4] = o5;
                    o5 = api.com.google.android.material.ripple.RippleUtils.SELECTED_PRESSED_STATE_SET;
                    i5 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o5);
                    ((int[]) o3)[i4] = i5;
                    o4 = api.com.google.android.material.ripple.RippleUtils.FOCUSED_STATE_SET;
                    ((Object[]) o0)[i2] = o4;
                    i4 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o4);
                    ((int[]) o3)[i2] = i4;
                    o2 = api.android.util.StateSet.NOTHING;
                    ((Object[]) o0)[i1] = o2;
                    o2 = api.com.google.android.material.ripple.RippleUtils.PRESSED_STATE_SET;
                    iA0 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o2);
                    ((int[]) o3)[i1] = iA0;
                    arg1 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) arg1).$init(o0, o3);
                    return arg1;
                case 2:
                    i0 = 10;
                    o5 = new int[i0][];
                    o0 = new int[i0];
                    o6 = api.com.google.android.material.ripple.RippleUtils.SELECTED_PRESSED_STATE_SET;
                    ((Object[]) o5)[i4] = o6;
                    i6 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o6);
                    ((int[]) o0)[i4] = i6;
                    o6 = api.com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_FOCUSED_STATE_SET;
                    ((Object[]) o5)[i2] = o6;
                    i6 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o6);
                    ((int[]) o0)[i2] = i6;
                    o2 = api.com.google.android.material.ripple.RippleUtils.SELECTED_FOCUSED_STATE_SET;
                    ((Object[]) o5)[i1] = o2;
                    i2 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o2);
                    ((int[]) o0)[i1] = i2;
                    o1 = api.com.google.android.material.ripple.RippleUtils.SELECTED_HOVERED_STATE_SET;
                    ((Object[]) o5)[i3] = o1;
                    i1 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o1);
                    ((int[]) o0)[i3] = i1;
                    o1 = api.com.google.android.material.ripple.RippleUtils.SELECTED_STATE_SET;
                    i2 = 4;
                    ((Object[]) o5)[i2] = o1;
                    ((int[]) o0)[i2] = i4;
                    o1 = api.com.google.android.material.ripple.RippleUtils.PRESSED_STATE_SET;
                    i2 = 5;
                    ((Object[]) o5)[i2] = o1;
                    i1 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o1);
                    ((int[]) o0)[i2] = i1;
                    o1 = api.com.google.android.material.ripple.RippleUtils.HOVERED_FOCUSED_STATE_SET;
                    i2 = 6;
                    ((Object[]) o5)[i2] = o1;
                    i1 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o1);
                    ((int[]) o0)[i2] = i1;
                    o1 = api.com.google.android.material.ripple.RippleUtils.FOCUSED_STATE_SET;
                    i2 = 7;
                    ((Object[]) o5)[i2] = o1;
                    i1 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o1);
                    ((int[]) o0)[i2] = i1;
                    o1 = api.com.google.android.material.ripple.RippleUtils.HOVERED_STATE_SET;
                    i2 = 8;
                    ((Object[]) o5)[i2] = o1;
                    iA0 = api.com.google.android.material.ripple.RippleUtils.getColorForState(arg1, o1);
                    ((int[]) o0)[i2] = iA0;
                    arg1 = api.android.util.StateSet.NOTHING;
                    i1 = 9;
                    ((Object[]) o5)[i1] = arg1;
                    ((int[]) o0)[i1] = i4;
                    arg1 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) arg1).$init(o5, o0);
                    return arg1;
            }
        }
    }

    /** createOvalRippleLollipop(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object createOvalRippleLollipop(Object arg1, int arg2) throws Throwable {
        arg1 = api.com.google.android.material.ripple.RippleUtils$RippleUtilsLollipop.access$000(arg1, arg2);
        return arg1;
    }

    /** doubleAlpha(I)I */
    public static int doubleAlpha(int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.android.graphics.Color.alpha(arg1);
        i0 = i0 * 2;
        i1 = 255;
        i0 = api.java.lang.Math.min(i0, i1);
        arg1 = api.androidx.core.graphics.ColorUtils.setAlphaComponent(arg1, i0);
        return arg1;
    }

    /** getColorForState(Landroid/content/res/ColorStateList;[I)I */
    public static int getColorForState(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.content.res.ColorStateList) arg1).getDefaultColor();
                    iA0 = ((api.android.content.res.ColorStateList) arg1).getColorForState(arg2, i0);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    iA1 = api.com.google.android.material.ripple.RippleUtils.USE_FRAMEWORK_RIPPLE;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA0 = api.com.google.android.material.ripple.RippleUtils.doubleAlpha(iA0);
                case 5:
                    return iA0;
            }
        }
    }

    /** sanitizeRippleDrawableColor(Landroid/content/res/ColorStateList;)Landroid/content/res/ColorStateList; */
    public static Object sanitizeRippleDrawableColor(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                    arg1 = api.android.content.res.ColorStateList.valueOf(iA0);
                    return arg1;
            }
        }
    }

    /** shouldDrawRippleCompat([I)Z */
    public static int shouldDrawRippleCompat(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                    i3 = i2;
                    i4 = i3;
                case 1:
                    i5 = 1;
                    if (i2 >= i0) { block = 11; continue; }
                case 2:
                    i6 = ((int[]) arg1)[i2];
                    i7 = 0x101009e;
                    if (i6 != i7) { block = 4; continue; }
                case 3:
                    i3 = i5;
                    block = 10; continue;
                case 4:
                    i7 = 0x101009c;
                    if (i6 != i7) { block = 6; continue; }
                case 5:
                    i4 = i5;
                    block = 10; continue;
                case 6:
                    i7 = 0x10100a7;
                    if (i6 != i7) { block = 8; continue; }
                case 7:
                    block = 5; continue;
                case 8:
                    i7 = 0x1010367;
                    if (i6 != i7) { block = 10; continue; }
                case 9:
                    block = 5; continue;
                case 10:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 11:
                    if (i3 == 0) { block = 14; continue; }
                case 12:
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    i1 = i5;
                case 14:
                    return i1;
            }
        }
    }
}
