package lowered.R6;

/** DescriptorVisibilities.java (R6.t$f) */
public final class DescriptorVisibilities$f {

    /** <init>(LR6/o0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.R6.DescriptorVisibility$r) self).$init(arg1);
        return;
    }

    /** g(I)V */
    public static void g(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = new api.java.lang.Object[i0];
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    if (arg1 == i2) { block = 6; continue; }
                case 1:
                    if (arg1 == i4) { block = 5; continue; }
                case 2:
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    o5 = "what";
                    ((Object[]) o1)[i3] = o5;
                    block = 7; continue;
                case 4:
                    o5 = "fromClass";
                    ((Object[]) o1)[i3] = o5;
                    block = 7; continue;
                case 5:
                    o5 = "whatDeclaration";
                    ((Object[]) o1)[i3] = o5;
                    block = 7; continue;
                case 6:
                    o5 = "from";
                    ((Object[]) o1)[i3] = o5;
                case 7:
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/DescriptorVisibilities$3";
                    ((Object[]) o1)[i2] = o3;
                    if (arg1 == i4) { block = 10; continue; }
                case 8:
                    if (arg1 == i0) { block = 10; continue; }
                case 9:
                    oA0 = "isVisible";
                    ((Object[]) o1)[i4] = oA0;
                    block = 11; continue;
                case 10:
                    oA0 = "doesReceiverFitForProtectedVisibility";
                    ((Object[]) o1)[i4] = oA0;
                case 11:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o1);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** e(LC7/g;LR6/q;LR6/m;Z)Z */
    public static int e(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    api.R6.DescriptorVisibilities$f.g(i0);
                case 2:
                    i1 = 1;
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    api.R6.DescriptorVisibilities$f.g(i1);
                case 4:
                    o2 = api.R6.ClassDescriptor.class;
                    o3 = api.u7.DescriptorUtils.q(arg2, o2);
                    o3 = bridge.Runtime.cast(o3, api.R6.ClassDescriptor.class);
                    arg3 = api.u7.DescriptorUtils.r(arg3, o2, i0);
                    arg3 = bridge.Runtime.cast(arg3, api.R6.ClassDescriptor.class);
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    return i0;
                case 6:
                    if (o3 == null) { block = 11; continue; }
                case 7:
                    i4 = api.u7.DescriptorUtils.x(o3);
                    if (i4 == 0) { block = 11; continue; }
                case 8:
                    o3 = api.u7.DescriptorUtils.q(o3, o2);
                    o3 = bridge.Runtime.cast(o3, api.R6.ClassDescriptor.class);
                    if (o3 == null) { block = 11; continue; }
                case 9:
                    i3 = api.u7.DescriptorUtils.H(arg3, o3);
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    o3 = api.u7.DescriptorUtils.M(arg2);
                    o2 = api.u7.DescriptorUtils.q(o3, o2);
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassDescriptor.class);
                    if (o2 != null) { block = 13; continue; }
                case 12:
                    return i0;
                case 13:
                    i0 = api.u7.DescriptorUtils.H(arg3, o2);
                    if (i0 == 0) { block = 16; continue; }
                case 14:
                    i0 = ((api.R6.DescriptorVisibilities$f) self).h(arg1, o3, arg3);
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    return i1;
                case 16:
                    arg3 = ((api.R6.ClassDescriptor) arg3).b();
                    iA1 = ((api.R6.DescriptorVisibilities$f) self).e(arg1, arg2, arg3, arg4);
                    return iA1;
            }
        }
    }

    /** h(LC7/g;LR6/q;LR6/e;)Z */
    public static int h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.R6.DescriptorVisibilities$f.g(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 3;
                    api.R6.DescriptorVisibilities$f.g(i0);
                case 4:
                    o0 = api.R6.DescriptorVisibilities.o;
                    i1 = 0;
                    o1 = null;
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = (arg2 instanceof api.R6.CallableMemberDescriptor ? 1 : 0);
                    i2 = 1;
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    iA2 = (arg2 instanceof api.R6.ConstructorDescriptor ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    arg2 = api.R6.DescriptorVisibilities.n;
                    if (arg1 != arg2) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    arg2 = api.R6.DescriptorVisibilities.b();
                    if (arg1 == arg2) { block = 21; continue; }
                case 13:
                    if (arg1 != null) { block = 15; continue; }
                case 14:
                    block = 21; continue;
                case 15:
                    iA2 = (arg1 instanceof api.C7.SuperCallReceiverValue ? 1 : 0);
                    if (iA2 == 0) { block = 17; continue; }
                case 16:
                    arg1 = bridge.Runtime.cast(arg1, api.C7.SuperCallReceiverValue.class);
                    arg1 = ((api.C7.SuperCallReceiverValue) arg1).b();
                    block = 18; continue;
                case 17:
                    arg1 = ((api.C7.ReceiverValue) arg1).getType();
                case 18:
                    iA2 = api.u7.DescriptorUtils.I(arg1, arg3);
                    if (iA2 != 0) { block = 20; continue; }
                case 19:
                    iA1 = api.I7.w.a(arg1);
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    i1 = i2;
                case 21:
                    return i1;
            }
        }
    }
}
