package lowered.J7;

/** typeParameterUtils.kt (J7.h0) */
public final class h0 {

    /** a(LA8/G;)LJ7/T; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.A8.KotlinType$G) arg1).J0();
                    o0 = ((api.A8.TypeConstructor) o0).r();
                    i1 = (o0 instanceof api.J7.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassifierDescriptorWithTypeParameters.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = 0;
                    o1 = null;
                    arg1 = api.J7.h0.b(arg1, o0, i1);
                    return arg1;
            }
        }
    }

    /** b(LA8/G;LJ7/i;I)LJ7/T; */
    public static Object b(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 10; continue; }
                case 1:
                    i1 = api.C8.ErrorUtils.m(arg2);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o1 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg2).t();
                    i1 = ((api.java.util.List) o1).size();
                    i1 = i1 + arg3;
                    i2 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg2).K();
                    if (i2 != 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.A8.KotlinType$G) arg1).H0();
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    i1 = api.m8.DescriptorUtils.E(arg2);
                case 6:
                    o1 = api.J7.T.$allocate();
                    o2 = ((api.A8.KotlinType$G) arg1).H0();
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    iA0 = ((api.java.util.List) arg1).size();
                    arg1 = ((api.java.util.List) o2).subList(arg3, iA0);
                    ((api.J7.T) o1).$init(arg2, arg1, o0);
                    return o1;
                case 7:
                    o2 = ((api.A8.KotlinType$G) arg1).H0();
                    oA2 = ((api.java.util.List) o2).subList(arg3, i1);
                    o2 = api.J7.T.$allocate();
                    o3 = ((api.J7.DeclarationDescriptorNonRoot) arg2).b();
                    i4 = (o3 instanceof api.J7.ClassifierDescriptorWithTypeParameters ? 1 : 0);
                    if (i4 == 0) { block = 9; continue; }
                case 8:
                    o0 = o3;
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassifierDescriptorWithTypeParameters.class);
                case 9:
                    arg1 = api.J7.h0.b(arg1, o0, i1);
                    ((api.J7.T) o2).$init(arg2, oA2, arg1);
                    return o2;
                case 10:
                    return o0;
            }
        }
    }

    /** c(LJ7/g0;LJ7/m;I)LJ7/c; */
    public static Object c(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = api.J7.c.$allocate();
        ((api.J7.c) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** d(LJ7/i;)Ljava/util/List; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).t();
                    o1 = "getDeclaredTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).K();
                    if (i2 != 0) { block = 3; continue; }
                case 1:
                    o2 = ((api.J7.DeclarationDescriptorNonRoot) arg1).b();
                    i2 = (o2 instanceof api.J7.CallableDescriptor ? 1 : 0);
                    if (i2 != 0) { block = 3; continue; }
                case 2:
                    return o0;
                case 3:
                    o2 = api.q8.DescriptorUtils.r(arg1);
                    o3 = api.J7.h0$a.e;
                    o2 = api.M8.k.D(o2, o3);
                    o3 = api.J7.h0$b.e;
                    o2 = api.M8.k.o(o2, o3);
                    o3 = api.J7.h0$c.e;
                    o2 = api.M8.k.s(o2, o3);
                    o2 = api.M8.k.F(o2);
                    o3 = api.q8.DescriptorUtils.r(arg1);
                    o3 = ((api.M8.Sequence) o3).iterator();
                case 4:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 7; continue; }
                case 5:
                    o4 = ((api.java.util.Iterator) o3).next();
                    i6 = (o4 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i6 == 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o4 = o5;
                case 8:
                    o4 = bridge.Runtime.cast(o4, api.J7.ClassDescriptor.class);
                    if (o4 == null) { block = 11; continue; }
                case 9:
                    o3 = ((api.J7.ClassifierDescriptor) o4).h();
                    if (o3 == null) { block = 11; continue; }
                case 10:
                    o5 = ((api.A8.TypeConstructor) o3).getParameters();
                case 11:
                    if (o5 != null) { block = 13; continue; }
                case 12:
                    o5 = api.f7.q.m();
                case 13:
                    i3 = ((api.java.util.List) o2).isEmpty();
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    i3 = ((api.java.util.List) o5).isEmpty();
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    arg1 = ((api.J7.ClassifierDescriptorWithTypeParameters) arg1).t();
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o1);
                    return arg1;
                case 16:
                    o1 = api.f7.q.H0(o2, o5);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 17:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.TypeParameterDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.d(o3);
                    i4 = ((api.java.util.List) o0).size();
                    o3 = api.J7.h0.c(o3, arg1, i4);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 17; continue;
                case 19:
                    arg1 = api.f7.q.H0(o0, o2);
                    return arg1;
            }
        }
    }
}
