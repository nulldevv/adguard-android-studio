package lowered.X7;

/** JavaTypeAttributes.kt (X7.a) */
public final class JavaTypeAttributes$a {
    /** LA8/s0; */
    public Object d;
    /** LX7/c; */
    public Object e;
    public boolean f;
    public boolean g;
    /** Ljava/util/Set; */
    public Object h;
    /** LA8/O; */
    public Object i;

    /** <init>(LA8/s0;LX7/c;ZZLjava/util/Set;LA8/O;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        o0 = "howThisTypeIsUsed";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "flexibility";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.A8.ErasureTypeAttributes) self).$init(arg1, arg5, arg6);
        ((api.X7.JavaTypeAttributes$a) self).d = arg1;
        ((api.X7.JavaTypeAttributes$a) self).e = arg2;
        ((api.X7.JavaTypeAttributes$a) self).f = arg3;
        ((api.X7.JavaTypeAttributes$a) self).g = arg4;
        ((api.X7.JavaTypeAttributes$a) self).h = arg5;
        ((api.X7.JavaTypeAttributes$a) self).i = arg6;
        return;
    }

    /** <init>(LA8/s0;LX7/c;ZZLjava/util/Set;LA8/O;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, oA3 = null;
        int i3 = 0, i4 = 0, iA2 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg7 & 2;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.X7.JavaTypeFlexibility.INFLEXIBLE;
                case 2:
                    o2 = arg2;
                    iA2 = arg7 & 4;
                    iA8 = 0;
                    arg8 = null;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    i3 = iA8;
                    block = 5; continue;
                case 4:
                    i3 = arg3;
                case 5:
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 7; continue; }
                case 6:
                    i4 = iA8;
                    block = 8; continue;
                case 7:
                    i4 = arg4;
                case 8:
                    iA2 = arg7 & 16;
                    arg3 = 0;
                    oA3 = null;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    o5 = oA3;
                    block = 11; continue;
                case 10:
                    o5 = arg5;
                case 11:
                    iA2 = arg7 & 32;
                    if (iA2 == 0) { block = 13; continue; }
                case 12:
                    o6 = oA3;
                    block = 14; continue;
                case 13:
                    o6 = arg6;
                case 14:
                    o0 = self;
                    o1 = arg1;
                    ((api.X7.JavaTypeAttributes$a) o0).$init(o1, o2, i3, i4, o5, o6);
                    return;
            }
        }
    }

    /** f(LX7/a;LA8/s0;LX7/c;ZZLjava/util/Set;LA8/O;ILjava/lang/Object;)LX7/a; */
    public static Object f(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o2 = null, o3 = null, oA3 = null, oA4 = null, oA7 = null;
        int i0 = 0, i1 = 0, iA2 = 0, iA5 = 0, iA6 = 0, iA8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA8 = arg8 & 1;
                    if (iA8 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.X7.JavaTypeAttributes$a) arg1).d;
                case 2:
                    iA8 = arg8 & 2;
                    if (iA8 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.X7.JavaTypeAttributes$a) arg1).e;
                case 4:
                    arg9 = arg3;
                    iA2 = arg8 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.X7.JavaTypeAttributes$a) arg1).f;
                case 6:
                    i0 = arg4;
                    iA2 = arg8 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.X7.JavaTypeAttributes$a) arg1).g;
                case 8:
                    i1 = arg5;
                    iA2 = arg8 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.X7.JavaTypeAttributes$a) arg1).h;
                case 10:
                    o2 = arg6;
                    iA2 = arg8 & 32;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.X7.JavaTypeAttributes$a) arg1).i;
                case 12:
                    o3 = arg7;
                    arg3 = arg1;
                    oA3 = arg2;
                    oA4 = arg9;
                    iA5 = i0;
                    iA6 = i1;
                    oA7 = o2;
                    arg9 = o3;
                    arg1 = ((api.X7.JavaTypeAttributes$a) arg3).e(oA3, oA4, iA5, iA6, oA7, arg9);
                    return arg1;
            }
        }
    }

    /** a()LA8/O; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.JavaTypeAttributes$a) self).i;
        return o0;
    }

    /** b()LA8/s0; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.JavaTypeAttributes$a) self).d;
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.JavaTypeAttributes$a) self).h;
        return o0;
    }

    /** d(LJ7/g0;)LA8/y; */
    public static Object d(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X7.JavaTypeAttributes$a) self).m(arg1);
        return arg1;
    }

    /** e(LA8/s0;LX7/c;ZZLjava/util/Set;LA8/O;)LX7/a; */
    public static Object e(Object self, Object arg1, Object arg2, int arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null;
        int i4 = 0, i5 = 0;
        o0 = "howThisTypeIsUsed";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "flexibility";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = api.X7.JavaTypeAttributes$a.$allocate();
        o1 = o0;
        o2 = arg1;
        o3 = arg2;
        i4 = arg3;
        i5 = arg4;
        o6 = arg5;
        o7 = arg6;
        ((api.X7.JavaTypeAttributes$a) o1).$init(o2, o3, i4, i5, o6, o7);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X7.JavaTypeAttributes$a ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.X7.JavaTypeAttributes$a.class);
                    o0 = ((api.X7.JavaTypeAttributes$a) arg1).a();
                    o2 = ((api.X7.JavaTypeAttributes$a) self).a();
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.X7.JavaTypeAttributes$a) arg1).b();
                    o2 = ((api.X7.JavaTypeAttributes$a) self).b();
                    if (o0 != o2) { block = 8; continue; }
                case 4:
                    o0 = ((api.X7.JavaTypeAttributes$a) arg1).e;
                    o2 = ((api.X7.JavaTypeAttributes$a) self).e;
                    if (o0 != o2) { block = 8; continue; }
                case 5:
                    i0 = ((api.X7.JavaTypeAttributes$a) arg1).f;
                    i2 = ((api.X7.JavaTypeAttributes$a) self).f;
                    if (i0 != i2) { block = 8; continue; }
                case 6:
                    iA1 = ((api.X7.JavaTypeAttributes$a) arg1).g;
                    i0 = ((api.X7.JavaTypeAttributes$a) self).g;
                    if (iA1 != i0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    return i1;
            }
        }
    }

    /** g()LX7/c; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X7.JavaTypeAttributes$a) self).e;
        return o0;
    }

    /** h()Z */
    public static int h(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X7.JavaTypeAttributes$a) self).g;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X7.JavaTypeAttributes$a) self).a();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = i0 * 31;
                    o2 = ((api.X7.JavaTypeAttributes$a) self).b();
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i1 = i1 + i2;
                    i0 = i0 + i1;
                    i1 = i0 * 31;
                    o2 = ((api.X7.JavaTypeAttributes$a) self).e;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i1 = i1 + i2;
                    i0 = i0 + i1;
                    i1 = i0 * 31;
                    i2 = ((api.X7.JavaTypeAttributes$a) self).f;
                    i1 = i1 + i2;
                    i0 = i0 + i1;
                    i1 = i0 * 31;
                    i2 = ((api.X7.JavaTypeAttributes$a) self).g;
                    i1 = i1 + i2;
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Z */
    public static int i(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X7.JavaTypeAttributes$a) self).f;
        return i0;
    }

    /** j(Z)LX7/a; */
    public static Object j(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        i7 = 59;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o0 = self;
        i3 = arg1;
        oA1 = api.X7.JavaTypeAttributes$a.f(o0, o1, o2, i3, i4, o5, o6, i7, o8);
        return oA1;
    }

    /** k(LA8/O;)LX7/a; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        i7 = 31;
        i8 = 0;
        o8 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o6 = arg1;
        arg1 = api.X7.JavaTypeAttributes$a.f(o0, o1, o2, i3, i4, o5, o6, i7, o8);
        return arg1;
    }

    /** l(LX7/c;)LX7/a; */
    public static Object l(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "flexibility";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i8 = 61;
        i9 = 0;
        o9 = null;
        i2 = 0;
        o2 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o1 = self;
        o3 = arg1;
        arg1 = api.X7.JavaTypeAttributes$a.f(o1, o2, o3, i4, i5, o6, o7, i8, o9);
        return arg1;
    }

    /** m(LJ7/g0;)LX7/a; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "typeParameter";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.X7.JavaTypeAttributes$a) self).c();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.X7.JavaTypeAttributes$a) self).c();
                    arg1 = api.f7.V.m(o0, arg1);
                case 2:
                    o5 = arg1;
                    block = 4; continue;
                case 3:
                    arg1 = api.f7.V.c(arg1);
                    block = 2; continue;
                case 4:
                    i7 = 47;
                    i8 = 0;
                    o8 = null;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = self;
                    arg1 = api.X7.JavaTypeAttributes$a.f(o0, o1, o2, i3, i4, o5, o6, i7, o8);
                    return arg1;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "JavaTypeAttributes(howThisTypeIsUsed=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.JavaTypeAttributes$a) self).d;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", flexibility=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.JavaTypeAttributes$a) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", isRaw=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.X7.JavaTypeAttributes$a) self).f;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", isForAnnotationParameter=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.X7.JavaTypeAttributes$a) self).g;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", visitedTypeParameters=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.JavaTypeAttributes$a) self).h;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = ", defaultType=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X7.JavaTypeAttributes$a) self).i;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
