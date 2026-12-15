package lowered.A8;

/** TypeParameterUpperBoundEraser.kt (A8.k0$a) */
public final class TypeParameterUpperBoundEraser$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.A8.TypeParameterUpperBoundEraser$a) self).$init();
        return;
    }

    /** a(LA8/G;LA8/q0;Ljava/util/Set;Z)LA8/G; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg2;
                    o1 = arg3;
                    o2 = "<this>";
                    o3 = arg1;
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o2);
                    o2 = "substitutor";
                    api.kotlin.jvm.internal.Intrinsics.g(o0, o2);
                    o2 = ((api.A8.KotlinType$G) arg1).M0();
                    i4 = (o2 instanceof api.A8.KotlinType$A ? 1 : 0);
                    i5 = 2;
                    o6 = "getType(...)";
                    i9 = 10;
                    o10 = "getParameters(...)";
                    i11 = 0;
                    o11 = null;
                    if (i4 == 0) { block = 42; continue; }
                case 1:
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.A8.KotlinType$A.class);
                    o12 = ((api.A8.KotlinType$A) o4).R0();
                    o13 = ((api.A8.KotlinType$G) o12).J0();
                    o13 = ((api.A8.TypeConstructor) o13).getParameters();
                    i13 = ((api.java.util.List) o13).isEmpty();
                    if (i13 != 0) { block = 21; continue; }
                case 2:
                    o13 = ((api.A8.KotlinType$G) o12).J0();
                    o13 = ((api.A8.TypeConstructor) o13).r();
                    if (o13 != null) { block = 4; continue; }
                case 3:
                    block = 21; continue;
                case 4:
                    o13 = ((api.A8.KotlinType$G) o12).J0();
                    o13 = ((api.A8.TypeConstructor) o13).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o10);
                    o14 = api.java.util.ArrayList.$allocate();
                    i15 = api.f7.q.x(o13, i9);
                    ((api.java.util.ArrayList) o14).$init(i15);
                    o13 = ((api.java.lang.Iterable) o13).iterator();
                case 5:
                    i15 = ((api.java.util.Iterator) o13).hasNext();
                    if (i15 == 0) { block = 20; continue; }
                case 6:
                    o15 = ((api.java.util.Iterator) o13).next();
                    o15 = bridge.Runtime.cast(o15, api.J7.TypeParameterDescriptor.class);
                    o7 = ((api.A8.KotlinType$G) arg1).H0();
                    i8 = ((api.J7.TypeParameterDescriptor) o15).f();
                    o7 = api.f7.q.o0(o7, i8);
                    o7 = bridge.Runtime.cast(o7, api.A8.TypeProjection.class);
                    if (arg4 == 0) { block = 11; continue; }
                case 7:
                    if (o7 == null) { block = 11; continue; }
                case 8:
                    o8 = ((api.A8.TypeProjection) o7).getType();
                    if (o8 == null) { block = 11; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.d(o8);
                    i8 = api.F8.TypeUtils.e(o8);
                    if (i8 != 0) { block = 11; continue; }
                case 10:
                    block = 19; continue;
                case 11:
                    if (o1 == null) { block = 14; continue; }
                case 12:
                    i8 = ((api.java.util.Set) o1).contains(o15);
                    if (i8 == 0) { block = 14; continue; }
                case 13:
                    i8 = 1;
                    block = 15; continue;
                case 14:
                    i8 = 0;
                    o8 = null;
                case 15:
                    if (o7 == null) { block = 18; continue; }
                case 16:
                    if (i8 != 0) { block = 18; continue; }
                case 17:
                    o8 = ((api.A8.TypeSubstitutor) arg2).j();
                    o9 = ((api.A8.TypeProjection) o7).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o9, o6);
                    o8 = ((api.A8.TypeSubstitution$o0) o8).e(o9);
                    if (o8 != null) { block = 19; continue; }
                case 18:
                    o7 = api.A8.StarProjectionImpl$V.$allocate();
                    ((api.A8.StarProjectionImpl$V) o7).$init(o15);
                case 19:
                    ((api.java.util.Collection) o14).add(o7);
                    i9 = 10;
                    block = 5; continue;
                case 20:
                    o12 = api.A8.TypeSubstitution$p0.f(o12, o14, o11, i5, o11);
                case 21:
                    o4 = ((api.A8.KotlinType$A) o4).S0();
                    o7 = ((api.A8.KotlinType$G) o4).J0();
                    o7 = ((api.A8.TypeConstructor) o7).getParameters();
                    i7 = ((api.java.util.List) o7).isEmpty();
                    if (i7 != 0) { block = 41; continue; }
                case 22:
                    o7 = ((api.A8.KotlinType$G) o4).J0();
                    o7 = ((api.A8.TypeConstructor) o7).r();
                    if (o7 != null) { block = 24; continue; }
                case 23:
                    block = 41; continue;
                case 24:
                    o7 = ((api.A8.KotlinType$G) o4).J0();
                    o7 = ((api.A8.TypeConstructor) o7).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o10);
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = 10;
                    i9 = api.f7.q.x(o7, i9);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 25:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 40; continue; }
                case 26:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.J7.TypeParameterDescriptor.class);
                    o10 = ((api.A8.KotlinType$G) arg1).H0();
                    i13 = ((api.J7.TypeParameterDescriptor) o9).f();
                    o10 = api.f7.q.o0(o10, i13);
                    o10 = bridge.Runtime.cast(o10, api.A8.TypeProjection.class);
                    if (arg4 == 0) { block = 31; continue; }
                case 27:
                    if (o10 == null) { block = 31; continue; }
                case 28:
                    o13 = ((api.A8.TypeProjection) o10).getType();
                    if (o13 == null) { block = 31; continue; }
                case 29:
                    api.kotlin.jvm.internal.Intrinsics.d(o13);
                    i13 = api.F8.TypeUtils.e(o13);
                    if (i13 != 0) { block = 31; continue; }
                case 30:
                    block = 39; continue;
                case 31:
                    if (o1 == null) { block = 34; continue; }
                case 32:
                    i13 = ((api.java.util.Set) o1).contains(o9);
                    if (i13 == 0) { block = 34; continue; }
                case 33:
                    i13 = 1;
                    block = 35; continue;
                case 34:
                    i13 = 0;
                    o13 = null;
                case 35:
                    if (o10 == null) { block = 38; continue; }
                case 36:
                    if (i13 != 0) { block = 38; continue; }
                case 37:
                    o13 = ((api.A8.TypeSubstitutor) arg2).j();
                    o14 = ((api.A8.TypeProjection) o10).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o14, o6);
                    o13 = ((api.A8.TypeSubstitution$o0) o13).e(o14);
                    if (o13 != null) { block = 39; continue; }
                case 38:
                    o10 = api.A8.StarProjectionImpl$V.$allocate();
                    ((api.A8.StarProjectionImpl$V) o10).$init(o9);
                case 39:
                    ((api.java.util.Collection) o8).add(o10);
                    block = 25; continue;
                case 40:
                    o4 = api.A8.TypeSubstitution$p0.f(o4, o8, o11, i5, o11);
                case 41:
                    o1 = api.A8.KotlinTypeFactory$H.d(o12, o4);
                    block = 64; continue;
                case 42:
                    i4 = (o2 instanceof api.A8.KotlinType$O ? 1 : 0);
                    if (i4 == 0) { block = 65; continue; }
                case 43:
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.A8.KotlinType$O.class);
                    o7 = ((api.A8.KotlinType$G) o4).J0();
                    o7 = ((api.A8.TypeConstructor) o7).getParameters();
                    i7 = ((api.java.util.List) o7).isEmpty();
                    if (i7 != 0) { block = 63; continue; }
                case 44:
                    o7 = ((api.A8.KotlinType$G) o4).J0();
                    o7 = ((api.A8.TypeConstructor) o7).r();
                    if (o7 != null) { block = 46; continue; }
                case 45:
                    block = 63; continue;
                case 46:
                    o7 = ((api.A8.KotlinType$G) o4).J0();
                    o7 = ((api.A8.TypeConstructor) o7).getParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o10);
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = 10;
                    i9 = api.f7.q.x(o7, i9);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 47:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 62; continue; }
                case 48:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.J7.TypeParameterDescriptor.class);
                    o10 = ((api.A8.KotlinType$G) arg1).H0();
                    i12 = ((api.J7.TypeParameterDescriptor) o9).f();
                    o10 = api.f7.q.o0(o10, i12);
                    o10 = bridge.Runtime.cast(o10, api.A8.TypeProjection.class);
                    if (arg4 == 0) { block = 53; continue; }
                case 49:
                    if (o10 == null) { block = 53; continue; }
                case 50:
                    o12 = ((api.A8.TypeProjection) o10).getType();
                    if (o12 == null) { block = 53; continue; }
                case 51:
                    api.kotlin.jvm.internal.Intrinsics.d(o12);
                    i12 = api.F8.TypeUtils.e(o12);
                    if (i12 != 0) { block = 53; continue; }
                case 52:
                    block = 61; continue;
                case 53:
                    if (o1 == null) { block = 56; continue; }
                case 54:
                    i12 = ((api.java.util.Set) o1).contains(o9);
                    if (i12 == 0) { block = 56; continue; }
                case 55:
                    i12 = 1;
                    block = 57; continue;
                case 56:
                    i12 = 0;
                    o12 = null;
                case 57:
                    if (o10 == null) { block = 60; continue; }
                case 58:
                    if (i12 != 0) { block = 60; continue; }
                case 59:
                    o12 = ((api.A8.TypeSubstitutor) arg2).j();
                    o13 = ((api.A8.TypeProjection) o10).getType();
                    api.kotlin.jvm.internal.Intrinsics.f(o13, o6);
                    o12 = ((api.A8.TypeSubstitution$o0) o12).e(o13);
                    if (o12 != null) { block = 61; continue; }
                case 60:
                    o10 = api.A8.StarProjectionImpl$V.$allocate();
                    ((api.A8.StarProjectionImpl$V) o10).$init(o9);
                case 61:
                    ((api.java.util.Collection) o8).add(o10);
                    block = 47; continue;
                case 62:
                    o1 = api.A8.TypeSubstitution$p0.f(o4, o8, o11, i5, o11);
                    block = 64; continue;
                case 63:
                    o1 = o4;
                case 64:
                    o1 = api.A8.TypeWithEnhancement$v0.b(o1, o2);
                    o2 = api.A8.Variance.OUT_VARIANCE;
                    o0 = ((api.A8.TypeSubstitutor) o0).n(o1, o2);
                    o1 = "safeSubstitute(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    return o0;
                case 65:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }
}
