package lowered.U6;

/** AbstractReceiverParameterDescriptor.java (U6.c) */
public final class AbstractReceiverParameterDescriptor {

    /** <init>(LS6/g;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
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
                    api.U6.AbstractReceiverParameterDescriptor.E(i0);
                case 2:
                    o0 = api.q7.SpecialNames.h;
                    ((api.U6.DeclarationDescriptorImpl) self).$init(arg1, o0);
                    return;
            }
        }
    }

    /** <init>(LS6/g;Lq7/f;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.U6.AbstractReceiverParameterDescriptor.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 2;
                    api.U6.AbstractReceiverParameterDescriptor.E(i0);
                case 4:
                    ((api.U6.DeclarationDescriptorImpl) self).$init(arg1, arg2);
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
                        case 11: block = 2; continue;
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
                        case 11: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractReceiverParameterDescriptor";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 2: block = 10; continue;
                        case 3: block = 9; continue;
                        case 4: block = 8; continue;
                        case 5: block = 8; continue;
                        case 6: block = 8; continue;
                        case 7: block = 8; continue;
                        case 8: block = 8; continue;
                        case 9: block = 8; continue;
                        case 10: block = 8; continue;
                        case 11: block = 8; continue;
                    }
                case 7:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                    block = 11; continue;
                case 8:
                    ((Object[]) o2)[i4] = o3;
                    block = 11; continue;
                case 9:
                    o5 = "substitutor";
                    ((Object[]) o2)[i4] = o5;
                    block = 11; continue;
                case 10:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                case 11:
                    i4 = 1;
                    switch (arg1) {
                        case 4: block = 20; continue;
                        case 5: block = 19; continue;
                        case 6: block = 18; continue;
                        case 7: block = 17; continue;
                        case 8: block = 16; continue;
                        case 9: block = 15; continue;
                        case 10: block = 14; continue;
                        case 11: block = 13; continue;
                    }
                case 12:
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 13:
                    o3 = "getSource";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 14:
                    o3 = "getOriginal";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 15:
                    o3 = "getVisibility";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 16:
                    o3 = "getOverriddenDescriptors";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 17:
                    o3 = "getValueParameters";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 18:
                    o3 = "getType";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 19:
                    o3 = "getTypeParameters";
                    ((Object[]) o2)[i4] = o3;
                    block = 21; continue;
                case 20:
                    o3 = "getContextReceiverParameters";
                    ((Object[]) o2)[i4] = o3;
                case 21:
                    switch (arg1) {
                        case 3: block = 23; continue;
                        case 4: block = 24; continue;
                        case 5: block = 24; continue;
                        case 6: block = 24; continue;
                        case 7: block = 24; continue;
                        case 8: block = 24; continue;
                        case 9: block = 24; continue;
                        case 10: block = 24; continue;
                        case 11: block = 24; continue;
                    }
                case 22:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 24; continue;
                case 23:
                    o3 = "substitute";
                    ((Object[]) o2)[i1] = o3;
                case 24:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 4: block = 26; continue;
                        case 5: block = 26; continue;
                        case 6: block = 26; continue;
                        case 7: block = 26; continue;
                        case 8: block = 26; continue;
                        case 9: block = 26; continue;
                        case 10: block = 26; continue;
                        case 11: block = 26; continue;
                    }
                case 25:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 27; continue;
                case 26:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 27:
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

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).g(self, arg2);
        return arg1;
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.AbstractReceiverParameterDescriptor) self).y0();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.AbstractReceiverParameterDescriptor) self).y0();
        return o0;
    }

    /** b0()LR6/Y; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** c(LI7/q0;)LR6/Y; */
    public static Object c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.U6.AbstractReceiverParameterDescriptor.E(i0);
                case 2:
                    i0 = ((api.I7.TypeSubstitutor) arg1).k();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = ((api.R6.ValueDescriptor) self).b();
                    i0 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.U6.AbstractReceiverParameterDescriptor) self).getType();
                    o1 = api.I7.Variance.OUT_VARIANCE;
                    arg1 = ((api.I7.TypeSubstitutor) arg1).p(o0, o1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.U6.AbstractReceiverParameterDescriptor) self).getType();
                    o1 = api.I7.Variance.INVARIANT;
                    arg1 = ((api.I7.TypeSubstitutor) arg1).p(o0, o1);
                case 7:
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 9:
                    o0 = ((api.U6.AbstractReceiverParameterDescriptor) self).getType();
                    if (arg1 != o0) { block = 11; continue; }
                case 10:
                    return self;
                case 11:
                    o0 = api.U6.ReceiverParameterDescriptorImpl.$allocate();
                    o1 = ((api.R6.ValueDescriptor) self).b();
                    o2 = api.C7.TransientReceiver.$allocate();
                    ((api.C7.TransientReceiver) o2).$init(arg1);
                    arg1 = ((api.S6.AnnotatedImpl) self).getAnnotations();
                    ((api.U6.ReceiverParameterDescriptorImpl) o0).$init(o1, o2, arg1);
                    return o0;
            }
        }
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.AbstractReceiverParameterDescriptor) self).c(arg1);
        return arg1;
    }

    /** e()Ljava/util/Collection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptySet();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.U6.AbstractReceiverParameterDescriptor.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getReturnType()LI7/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.AbstractReceiverParameterDescriptor) self).getType();
        return o0;
    }

    /** getSource()LR6/b0; */
    public static Object getSource(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.SourceElement.a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.U6.AbstractReceiverParameterDescriptor.E(i1);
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
                    o0 = ((api.R6.ReceiverParameterDescriptor) self).getValue();
                    o0 = ((api.C7.ReceiverValue) o0).getType();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.U6.AbstractReceiverParameterDescriptor.E(i1);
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
                    i1 = 5;
                    api.U6.AbstractReceiverParameterDescriptor.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getVisibility()LR6/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.DescriptorVisibilities.f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 9;
                    api.U6.AbstractReceiverParameterDescriptor.E(i1);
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
                    i1 = 7;
                    api.U6.AbstractReceiverParameterDescriptor.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** y0()LR6/S; */
    public static Object y0(Object self) throws Throwable {
        return self;
    }
}
