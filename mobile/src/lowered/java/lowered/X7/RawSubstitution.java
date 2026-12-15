package lowered.X7;

/** RawSubstitution.kt (X7.g) */
public final class RawSubstitution {
    /** LX7/g$a; */
    public static Object e;
    /** LX7/a; */
    public static Object f;
    /** LX7/a; */
    public static Object g;
    /** LX7/f; */
    public Object c;
    /** LA8/k0; */
    public Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o7 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = api.X7.RawSubstitution$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X7.RawSubstitution$a) o0).$init(o1);
        api.X7.RawSubstitution.e = o0;
        o0 = api.A8.TypeUsage.COMMON;
        i6 = 5;
        i7 = 0;
        o7 = null;
        i3 = 0;
        o3 = null;
        i4 = 1;
        i5 = 0;
        o5 = null;
        o2 = o0;
        o1 = api.X7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
        o2 = api.X7.JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND;
        o1 = ((api.X7.JavaTypeAttributes$a) o1).l(o2);
        api.X7.RawSubstitution.f = o1;
        o2 = o0;
        o0 = api.X7.JavaTypeAttributes$b.b(o2, i3, i4, o5, i6, o7);
        o1 = api.X7.JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND;
        o0 = ((api.X7.JavaTypeAttributes$a) o0).l(o1);
        api.X7.RawSubstitution.g = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.X7.RawSubstitution) self).$init(o0, i1, o0);
        return;
    }

    /** <init>(LA8/k0;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.A8.TypeSubstitution$o0) self).$init();
                    o0 = api.X7.RawProjectionComputer.$allocate();
                    ((api.X7.RawProjectionComputer) o0).$init();
                    ((api.X7.RawSubstitution) self).c = o0;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.A8.TypeParameterUpperBoundEraser.$allocate();
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    ((api.A8.TypeParameterUpperBoundEraser) arg1).$init(o0, o2, i1, o2);
                case 2:
                    ((api.X7.RawSubstitution) self).d = arg1;
                    return;
            }
        }
    }

    /** <init>(LA8/k0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = arg2 & 1;
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                case 2:
                    ((api.X7.RawSubstitution) self).$init(arg1);
                    return;
            }
        }
    }

    /** i(LX7/g;LA8/O;LJ7/e;LX7/a;)Le7/n; */
    public static Object i(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.X7.RawSubstitution) arg1).j(arg2, arg3, arg4);
        return arg1;
    }

    /** l(LX7/g;LA8/G;LX7/a;ILjava/lang/Object;)LA8/G; */
    public static Object l(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.X7.JavaTypeAttributes$a.$allocate();
                    o1 = api.A8.TypeUsage.COMMON;
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o0 = arg3;
                    ((api.X7.JavaTypeAttributes$a) o0).$init(o1, o2, i3, i4, o5, o6, i7, o8);
                case 2:
                    arg1 = ((api.X7.RawSubstitution) arg1).k(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** e(LA8/G;)LA8/l0; */
    public static Object e(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X7.RawSubstitution) self).m(arg1);
        return arg1;
    }

    /** f()Z */
    public static int f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j(LA8/O;LJ7/e;LX7/a;)Le7/n; */
    public static Object j(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o10 = arg3;
                    o3 = ((api.A8.KotlinType$G) arg1).J0();
                    o3 = ((api.A8.TypeConstructor) o3).getParameters();
                    i3 = ((api.java.util.List) o3).isEmpty();
                    if (i3 == 0) { block = 2; continue; }
                case 1:
                    o2 = api.java.lang.Boolean.FALSE;
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    return o1;
                case 2:
                    i3 = api.G7.KotlinBuiltIns.c0(arg1);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.A8.KotlinType$G) arg1).H0();
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.java.util.List) o2).get(i3);
                    o2 = bridge.Runtime.cast(o2, api.A8.TypeProjection.class);
                    o3 = api.A8.TypeProjectionImpl.$allocate();
                    o4 = ((api.A8.TypeProjection) o2).a();
                    o2 = ((api.A8.TypeProjection) o2).getType();
                    o5 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o5);
                    o2 = ((api.X7.RawSubstitution) o0).k(o2, o10);
                    ((api.A8.TypeProjectionImpl) o3).$init(o4, o2);
                    o7 = api.f7.q.e(o3);
                    o5 = ((api.A8.KotlinType$G) arg1).I0();
                    o6 = ((api.A8.KotlinType$G) arg1).J0();
                    i8 = ((api.A8.KotlinType$G) arg1).K0();
                    i10 = 16;
                    i11 = 0;
                    o11 = null;
                    i9 = 0;
                    o9 = null;
                    o1 = api.A8.KotlinTypeFactory$H.j(o5, o6, o7, i8, o9, i10, o11);
                    o2 = api.java.lang.Boolean.FALSE;
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    return o1;
                case 4:
                    i3 = api.A8.KotlinType$I.a(arg1);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.C8.ErrorTypeKind.ERROR_RAW_TYPE;
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    o1 = ((api.java.lang.Object) o1).$toString();
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    o1 = api.C8.ErrorUtils.d(o2, o1);
                    o2 = api.java.lang.Boolean.FALSE;
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    return o1;
                case 6:
                    o11 = ((api.J7.ClassDescriptor) o2).x(o0);
                    o3 = "getMemberScope(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o11, o3);
                    o12 = ((api.A8.KotlinType$G) arg1).I0();
                    o13 = ((api.J7.ClassifierDescriptor) arg2).h();
                    o3 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o3);
                    o3 = ((api.J7.ClassifierDescriptor) arg2).h();
                    o3 = ((api.A8.TypeConstructor) o3).getParameters();
                    o4 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o14 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o3, i4);
                    ((api.java.util.ArrayList) o14).$init(i4);
                    o15 = ((api.java.lang.Iterable) o3).iterator();
                case 7:
                    i3 = ((api.java.util.Iterator) o15).hasNext();
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.Iterator) o15).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.J7.TypeParameterDescriptor.class);
                    o3 = ((api.X7.RawSubstitution) o0).c;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o6 = ((api.X7.RawSubstitution) o0).d;
                    i8 = 8;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o5 = arg3;
                    o3 = api.A8.ErasureProjectionComputer.b(o3, o4, o5, o6, o7, i8, o9);
                    ((api.java.util.Collection) o14).add(o3);
                    block = 7; continue;
                case 9:
                    i5 = ((api.A8.KotlinType$G) arg1).K0();
                    o7 = api.X7.RawSubstitution$b.$allocate();
                    ((api.X7.RawSubstitution$b) o7).$init(o2, o0, o1, o10);
                    o2 = o12;
                    o3 = o13;
                    o4 = o14;
                    o6 = o11;
                    o1 = api.A8.KotlinTypeFactory$H.l(o2, o3, o4, i5, o6, o7);
                    o2 = api.java.lang.Boolean.TRUE;
                    o1 = api.e7.Tuples$t.a(o1, o2);
                    return o1;
            }
        }
    }

    /** k(LA8/G;LX7/a;)LA8/G; */
    public static Object k(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i1 = (o0 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.X7.RawSubstitution) self).d;
                    o0 = bridge.Runtime.cast(o0, api.J7.TypeParameterDescriptor.class);
                    i1 = 1;
                    o1 = ((api.X7.JavaTypeAttributes$a) arg2).j(i1);
                    arg1 = ((api.A8.TypeParameterUpperBoundEraser) arg1).c(o0, o1);
                    arg1 = ((api.X7.RawSubstitution) self).k(arg1, arg2);
                    block = 9; continue;
                case 2:
                    iA2 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (iA2 == 0) { block = 11; continue; }
                case 3:
                    arg2 = api.A8.D.d(arg1);
                    arg2 = ((api.A8.KotlinType$G) arg2).J0();
                    arg2 = ((api.A8.TypeConstructor) arg2).r();
                    i1 = (arg2 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 10; continue; }
                case 4:
                    o1 = api.A8.D.c(arg1);
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    o2 = api.X7.RawSubstitution.f;
                    o0 = ((api.X7.RawSubstitution) self).j(o1, o0, o2);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$O.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    arg1 = api.A8.D.d(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.J7.ClassDescriptor.class);
                    o2 = api.X7.RawSubstitution.g;
                    arg1 = ((api.X7.RawSubstitution) self).j(arg1, arg2, o2);
                    arg2 = ((api.e7.Tuples$n) arg1).a();
                    arg2 = bridge.Runtime.cast(arg2, api.A8.KotlinType$O.class);
                    arg1 = ((api.e7.Tuples$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    arg1 = api.A8.KotlinTypeFactory$H.d(o1, arg2);
                    block = 9; continue;
                case 8:
                    arg1 = api.X7.RawType.$allocate();
                    ((api.X7.RawType) arg1).$init(o1, arg2);
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o1 = "For some reason declaration for upper bound is not a class but \"";
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append$2(arg2);
                    arg2 = "\" while for lower it\'s \"";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    ((api.java.lang.StringBuilder) arg1).append$2(o0);
                    iA2 = 34;
                    ((api.java.lang.StringBuilder) arg1).append$3(iA2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 11:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o1 = "Unexpected declaration kind: ";
                    ((api.java.lang.StringBuilder) arg2).append(o1);
                    ((api.java.lang.StringBuilder) arg2).append$2(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** m(LA8/G;)LA8/n0; */
    public static Object m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.A8.TypeProjectionImpl.$allocate();
        i1 = 0;
        o1 = null;
        i2 = 2;
        arg1 = api.X7.RawSubstitution.l(self, arg1, o1, i2, o1);
        ((api.A8.TypeProjectionImpl) o0).$init(arg1);
        return o0;
    }
}
