package lowered.A8;

/** TypeParameterUpperBoundEraser.kt (A8.k0) */
public final class TypeParameterUpperBoundEraser {
    /** LA8/k0$a; */
    public static Object f;
    /** LA8/x; */
    public Object a;
    /** LA8/j0; */
    public Object b;
    /** Lz8/f; */
    public Object c;
    /** Le7/g; */
    public Object d;
    /** Lz8/g; */
    public Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.A8.TypeParameterUpperBoundEraser$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.A8.TypeParameterUpperBoundEraser$a) o0).$init(o1);
        api.A8.TypeParameterUpperBoundEraser.f = o0;
        return;
    }

    /** <init>(LA8/x;LA8/j0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "projectionComputer";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "options";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A8.TypeParameterUpperBoundEraser) self).a = arg1;
        ((api.A8.TypeParameterUpperBoundEraser) self).b = arg2;
        arg1 = api.z8.LockBasedStorageManager.$allocate();
        arg2 = "Type parameter upper bound erasure results";
        ((api.z8.LockBasedStorageManager) arg1).$init(arg2);
        ((api.A8.TypeParameterUpperBoundEraser) self).c = arg1;
        arg2 = api.A8.TypeParameterUpperBoundEraser$c.$allocate();
        ((api.A8.TypeParameterUpperBoundEraser$c) arg2).$init(self);
        arg2 = api.e7.h.b(arg2);
        ((api.A8.TypeParameterUpperBoundEraser) self).d = arg2;
        arg2 = api.A8.TypeParameterUpperBoundEraser$d.$allocate();
        ((api.A8.TypeParameterUpperBoundEraser$d) arg2).$init(self);
        arg1 = ((api.z8.LockBasedStorageManager) arg1).h(arg2);
        arg2 = "createMemoizedFunction(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.A8.TypeParameterUpperBoundEraser) self).e = arg1;
        return;
    }

    /** <init>(LA8/x;LA8/j0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.A8.TypeParameterErasureOptions.$allocate();
                    arg3 = 0;
                    oA3 = null;
                    ((api.A8.TypeParameterErasureOptions) arg2).$init(arg3, arg3);
                case 2:
                    ((api.A8.TypeParameterUpperBoundEraser) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(LA8/k0;LJ7/g0;LA8/y;)LA8/G; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.A8.TypeParameterUpperBoundEraser) arg1).d(arg2, arg3);
        return arg1;
    }

    /** b(LA8/y;)LA8/G; */
    public static Object b(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.A8.ErasureTypeAttributes) arg1).a();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.F8.TypeUtils.y(arg1);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.A8.TypeParameterUpperBoundEraser) self).e();
                case 3:
                    return arg1;
            }
        }
    }

    /** c(LJ7/g0;LA8/y;)LA8/G; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "typeParameter";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "typeAttr";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.A8.TypeParameterUpperBoundEraser) self).e;
        o1 = api.A8.TypeParameterUpperBoundEraser$b.$allocate();
        ((api.A8.TypeParameterUpperBoundEraser$b) o1).$init(arg1, arg2);
        arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(o1);
        arg2 = "invoke(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
        return arg1;
    }

    /** d(LJ7/g0;LA8/y;)LA8/G; */
    public static Object d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.ErasureTypeAttributes) arg2).c();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.J7.TypeParameterDescriptor) arg1).a();
                    i1 = ((api.java.util.Set) o0).contains(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.A8.TypeParameterUpperBoundEraser) self).b(arg2);
                    return arg1;
                case 3:
                    o1 = ((api.J7.ClassifierDescriptor) arg1).r();
                    o2 = "getDefaultType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = api.F8.TypeUtils.g(o1, o0);
                    i2 = 10;
                    i3 = api.f7.q.x(o1, i2);
                    i3 = api.f7.L.d(i3);
                    i4 = 16;
                    i3 = api.z7.l.c(i3, i4);
                    o4 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o4).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 11; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.TypeParameterDescriptor.class);
                    if (o0 == null) { block = 9; continue; }
                case 6:
                    i5 = ((api.java.util.Set) o0).contains(o3);
                    if (i5 != 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o5 = api.A8.TypeUtils.t(o3, arg2);
                    o6 = "makeStarProjection(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    block = 10; continue;
                case 9:
                    o5 = ((api.A8.TypeParameterUpperBoundEraser) self).a;
                    o6 = ((api.A8.ErasureTypeAttributes) arg2).d(arg1);
                    o6 = ((api.A8.TypeParameterUpperBoundEraser) self).c(o3, o6);
                    o5 = ((api.A8.ErasureProjectionComputer) o5).a(o3, arg2, self, o6);
                case 10:
                    o3 = ((api.J7.TypeParameterDescriptor) o3).h();
                    o3 = api.e7.Tuples$t.a(o3, o5);
                    o5 = ((api.e7.Tuples$n) o3).c();
                    o3 = ((api.e7.Tuples$n) o3).d();
                    ((api.java.util.Map) o4).put(o5, o3);
                    block = 4; continue;
                case 11:
                    o0 = api.A8.TypeSubstitution$i0.c;
                    i1 = 2;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    o0 = api.A8.TypeSubstitution$a$i0$a.e(o0, o4, i5, i1, o3);
                    o0 = api.A8.TypeSubstitutor.g(o0);
                    o1 = "create(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    arg1 = ((api.J7.TypeParameterDescriptor) arg1).getUpperBounds();
                    o1 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    arg1 = ((api.A8.TypeParameterUpperBoundEraser) self).f(o0, arg1, arg2);
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    i1 = 1;
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 20; continue; }
                case 12:
                    arg2 = ((api.A8.TypeParameterUpperBoundEraser) self).b;
                    iA2 = ((api.A8.TypeParameterErasureOptions) arg2).a();
                    if (iA2 != 0) { block = 16; continue; }
                case 13:
                    iA2 = ((api.java.util.Set) arg1).size();
                    if (iA2 != i1) { block = 15; continue; }
                case 14:
                    arg1 = api.f7.q.L0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$G.class);
                    return arg1;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "Should only be one computed upper bound if no need to intersect all bounds";
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.f7.q.Z0(arg1);
                    arg2 = api.java.util.ArrayList.$allocate();
                    i0 = api.f7.q.x(arg1, i2);
                    ((api.java.util.ArrayList) arg2).$init(i0);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 17:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 19; continue; }
                case 18:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    o0 = ((api.A8.KotlinType$G) o0).M0();
                    ((api.java.util.Collection) arg2).add(o0);
                    block = 17; continue;
                case 19:
                    arg1 = api.B8.d.a(arg2);
                    return arg1;
                case 20:
                    arg1 = ((api.A8.TypeParameterUpperBoundEraser) self).b(arg2);
                    return arg1;
            }
        }
    }

    /** e()LC8/h; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.TypeParameterUpperBoundEraser) self).d;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.C8.ErrorType.class);
        return o0;
    }

    /** f(LA8/q0;Ljava/util/List;LA8/y;)Ljava/util/Set; */
    public static Object f(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.f7.V.b();
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
                    o2 = ((api.A8.KotlinType$G) o1).J0();
                    o2 = ((api.A8.TypeConstructor) o2).r();
                    i3 = (o2 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.A8.TypeParameterUpperBoundEraser.f;
                    o3 = ((api.A8.ErasureTypeAttributes) arg3).c();
                    o4 = ((api.A8.TypeParameterUpperBoundEraser) self).b;
                    i4 = ((api.A8.TypeParameterErasureOptions) o4).b();
                    o1 = ((api.A8.TypeParameterUpperBoundEraser$a) o2).a(o1, arg1, o3, i4);
                    ((api.java.util.Set) o0).add(o1);
                    block = 9; continue;
                case 4:
                    i1 = (o2 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.A8.ErasureTypeAttributes) arg3).c();
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    i1 = ((api.java.util.Set) o1).contains(o2);
                    i3 = 1;
                    if (i1 != i3) { block = 8; continue; }
                case 7:
                    o1 = ((api.A8.TypeParameterUpperBoundEraser) self).b(arg3);
                    ((api.java.util.Set) o0).add(o1);
                    block = 9; continue;
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.J7.TypeParameterDescriptor.class);
                    o1 = ((api.J7.TypeParameterDescriptor) o2).getUpperBounds();
                    o2 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o1 = ((api.A8.TypeParameterUpperBoundEraser) self).f(arg1, o1, arg3);
                    ((api.java.util.Set) o0).addAll(o1);
                case 9:
                    o1 = ((api.A8.TypeParameterUpperBoundEraser) self).b;
                    i1 = ((api.A8.TypeParameterErasureOptions) o1).a();
                    if (i1 != 0) { block = 1; continue; }
                case 10:
                    arg1 = api.f7.V.a(o0);
                    return arg1;
            }
        }
    }
}
