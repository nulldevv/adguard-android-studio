package lowered.B2;

/** ColorExtensions.kt (B2.c) */
public final class ColorExtensions {

    /** a(Landroid/content/Context;I)I */
    public static int a(Object arg1, int arg2) throws Throwable {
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
                        i0 = api.androidx.core.content.ContextCompat.getColor(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    return i0;
            }
        }
    }

    /** b(Landroid/content/Context;I)I */
    public static int b(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                case 1:
                    try {
                        iA0 = api.androidx.core.content.ContextCompat.getColor(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** c(IZ)Ljava/lang/String; */
    public static Object c(int colorInt, int withAlpha) throws Throwable {
        Object o0 = null, oA0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (colorInt != 0) { block = 5; continue; }
                case 1:
                    if (withAlpha == 0) { block = 3; continue; }
                case 2:
                    oA0 = "#00000000";
                    block = 4; continue;
                case 3:
                    oA0 = "#000000";
                case 4:
                    return oA0;
                case 5:
                    oA0 = api.A2.NumberExtensions.a(colorInt);
                    i0 = 8;
                    i1 = 48;
                    oA0 = api.V7.o.m0(oA0, i0, i1);
                    o0 = "#";
                    if (withAlpha == 0) { block = 7; continue; }
                case 6:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append(oA0);
                    oA0 = ((api.java.lang.StringBuilder) oA1).$toString();
                    return oA0;
                case 7:
                    withAlpha = ((api.java.lang.String) oA0).length();
                    withAlpha = withAlpha + -6;
                    i1 = ((api.java.lang.String) oA0).length();
                    oA0 = ((api.java.lang.String) oA0).subSequence(withAlpha, i1);
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    ((api.java.lang.StringBuilder) oA1).append$2(oA0);
                    oA0 = ((api.java.lang.StringBuilder) oA1).$toString();
                    return oA0;
            }
        }
    }
}
