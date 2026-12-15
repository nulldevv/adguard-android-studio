package lowered.S7;

/** JvmAbi.kt (S7.A) */
public final class JvmAbi {
    /** LS7/A; */
    public static Object a;
    /** Li8/c; */
    public static Object b;
    /** Li8/b; */
    public static Object c;
    /** Li8/b; */
    public static Object d;
    /** Li8/b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.S7.JvmAbi.$allocate();
        ((api.S7.JvmAbi) o0).$init();
        api.S7.JvmAbi.a = o0;
        o0 = api.i8.FqName.$allocate();
        o1 = "kotlin.jvm.JvmField";
        ((api.i8.FqName) o0).$init(o1);
        api.S7.JvmAbi.b = o0;
        o0 = api.i8.ClassId.m(o0);
        o1 = "topLevel(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.S7.JvmAbi.c = o0;
        o0 = api.i8.FqName.$allocate();
        o2 = "kotlin.reflect.jvm.internal.ReflectionFactoryImpl";
        ((api.i8.FqName) o0).$init(o2);
        o0 = api.i8.ClassId.m(o0);
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.S7.JvmAbi.d = o0;
        o0 = "kotlin/jvm/internal/RepeatableContainer";
        o0 = api.i8.ClassId.e(o0);
        o1 = "fromString(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        api.S7.JvmAbi.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** b(Ljava/lang/String;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "propertyName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = api.S7.JvmAbi.f(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "get";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = api.I8.a.a(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 3:
                    return arg1;
            }
        }
    }

    /** c(Ljava/lang/String;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "get";
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i0 = api.N8.o.K(arg1, o0, i1, i2, o3);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = "is";
                    iA0 = api.N8.o.K(arg1, o0, i1, i2, o3);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    i1 = 1;
                case 3:
                    return i1;
            }
        }
    }

    /** d(Ljava/lang/String;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA0 = 0;
        o0 = "name";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "set";
        i3 = 0;
        o3 = null;
        iA0 = api.N8.o.K(arg1, o2, i3, i0, o1);
        return iA0;
    }

    /** e(Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "propertyName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "set";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = api.S7.JvmAbi.f(arg1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    arg1 = ((api.java.lang.String) arg1).substring(i1);
                    o1 = "substring(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    block = 3; continue;
                case 2:
                    arg1 = api.I8.a.a(arg1);
                case 3:
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return arg1;
            }
        }
    }

    /** f(Ljava/lang/String;)Z */
    public static int f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "name";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    o1 = "is";
                    i2 = 0;
                    o2 = null;
                    i3 = 2;
                    i0 = api.N8.o.K(arg1, o1, i2, i3, o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = ((api.java.lang.String) arg1).length();
                    if (i0 != i3) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    iA0 = ((api.java.lang.String) arg1).charAt(i3);
                    i0 = 97;
                    i0 = api.kotlin.jvm.internal.Intrinsics.i(i0, iA0);
                    if (i0 > 0) { block = 6; continue; }
                case 5:
                    i0 = 122;
                    iA0 = api.kotlin.jvm.internal.Intrinsics.i(iA0, i0);
                    if (iA0 <= 0) { block = 7; continue; }
                case 6:
                    i2 = 1;
                case 7:
                    return i2;
            }
        }
    }

    /** a()Li8/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.S7.JvmAbi.e;
        return o0;
    }
}
