package lowered.G7;

/** suspendFunctionTypes.kt (G7.l) */
public final class l {
    /** LM7/y; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o8 = api.M7.MutableClassDescriptor.$allocate();
        o1 = api.M7.EmptyPackageFragmentDesciptor.$allocate();
        o0 = api.C8.ErrorUtils.a;
        o0 = ((api.C8.ErrorUtils) o0).i();
        o2 = api.G7.StandardNames.q;
        ((api.M7.EmptyPackageFragmentDesciptor) o1).$init(o0, o2);
        o2 = api.J7.ClassKind.INTERFACE;
        o0 = api.G7.StandardNames.t;
        o5 = ((api.i8.FqName) o0).g();
        o6 = api.J7.SourceElement.a;
        o9 = api.z8.LockBasedStorageManager.e;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = o8;
        o7 = o9;
        ((api.M7.MutableClassDescriptor) o0).$init(o1, o2, i3, i4, o5, o6, o7);
        o0 = api.J7.Modality.ABSTRACT;
        ((api.M7.MutableClassDescriptor) o8).J0(o0);
        o0 = api.J7.DescriptorVisibilities.e;
        ((api.M7.MutableClassDescriptor) o8).L0(o0);
        o0 = api.K7.Annotations$g.a;
        o1 = ((api.K7.Annotations$a$g$a) o0).b();
        o3 = api.A8.Variance.IN_VARIANCE;
        o0 = "T";
        o4 = api.i8.Name.j(o0);
        i5 = 0;
        o5 = null;
        i2 = 0;
        o2 = null;
        o0 = o8;
        o6 = o9;
        o0 = api.M7.TypeParameterDescriptorImpl.O0(o0, o1, i2, o3, o4, i5, o6);
        o0 = api.f7.q.e(o0);
        ((api.M7.MutableClassDescriptor) o8).K0(o0);
        ((api.M7.MutableClassDescriptor) o8).H0();
        api.G7.l.a = o8;
        return;
    }

    /** a(LA8/G;)LA8/O; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null;
        int i6 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "suspendFunType";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    api.G7.g.r(arg1);
                    o1 = api.F8.TypeUtils.i(arg1);
                    o2 = ((api.A8.KotlinType$G) arg1).getAnnotations();
                    o3 = api.G7.g.k(arg1);
                    o4 = api.G7.g.e(arg1);
                    o0 = api.G7.g.m(arg1);
                    o5 = api.java.util.ArrayList.$allocate();
                    i6 = 10;
                    i6 = api.f7.q.x(o0, i6);
                    ((api.java.util.ArrayList) o5).$init(i6);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 2:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.A8.TypeProjection.class);
                    o6 = ((api.A8.TypeProjection) o6).getType();
                    ((api.java.util.Collection) o5).add(o6);
                    block = 1; continue;
                case 3:
                    o0 = api.A8.TypeAttributes$d0.i;
                    o6 = ((api.A8.TypeAttributes$a) o0).i();
                    o0 = api.G7.l.a;
                    o7 = ((api.M7.MutableClassDescriptor) o0).h();
                    o0 = "getTypeConstructor(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    o0 = api.G7.g.l(arg1);
                    o0 = api.F8.TypeUtils.a(o0);
                    o8 = api.f7.q.e(o0);
                    i11 = 16;
                    i12 = 0;
                    o12 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    o0 = api.A8.KotlinTypeFactory$H.j(o6, o7, o8, i9, o10, i11, o12);
                    o5 = api.f7.q.I0(o5, o0);
                    o0 = api.F8.TypeUtils.i(arg1);
                    o7 = ((api.G7.KotlinBuiltIns) o0).I();
                    o0 = "getNullableAnyType(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o7, o0);
                    i9 = 128;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = api.G7.g.c(o1, o2, o3, o4, o5, o6, o7, i8, i9, o10);
                    iA0 = ((api.A8.KotlinType$G) arg1).K0();
                    arg1 = ((api.A8.KotlinType$O) o0).Q0(iA0);
                    return arg1;
            }
        }
    }
}
