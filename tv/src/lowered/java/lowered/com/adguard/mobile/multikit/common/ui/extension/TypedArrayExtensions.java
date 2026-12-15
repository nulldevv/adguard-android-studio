package lowered.com.adguard.mobile.multikit.common.ui.extension;

/** TypedArrayExtensions.kt (com.adguard.mobile.multikit.common.ui.extension.p) */
public final class TypedArrayExtensions {

    /** a(Landroid/content/res/TypedArray;ILandroid/content/Context;I)I */
    public static int a(Object arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    iA0 = ((api.android.content.res.TypedArray) arg1).getColor(arg2, i0);
                    if (iA0 == 0) { block = 2; continue; }
                case 1:
                    i0 = iA0;
                    block = 4; continue;
                case 2:
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.B2.ColorExtensions.a(arg3, arg4);
                case 4:
                    return i0;
            }
        }
    }

    /** b(Landroid/content/res/TypedArray;ILandroid/content/Context;II)F */
    public static float b(Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        iA0 = ((api.android.content.res.TypedArray) arg1).getResourceId(arg2, i0);
                        if (iA0 != 0) { block = 4; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        iA0 = Float.floatToRawIntBits(api.B2.DimensionExtensions.b(arg3, arg4));
                        block = 5; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 8; continue;
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        iA0 = Float.floatToRawIntBits(api.B2.DimensionExtensions.a(arg3, iA0));
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        arg2 = bridge.Runtime.cmpg(Float.intBitsToFloat(iA0), Float.intBitsToFloat(i1));
                        if (arg2 != 0) { block = 7; continue; }
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        iA0 = Float.floatToRawIntBits(api.B2.DimensionExtensions.a(arg3, arg5));
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    i1 = iA0;
                    block = 9; continue;
                case 8:
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.Commons.a();
                    arg3 = "The error occurred while getting a dimension";
                    ((api.F2.AsyncLoggerDecorator) oA1).error(arg3, arg1);
                case 9:
                    return Float.intBitsToFloat(i1);
            }
        }
    }

    /** c(Landroid/content/res/TypedArray;ILandroid/content/Context;IIILjava/lang/Object;)F */
    public static float c(Object arg1, int arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg4 = i0;
                case 2:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 4; continue; }
                case 3:
                    arg5 = i0;
                case 4:
                    iA0 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.b(arg1, arg2, arg3, arg4, arg5));
                    return Float.intBitsToFloat(iA0);
            }
        }
    }

    /** d(Landroid/content/res/TypedArray;I)Landroid/graphics/drawable/Drawable; */
    public static Object d(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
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
                        arg1 = ((api.android.content.res.TypedArray) arg1).getDrawable(arg2);
                    } catch (caught.api.java.lang.RuntimeException error) {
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
                    o2 = "The error occurred while getting a drawable by ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.AsyncLoggerDecorator) o0).error(oA1, arg1);
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** e(Landroid/content/res/TypedArray;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.End;
        o1 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions$a.e;
        arg1 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.g(arg1, arg2, o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.class);
        return arg1;
    }

    /** f(Landroid/content/res/TypedArray;I)Lcom/adguard/mobile/multikit/common/ui/view/construct/support/Ellipsize; */
    public static Object f(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.None;
        o1 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions$b.$allocate();
        o2 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.Companion;
        ((api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions$b) o1).$init(o2);
        arg1 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.g(arg1, arg2, o0, o1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.class);
        return arg1;
    }

    /** g(Landroid/content/res/TypedArray;ILt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e; */
    public static Object g(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "default";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = "ofOrNull";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    i0 = ((api.t4.Countable) arg3).getCode();
                    iA0 = ((api.android.content.res.TypedArray) arg1).getInt(arg2, i0);
                    arg1 = api.java.lang.Integer.valueOf(iA0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.t4.Countable.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg3 = arg1;
                case 3:
                    return arg3;
            }
        }
    }
}
