package lowered.I7;

/** SpecialTypes.kt (I7.T) */
public final class SpecialTypes$T {

    /** a(LI7/G;)LI7/a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = ((api.I7.KotlinType$G) arg1).M0();
                    i0 = (arg1 instanceof api.I7.SpecialTypes$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.SpecialTypes$a.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(LI7/G;)LI7/O; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.I7.SpecialTypes$T.a(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.I7.SpecialTypes$a) arg1).V0();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(LI7/G;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.I7.KotlinType$G) arg1).M0();
        iA0 = (arg1 instanceof api.I7.SpecialTypes$p ? 1 : 0);
        return iA0;
    }

    /** d(LI7/F;)LI7/F; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.IntersectionTypeConstructor) arg1).o();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    if (i4 == 0) { block = 5; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.I7.KotlinType$G.class);
                    i7 = api.I7.TypeUtils.l(o4);
                    if (i7 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.I7.KotlinType$G) o4).M0();
                    o4 = api.I7.SpecialTypes$T.f(o3, i2, i5, o6);
                    i3 = i5;
                case 4:
                    ((api.java.util.Collection) o1).add(o4);
                    block = 1; continue;
                case 5:
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg1 = ((api.I7.IntersectionTypeConstructor) arg1).e();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    i0 = api.I7.TypeUtils.l(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.I7.KotlinType$G) arg1).M0();
                    arg1 = api.I7.SpecialTypes$T.f(arg1, i2, i5, o6);
                case 10:
                    o6 = arg1;
                case 11:
                    arg1 = api.I7.IntersectionTypeConstructor.$allocate();
                    ((api.I7.IntersectionTypeConstructor) arg1).$init(o1);
                    o6 = ((api.I7.IntersectionTypeConstructor) arg1).i(o6);
                case 12:
                    return o6;
            }
        }
    }

    /** e(LI7/w0;Z)LI7/w0; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o1 = api.I7.SpecialTypes$p.k;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    i3 = arg2;
                    oA1 = api.I7.SpecialTypes$a$p$a.c(o1, o2, i3, i4, i5, o6);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    oA1 = api.I7.SpecialTypes$T.g(arg1);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = 0;
                    oA1 = null;
                    oA1 = ((api.I7.KotlinType$w0) arg1).N0(arg2);
                case 5:
                    return oA1;
            }
        }
    }

    /** f(LI7/w0;ZILjava/lang/Object;)LI7/w0; */
    public static Object f(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = api.I7.SpecialTypes$T.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** g(LI7/G;)LI7/O; */
    public static Object g(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    i0 = (arg1 instanceof api.I7.IntersectionTypeConstructor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.IntersectionTypeConstructor.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = api.I7.SpecialTypes$T.d(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg1 = ((api.I7.IntersectionTypeConstructor) arg1).d();
                    return arg1;
            }
        }
    }

    /** h(LI7/O;Z)LI7/O; */
    public static Object h(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o1 = api.I7.SpecialTypes$p.k;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    i3 = arg2;
                    oA1 = api.I7.SpecialTypes$a$p$a.c(o1, o2, i3, i4, i5, o6);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    oA1 = api.I7.SpecialTypes$T.g(arg1);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    arg2 = 0;
                    oA1 = null;
                    oA1 = ((api.I7.KotlinType$O) arg1).Q0(arg2);
                case 4:
                    return oA1;
            }
        }
    }

    /** i(LI7/O;ZILjava/lang/Object;)LI7/O; */
    public static Object i(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = 0;
                    oA1 = null;
                case 2:
                    arg1 = api.I7.SpecialTypes$T.h(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** j(LI7/O;LI7/O;)LI7/O; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "abbreviatedType";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = api.I7.KotlinType$I.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.I7.SpecialTypes$a.$allocate();
                    ((api.I7.SpecialTypes$a) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** k(LJ7/i;)LJ7/i; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0, i7 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.J7.NewCapturedType$i.$allocate();
        o2 = ((api.J7.NewCapturedType$i) arg1).S0();
        o3 = ((api.J7.NewCapturedType$i) arg1).T0();
        o4 = ((api.J7.NewCapturedType$i) arg1).U0();
        o5 = ((api.J7.NewCapturedType$i) arg1).I0();
        i6 = ((api.J7.NewCapturedType$i) arg1).K0();
        i7 = 1;
        o1 = o0;
        ((api.J7.NewCapturedType$i) o1).$init(o2, o3, o4, o5, i6, i7);
        return o0;
    }
}
