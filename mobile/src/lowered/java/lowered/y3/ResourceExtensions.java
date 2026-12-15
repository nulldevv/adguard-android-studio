package lowered.y3;

/** ResourceExtensions.kt (y3.j) */
public final class ResourceExtensions {

    /** a(Landroid/content/Context;I)I */
    public static int a(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, iA0 = 0;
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
                    o1 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o1).$init();
                    arg1 = ((api.android.content.Context) arg1).getTheme();
                    i2 = 1;
                    iA0 = ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(arg2, o1, i2);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.android.util.TypedValue) o1).resourceId;
                case 4:
                    return i0;
            }
        }
    }

    /** b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I */
    public static int b(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "resName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "resType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.android.content.Context) arg1).getResources();
                    arg1 = ((api.android.content.Context) arg1).getPackageName();
                    iA0 = ((api.android.content.res.Resources) o0).getIdentifier(arg2, arg3, arg1);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    arg4 = iA0;
                case 2:
                    return arg4;
            }
        }
    }

    /** c(Landroid/content/Context;III)I */
    public static int c(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        oA1 = new int[] {arg2};
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg3, oA1);
        oA1 = "obtainStyledAttributes(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, oA1);
        arg2 = 0;
        oA1 = null;
        arg2 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg2, arg4);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return arg2;
    }

    /** d(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object; */
    public static Object d(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "attributesPayload";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, arg3, arg4, arg5);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        o0 = ((api.kotlin.jvm.functions.Function1) arg6).invoke(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    if (arg1 == null) { block = 12; continue; }
                case 4:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    block = 12; continue;
                case 5:
                    arg2 = caughtError;
                    o0 = arg1;
                    block = 13; continue;
                case 6:
                    arg2 = caughtError;
                    block = 9; continue;
                case 7:
                    arg2 = caughtError;
                    block = 13; continue;
                case 8:
                    arg2 = caughtError;
                    arg1 = o0;
                case 9:
                    try {
                        arg3 = api.y3.Commons.a();
                        oA3 = "The error occurred while obtaining attributes";
                        ((api.C3.AsyncLoggerDecorator) arg3).error(oA3, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 10:
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    block = 4; continue;
                case 12:
                    return o0;
                case 13:
                    if (o0 == null) { block = 15; continue; }
                case 14:
                    ((api.android.content.res.TypedArray) o0).recycle();
                case 15:
                    throw (Throwable) arg2;
            }
        }
    }

    /** e(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object e(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    i4 = i0;
                    block = 3; continue;
                case 2:
                    i4 = arg4;
                case 3:
                    arg4 = arg7 & 8;
                    if (arg4 == 0) { block = 5; continue; }
                case 4:
                    i5 = i0;
                    block = 6; continue;
                case 5:
                    i5 = arg5;
                case 6:
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o6 = arg6;
                    arg1 = api.y3.ResourceExtensions.d(o1, o2, o3, i4, i5, o6);
                    return arg1;
            }
        }
    }
}
