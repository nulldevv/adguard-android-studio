package lowered.U6;

/** DeclarationDescriptorNonRootImpl.java (U6.k) */
public final class DeclarationDescriptorNonRootImpl {
    /** LR6/m; */
    public Object j;
    /** LR6/b0; */
    public Object k;

    /** <init>(LR6/m;LS6/g;Lq7/f;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i0);
                case 8:
                    ((api.U6.DeclarationDescriptorImpl) self).$init(arg2, arg3);
                    ((api.U6.DeclarationDescriptorNonRootImpl) self).j = arg1;
                    ((api.U6.DeclarationDescriptorNonRootImpl) self).k = arg4;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 6;
                    i1 = 5;
                    i2 = 4;
                    if (arg1 == i2) { block = 4; continue; }
                case 1:
                    if (arg1 == i1) { block = 4; continue; }
                case 2:
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    o3 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 5; continue;
                case 4:
                    o3 = "@NotNull method %s.%s must not return null";
                case 5:
                    i4 = 2;
                    if (arg1 == i2) { block = 9; continue; }
                case 6:
                    if (arg1 == i1) { block = 9; continue; }
                case 7:
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    i5 = 3;
                    block = 10; continue;
                case 9:
                    i5 = i4;
                case 10:
                    o5 = new api.java.lang.Object[i5];
                    o6 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/DeclarationDescriptorNonRootImpl";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 12; continue;
                        case 6: block = 12; continue;
                    }
                case 11:
                    o8 = "containingDeclaration";
                    ((Object[]) o5)[i7] = o8;
                    block = 16; continue;
                case 12:
                    ((Object[]) o5)[i7] = o6;
                    block = 16; continue;
                case 13:
                    o8 = "source";
                    ((Object[]) o5)[i7] = o8;
                    block = 16; continue;
                case 14:
                    o8 = "name";
                    ((Object[]) o5)[i7] = o8;
                    block = 16; continue;
                case 15:
                    o8 = "annotations";
                    ((Object[]) o5)[i7] = o8;
                case 16:
                    i7 = 1;
                    if (arg1 == i2) { block = 22; continue; }
                case 17:
                    if (arg1 == i1) { block = 21; continue; }
                case 18:
                    if (arg1 == i0) { block = 20; continue; }
                case 19:
                    ((Object[]) o5)[i7] = o6;
                    block = 23; continue;
                case 20:
                    o6 = "getSource";
                    ((Object[]) o5)[i7] = o6;
                    block = 23; continue;
                case 21:
                    o6 = "getContainingDeclaration";
                    ((Object[]) o5)[i7] = o6;
                    block = 23; continue;
                case 22:
                    o6 = "getOriginal";
                    ((Object[]) o5)[i7] = o6;
                case 23:
                    if (arg1 == i2) { block = 27; continue; }
                case 24:
                    if (arg1 == i1) { block = 27; continue; }
                case 25:
                    if (arg1 == i0) { block = 27; continue; }
                case 26:
                    o6 = "<init>";
                    ((Object[]) o5)[i4] = o6;
                case 27:
                    o3 = api.java.lang.String.format(o3, o5);
                    if (arg1 == i2) { block = 31; continue; }
                case 28:
                    if (arg1 == i1) { block = 31; continue; }
                case 29:
                    if (arg1 == i0) { block = 31; continue; }
                case 30:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o3);
                    block = 32; continue;
                case 31:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o3);
                case 32:
                    throw (Throwable) oA0;
            }
        }
    }

    /** a()LR6/m; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.DeclarationDescriptorNonRootImpl) self).y0();
        return o0;
    }

    /** b()LR6/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.DeclarationDescriptorNonRootImpl) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.DeclarationDescriptorNonRootImpl) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.DeclarationDescriptorImpl) self).$parent$a();
                    o0 = bridge.Runtime.cast(o0, api.R6.DeclarationDescriptorWithSource.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.U6.DeclarationDescriptorNonRootImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }
}
