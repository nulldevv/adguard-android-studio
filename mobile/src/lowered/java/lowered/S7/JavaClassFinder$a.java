package lowered.S7;

/** JavaClassFinder.kt (S7.p$a) */
public final class JavaClassFinder$a {
    /** Li8/b; */
    public Object a;
    /** [B */
    public byte[] b;
    /** LZ7/g; */
    public Object c;

    /** <init>(Li8/b;[BLZ7/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "classId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.S7.JavaClassFinder$a) self).a = arg1;
        ((api.S7.JavaClassFinder$a) self).b = arg2;
        ((api.S7.JavaClassFinder$a) self).c = arg3;
        return;
    }

    /** <init>(Li8/b;[BLZ7/g;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg4 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    arg2 = o0;
                case 2:
                    arg4 = arg4 & 4;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = o0;
                case 4:
                    ((api.S7.JavaClassFinder$a) self).$init(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** a()Li8/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.S7.JavaClassFinder$a) self).a;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.S7.JavaClassFinder$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.S7.JavaClassFinder$a.class);
                    o1 = ((api.S7.JavaClassFinder$a) self).a;
                    o3 = ((api.S7.JavaClassFinder$a) arg1).a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.S7.JavaClassFinder$a) self).b;
                    o3 = ((api.S7.JavaClassFinder$a) arg1).b;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.S7.JavaClassFinder$a) self).c;
                    arg1 = ((api.S7.JavaClassFinder$a) arg1).c;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.S7.JavaClassFinder$a) self).a;
                    i0 = ((api.i8.ClassId) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.S7.JavaClassFinder$a) self).b;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = api.java.util.Arrays.$hashCode$4(o1);
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.S7.JavaClassFinder$a) self).c;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Request(classId=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.JavaClassFinder$a) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", previouslyFoundClassFileContent=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.JavaClassFinder$a) self).b;
        o1 = api.java.util.Arrays.$toString$2(o1);
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", outerClass=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.S7.JavaClassFinder$a) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
