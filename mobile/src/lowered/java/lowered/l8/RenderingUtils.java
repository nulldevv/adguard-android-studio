package lowered.l8;

/** RenderingUtils.kt (l8.n) */
public final class RenderingUtils {

    /** a(Li8/d;)Ljava/lang/String; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.i8.FqNameUnsafe) arg1).h();
        o0 = "pathSegments(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = api.l8.RenderingUtils.c(arg1);
        return arg1;
    }

    /** b(Li8/f;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.l8.RenderingUtils.e(arg1);
                    o1 = "asString(...)";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.i8.Name) arg1).d();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 96;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append$3(i2);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    block = 3; continue;
                case 2:
                    arg1 = ((api.i8.Name) arg1).d();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/List;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "pathSegments";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.i8.Name.class);
                    i2 = ((api.java.lang.StringBuilder) o0).length();
                    if (i2 <= 0) { block = 4; continue; }
                case 3:
                    o2 = ".";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                case 4:
                    o1 = api.l8.RenderingUtils.b(o1);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 1; continue;
                case 5:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    return arg1;
            }
        }
    }

    /** d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object d(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lowerRendered";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "lowerPrefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "upperRendered";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "upperPrefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "foldedPrefix";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = api.N8.o.K(arg1, arg2, i0, i1, o2);
                    if (i3 == 0) { block = 6; continue; }
                case 1:
                    i0 = api.N8.o.K(arg3, arg4, i0, i1, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 2:
                    iA1 = ((api.java.lang.String) arg2).length();
                    arg1 = ((api.java.lang.String) arg1).substring(iA1);
                    arg2 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    iA3 = ((api.java.lang.String) arg4).length();
                    arg3 = ((api.java.lang.String) arg3).substring(iA3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg2);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    ((api.java.lang.StringBuilder) arg2).append(arg5);
                    ((api.java.lang.StringBuilder) arg2).append(arg1);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    iA3 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg3);
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    return arg2;
                case 4:
                    iA0 = api.l8.RenderingUtils.f(arg1, arg3);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA1 = 33;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 6:
                    return o2;
            }
        }
    }

    /** e(Li8/f;)Z */
    public static int e(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.i8.Name) arg1).d();
                    o0 = "asString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.l8.KeywordStringsGenerated.a;
                    i0 = ((api.java.util.Set) o0).contains(arg1);
                    if (i0 != 0) { block = 10; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    i2 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 >= i2) { block = 7; continue; }
                case 3:
                    i2 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = api.java.lang.Character.isLetterOrDigit(i2);
                    if (i3 != 0) { block = 6; continue; }
                case 4:
                    i3 = 95;
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 7:
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    if (i1 != 0) { block = 9; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    iA0 = ((api.java.lang.String) arg1).codePointAt(i0);
                    iA0 = api.java.lang.Character.isJavaIdentifierStart$2(iA0);
                    if (iA0 != 0) { block = 11; continue; }
                case 10:
                    i0 = 1;
                case 11:
                    return i0;
            }
        }
    }

    /** f(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "lower";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "upper";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    o2 = "?";
                    o3 = "";
                    i4 = 0;
                    o4 = null;
                    o1 = arg2;
                    o0 = api.N8.o.E(o1, o2, o3, i4, i5, o6);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    i1 = 0;
                    o1 = null;
                    o2 = "?";
                    i3 = 0;
                    o3 = null;
                    i0 = api.N8.o.w(arg2, o2, i3, i0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    i1 = 63;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg2);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = 40;
                    ((api.java.lang.StringBuilder) o0).append$3(i1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ")?";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, arg2);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    i3 = 1;
                case 5:
                    return i3;
            }
        }
    }
}
