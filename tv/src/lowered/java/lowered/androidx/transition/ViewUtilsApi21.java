package lowered.androidx.transition;

/** ViewUtilsApi21.java (androidx.transition.ViewUtilsApi21) */
public final class ViewUtilsApi21 {
    public static boolean sTryHiddenSetAnimationMatrix;
    public static boolean sTryHiddenTransformMatrixToGlobal;
    public static boolean sTryHiddenTransformMatrixToLocal;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.transition.ViewUtilsApi19) self).$init();
        return;
    }

    /** setAnimationMatrix(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void setAnimationMatrix(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsApi21.sTryHiddenSetAnimationMatrix;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.h.a(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    api.androidx.transition.ViewUtilsApi21.sTryHiddenSetAnimationMatrix = iA1;
                case 4:
                    return;
            }
        }
    }

    /** transformMatrixToGlobal(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void transformMatrixToGlobal(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsApi21.sTryHiddenTransformMatrixToGlobal;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.i.a(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    api.androidx.transition.ViewUtilsApi21.sTryHiddenTransformMatrixToGlobal = iA1;
                case 4:
                    return;
            }
        }
    }

    /** transformMatrixToLocal(Landroid/view/View;Landroid/graphics/Matrix;)V */
    public static void transformMatrixToLocal(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsApi21.sTryHiddenTransformMatrixToLocal;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.j.a(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    api.androidx.transition.ViewUtilsApi21.sTryHiddenTransformMatrixToLocal = iA1;
                case 4:
                    return;
            }
        }
    }
}
