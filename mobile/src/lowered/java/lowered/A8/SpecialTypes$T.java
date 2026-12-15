package lowered.A8;

/** SpecialTypes.kt (A8.T) */
public final class SpecialTypes$T {

    /** a(LA8/G;)LA8/a; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                    i0 = (arg1 instanceof api.A8.SpecialTypes$a ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.SpecialTypes$a.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** b(LA8/G;)LA8/O; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = api.A8.SpecialTypes$T.a(arg1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.A8.SpecialTypes$a) arg1).V0();
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(LA8/G;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.A8.KotlinType$G) arg1).M0();
        iA0 = (arg1 instanceof api.A8.SpecialTypes$p ? 1 : 0);
        return iA0;
    }

    /** d(LA8/F;)LA8/F; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.IntersectionTypeConstructor) arg1).p();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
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
                    o4 = bridge.Runtime.cast(o4, api.A8.KotlinType$G.class);
                    i7 = api.A8.TypeUtils.l(o4);
                    if (i7 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.A8.KotlinType$G) o4).M0();
                    o4 = api.A8.SpecialTypes$T.f(o3, i2, i5, o6);
                    i3 = i5;
                case 4:
                    ((api.java.util.Collection) o1).add(o4);
                    block = 1; continue;
                case 5:
                    if (i3 != 0) { block = 7; continue; }
                case 6:
                    block = 12; continue;
                case 7:
                    arg1 = ((api.A8.IntersectionTypeConstructor) arg1).e();
                    if (arg1 == null) { block = 11; continue; }
                case 8:
                    i0 = api.A8.TypeUtils.l(arg1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.A8.KotlinType$G) arg1).M0();
                    arg1 = api.A8.SpecialTypes$T.f(arg1, i2, i5, o6);
                case 10:
                    o6 = arg1;
                case 11:
                    arg1 = api.A8.IntersectionTypeConstructor.$allocate();
                    ((api.A8.IntersectionTypeConstructor) arg1).$init(o1);
                    o6 = ((api.A8.IntersectionTypeConstructor) arg1).i(o6);
                case 12:
                    return o6;
            }
        }
    }

    /** e(LA8/w0;Z)LA8/w0; */
    public static Object e(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o1 = api.A8.SpecialTypes$p.k;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    i3 = arg2;
                    oA1 = api.A8.SpecialTypes$a$p$a.c(o1, o2, i3, i4, i5, o6);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    block = 5; continue;
                case 2:
                    oA1 = api.A8.SpecialTypes$T.g(arg1);
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg2 = 0;
                    oA1 = null;
                    oA1 = ((api.A8.KotlinType$w0) arg1).N0(arg2);
                case 5:
                    return oA1;
            }
        }
    }

    /** f(LA8/w0;ZILjava/lang/Object;)LA8/w0; */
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
                    arg1 = api.A8.SpecialTypes$T.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** g(LA8/G;)LA8/O; */
    public static Object g(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    i0 = (arg1 instanceof api.A8.IntersectionTypeConstructor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.A8.IntersectionTypeConstructor.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return o1;
                case 5:
                    arg1 = api.A8.SpecialTypes$T.d(arg1);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    return o1;
                case 7:
                    arg1 = ((api.A8.IntersectionTypeConstructor) arg1).d();
                    return arg1;
            }
        }
    }

    /** h(LA8/O;Z)LA8/O; */
    public static Object h(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, oA1 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o1 = api.A8.SpecialTypes$p.k;
                    i5 = 4;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    i3 = arg2;
                    oA1 = api.A8.SpecialTypes$a$p$a.c(o1, o2, i3, i4, i5, o6);
                    if (oA1 == null) { block = 2; continue; }
                case 1:
                    block = 4; continue;
                case 2:
                    oA1 = api.A8.SpecialTypes$T.g(arg1);
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    arg2 = 0;
                    oA1 = null;
                    oA1 = ((api.A8.KotlinType$O) arg1).Q0(arg2);
                case 4:
                    return oA1;
            }
        }
    }

    /** i(LA8/O;ZILjava/lang/Object;)LA8/O; */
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
                    arg1 = api.A8.SpecialTypes$T.h(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** j(LA8/O;LA8/O;)LA8/O; */
    public static Object j(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "abbreviatedType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = api.A8.KotlinType$I.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.A8.SpecialTypes$a.$allocate();
                    ((api.A8.SpecialTypes$a) o0).$init(arg1, arg2);
                    return o0;
            }
        }
    }

    /** k(LB8/i;)LB8/i; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i6 = 0, i7 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.B8.NewCapturedType$i.$allocate();
        o2 = ((api.B8.NewCapturedType$i) arg1).S0();
        o3 = ((api.B8.NewCapturedType$i) arg1).T0();
        o4 = ((api.B8.NewCapturedType$i) arg1).U0();
        o5 = ((api.B8.NewCapturedType$i) arg1).I0();
        i6 = ((api.B8.NewCapturedType$i) arg1).K0();
        i7 = 1;
        o1 = o0;
        ((api.B8.NewCapturedType$i) o1).$init(o2, o3, o4, o5, i6, i7);
        return o0;
    }
}
