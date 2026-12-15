package lowered.u7;

/** DescriptorFactory.java (u7.e) */
public final class DescriptorFactory {

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 25;
                    i1 = 23;
                    i2 = 12;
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
                    o6 = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorFactory";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 21; continue;
                        case 2: block = 20; continue;
                        case 3: block = 11; continue;
                        case 4: block = 21; continue;
                        case 5: block = 20; continue;
                        case 6: block = 19; continue;
                        case 7: block = 11; continue;
                        case 8: block = 21; continue;
                        case 9: block = 20; continue;
                        case 10: block = 18; continue;
                        case 11: block = 19; continue;
                        case 12: block = 17; continue;
                        case 13: block = 11; continue;
                        case 14: block = 21; continue;
                        case 15: block = 11; continue;
                        case 16: block = 21; continue;
                        case 17: block = 11; continue;
                        case 18: block = 21; continue;
                        case 19: block = 19; continue;
                        case 20: block = 16; continue;
                        case 21: block = 15; continue;
                        case 22: block = 14; continue;
                        case 23: block = 17; continue;
                        case 24: block = 14; continue;
                        case 25: block = 17; continue;
                        case 26: block = 14; continue;
                        case 27: block = 13; continue;
                        case 28: block = 13; continue;
                        case 29: block = 13; continue;
                        case 30: block = 12; continue;
                        case 31: block = 21; continue;
                        case 32: block = 12; continue;
                        case 33: block = 21; continue;
                        case 34: block = 12; continue;
                        case 35: block = 21; continue;
                    }
                case 11:
                    o8 = "propertyDescriptor";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 12:
                    o8 = "owner";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 13:
                    o8 = "descriptor";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 14:
                    o8 = "enumClass";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 15:
                    o8 = "source";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 16:
                    o8 = "containingClass";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 17:
                    ((Object[]) o5)[i7] = o6;
                    block = 22; continue;
                case 18:
                    o8 = "visibility";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 19:
                    o8 = "sourceElement";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 20:
                    o8 = "parameterAnnotations";
                    ((Object[]) o5)[i7] = o8;
                    block = 22; continue;
                case 21:
                    o8 = "annotations";
                    ((Object[]) o5)[i7] = o8;
                case 22:
                    o7 = "createSetter";
                    o8 = "createEnumValuesMethod";
                    o9 = "createEnumValueOfMethod";
                    i10 = 1;
                    if (arg1 == i2) { block = 28; continue; }
                case 23:
                    if (arg1 == i1) { block = 27; continue; }
                case 24:
                    if (arg1 == i0) { block = 26; continue; }
                case 25:
                    ((Object[]) o5)[i10] = o6;
                    block = 29; continue;
                case 26:
                    ((Object[]) o5)[i10] = o9;
                    block = 29; continue;
                case 27:
                    ((Object[]) o5)[i10] = o8;
                    block = 29; continue;
                case 28:
                    ((Object[]) o5)[i10] = o7;
                case 29:
                    switch (arg1) {
                        case 3: block = 43; continue;
                        case 4: block = 43; continue;
                        case 5: block = 43; continue;
                        case 6: block = 43; continue;
                        case 7: block = 43; continue;
                        case 8: block = 43; continue;
                        case 9: block = 43; continue;
                        case 10: block = 43; continue;
                        case 11: block = 43; continue;
                        case 12: block = 44; continue;
                        case 13: block = 42; continue;
                        case 14: block = 42; continue;
                        case 15: block = 41; continue;
                        case 16: block = 41; continue;
                        case 17: block = 41; continue;
                        case 18: block = 41; continue;
                        case 19: block = 41; continue;
                        case 20: block = 40; continue;
                        case 21: block = 40; continue;
                        case 22: block = 39; continue;
                        case 23: block = 44; continue;
                        case 24: block = 38; continue;
                        case 25: block = 44; continue;
                        case 26: block = 37; continue;
                        case 27: block = 36; continue;
                        case 28: block = 35; continue;
                        case 29: block = 34; continue;
                        case 30: block = 33; continue;
                        case 31: block = 33; continue;
                        case 32: block = 32; continue;
                        case 33: block = 32; continue;
                        case 34: block = 31; continue;
                        case 35: block = 31; continue;
                    }
                case 30:
                    o6 = "createDefaultSetter";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 31:
                    o6 = "createContextReceiverParameterForClass";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 32:
                    o6 = "createContextReceiverParameterForCallable";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 33:
                    o6 = "createExtensionReceiverParameterForCallable";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 34:
                    o6 = "isEnumSpecialMethod";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 35:
                    o6 = "isEnumValueOfMethod";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 36:
                    o6 = "isEnumValuesMethod";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 37:
                    o6 = "createEnumEntriesProperty";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 38:
                    ((Object[]) o5)[i4] = o9;
                    block = 44; continue;
                case 39:
                    ((Object[]) o5)[i4] = o8;
                    block = 44; continue;
                case 40:
                    o6 = "createPrimaryConstructorForObject";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 41:
                    o6 = "createGetter";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 42:
                    o6 = "createDefaultGetter";
                    ((Object[]) o5)[i4] = o6;
                    block = 44; continue;
                case 43:
                    ((Object[]) o5)[i4] = o7;
                case 44:
                    o3 = api.java.lang.String.format(o3, o5);
                    if (arg1 == i2) { block = 48; continue; }
                case 45:
                    if (arg1 == i1) { block = 48; continue; }
                case 46:
                    if (arg1 == i0) { block = 48; continue; }
                case 47:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o3);
                    block = 49; continue;
                case 48:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o3);
                case 49:
                    throw (Throwable) oA0;
            }
        }
    }

    /** b(LR6/a;LI7/G;Lq7/f;LS6/g;I)LR6/Y; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 32;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 33;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = api.U6.ReceiverParameterDescriptorImpl.$allocate();
                    o2 = api.C7.ContextReceiver.$allocate();
                    ((api.C7.ContextReceiver) o2).$init(arg1, arg2, arg3, o0);
                    arg2 = api.q7.NameUtils.a(arg5);
                    ((api.U6.ReceiverParameterDescriptorImpl) o1).$init(arg1, o2, arg4, arg2);
                    o0 = o1;
                case 7:
                    return o0;
            }
        }
    }

    /** c(LR6/e;LI7/G;Lq7/f;LS6/g;I)LR6/Y; */
    public static Object c(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 34;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 35;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = api.U6.ReceiverParameterDescriptorImpl.$allocate();
                    o2 = api.C7.ContextClassReceiver.$allocate();
                    ((api.C7.ContextClassReceiver) o2).$init(arg1, arg2, arg3, o0);
                    arg2 = api.q7.NameUtils.a(arg5);
                    ((api.U6.ReceiverParameterDescriptorImpl) o1).$init(arg1, o2, arg4, arg2);
                    o0 = o1;
                case 7:
                    return o0;
            }
        }
    }

    /** d(LR6/V;LS6/g;)LU6/D; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 13;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 14;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.u7.DescriptorFactory.j(arg1, arg2, i0, i1, i1);
                    return arg1;
            }
        }
    }

    /** e(LR6/V;LS6/g;LS6/g;)LU6/E; */
    public static Object e(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.u7.DescriptorFactory.a(i0);
                case 6:
                    o7 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    arg1 = api.u7.DescriptorFactory.n(o1, o2, o3, i4, i5, i6, o7);
                    return arg1;
            }
        }
    }

    /** f(LR6/e;)LR6/V; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null;
        int i0 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i15 = 0, i23 = 0, i24 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 26;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    o0 = api.u7.DescriptorUtils.g(arg1);
                    o1 = api.u7.StdlibClassFinder$s.a(o0);
                    o14 = ((api.u7.StdlibClassFinder$r) o1).a(o0);
                    i15 = 0;
                    o15 = null;
                    if (o14 != null) { block = 4; continue; }
                case 3:
                    return o15;
                case 4:
                    o16 = api.S6.Annotations$g.b;
                    o1 = ((api.S6.Annotations$a$g$a) o16).b();
                    o17 = api.R6.Modality.FINAL;
                    o18 = api.R6.DescriptorVisibilities.e;
                    o5 = api.O6.StandardNames.e;
                    o19 = api.R6.CallableMemberDescriptor$a.SYNTHESIZED;
                    o7 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i4 = 0;
                    o4 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    o0 = arg1;
                    o2 = o17;
                    o3 = o18;
                    o6 = o19;
                    o0 = api.U6.PropertyDescriptorImpl.L0(o0, o1, o2, o3, i4, o5, o6, o7, i8, i9, i10, i11, i12, i13);
                    o1 = api.U6.PropertyGetterDescriptorImpl.$allocate();
                    o4 = ((api.S6.Annotations$a$g$a) o16).b();
                    i11 = 0;
                    o11 = null;
                    o12 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    i7 = 0;
                    o7 = null;
                    o2 = o1;
                    o3 = o0;
                    o5 = o17;
                    o6 = o18;
                    o10 = o19;
                    ((api.U6.PropertyGetterDescriptorImpl) o2).$init(o3, o4, o5, o6, i7, i8, i9, o10, o11, o12);
                    ((api.U6.PropertyDescriptorImpl) o0).R0(o1, o15);
                    o2 = api.I7.TypeAttributes$d0.i;
                    o2 = ((api.I7.TypeAttributes$a) o2).i();
                    o3 = ((api.R6.ClassifierDescriptor) o14).h();
                    o4 = api.I7.TypeProjectionImpl.$allocate();
                    o5 = ((api.R6.ClassDescriptor) arg1).r();
                    ((api.I7.TypeProjectionImpl) o4).$init(o5);
                    o4 = api.java.util.Collections.singletonList(o4);
                    i5 = 0;
                    o5 = null;
                    o21 = api.I7.KotlinTypeFactory$H.h(o2, o3, o4, i5);
                    o22 = api.java.util.Collections.emptyList();
                    i24 = 0;
                    o24 = null;
                    o25 = api.java.util.Collections.emptyList();
                    i23 = 0;
                    o23 = null;
                    o20 = o0;
                    ((api.U6.PropertyDescriptorImpl) o20).Y0(o21, o22, o23, o24, o25);
                    o2 = ((api.U6.PropertyDescriptorImpl) o0).getReturnType();
                    ((api.U6.PropertyGetterDescriptorImpl) o1).N0(o2);
                    return o0;
            }
        }
    }

    /** g(LR6/e;)LR6/a0; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0, i7 = 0, i8 = 0, i9 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 24;
                    api.u7.DescriptorFactory.a(i1);
                case 2:
                    o1 = api.S6.Annotations$g.b;
                    o2 = ((api.S6.Annotations$a$g$a) o1).b();
                    o3 = api.O6.StandardNames.f;
                    o4 = api.R6.CallableMemberDescriptor$a.SYNTHESIZED;
                    o5 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    o2 = api.U6.SimpleFunctionDescriptorImpl.i1(o0, o2, o3, o4, o5);
                    o3 = api.U6.ValueParameterDescriptorImpl.$allocate();
                    o10 = ((api.S6.Annotations$a$g$a) o1).b();
                    o1 = "value";
                    o11 = api.q7.Name.j(o1);
                    o1 = api.y7.DescriptorUtils.j(arg1);
                    o12 = ((api.O6.KotlinBuiltIns) o1).W();
                    i16 = 0;
                    o16 = null;
                    o17 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    i15 = 0;
                    o15 = null;
                    o6 = o3;
                    o7 = o2;
                    ((api.U6.ValueParameterDescriptorImpl) o6).$init(o7, o8, i9, o10, o11, o12, i13, i14, i15, o16, o17);
                    o9 = api.java.util.Collections.emptyList();
                    o10 = api.java.util.Collections.emptyList();
                    o11 = api.java.util.Collections.singletonList(o3);
                    o12 = ((api.R6.ClassDescriptor) arg1).r();
                    o13 = api.R6.Modality.FINAL;
                    o14 = api.R6.DescriptorVisibilities.e;
                    i7 = 0;
                    o7 = null;
                    o6 = o2;
                    o0 = ((api.U6.SimpleFunctionDescriptorImpl) o6).k1(o7, o8, o9, o10, o11, o12, o13, o14);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i1 = 25;
                    api.u7.DescriptorFactory.a(i1);
                case 4:
                    return o0;
            }
        }
    }

    /** h(LR6/e;)LR6/a0; */
    public static Object h(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 22;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    o0 = api.S6.Annotations$g.b;
                    o0 = ((api.S6.Annotations$a$g$a) o0).b();
                    o1 = api.O6.StandardNames.d;
                    o2 = api.R6.CallableMemberDescriptor$a.SYNTHESIZED;
                    o3 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    o4 = api.U6.SimpleFunctionDescriptorImpl.i1(arg1, o0, o1, o2, o3);
                    o7 = api.java.util.Collections.emptyList();
                    o8 = api.java.util.Collections.emptyList();
                    o9 = api.java.util.Collections.emptyList();
                    o0 = api.y7.DescriptorUtils.j(arg1);
                    o1 = api.I7.Variance.INVARIANT;
                    arg1 = ((api.R6.ClassDescriptor) arg1).r();
                    o10 = ((api.O6.KotlinBuiltIns) o0).l(o1, arg1);
                    o11 = api.R6.Modality.FINAL;
                    o12 = api.R6.DescriptorVisibilities.e;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg1 = ((api.U6.SimpleFunctionDescriptorImpl) o4).k1(o5, o6, o7, o8, o9, o10, o11, o12);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 23;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** i(LR6/a;LI7/G;LS6/g;)LR6/Y; */
    public static Object i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 30;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 31;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    i0 = 0;
                    o0 = null;
                    if (arg2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = api.U6.ReceiverParameterDescriptorImpl.$allocate();
                    o2 = api.C7.ExtensionReceiver.$allocate();
                    ((api.C7.ExtensionReceiver) o2).$init(arg1, arg2, o0);
                    ((api.U6.ReceiverParameterDescriptorImpl) o1).$init(arg1, o2, arg3);
                    o0 = o1;
                case 7:
                    return o0;
            }
        }
    }

    /** j(LR6/V;LS6/g;ZZZ)LU6/D; */
    public static Object j(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o6 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 16;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    o6 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    arg1 = api.u7.DescriptorFactory.k(o1, o2, i3, i4, i5, o6);
                    return arg1;
            }
        }
    }

    /** k(LR6/V;LS6/g;ZZZLR6/b0;)LU6/D; */
    public static Object k(Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 18;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    if (arg6 != null) { block = 6; continue; }
                case 5:
                    i0 = 19;
                    api.u7.DescriptorFactory.a(i0);
                case 6:
                    o11 = api.U6.PropertyGetterDescriptorImpl.$allocate();
                    o3 = ((api.R6.MemberDescriptor) arg1).k();
                    o4 = ((api.R6.MemberDescriptor) arg1).getVisibility();
                    o8 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    i9 = 0;
                    o9 = null;
                    o0 = o11;
                    o1 = arg1;
                    o2 = arg2;
                    i5 = arg3;
                    i6 = arg4;
                    i7 = arg5;
                    o10 = arg6;
                    ((api.U6.PropertyGetterDescriptorImpl) o0).$init(o1, o2, o3, o4, i5, i6, i7, o8, o9, o10);
                    return o11;
            }
        }
    }

    /** l(LR6/e;LR6/b0;)LU6/f; */
    public static Object l(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 20;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 21;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    o0 = api.u7.DescriptorFactory$a.$allocate();
                    i1 = 0;
                    o1 = null;
                    ((api.u7.DescriptorFactory$a) o0).$init(arg1, arg2, i1);
                    return o0;
            }
        }
    }

    /** m(LR6/V;LS6/g;LS6/g;ZZZLR6/u;LR6/b0;)LU6/E; */
    public static Object m(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i1 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.u7.DescriptorFactory.a(i1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i1 = 8;
                    api.u7.DescriptorFactory.a(i1);
                case 4:
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i1 = 9;
                    api.u7.DescriptorFactory.a(i1);
                case 6:
                    if (arg7 != null) { block = 8; continue; }
                case 7:
                    i1 = 10;
                    api.u7.DescriptorFactory.a(i1);
                case 8:
                    if (arg8 != null) { block = 10; continue; }
                case 9:
                    i1 = 11;
                    api.u7.DescriptorFactory.a(i1);
                case 10:
                    o12 = api.U6.PropertySetterDescriptorImpl.$allocate();
                    o4 = ((api.R6.MemberDescriptor) arg1).k();
                    o9 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    i10 = 0;
                    o10 = null;
                    o1 = o12;
                    o2 = arg1;
                    o3 = arg2;
                    o5 = arg7;
                    i6 = arg4;
                    i7 = arg5;
                    i8 = arg6;
                    o11 = arg8;
                    ((api.U6.PropertySetterDescriptorImpl) o1).$init(o2, o3, o4, o5, i6, i7, i8, o9, o10, o11);
                    o1 = ((api.R6.ValueDescriptor) arg1).getType();
                    o0 = api.U6.PropertySetterDescriptorImpl.M0(o12, o1, arg3);
                    ((api.U6.PropertySetterDescriptorImpl) o12).O0(o0);
                    return o12;
            }
        }
    }

    /** n(LR6/V;LS6/g;LS6/g;ZZZLR6/b0;)LU6/E; */
    public static Object n(Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o7 = null, o8 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 4;
                    api.u7.DescriptorFactory.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 5;
                    api.u7.DescriptorFactory.a(i0);
                case 6:
                    if (arg7 != null) { block = 8; continue; }
                case 7:
                    i0 = 6;
                    api.u7.DescriptorFactory.a(i0);
                case 8:
                    o7 = ((api.R6.MemberDescriptor) arg1).getVisibility();
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    i4 = arg4;
                    i5 = arg5;
                    i6 = arg6;
                    o8 = arg7;
                    arg1 = api.u7.DescriptorFactory.m(o1, o2, o3, i4, i5, i6, o7, o8);
                    return arg1;
            }
        }
    }

    /** o(LR6/y;)Z */
    public static int o(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 29;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    o0 = ((api.R6.CallableMemberDescriptor) arg1).j();
                    o1 = api.R6.CallableMemberDescriptor$a.SYNTHESIZED;
                    if (o0 != o1) { block = 5; continue; }
                case 3:
                    arg1 = ((api.R6.FunctionDescriptor) arg1).b();
                    iA0 = api.u7.DescriptorUtils.A(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** p(LR6/y;)Z */
    public static int p(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 28;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    o0 = ((api.R6.Named) arg1).getName();
                    o1 = api.O6.StandardNames.f;
                    i0 = ((api.q7.Name) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = api.u7.DescriptorFactory.o(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** q(LR6/y;)Z */
    public static int q(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 27;
                    api.u7.DescriptorFactory.a(i0);
                case 2:
                    o0 = ((api.R6.Named) arg1).getName();
                    o1 = api.O6.StandardNames.d;
                    i0 = ((api.q7.Name) o0).$equals(o1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = api.u7.DescriptorFactory.o(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }
}
