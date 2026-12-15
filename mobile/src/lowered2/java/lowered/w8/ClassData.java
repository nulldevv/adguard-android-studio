package lowered.w8;

/** ClassData.kt (w8.g) */
public final class ClassData {
    /** Lf8/c; */
    public Object a;
    /** Ld8/c; */
    public Object b;
    /** Lf8/a; */
    public Object c;
    /** LJ7/b0; */
    public Object d;

    /** <init>(Lf8/c;Ld8/c;Lf8/a;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "nameResolver";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "classProto";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "metadataVersion";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "sourceElement";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w8.ClassData) self).a = arg1;
        ((api.w8.ClassData) self).b = arg2;
        ((api.w8.ClassData) self).c = arg3;
        ((api.w8.ClassData) self).d = arg4;
        return;
    }

    /** a()Lf8/c; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.ClassData) self).a;
        return o0;
    }

    /** b()Ld8/c; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.ClassData) self).b;
        return o0;
    }

    /** c()Lf8/a; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.ClassData) self).c;
        return o0;
    }

    /** d()LJ7/b0; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w8.ClassData) self).d;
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
                    i1 = (arg1 instanceof api.w8.ClassData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.w8.ClassData.class);
                    o1 = ((api.w8.ClassData) self).a;
                    o3 = ((api.w8.ClassData) arg1).a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.w8.ClassData) self).b;
                    o3 = ((api.w8.ClassData) arg1).b;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.w8.ClassData) self).c;
                    o3 = ((api.w8.ClassData) arg1).c;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.w8.ClassData) self).d;
                    arg1 = ((api.w8.ClassData) arg1).d;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, arg1);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.w8.ClassData) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.w8.ClassData) self).b;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.w8.ClassData) self).c;
        i1 = ((api.f8.BinaryVersion) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        o1 = ((api.w8.ClassData) self).d;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "ClassData(nameResolver=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.w8.ClassData) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", classProto=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.w8.ClassData) self).b;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", metadataVersion=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.w8.ClassData) self).c;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", sourceElement=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.w8.ClassData) self).d;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
