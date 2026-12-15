package lowered.J7;

/** KotlinTypePreparator.kt (J7.f) */
public final class KotlinTypePreparator {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.I7.AbstractTypePreparator) self).$init();
        return;
    }

    /** a(LM7/i;)LM7/i; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.J7.KotlinTypePreparator) self).b(arg1);
        return arg1;
    }

    /** b(LM7/i;)LI7/w0; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.I7.KotlinType$G ? 1 : 0);
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$G.class);
                    arg1 = ((api.I7.KotlinType$G) arg1).M0();
                    i0 = (arg1 instanceof api.I7.KotlinType$O ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$O.class);
                    o0 = ((api.J7.KotlinTypePreparator) self).c(o0);
                    block = 9; continue;
                case 3:
                    i0 = (arg1 instanceof api.I7.KotlinType$A ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$A.class);
                    o1 = ((api.I7.KotlinType$A) o0).R0();
                    o1 = ((api.J7.KotlinTypePreparator) self).c(o1);
                    o2 = ((api.I7.KotlinType$A) o0).S0();
                    o2 = ((api.J7.KotlinTypePreparator) self).c(o2);
                    o3 = ((api.I7.KotlinType$A) o0).R0();
                    if (o1 != o3) { block = 8; continue; }
                case 5:
                    o0 = ((api.I7.KotlinType$A) o0).S0();
                    if (o2 == o0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = arg1;
                    block = 9; continue;
                case 8:
                    o0 = api.I7.KotlinTypeFactory$H.d(o1, o2);
                case 9:
                    o1 = api.J7.KotlinTypePreparator$b.$allocate();
                    ((api.J7.KotlinTypePreparator$b) o1).$init(self);
                    arg1 = api.I7.TypeWithEnhancement$v0.c(o0, arg1, o1);
                    return arg1;
                case 10:
                    arg1 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Failed requirement.";
                    o0 = ((api.java.lang.Object) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** c(LI7/O;)LI7/O; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.KotlinType$G) arg1).J0();
                    i1 = (o0 instanceof api.v7.CapturedTypeConstructor$c ? 1 : 0);
                    i2 = 10;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 13; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.v7.CapturedTypeConstructor$c.class);
                    o1 = ((api.v7.CapturedTypeConstructor$c) o0).b();
                    o4 = ((api.I7.TypeProjection) o1).a();
                    o5 = api.I7.Variance.IN_VARIANCE;
                    if (o4 != o5) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o1 = o3;
                case 4:
                    if (o1 == null) { block = 7; continue; }
                case 5:
                    o1 = ((api.I7.TypeProjection) o1).getType();
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.I7.KotlinType$G) o1).M0();
                case 7:
                    o7 = o3;
                    o1 = ((api.v7.CapturedTypeConstructor$c) o0).d();
                    if (o1 != null) { block = 12; continue; }
                case 8:
                    o9 = ((api.v7.CapturedTypeConstructor$c) o0).b();
                    o1 = ((api.v7.CapturedTypeConstructor$c) o0).o();
                    o10 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o1, i2);
                    ((api.java.util.ArrayList) o10).$init(i2);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    o2 = ((api.I7.KotlinType$G) o2).M0();
                    ((api.java.util.Collection) o10).add(o2);
                    block = 9; continue;
                case 11:
                    o1 = api.J7.NewCapturedType$j.$allocate();
                    i11 = 0;
                    o11 = null;
                    i12 = 4;
                    i13 = 0;
                    o13 = null;
                    o8 = o1;
                    ((api.J7.NewCapturedType$j) o8).$init(o9, o10, o11, i12, o13);
                    ((api.v7.CapturedTypeConstructor$c) o0).f(o1);
                case 12:
                    o1 = api.J7.NewCapturedType$i.$allocate();
                    o5 = api.M7.TypeSystemContext$b.FOR_SUBTYPING;
                    o6 = ((api.v7.CapturedTypeConstructor$c) o0).d();
                    api.kotlin.jvm.internal.Intrinsics.c(o6);
                    o8 = ((api.I7.KotlinType$G) arg1).I0();
                    i9 = ((api.I7.KotlinType$G) arg1).K0();
                    i11 = 32;
                    i12 = 0;
                    o12 = null;
                    i10 = 0;
                    o10 = null;
                    o4 = o1;
                    ((api.J7.NewCapturedType$i) o4).$init(o5, o6, o7, o8, i9, i10, i11, o12);
                    return o1;
                case 13:
                    i1 = (o0 instanceof api.w7.IntegerValueTypeConstructor ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i1 == 0) { block = 18; continue; }
                case 14:
                    o0 = bridge.Runtime.cast(o0, api.w7.IntegerValueTypeConstructor.class);
                    o0 = ((api.w7.IntegerValueTypeConstructor) o0).o();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    i3 = ((api.I7.KotlinType$G) arg1).K0();
                    o2 = api.I7.TypeUtils.p(o2, i3);
                    o3 = "makeNullableAsSpecified(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 15; continue;
                case 17:
                    o0 = api.I7.IntersectionTypeConstructor.$allocate();
                    ((api.I7.IntersectionTypeConstructor) o0).$init(o1);
                    o1 = ((api.I7.KotlinType$G) arg1).I0();
                    o2 = api.n6.q.m();
                    arg1 = ((api.I7.KotlinType$G) arg1).o();
                    arg1 = api.I7.KotlinTypeFactory$H.k(o1, o0, o2, i4, arg1);
                    return arg1;
                case 18:
                    i1 = (o0 instanceof api.I7.IntersectionTypeConstructor ? 1 : 0);
                    if (i1 == 0) { block = 32; continue; }
                case 19:
                    i1 = ((api.I7.KotlinType$G) arg1).K0();
                    if (i1 == 0) { block = 32; continue; }
                case 20:
                    o0 = bridge.Runtime.cast(o0, api.I7.IntersectionTypeConstructor.class);
                    arg1 = ((api.I7.IntersectionTypeConstructor) o0).o();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = api.n6.q.x(arg1, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.I7.KotlinType$G.class);
                    o2 = api.N7.TypeUtils.w(o2);
                    ((api.java.util.Collection) o1).add(o2);
                    i4 = 1;
                    block = 21; continue;
                case 23:
                    if (i4 != 0) { block = 25; continue; }
                case 24:
                    block = 28; continue;
                case 25:
                    arg1 = ((api.I7.IntersectionTypeConstructor) o0).e();
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    o3 = api.N7.TypeUtils.w(arg1);
                case 27:
                    arg1 = api.I7.IntersectionTypeConstructor.$allocate();
                    ((api.I7.IntersectionTypeConstructor) arg1).$init(o1);
                    o3 = ((api.I7.IntersectionTypeConstructor) arg1).i(o3);
                case 28:
                    if (o3 != null) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    o0 = o3;
                case 31:
                    arg1 = ((api.I7.IntersectionTypeConstructor) o0).d();
                case 32:
                    return arg1;
            }
        }
    }
}
