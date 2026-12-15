package lowered.androidx.transition;

/** ViewGroupUtilsApi14.java (androidx.transition.ViewGroupUtilsApi14) */
public final class ViewGroupUtilsApi14 {
    public static final int LAYOUT_TRANSITION_CHANGING = 4;
    public static final String TAG = "ViewGroupUtilsApi14";
    /** Ljava/lang/reflect/Method; */
    public static Object sCancelMethod;
    public static boolean sCancelMethodFetched;
    /** Landroid/animation/LayoutTransition; */
    public static Object sEmptyLayoutTransition;
    /** Ljava/lang/reflect/Field; */
    public static Object sLayoutSuppressedField;
    public static boolean sLayoutSuppressedFieldFetched;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** cancelLayoutTransition(Landroid/animation/LayoutTransition;)V */
    public static void cancelLayoutTransition(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewGroupUtilsApi14.sCancelMethodFetched;
                    o1 = "Failed to access cancel method by reflection";
                    i2 = 0;
                    o2 = null;
                    o3 = "ViewGroupUtilsApi14";
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    try {
                        o4 = api.android.animation.LayoutTransition.class;
                        o5 = "cancel";
                        o4 = ((api.java.lang.Class) o4).getDeclaredMethod(o5, o2);
                        api.androidx.transition.ViewGroupUtilsApi14.sCancelMethod = o4;
                        ((api.java.lang.reflect.AccessibleObject) o4).setAccessible(i0);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    api.android.util.Log.i(o3, o1);
                case 5:
                    api.androidx.transition.ViewGroupUtilsApi14.sCancelMethodFetched = i0;
                case 6:
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sCancelMethod;
                    if (o0 == null) { block = 11; continue; }
                case 7:
                    try {
                        ((api.java.lang.reflect.Method) o0).invoke(arg1, o2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 11; continue;
                case 9:
                    arg1 = "Failed to invoke cancel method by reflection";
                    api.android.util.Log.i(o3, arg1);
                    block = 11; continue;
                case 10:
                    api.android.util.Log.i(o3, o1);
                case 11:
                    return;
            }
        }
    }

    /** suppressLayout(Landroid/view/ViewGroup;Z)V */
    public static void suppressLayout(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.transition.ViewGroupUtilsApi14$1.$allocate();
                    ((api.androidx.transition.ViewGroupUtilsApi14$1) o0).$init();
                    api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition = o0;
                    i4 = 2;
                    ((api.android.animation.LayoutTransition) o0).setAnimator(i4, o3);
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    ((api.android.animation.LayoutTransition) o0).setAnimator(i2, o3);
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    ((api.android.animation.LayoutTransition) o0).setAnimator(i1, o3);
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    i4 = 3;
                    ((api.android.animation.LayoutTransition) o0).setAnimator(i4, o3);
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    i4 = 4;
                    ((api.android.animation.LayoutTransition) o0).setAnimator(i4, o3);
                case 2:
                    if (arg2 == 0) { block = 9; continue; }
                case 3:
                    oA1 = ((api.android.view.ViewGroup) arg1).getLayoutTransition();
                    if (oA1 == null) { block = 8; continue; }
                case 4:
                    i0 = ((api.android.animation.LayoutTransition) oA1).isRunning();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    api.androidx.transition.ViewGroupUtilsApi14.cancelLayoutTransition(oA1);
                case 6:
                    o0 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    if (oA1 == o0) { block = 8; continue; }
                case 7:
                    i0 = api.androidx.transition.R$id.transition_layout_save;
                    ((api.android.view.View) arg1).setTag(i0, oA1);
                case 8:
                    oA1 = api.androidx.transition.ViewGroupUtilsApi14.sEmptyLayoutTransition;
                    ((api.android.view.ViewGroup) arg1).setLayoutTransition(oA1);
                    block = 25; continue;
                case 9:
                    ((api.android.view.ViewGroup) arg1).setLayoutTransition(o3);
                    arg2 = api.androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedFieldFetched;
                    o0 = "ViewGroupUtilsApi14";
                    if (arg2 != 0) { block = 14; continue; }
                case 10:
                    try {
                        oA1 = api.android.view.ViewGroup.class;
                        o4 = "mLayoutSuppressed";
                        oA1 = ((api.java.lang.Class) oA1).getDeclaredField(o4);
                        api.androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField = oA1;
                        ((api.java.lang.reflect.AccessibleObject) oA1).setAccessible(i1);
                    } catch (caught.api.java.lang.NoSuchFieldException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 11:
                    block = 13; continue;
                case 12:
                    oA1 = "Failed to access mLayoutSuppressed field by reflection";
                    api.android.util.Log.i(o0, oA1);
                case 13:
                    api.androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedFieldFetched = i1;
                case 14:
                    oA1 = api.androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField;
                    if (oA1 == null) { block = 23; continue; }
                case 15:
                    try {
                        arg2 = ((api.java.lang.reflect.Field) oA1).getBoolean(arg1);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 20; continue;
                    }
                case 16:
                    if (arg2 == 0) { block = 21; continue; }
                case 17:
                    try {
                        o1 = api.androidx.transition.ViewGroupUtilsApi14.sLayoutSuppressedField;
                        ((api.java.lang.reflect.Field) o1).setBoolean(arg1, i2);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 21; continue;
                case 19:
                    i2 = arg2;
                case 20:
                    oA1 = "Failed to get mLayoutSuppressed field by reflection";
                    api.android.util.Log.i(o0, oA1);
                    arg2 = i2;
                case 21:
                    if (arg2 == 0) { block = 23; continue; }
                case 22:
                    ((api.android.view.View) arg1).requestLayout();
                case 23:
                    arg2 = api.androidx.transition.R$id.transition_layout_save;
                    oA1 = ((api.android.view.View) arg1).getTag(arg2);
                    oA1 = bridge.Runtime.cast(oA1, api.android.animation.LayoutTransition.class);
                    if (oA1 == null) { block = 25; continue; }
                case 24:
                    i0 = api.androidx.transition.R$id.transition_layout_save;
                    ((api.android.view.View) arg1).setTag(i0, o3);
                    ((api.android.view.ViewGroup) arg1).setLayoutTransition(oA1);
                case 25:
                    return;
            }
        }
    }
}
