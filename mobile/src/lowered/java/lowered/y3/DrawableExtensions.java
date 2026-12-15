package lowered.y3;

/** DrawableExtensions.kt (y3.g) */
public final class DrawableExtensions {

    /** a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I */
    public static int a(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg2 = api.y3.Commons.b(arg2, arg3);
        arg3 = "drawable";
        iA0 = api.y3.ResourceExtensions.b(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;IILjava/lang/Object;)I */
    public static int b(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = arg5 & 1;
                    if (arg5 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    iA0 = api.y3.DrawableExtensions.a(arg1, arg2, arg3, arg4);
                    return iA0;
            }
        }
    }

    /** c(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while getting a drawable with id: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).error(oA1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }
}
