package lowered.f7;

/** RawType.kt (f7.h) */
public final class RawType {

    /** <init>(LI7/O;LI7/O;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "lowerBound";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "upperBound";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        i0 = 0;
        o0 = null;
        ((api.f7.RawType) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(LI7/O;LI7/O;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.I7.KotlinType$A) self).$init(arg1, arg2);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    oA3 = api.J7.KotlinTypeChecker.a;
                    ((api.J7.KotlinTypeChecker) oA3).c(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** W0(Ljava/lang/String;Ljava/lang/String;)Z */
    public static int W0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "out ";
                    o0 = api.V7.o.s0(arg2, o0);
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = "*";
                    iA0 = api.kotlin.jvm.internal.Intrinsics.a(arg2, arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** X0(Lt7/c;LI7/G;)Ljava/util/List; */
    public static Object X0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.I7.KotlinType$G) arg2).H0();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.I7.TypeProjection.class);
                    o1 = ((api.t7.c) arg1).x(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** Y0(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object Y0(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 60;
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    i1 = api.V7.o.O(arg1, i0, i1, i2, o3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = api.V7.o.X0(arg1, i0, o3, i2, o3);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$2(i0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    iA1 = 62;
                    ((api.java.lang.StringBuilder) o1).append$2(iA1);
                    arg1 = api.V7.o.T0(arg1, iA1, o3, i2, o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** L0(LJ7/g;)LI7/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.f7.RawType) self).V0(arg1);
        return arg1;
    }

    /** N0(Z)LI7/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.f7.RawType) self).U0(arg1);
        return oA1;
    }

    /** O0(LJ7/g;)LI7/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.f7.RawType) self).V0(arg1);
        return arg1;
    }

    /** P0(LI7/d0;)LI7/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.f7.RawType) self).Z0(arg1);
        return arg1;
    }

    /** Q0()LI7/O; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I7.KotlinType$A) self).R0();
        return o0;
    }

    /** T0(Lt7/c;Lt7/f;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "renderer";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = ((api.I7.KotlinType$A) self).R0();
                    o0 = ((api.t7.c) arg1).w(o0);
                    o1 = ((api.I7.KotlinType$A) self).S0();
                    o1 = ((api.t7.c) arg1).w(o1);
                    iA2 = ((api.t7.DescriptorRenderer$f) arg2).n();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg2 = "raw (";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg2 = "..";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    iA2 = 41;
                    ((api.java.lang.StringBuilder) arg1).append$2(iA2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 2:
                    arg2 = ((api.I7.KotlinType$A) self).S0();
                    arg2 = ((api.I7.KotlinType$G) arg2).H0();
                    iA2 = ((api.java.util.List) arg2).isEmpty();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.N7.TypeUtils.i(self);
                    arg1 = ((api.t7.c) arg1).t(o0, o1, arg2);
                    return arg1;
                case 4:
                    arg2 = ((api.I7.KotlinType$A) self).R0();
                    arg2 = api.f7.RawType.X0(arg1, arg2);
                    o2 = ((api.I7.KotlinType$A) self).S0();
                    o11 = api.f7.RawType.X0(arg1, o2);
                    o8 = api.f7.RawType$a.e;
                    i9 = 30;
                    i10 = 0;
                    o10 = null;
                    o3 = ", ";
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o2 = arg2;
                    o2 = api.n6.q.v0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    arg2 = api.n6.q.h1(arg2, o11);
                    i3 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    i3 = ((api.java.util.Collection) arg2).isEmpty();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    block = 11; continue;
                case 7:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 9:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.m6.Tuples$n.class);
                    o4 = ((api.m6.Tuples$n) o3).c();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.m6.Tuples$n) o3).d();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.f7.RawType.W0(o4, o3);
                    if (i3 != 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = api.f7.RawType.Y0(o1, o2);
                case 12:
                    arg2 = api.f7.RawType.Y0(o0, o2);
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(arg2, o1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    return arg2;
                case 14:
                    o0 = api.N7.TypeUtils.i(self);
                    arg1 = ((api.t7.c) arg1).t(arg2, o1, o0);
                    return arg1;
            }
        }
    }

    /** U0(Z)Lf7/h; */
    public static Object U0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.f7.RawType.$allocate();
        o1 = ((api.I7.KotlinType$A) self).R0();
        o1 = ((api.I7.KotlinType$O) o1).Q0(arg1);
        o2 = ((api.I7.KotlinType$A) self).S0();
        oA1 = ((api.I7.KotlinType$O) o2).Q0(arg1);
        ((api.f7.RawType) o0).$init(o1, oA1);
        return o0;
    }

    /** V0(LJ7/g;)LI7/A; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.f7.RawType.$allocate();
        o1 = ((api.I7.KotlinType$A) self).R0();
        o1 = ((api.J7.KotlinTypeRefiner$g) arg1).h(o1);
        o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType";
        api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.I7.KotlinType$O.class);
        o3 = ((api.I7.KotlinType$A) self).S0();
        arg1 = ((api.J7.KotlinTypeRefiner$g) arg1).h(o3);
        api.kotlin.jvm.internal.Intrinsics.d(arg1, o2);
        arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$O.class);
        i2 = 1;
        ((api.f7.RawType) o0).$init(o1, arg1, i2);
        return o0;
    }

    /** Z0(LI7/d0;)Lf7/h; */
    public static Object Z0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.f7.RawType.$allocate();
        o1 = ((api.I7.KotlinType$A) self).R0();
        o1 = ((api.I7.KotlinType$O) o1).R0(arg1);
        o2 = ((api.I7.KotlinType$A) self).S0();
        arg1 = ((api.I7.KotlinType$O) o2).R0(arg1);
        ((api.f7.RawType) o0).$init(o1, arg1);
        return o0;
    }

    /** o()LB7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$A) self).J0();
                    o0 = ((api.I7.TypeConstructor) o0).q();
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.f7.RawSubstitution.$allocate();
                    i3 = 1;
                    ((api.f7.RawSubstitution) o1).$init(o2, i3, o2);
                    o0 = ((api.R6.ClassDescriptor) o0).D(o1);
                    o1 = "getMemberScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Incorrect classifier: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.I7.KotlinType$A) self).J0();
                    o2 = ((api.I7.TypeConstructor) o2).q();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
