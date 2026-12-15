package lowered.U6;

/** VariableDescriptorImpl.java (U6.M) */
public final class VariableDescriptorImpl {
    /** LI7/G; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/m;LS6/g;Lq7/f;LI7/G;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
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
                    api.U6.VariableDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.VariableDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.VariableDescriptorImpl.E(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.VariableDescriptorImpl.E(i0);
                case 8:
                    ((api.U6.DeclarationDescriptorNonRootImpl) self).$init(arg1, arg2, arg3, arg5);
                    ((api.U6.VariableDescriptorImpl) self).l = arg4;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorImpl";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 11; continue;
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 8; continue;
                        case 6: block = 8; continue;
                        case 7: block = 8; continue;
                        case 8: block = 8; continue;
                        case 9: block = 8; continue;
                        case 10: block = 8; continue;
                    }
                case 7:
                    o5 = "containingDeclaration";
                    ((Object[]) o2)[i4] = o5;
                    block = 12; continue;
                case 8:
                    ((Object[]) o2)[i4] = o3;
                    block = 12; continue;
                case 9:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 12; continue;
                case 10:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 12; continue;
                case 11:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                case 12:
                    i4 = 1;
                    switch (arg1) {
                        case 4: block = 20; continue;
                        case 5: block = 19; continue;
                        case 6: block = 18; continue;
                        case 7: block = 17; continue;
                        case 8: block = 16; continue;
                        case 9: block = 15; continue;
                        case 10: block = 14; continue;
                    }
                case 13:
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 14:
                    o3 = "getReturnType";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 15:
                    o3 = "getContextReceiverParameters";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 16:
                    o3 = "getTypeParameters";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 17:
                    o3 = "getOverriddenDescriptors";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 18:
                    o3 = "getValueParameters";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 19:
                    o3 = "getOriginal";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 20:
                    o3 = "getType";
                    ((Object[]) o2)[i4] = o3;
                case 21:
                    switch (arg1) {
                        case 4: block = 23; continue;
                        case 5: block = 23; continue;
                        case 6: block = 23; continue;
                        case 7: block = 23; continue;
                        case 8: block = 23; continue;
                        case 9: block = 23; continue;
                        case 10: block = 23; continue;
                    }
                case 22:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                case 23:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 4: block = 25; continue;
                        case 5: block = 25; continue;
                        case 6: block = 25; continue;
                        case 7: block = 25; continue;
                        case 8: block = 25; continue;
                        case 9: block = 25; continue;
                        case 10: block = 25; continue;
                    }
                case 24:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 26; continue;
                case 25:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 26:
                    throw (Throwable) oA0;
            }
        }
    }

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** G0(LI7/G;)V */
    public static void G0(Object self, Object arg1) throws Throwable {
        ((api.U6.VariableDescriptorImpl) self).l = arg1;
        return;
    }

    /** b0()LR6/Y; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** getReturnType()LI7/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.VariableDescriptorImpl) self).getType();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.U6.VariableDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getType()LI7/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.VariableDescriptorImpl) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.U6.VariableDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.U6.VariableDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h0()LR6/Y; */
    public static Object h0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.U6.VariableDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }
}
