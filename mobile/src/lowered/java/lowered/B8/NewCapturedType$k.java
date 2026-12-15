package lowered.B8;

/** NewCapturedType.kt (B8.k) */
public final class NewCapturedType$k {

    /** a(LA8/w0;LE8/b;)Ljava/util/List; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.KotlinType$G) arg1).H0();
                    i0 = ((api.java.util.List) o0).size();
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    o1 = ((api.A8.TypeConstructor) o1).getParameters();
                    i1 = ((api.java.util.List) o1).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o0 = ((api.A8.KotlinType$G) arg1).H0();
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 31; continue;
                case 5:
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 31; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.A8.TypeProjection.class);
                    o3 = ((api.A8.TypeProjection) o3).a();
                    o4 = api.A8.Variance.INVARIANT;
                    if (o3 != o4) { block = 9; continue; }
                case 8:
                    block = 6; continue;
                case 9:
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    o1 = ((api.A8.TypeConstructor) o1).getParameters();
                    o3 = "getParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o3);
                    o1 = api.f7.q.h1(o0, o1);
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 10:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 19; continue; }
                case 11:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o4).a();
                    o5 = bridge.Runtime.cast(o5, api.A8.TypeProjection.class);
                    o4 = ((api.e7.Tuples$n) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.J7.TypeParameterDescriptor.class);
                    o6 = ((api.A8.TypeProjection) o5).a();
                    o7 = api.A8.Variance.INVARIANT;
                    if (o6 != o7) { block = 13; continue; }
                case 12:
                    block = 18; continue;
                case 13:
                    i6 = ((api.A8.TypeProjection) o5).b();
                    if (i6 != 0) { block = 16; continue; }
                case 14:
                    o6 = ((api.A8.TypeProjection) o5).a();
                    o7 = api.A8.Variance.IN_VARIANCE;
                    if (o6 != o7) { block = 16; continue; }
                case 15:
                    o6 = ((api.A8.TypeProjection) o5).getType();
                    o6 = ((api.A8.KotlinType$G) o6).M0();
                    block = 17; continue;
                case 16:
                    o6 = o2;
                case 17:
                    o7 = api.B8.NewCapturedType$i.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    ((api.B8.NewCapturedType$i) o7).$init(arg2, o6, o5, o4);
                    o5 = api.F8.TypeUtils.a(o7);
                case 18:
                    ((api.java.util.Collection) o3).add(o5);
                    block = 10; continue;
                case 19:
                    arg2 = api.A8.TypeSubstitution$i0.c;
                    o1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg2 = ((api.A8.TypeSubstitution$a$i0$a) arg2).b(o1, o3);
                    arg2 = ((api.A8.TypeSubstitution$o0) arg2).c();
                    i1 = ((api.java.util.List) o0).size();
                    i2 = 0;
                    o2 = null;
                case 20:
                    if (i2 >= i1) { block = 30; continue; }
                case 21:
                    o4 = ((api.java.util.List) o0).get(i2);
                    o4 = bridge.Runtime.cast(o4, api.A8.TypeProjection.class);
                    o5 = ((api.java.util.List) o3).get(i2);
                    o5 = bridge.Runtime.cast(o5, api.A8.TypeProjection.class);
                    o6 = ((api.A8.TypeProjection) o4).a();
                    o7 = api.A8.Variance.INVARIANT;
                    if (o6 == o7) { block = 29; continue; }
                case 22:
                    o6 = ((api.A8.KotlinType$G) arg1).J0();
                    o6 = ((api.A8.TypeConstructor) o6).getParameters();
                    o6 = ((api.java.util.List) o6).get(i2);
                    o6 = bridge.Runtime.cast(o6, api.J7.TypeParameterDescriptor.class);
                    o6 = ((api.J7.TypeParameterDescriptor) o6).getUpperBounds();
                    o7 = "getUpperBounds(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 23:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 25; continue; }
                case 24:
                    o8 = ((api.java.util.Iterator) o6).next();
                    o8 = bridge.Runtime.cast(o8, api.A8.KotlinType$G.class);
                    o9 = api.B8.KotlinTypePreparator$a.a;
                    o10 = api.A8.Variance.INVARIANT;
                    o8 = ((api.A8.TypeSubstitutor) arg2).n(o8, o10);
                    o8 = ((api.A8.KotlinType$G) o8).M0();
                    o8 = ((api.B8.KotlinTypePreparator) o9).b(o8);
                    ((api.java.util.Collection) o7).add(o8);
                    block = 23; continue;
                case 25:
                    i6 = ((api.A8.TypeProjection) o4).b();
                    if (i6 != 0) { block = 28; continue; }
                case 26:
                    o6 = ((api.A8.TypeProjection) o4).a();
                    o8 = api.A8.Variance.OUT_VARIANCE;
                    if (o6 != o8) { block = 28; continue; }
                case 27:
                    o6 = api.B8.KotlinTypePreparator$a.a;
                    o4 = ((api.A8.TypeProjection) o4).getType();
                    o4 = ((api.A8.KotlinType$G) o4).M0();
                    o4 = ((api.B8.KotlinTypePreparator) o6).b(o4);
                    ((api.java.util.Collection) o7).add(o4);
                case 28:
                    o4 = ((api.A8.TypeProjection) o5).getType();
                    o5 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedType";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o4 = bridge.Runtime.cast(o4, api.B8.NewCapturedType$i.class);
                    o4 = ((api.B8.NewCapturedType$i) o4).T0();
                    ((api.B8.NewCapturedType$j) o4).f(o7);
                case 29:
                    i2 = i2 + 1;
                    block = 20; continue;
                case 30:
                    return o3;
                case 31:
                    return o2;
            }
        }
    }

    /** b(LA8/O;LE8/b;)LA8/O; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "status";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = api.B8.NewCapturedType$k.a(arg1, arg2);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.B8.NewCapturedType$k.c(arg1, arg2);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** c(LA8/w0;Ljava/util/List;)LA8/O; */
    public static Object c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        o0 = ((api.A8.KotlinType$G) arg1).I0();
        o1 = ((api.A8.KotlinType$G) arg1).J0();
        i3 = ((api.A8.KotlinType$G) arg1).K0();
        i5 = 16;
        i6 = 0;
        o6 = null;
        i4 = 0;
        o4 = null;
        o2 = arg2;
        arg1 = api.A8.KotlinTypeFactory$H.j(o0, o1, o2, i3, o4, i5, o6);
        return arg1;
    }
}
