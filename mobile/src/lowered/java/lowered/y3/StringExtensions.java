package lowered.y3;

/** StringExtensions.kt (y3.k) */
public final class StringExtensions {

    /** a(Landroid/content/Context;I[Ljava/lang/Object;)Ljava/lang/CharSequence; */
    public static Object a(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "args";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, i0);
                    if (arg2 != 0) { block = 6; continue; }
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 6:
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, i0);
                    arg1 = ((api.android.content.Context) arg1).getString(arg2, arg3);
                    arg2 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, arg2);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.android.content.Context) arg1).getText(arg2);
                case 8:
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;III)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg3 != 0) { block = 4; continue; }
                case 1:
                    if (arg4 == 0) { block = 4; continue; }
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getString(arg4);
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).getQuantityString(arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    oA2 = api.y3.Commons.a();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "The error occurred while getting plural string with id ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA2).error(oA1, arg1);
                    arg1 = "";
                case 8:
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    if (arg3 != 0) { block = 4; continue; }
                case 1:
                    if (arg4 == 0) { block = 4; continue; }
                case 2:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getString(arg4);
                        block = 5; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 7; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg4 = java.lang.reflect.Array.getLength(arg5);
                        oA3 = api.java.util.Arrays.copyOf(arg5, arg4);
                        arg1 = ((api.android.content.res.Resources) arg1).getQuantityString(arg2, arg3, oA3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    oA2 = api.y3.Commons.a();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    arg5 = "The error occurred while getting plural string with id ";
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA2).error(oA1, arg1);
                    arg1 = "";
                case 8:
                    return arg1;
            }
        }
    }

    /** d(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/CharSequence; */
    public static Object d(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, iA0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    i0 = 63;
                    if (arg3 != 0) { block = 7; continue; }
                case 1:
                    if (arg4 == 0) { block = 7; continue; }
                case 2:
                    arg3 = 0;
                    oA2 = null;
                case 3:
                    try {
                        arg5 = new api.java.lang.Object[arg3];
                        if (arg4 != 0) { block = 5; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        iA0 = 0;
                        arg1 = null;
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        oA2 = api.java.util.Arrays.copyOf(arg5, arg3);
                        arg1 = ((api.android.content.Context) arg1).getString(arg4, oA2);
                        arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i0);
                        block = 10; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg4 = java.lang.reflect.Array.getLength(arg5);
                        oA3 = api.java.util.Arrays.copyOf(arg5, arg4);
                        arg1 = ((api.android.content.res.Resources) arg1).getQuantityString(arg2, arg3, oA3);
                        arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    oA2 = api.y3.Commons.a();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    arg5 = "The error occurred while getting HTML plural string with id ";
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.C3.AsyncLoggerDecorator) oA2).error(oA1, arg1);
                    arg1 = "";
                case 10:
                    return arg1;
            }
        }
    }

    /** e(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                case 1:
                    try {
                        arg1 = ((api.android.content.Context) arg1).getResources();
                        arg1 = ((api.android.content.res.Resources) arg1).openRawResource(arg2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 2:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.d(arg1);
                        o0 = api.N8.Charsets.b;
                        o1 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o1).$init(arg1, o0);
                        o0 = api.q7.ReadWrite$o.f(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    try {
                        api.q7.Closeable.a(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    return o0;
                case 6:
                    arg1 = caughtError;
                    block = 11; continue;
                case 7:
                    o0 = caughtError;
                case 8:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 9:
                    o1 = caughtError;
                case 10:
                    try {
                        api.q7.Closeable.a(arg1, o0);
                        throw (Throwable) o1;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Error getting resource ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(oA1, arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** f(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I */
    public static int f(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "value";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        arg2 = api.y3.Commons.b(arg2, arg3);
        arg3 = "string";
        iA0 = api.y3.ResourceExtensions.b(arg1, arg2, arg3, arg4);
        return iA0;
    }
}
