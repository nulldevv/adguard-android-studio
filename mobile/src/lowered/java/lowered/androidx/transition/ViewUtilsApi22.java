package lowered.androidx.transition;

/** ViewUtilsApi22.java (androidx.transition.ViewUtilsApi22) */
public final class ViewUtilsApi22 {
    public static boolean sTryHiddenSetLeftTopRightBottom;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.transition.ViewUtilsApi21) self).$init();
        return;
    }

    /** setLeftTopRightBottom(Landroid/view/View;IIII)V */
    public static void setLeftTopRightBottom(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.transition.ViewUtilsApi22.sTryHiddenSetLeftTopRightBottom;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    try {
                        api.androidx.transition.k.a(arg1, arg2, arg3, arg4, arg5);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    api.androidx.transition.ViewUtilsApi22.sTryHiddenSetLeftTopRightBottom = iA1;
                case 4:
                    return;
            }
        }
    }
}
