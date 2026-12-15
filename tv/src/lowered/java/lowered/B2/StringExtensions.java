package lowered.B2;

/** StringExtensions.kt (B2.k) */
public final class StringExtensions {

    /** a(Landroid/content/Context;III)Ljava/lang/String; */
    public static Object a(Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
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
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    oA2 = api.B2.Commons.a();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "The error occurred while getting plural string with id ";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.AsyncLoggerDecorator) oA2).error(oA1, arg1);
                    arg1 = "";
                case 8:
                    return arg1;
            }
        }
    }

    /** b(Landroid/content/Context;III[Ljava/lang/Object;)Ljava/lang/String; */
    public static Object b(Object arg1, int arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null, oA3 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "arguments";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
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
                        oA3 = api.java.util.Arrays.copyOf$2(arg5, arg4);
                        arg1 = ((api.android.content.res.Resources) arg1).getQuantityString(arg2, arg3, oA3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    block = 8; continue;
                case 7:
                    oA2 = api.B2.Commons.a();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    arg5 = "The error occurred while getting plural string with id ";
                    ((api.java.lang.StringBuilder) oA3).append(arg5);
                    ((api.java.lang.StringBuilder) oA3).append(arg2);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.F2.AsyncLoggerDecorator) oA2).error(oA1, arg1);
                    arg1 = "";
                case 8:
                    return arg1;
            }
        }
    }

    /** c(Landroid/content/Context;I)Ljava/lang/String; */
    public static Object c(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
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
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                        o0 = api.V7.Charsets.b;
                        o1 = api.java.io.InputStreamReader.$allocate();
                        ((api.java.io.InputStreamReader) o1).$init(arg1, o0);
                        o0 = api.y6.ReadWrite$o.f(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    try {
                        api.y6.Closeable.a(arg1, o1);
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
                        api.y6.Closeable.a(arg1, o0);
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
}
