package lowered.B2;

/** ColorStateListExtensions.kt (B2.d) */
public final class ColorStateListExtensions {

    /** a(Landroid/content/Context;I)Landroid/content/res/ColorStateList; */
    public static Object a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.android.util.TypedValue.$allocate();
                        ((api.android.util.TypedValue) o1).$init();
                        o2 = ((api.android.content.Context) arg1).getTheme();
                        i3 = 1;
                        arg2 = ((api.android.content.res.Resources$Theme) o2).resolveAttribute(arg2, o1, i3);
                        if (arg2 == 0) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = ((api.android.util.TypedValue) o1).resourceId;
                        o0 = api.androidx.core.content.ContextCompat.getColorStateList(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return o0;
            }
        }
    }
}
