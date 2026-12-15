package lowered.X7;

/** RawType.kt (X7.h) */
public final class RawType {

    /** <init>(LA8/O;LA8/O;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "lowerBound";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "upperBound";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = 0;
        o0 = null;
        ((api.X7.RawType) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(LA8/O;LA8/O;Z)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.A8.KotlinType$A) self).$init(arg1, arg2);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    oA3 = api.B8.KotlinTypeChecker.a;
                    ((api.B8.KotlinTypeChecker) oA3).b(arg1, arg2);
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
                    o0 = api.N8.o.s0(arg2, o0);
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg1, o0);
                    if (iA0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = "*";
                    iA0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, arg1);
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

    /** X0(Ll8/c;LA8/G;)Ljava/util/List; */
    public static Object X0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.A8.KotlinType$G) arg2).H0();
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.f7.q.x(arg2, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.TypeProjection.class);
                    o1 = ((api.l8.c) arg1).x(o1);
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
                    i1 = api.N8.o.O(arg1, i0, i1, i2, o3);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o4 = api.N8.o.X0(arg1, i0, o3, i2, o3);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.lang.StringBuilder) o1).append$3(i0);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    iA1 = 62;
                    ((api.java.lang.StringBuilder) o1).append$3(iA1);
                    arg1 = api.N8.o.T0(arg1, iA1, o3, i2, o3);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    return arg1;
            }
        }
    }

    /** L0(LB8/g;)LA8/G; */
    public static Object L0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X7.RawType) self).V0(arg1);
        return arg1;
    }

    /** N0(Z)LA8/w0; */
    public static Object N0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.X7.RawType) self).U0(arg1);
        return oA1;
    }

    /** O0(LB8/g;)LA8/w0; */
    public static Object O0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X7.RawType) self).V0(arg1);
        return arg1;
    }

    /** P0(LA8/d0;)LA8/w0; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X7.RawType) self).Z0(arg1);
        return arg1;
    }

    /** Q0()LA8/O; */
    public static Object Q0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.KotlinType$A) self).R0();
        return o0;
    }

    /** T0(Ll8/c;Ll8/f;)Ljava/lang/String; */
    public static Object T0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "renderer";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "options";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.A8.KotlinType$A) self).R0();
                    o0 = ((api.l8.c) arg1).w(o0);
                    o1 = ((api.A8.KotlinType$A) self).S0();
                    o1 = ((api.l8.c) arg1).w(o1);
                    iA2 = ((api.l8.DescriptorRenderer$f) arg2).n();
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
                    ((api.java.lang.StringBuilder) arg1).append$3(iA2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    return arg1;
                case 2:
                    arg2 = ((api.A8.KotlinType$A) self).S0();
                    arg2 = ((api.A8.KotlinType$G) arg2).H0();
                    iA2 = ((api.java.util.List) arg2).isEmpty();
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.F8.TypeUtils.i(self);
                    arg1 = ((api.l8.c) arg1).t(o0, o1, arg2);
                    return arg1;
                case 4:
                    arg2 = ((api.A8.KotlinType$A) self).R0();
                    arg2 = api.X7.RawType.X0(arg1, arg2);
                    o2 = ((api.A8.KotlinType$A) self).S0();
                    o11 = api.X7.RawType.X0(arg1, o2);
                    o8 = api.X7.RawType$a.e;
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
                    o2 = api.f7.q.u0(o2, o3, o4, o5, i6, o7, o8, i9, o10);
                    arg2 = api.f7.q.h1(arg2, o11);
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
                    o3 = bridge.Runtime.cast(o3, api.e7.Tuples$n.class);
                    o4 = ((api.e7.Tuples$n) o3).c();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o3 = ((api.e7.Tuples$n) o3).d();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.X7.RawType.W0(o4, o3);
                    if (i3 != 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o1 = api.X7.RawType.Y0(o1, o2);
                case 12:
                    arg2 = api.X7.RawType.Y0(o0, o2);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg2, o1);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    return arg2;
                case 14:
                    o0 = api.F8.TypeUtils.i(self);
                    arg1 = ((api.l8.c) arg1).t(arg2, o1, o0);
                    return arg1;
            }
        }
    }

    /** U0(Z)LX7/h; */
    public static Object U0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        o0 = api.X7.RawType.$allocate();
        o1 = ((api.A8.KotlinType$A) self).R0();
        o1 = ((api.A8.KotlinType$O) o1).Q0(arg1);
        o2 = ((api.A8.KotlinType$A) self).S0();
        oA1 = ((api.A8.KotlinType$O) o2).Q0(arg1);
        ((api.X7.RawType) o0).$init(o1, oA1);
        return o0;
    }

    /** V0(LB8/g;)LA8/A; */
    public static Object V0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        o0 = "kotlinTypeRefiner";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.X7.RawType.$allocate();
        o1 = ((api.A8.KotlinType$A) self).R0();
        o1 = ((api.B8.KotlinTypeRefiner$g) arg1).h(o1);
        o2 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$O.class);
        o3 = ((api.A8.KotlinType$A) self).S0();
        arg1 = ((api.B8.KotlinTypeRefiner$g) arg1).h(o3);
        api.kotlin.jvm.internal.Intrinsics.e(arg1, o2);
        arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$O.class);
        i2 = 1;
        ((api.X7.RawType) o0).$init(o1, arg1, i2);
        return o0;
    }

    /** Z0(LA8/d0;)LX7/h; */
    public static Object Z0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "newAttributes";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.X7.RawType.$allocate();
        o1 = ((api.A8.KotlinType$A) self).R0();
        o1 = ((api.A8.KotlinType$O) o1).R0(arg1);
        o2 = ((api.A8.KotlinType$A) self).S0();
        arg1 = ((api.A8.KotlinType$O) o2).R0(arg1);
        ((api.X7.RawType) o0).$init(o1, arg1);
        return o0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.KotlinType$A) self).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i1 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o1 = api.X7.RawSubstitution.$allocate();
                    i3 = 1;
                    ((api.X7.RawSubstitution) o1).$init(o2, i3, o2);
                    o0 = ((api.J7.ClassDescriptor) o0).x(o1);
                    o1 = "getMemberScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Incorrect classifier: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.A8.KotlinType$A) self).J0();
                    o2 = ((api.A8.TypeConstructor) o2).r();
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }
}
