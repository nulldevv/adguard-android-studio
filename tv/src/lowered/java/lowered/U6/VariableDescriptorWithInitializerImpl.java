package lowered.U6;

/** VariableDescriptorWithInitializerImpl.java (U6.N) */
public final class VariableDescriptorWithInitializerImpl {
    public boolean m;
    /** LH7/j; */
    public Object n;
    /** LB6/a; */
    public Object o;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/m;LS6/g;Lq7/f;LI7/G;ZLR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.VariableDescriptorWithInitializerImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.VariableDescriptorWithInitializerImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.VariableDescriptorWithInitializerImpl.E(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.VariableDescriptorWithInitializerImpl.E(i0);
                case 8:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg6;
                    ((api.U6.VariableDescriptorImpl) o0).$init(o1, o2, o3, o4, o5);
                    ((api.U6.VariableDescriptorWithInitializerImpl) self).m = arg5;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 3;
                    o1 = new api.java.lang.Object[i0];
                    i2 = 5;
                    i3 = 4;
                    i4 = 1;
                    i5 = 2;
                    i6 = 0;
                    o6 = null;
                    if (arg1 == i4) { block = 9; continue; }
                case 1:
                    if (arg1 == i5) { block = 8; continue; }
                case 2:
                    if (arg1 == i0) { block = 7; continue; }
                case 3:
                    if (arg1 == i3) { block = 6; continue; }
                case 4:
                    if (arg1 == i2) { block = 6; continue; }
                case 5:
                    o0 = "containingDeclaration";
                    ((Object[]) o1)[i6] = o0;
                    block = 10; continue;
                case 6:
                    o0 = "compileTimeInitializerFactory";
                    ((Object[]) o1)[i6] = o0;
                    block = 10; continue;
                case 7:
                    o0 = "source";
                    ((Object[]) o1)[i6] = o0;
                    block = 10; continue;
                case 8:
                    o0 = "name";
                    ((Object[]) o1)[i6] = o0;
                    block = 10; continue;
                case 9:
                    o0 = "annotations";
                    ((Object[]) o1)[i6] = o0;
                case 10:
                    o0 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
                    ((Object[]) o1)[i4] = o0;
                    if (arg1 == i3) { block = 14; continue; }
                case 11:
                    if (arg1 == i2) { block = 13; continue; }
                case 12:
                    oA0 = "<init>";
                    ((Object[]) o1)[i5] = oA0;
                    block = 15; continue;
                case 13:
                    oA0 = "setCompileTimeInitializer";
                    ((Object[]) o1)[i5] = oA0;
                    block = 15; continue;
                case 14:
                    oA0 = "setCompileTimeInitializerFactory";
                    ((Object[]) o1)[i5] = oA0;
                case 15:
                    oA0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    oA0 = api.java.lang.String.format(oA0, o1);
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA0);
                    throw (Throwable) o0;
            }
        }
    }

    /** H0(LH7/j;LB6/a;)V */
    public static void H0(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.U6.VariableDescriptorWithInitializerImpl.E(i0);
                case 2:
                    ((api.U6.VariableDescriptorWithInitializerImpl) self).o = arg2;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = ((api.B6.Functions$a) arg2).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.H7.j.class);
                case 5:
                    ((api.U6.VariableDescriptorWithInitializerImpl) self).n = arg1;
                    return;
            }
        }
    }

    /** I0(LB6/a;)V */
    public static void I0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.U6.VariableDescriptorWithInitializerImpl.E(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.U6.VariableDescriptorWithInitializerImpl) self).H0(o0, arg1);
                    return;
            }
        }
    }

    /** U()Lw7/g; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.VariableDescriptorWithInitializerImpl) self).n;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.B6.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.w7.g.class);
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** f0()Z */
    public static int f0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.VariableDescriptorWithInitializerImpl) self).m;
        return i0;
    }
}
