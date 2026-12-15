package lowered.U6;

/** ReceiverParameterDescriptorImpl.java (U6.F) */
public final class ReceiverParameterDescriptorImpl {
    /** LR6/m; */
    public Object j;
    /** LC7/g; */
    public Object k;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/m;LC7/g;LS6/g;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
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
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 6:
                    o0 = api.q7.SpecialNames.h;
                    ((api.U6.ReceiverParameterDescriptorImpl) self).$init(arg1, arg2, arg3, o0);
                    return;
            }
        }
    }

    /** <init>(LR6/m;LC7/g;LS6/g;Lq7/f;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 5;
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 6;
                    api.U6.ReceiverParameterDescriptorImpl.E(i0);
                case 8:
                    ((api.U6.AbstractReceiverParameterDescriptor) self).$init(arg3, arg4);
                    ((api.U6.ReceiverParameterDescriptorImpl) self).j = arg1;
                    ((api.U6.ReceiverParameterDescriptorImpl) self).k = arg2;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i1 = 7;
                    if (arg1 == i1) { block = 3; continue; }
                case 1:
                    if (arg1 == i0) { block = 3; continue; }
                case 2:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 4; continue;
                case 3:
                    o2 = "@NotNull method %s.%s must not return null";
                case 4:
                    i3 = 2;
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    i4 = 3;
                    block = 8; continue;
                case 7:
                    i4 = i3;
                case 8:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ReceiverParameterDescriptorImpl";
                    i6 = 0;
                    o6 = null;
                    switch (arg1) {
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 9; continue;
                        case 4: block = 15; continue;
                        case 5: block = 14; continue;
                        case 6: block = 13; continue;
                        case 7: block = 12; continue;
                        case 8: block = 12; continue;
                        case 9: block = 11; continue;
                        case 10: block = 10; continue;
                    }
                case 9:
                    o7 = "containingDeclaration";
                    ((Object[]) o4)[i6] = o7;
                    block = 16; continue;
                case 10:
                    o7 = "outType";
                    ((Object[]) o4)[i6] = o7;
                    block = 16; continue;
                case 11:
                    o7 = "newOwner";
                    ((Object[]) o4)[i6] = o7;
                    block = 16; continue;
                case 12:
                    ((Object[]) o4)[i6] = o5;
                    block = 16; continue;
                case 13:
                    o7 = "name";
                    ((Object[]) o4)[i6] = o7;
                    block = 16; continue;
                case 14:
                    o7 = "annotations";
                    ((Object[]) o4)[i6] = o7;
                    block = 16; continue;
                case 15:
                    o7 = "value";
                    ((Object[]) o4)[i6] = o7;
                case 16:
                    i6 = 1;
                    if (arg1 == i1) { block = 20; continue; }
                case 17:
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    ((Object[]) o4)[i6] = o5;
                    block = 21; continue;
                case 19:
                    o5 = "getContainingDeclaration";
                    ((Object[]) o4)[i6] = o5;
                    block = 21; continue;
                case 20:
                    o5 = "getValue";
                    ((Object[]) o4)[i6] = o5;
                case 21:
                    switch (arg1) {
                        case 7: block = 25; continue;
                        case 8: block = 25; continue;
                        case 9: block = 24; continue;
                        case 10: block = 23; continue;
                    }
                case 22:
                    o5 = "<init>";
                    ((Object[]) o4)[i3] = o5;
                    block = 25; continue;
                case 23:
                    o5 = "setOutType";
                    ((Object[]) o4)[i3] = o5;
                    block = 25; continue;
                case 24:
                    o5 = "copy";
                    ((Object[]) o4)[i3] = o5;
                case 25:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 28; continue; }
                case 26:
                    if (arg1 == i0) { block = 28; continue; }
                case 27:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 29; continue;
                case 28:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 29:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b()LR6/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ReceiverParameterDescriptorImpl) self).j;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.U6.ReceiverParameterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getValue()LC7/g; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ReceiverParameterDescriptorImpl) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.U6.ReceiverParameterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }
}
