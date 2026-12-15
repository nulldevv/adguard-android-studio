package lowered.androidx.core.view;

/** WindowInsetsCompat.java (androidx.core.view.WindowInsetsCompat$Impl28) */
public final class WindowInsetsCompat$Impl28 {

    /** <init>(Landroidx/core/view/WindowInsetsCompat;Landroid/view/WindowInsets;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$Impl21) self).$init$2(arg1, arg2);
        return;
    }

    /** <init>(Landroidx/core/view/WindowInsetsCompat;Landroidx/core/view/WindowInsetsCompat$Impl28;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.core.view.WindowInsetsCompat$Impl21) self).$init(arg1, arg2);
        return;
    }

    /** consumeDisplayCutout()Landroidx/core/view/WindowInsetsCompat; */
    public static Object consumeDisplayCutout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
        o0 = ((api.android.view.WindowInsets) o0).consumeDisplayCutout();
        o0 = api.androidx.core.view.WindowInsetsCompat.toWindowInsetsCompat(o0);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.androidx.core.view.WindowInsetsCompat$Impl28 ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.core.view.WindowInsetsCompat$Impl28.class);
                    o1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
                    o3 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) arg1).mPlatformInsets;
                    i1 = api.java.util.Objects.$equals(o1, o3);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mRootViewVisibleInsets;
                    arg1 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) arg1).mRootViewVisibleInsets;
                    iA1 = api.java.util.Objects.$equals(o1, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** getDisplayCutout()Landroidx/core/view/DisplayCutoutCompat; */
    public static Object getDisplayCutout(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
        o0 = ((api.android.view.WindowInsets) o0).getDisplayCutout();
        o0 = api.androidx.core.view.DisplayCutoutCompat.wrap(o0);
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.WindowInsetsCompat$Impl20) self).mPlatformInsets;
        i0 = ((api.android.view.WindowInsets) o0).$hashCode();
        return i0;
    }
}
