package lowered.o8;

/** ClassLiteralValue.kt (o8.f) */
public final class ClassLiteralValue {
    /** Li8/b; */
    public Object a;
    public int b;

    /** <init>(Li8/b;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "classId";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.o8.ClassLiteralValue) self).a = arg1;
        ((api.o8.ClassLiteralValue) self).b = arg2;
        return;
    }

    /** a()Li8/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.ClassLiteralValue) self).a;
        return o0;
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o8.ClassLiteralValue) self).b;
        return i0;
    }

    /** c()I */
    public static int c(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o8.ClassLiteralValue) self).b;
        return i0;
    }

    /** d()Li8/b; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o8.ClassLiteralValue) self).a;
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
                    i1 = (arg1 instanceof api.o8.ClassLiteralValue ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.o8.ClassLiteralValue.class);
                    o1 = ((api.o8.ClassLiteralValue) self).a;
                    o3 = ((api.o8.ClassLiteralValue) arg1).a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.o8.ClassLiteralValue) self).b;
                    iA1 = ((api.o8.ClassLiteralValue) arg1).b;
                    if (i1 == iA1) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.o8.ClassLiteralValue) self).a;
        i0 = ((api.i8.ClassId) o0).$hashCode();
        i0 = i0 * 31;
        i1 = ((api.o8.ClassLiteralValue) self).b;
        i1 = api.java.lang.Integer.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    i1 = ((api.o8.ClassLiteralValue) self).b;
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    if (i3 >= i1) { block = 3; continue; }
                case 2:
                    o4 = "kotlin/Array<";
                    ((api.java.lang.StringBuilder) o0).append(o4);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    o1 = ((api.o8.ClassLiteralValue) self).a;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    i1 = ((api.o8.ClassLiteralValue) self).b;
                case 4:
                    if (i2 >= i1) { block = 6; continue; }
                case 5:
                    o3 = ">";
                    ((api.java.lang.StringBuilder) o0).append(o3);
                    i2 = i2 + 1;
                    block = 4; continue;
                case 6:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
            }
        }
    }
}
