package lowered.J7;

/** DescriptorVisibilities.java (J7.t$d) */
public final class DescriptorVisibilities$d {

    /** <init>(LJ7/o0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.J7.DescriptorVisibility$r) self).$init(arg1);
        return;
    }

    /** g(I)V */
    public static void g(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o0 = new api.java.lang.Object[i0];
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    i3 = 2;
                    if (arg1 == i2) { block = 4; continue; }
                case 1:
                    if (arg1 == i3) { block = 3; continue; }
                case 2:
                    o4 = "descriptor";
                    ((Object[]) o0)[i1] = o4;
                    block = 5; continue;
                case 3:
                    o4 = "from";
                    ((Object[]) o0)[i1] = o4;
                    block = 5; continue;
                case 4:
                    o4 = "what";
                    ((Object[]) o0)[i1] = o4;
                case 5:
                    o1 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$1";
                    ((Object[]) o0)[i2] = o1;
                    if (arg1 == i2) { block = 8; continue; }
                case 6:
                    if (arg1 == i3) { block = 8; continue; }
                case 7:
                    oA0 = "hasContainingSourceFile";
                    ((Object[]) o0)[i3] = oA0;
                    block = 9; continue;
                case 8:
                    oA0 = "isVisible";
                    ((Object[]) o0)[i3] = oA0;
                case 9:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o0);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(Lu8/g;LJ7/q;LJ7/m;Z)Z */
    public static int e(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    api.J7.DescriptorVisibilities$d.g(iA1);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 2;
                    api.J7.DescriptorVisibilities$d.g(i0);
                case 4:
                    i0 = api.m8.DescriptorUtils.J(arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.J7.DescriptorVisibilities$d) self).h(arg3);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    iA1 = api.J7.DescriptorVisibilities.f(arg2, arg3);
                    return iA1;
                case 7:
                    i0 = (arg2 instanceof api.J7.ConstructorDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 15; continue; }
                case 8:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.J7.ConstructorDescriptor.class);
                    o0 = ((api.J7.ConstructorDescriptor) o0).b();
                    if (arg4 == 0) { block = 15; continue; }
                case 9:
                    arg4 = api.m8.DescriptorUtils.G(o0);
                    if (arg4 == 0) { block = 15; continue; }
                case 10:
                    arg4 = api.m8.DescriptorUtils.J(o0);
                    if (arg4 == 0) { block = 15; continue; }
                case 11:
                    arg4 = (arg3 instanceof api.J7.ConstructorDescriptor ? 1 : 0);
                    if (arg4 == 0) { block = 15; continue; }
                case 12:
                    oA4 = ((api.J7.DeclarationDescriptor) arg3).b();
                    arg4 = api.m8.DescriptorUtils.J(oA4);
                    if (arg4 == 0) { block = 15; continue; }
                case 13:
                    arg4 = api.J7.DescriptorVisibilities.f(arg2, arg3);
                    if (arg4 == 0) { block = 15; continue; }
                case 14:
                    return iA1;
                case 15:
                    if (arg2 == null) { block = 19; continue; }
                case 16:
                    arg2 = ((api.J7.DeclarationDescriptor) arg2).b();
                    arg4 = (arg2 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (arg4 == 0) { block = 18; continue; }
                case 17:
                    arg4 = api.m8.DescriptorUtils.x(arg2);
                    if (arg4 == 0) { block = 19; continue; }
                case 18:
                    arg4 = (arg2 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (arg4 == 0) { block = 15; continue; }
                case 19:
                    arg4 = 0;
                    oA4 = null;
                    if (arg2 != null) { block = 21; continue; }
                case 20:
                    return arg4;
                case 21:
                    if (arg3 == null) { block = 32; continue; }
                case 22:
                    if (arg2 != arg3) { block = 24; continue; }
                case 23:
                    return iA1;
                case 24:
                    i0 = (arg3 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 31; continue; }
                case 25:
                    i0 = (arg2 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 29; continue; }
                case 26:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.J7.PackageFragmentDescriptor.class);
                    o0 = ((api.J7.PackageFragmentDescriptor) o0).d();
                    o1 = arg3;
                    o1 = bridge.Runtime.cast(o1, api.J7.PackageFragmentDescriptor.class);
                    o1 = ((api.J7.PackageFragmentDescriptor) o1).d();
                    i0 = ((api.i8.FqName) o0).$equals(o1);
                    if (i0 == 0) { block = 29; continue; }
                case 27:
                    iA2 = api.m8.DescriptorUtils.b(arg3, arg2);
                    if (iA2 == 0) { block = 29; continue; }
                case 28:
                    block = 30; continue;
                case 29:
                    iA1 = arg4;
                case 30:
                    return iA1;
                case 31:
                    arg3 = ((api.J7.DeclarationDescriptor) arg3).b();
                    block = 21; continue;
                case 32:
                    return arg4;
            }
        }
    }

    /** h(LJ7/m;)Z */
    public static int h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.J7.DescriptorVisibilities$d.g(i0);
                case 2:
                    arg1 = api.m8.DescriptorUtils.j(arg1);
                    o1 = api.J7.c0.a;
                    if (arg1 == o1) { block = 4; continue; }
                case 3:
                    i0 = 1;
                case 4:
                    return i0;
            }
        }
    }
}
