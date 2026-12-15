package lowered.androidx.transition;

/** ViewUtilsApi23.java (androidx.transition.ViewUtilsApi23) */
public final class ViewUtilsApi23 {
    public static boolean sTryHiddenSetTransitionVisibility;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.transition.ViewUtilsApi22) self).$init();
        return;
    }

    /** setTransitionVisibility(Landroid/view/View;I)V */
    public static void setTransitionVisibility(Object self, Object arg1, int arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 28;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.transition.ViewUtilsBase) self).$parent$setTransitionVisibility(arg1, arg2);
                    block = 6; continue;
                case 2:
                    i0 = api.androidx.transition.ViewUtilsApi23.sTryHiddenSetTransitionVisibility;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    try {
                        api.androidx.transition.l.a(arg1, arg2);
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    api.androidx.transition.ViewUtilsApi23.sTryHiddenSetTransitionVisibility = iA1;
                case 6:
                    return;
            }
        }
    }
}
