package lowered.J7;

/** descriptorUtil.kt (J7.s) */
public final class s {

    /** a(LJ7/m;)LJ7/h; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.DeclarationDescriptor) arg1).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    iA0 = (arg1 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    iA0 = api.J7.s.b(o0);
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    o1 = api.J7.s.a(o0);
                    block = 7; continue;
                case 5:
                    iA0 = (o0 instanceof api.J7.ClassifierDescriptor ? 1 : 0);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassifierDescriptor.class);
                case 7:
                    return o1;
            }
        }
    }

    /** b(LJ7/m;)Z */
    public static int b(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.J7.DeclarationDescriptor) arg1).b();
        iA0 = (arg1 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
        return iA0;
    }

    /** c(LJ7/y;)Z */
    public static int c(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.J7.FunctionDescriptor) arg1).b();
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
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 20; continue; }
                case 4:
                    i3 = api.m8.h.g(o0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o2 = o0;
                case 6:
                    if (o2 == null) { block = 20; continue; }
                case 7:
                    o0 = ((api.J7.ClassDescriptor) o2).r();
                    if (o0 == null) { block = 20; continue; }
                case 8:
                    o0 = api.F8.TypeUtils.y(o0);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    block = 20; continue;
                case 10:
                    o2 = ((api.J7.CallableDescriptor) arg1).getReturnType();
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    o3 = ((api.J7.Named) arg1).getName();
                    o4 = api.H8.OperatorNameConventions.e;
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o4);
                    if (i3 == 0) { block = 20; continue; }
                case 13:
                    i3 = api.F8.TypeUtils.n(o2);
                    if (i3 != 0) { block = 15; continue; }
                case 14:
                    i2 = api.F8.TypeUtils.o(o2);
                    if (i2 == 0) { block = 20; continue; }
                case 15:
                    o2 = ((api.J7.CallableDescriptor) arg1).i();
                    i2 = ((api.java.util.List) o2).size();
                    i3 = 1;
                    if (i2 != i3) { block = 20; continue; }
                case 16:
                    o2 = ((api.J7.CallableDescriptor) arg1).i();
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.J7.ValueParameterDescriptor.class);
                    o2 = ((api.J7.ValueDescriptor) o2).getType();
                    o4 = "getType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o4);
                    o2 = api.F8.TypeUtils.y(o2);
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o2, o0);
                    if (i0 == 0) { block = 20; continue; }
                case 17:
                    o0 = ((api.J7.CallableDescriptor) arg1).j0();
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 == 0) { block = 20; continue; }
                case 18:
                    arg1 = ((api.J7.CallableDescriptor) arg1).e0();
                    if (arg1 != null) { block = 20; continue; }
                case 19:
                    i1 = i3;
                case 20:
                    return i1;
            }
        }
    }

    /** d(LJ7/H;Li8/c;LR7/b;)LJ7/e; */
    public static Object d(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "lookupLocation";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    i0 = ((api.i8.FqName) arg2).d();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.i8.FqName) arg2).e();
                    o2 = "parent(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    o0 = ((api.J7.ModuleDescriptor) arg1).n0(o0);
                    o0 = ((api.J7.PackageViewDescriptor) o0).p();
                    o3 = ((api.i8.FqName) arg2).g();
                    o4 = "shortName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o4);
                    o0 = ((api.t8.ResolutionScope) o0).e(o3, arg3);
                    i3 = (o0 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.J7.ClassDescriptor.class);
                    block = 5; continue;
                case 4:
                    o0 = o1;
                case 5:
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    return o0;
                case 7:
                    o0 = ((api.i8.FqName) arg2).e();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    arg1 = api.J7.s.d(arg1, o0, arg3);
                    if (arg1 == null) { block = 10; continue; }
                case 8:
                    arg1 = ((api.J7.ClassDescriptor) arg1).s0();
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    arg2 = ((api.i8.FqName) arg2).g();
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o4);
                    arg1 = ((api.t8.ResolutionScope) arg1).e(arg2, arg3);
                    block = 11; continue;
                case 10:
                    arg1 = o1;
                case 11:
                    iA1 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                case 13:
                    return o1;
            }
        }
    }
}
