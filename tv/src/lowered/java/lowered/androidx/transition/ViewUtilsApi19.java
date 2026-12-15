package lowered.androidx.transition;

/** ViewUtilsApi19.java (androidx.transition.ViewUtilsApi19) */
public final class ViewUtilsApi19 {
    public static boolean sTryHiddenTransitionAlpha;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.transition.ViewUtilsBase) self).$init();
        return;
    }

    /** clearNonTransitionAlpha(Landroid/view/View;)V */
    public static void clearNonTransitionAlpha(Object self, Object arg1) throws Throwable {
        return;
    }

    /** getTransitionAlpha(Landroid/view/View;)F */
    public static float getTransitionAlpha(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsApi19.sTryHiddenTransitionAlpha;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        iA1 = Float.floatToRawIntBits(api.androidx.transition.g.a(arg1));
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return Float.intBitsToFloat(iA1);
                case 3:
                    i0 = 0;
                    o0 = null;
                    api.androidx.transition.ViewUtilsApi19.sTryHiddenTransitionAlpha = i0;
                case 4:
                    iA1 = Float.floatToRawIntBits(((api.android.view.View) arg1).getAlpha());
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** saveNonTransitionAlpha(Landroid/view/View;)V */
    public static void saveNonTransitionAlpha(Object self, Object arg1) throws Throwable {
        return;
    }

    /** setTransitionAlpha(Landroid/view/View;F)V */
    public static void setTransitionAlpha(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsApi19.sTryHiddenTransitionAlpha;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.f.a(arg1, Float.intBitsToFloat(bits2));
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    return;
                case 3:
                    i0 = 0;
                    o0 = null;
                    api.androidx.transition.ViewUtilsApi19.sTryHiddenTransitionAlpha = i0;
                case 4:
                    ((api.android.view.View) arg1).setAlpha(Float.intBitsToFloat(bits2));
                    return;
            }
        }
    }
}
