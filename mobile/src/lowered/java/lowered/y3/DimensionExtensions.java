package lowered.y3;

/** DimensionExtensions.kt (y3.f) */
public final class DimensionExtensions {

    /** a(Landroid/content/Context;I)F */
    public static float a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        i0 = Float.floatToRawIntBits(((api.android.content.res.Resources) arg1).getDimension(arg2));
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o1 = api.y3.Commons.a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The error occurred while getting dimension by ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.AsyncLoggerDecorator) o1).error(oA1, arg1);
                case 5:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** b(Landroid/content/Context;I)F */
    public static float b(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return Float.intBitsToFloat(i0);
                case 2:
                    arg2 = api.y3.ResourceExtensions.a(arg1, arg2);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = Float.floatToRawIntBits(api.y3.DimensionExtensions.a(arg1, arg2));
                case 5:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** c(Landroid/content/Context;II)I */
    public static int c(Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg3 = ((api.android.content.res.Resources) arg1).getDimensionPixelSize(arg2);
                    } catch (caught.api.android.content.res.Resources$NotFoundException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = caughtError;
                    o0 = api.y3.Commons.a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "The error occurred while getting dimension pixel size by ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).error(oA1, arg1);
                case 5:
                    return arg3;
            }
        }
    }

    /** d(Landroid/content/Context;I)I */
    public static int d(Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg2 = api.y3.ResourceExtensions.a(arg1, arg2);
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = api.y3.DimensionExtensions.c(arg1, arg2, i0);
                case 5:
                    return i0;
            }
        }
    }
}
