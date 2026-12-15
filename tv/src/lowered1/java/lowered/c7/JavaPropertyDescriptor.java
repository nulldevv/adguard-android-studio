package lowered.c7;

/** JavaPropertyDescriptor.java (c7.f) */
public final class JavaPropertyDescriptor {
    public boolean J;
    /** Lm6/n; */
    public Object K;
    /** LI7/G; */
    public Object L;

    /** <init>(LR6/m;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b0;LR6/V;LR6/b$a;ZLm6/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, Object arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i0 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o15 = self;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 10:
                    if (arg7 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 12:
                    if (arg9 != null) { block = 14; continue; }
                case 13:
                    i0 = 6;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 14:
                    i14 = 0;
                    o14 = null;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg8;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg4;
                    i6 = arg5;
                    o7 = arg6;
                    o8 = arg9;
                    o9 = arg7;
                    i15 = i16;
                    ((api.U6.PropertyDescriptorImpl) o0).$init(o1, o2, o3, o4, o5, i6, o7, o8, o9, i10, i11, i12, i13, i14, i15);
                    i0 = 0;
                    o0 = null;
                    o1 = self;
                    ((api.c7.JavaPropertyDescriptor) o1).L = o0;
                    i0 = arg10;
                    ((api.c7.JavaPropertyDescriptor) o1).J = i0;
                    o0 = arg11;
                    ((api.c7.JavaPropertyDescriptor) o1).K = o0;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA0 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 21;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    o1 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o1 = "@NotNull method %s.%s must not return null";
                case 3:
                    i2 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 4:
                    i3 = 3;
                    block = 6; continue;
                case 5:
                    i3 = i2;
                case 6:
                    o3 = new api.java.lang.Object[i3];
                    o4 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                    i5 = 0;
                    o5 = null;
                    switch (arg1) {
                        case 1: block = 21; continue;
                        case 2: block = 20; continue;
                        case 3: block = 19; continue;
                        case 4: block = 18; continue;
                        case 5: block = 17; continue;
                        case 6: block = 16; continue;
                        case 7: block = 7; continue;
                        case 8: block = 21; continue;
                        case 9: block = 20; continue;
                        case 10: block = 19; continue;
                        case 11: block = 18; continue;
                        case 12: block = 17; continue;
                        case 13: block = 15; continue;
                        case 14: block = 14; continue;
                        case 15: block = 13; continue;
                        case 16: block = 16; continue;
                        case 17: block = 12; continue;
                        case 18: block = 17; continue;
                        case 19: block = 11; continue;
                        case 20: block = 10; continue;
                        case 21: block = 9; continue;
                        case 22: block = 8; continue;
                    }
                case 7:
                    o6 = "containingDeclaration";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 8:
                    o6 = "inType";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 9:
                    ((Object[]) o3)[i5] = o4;
                    block = 22; continue;
                case 10:
                    o6 = "enhancedReturnType";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 11:
                    o6 = "enhancedValueParameterTypes";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 12:
                    o6 = "newName";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 13:
                    o6 = "newVisibility";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 14:
                    o6 = "newModality";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 15:
                    o6 = "newOwner";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 16:
                    o6 = "kind";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 17:
                    o6 = "source";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 18:
                    o6 = "name";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 19:
                    o6 = "visibility";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 20:
                    o6 = "modality";
                    ((Object[]) o3)[i5] = o6;
                    block = 22; continue;
                case 21:
                    o6 = "annotations";
                    ((Object[]) o3)[i5] = o6;
                case 22:
                    o5 = "enhance";
                    i6 = 1;
                    if (arg1 == i0) { block = 24; continue; }
                case 23:
                    ((Object[]) o3)[i6] = o4;
                    block = 25; continue;
                case 24:
                    ((Object[]) o3)[i6] = o5;
                case 25:
                    switch (arg1) {
                        case 7: block = 30; continue;
                        case 8: block = 30; continue;
                        case 9: block = 30; continue;
                        case 10: block = 30; continue;
                        case 11: block = 30; continue;
                        case 12: block = 30; continue;
                        case 13: block = 29; continue;
                        case 14: block = 29; continue;
                        case 15: block = 29; continue;
                        case 16: block = 29; continue;
                        case 17: block = 29; continue;
                        case 18: block = 29; continue;
                        case 19: block = 28; continue;
                        case 20: block = 28; continue;
                        case 21: block = 31; continue;
                        case 22: block = 27; continue;
                    }
                case 26:
                    o4 = "<init>";
                    ((Object[]) o3)[i2] = o4;
                    block = 31; continue;
                case 27:
                    o4 = "setInType";
                    ((Object[]) o3)[i2] = o4;
                    block = 31; continue;
                case 28:
                    ((Object[]) o3)[i2] = o5;
                    block = 31; continue;
                case 29:
                    o4 = "createSubstitutedCopy";
                    ((Object[]) o3)[i2] = o4;
                    block = 31; continue;
                case 30:
                    o4 = "create";
                    ((Object[]) o3)[i2] = o4;
                case 31:
                    o1 = api.java.lang.String.format(o1, o3);
                    if (arg1 == i0) { block = 33; continue; }
                case 32:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o1);
                    block = 34; continue;
                case 33:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o1);
                case 34:
                    throw (Throwable) oA0;
            }
        }
    }

    /** c1(LR6/m;LS6/g;LR6/E;LR6/u;ZLq7/f;LR6/b0;Z)Lc7/f; */
    public static Object c1(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null;
        int i0 = 0, i5 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 7;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 8;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 9;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 10;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i0 = 11;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 10:
                    if (arg7 != null) { block = 12; continue; }
                case 11:
                    i0 = 12;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 12:
                    o12 = api.c7.JavaPropertyDescriptor.$allocate();
                    o9 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    i11 = 0;
                    o11 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = o12;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    i5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    i10 = arg8;
                    ((api.c7.JavaPropertyDescriptor) o0).$init(o1, o2, o3, o4, i5, o6, o7, o8, o9, i10, o11);
                    return o12;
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

    /** H(LI7/G;Ljava/util/List;LI7/G;Lm6/n;)Lc7/a; */
    public static Object H(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg3;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i3 = 19;
                    api.c7.JavaPropertyDescriptor.E(i3);
                case 2:
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    i3 = 20;
                    api.c7.JavaPropertyDescriptor.E(i3);
                case 4:
                    o3 = ((api.U6.PropertyDescriptorImpl) self).a();
                    if (o3 != o0) { block = 6; continue; }
                case 5:
                    i3 = 0;
                    o3 = null;
                    block = 7; continue;
                case 6:
                    o3 = ((api.U6.PropertyDescriptorImpl) self).a();
                case 7:
                    o15 = api.c7.JavaPropertyDescriptor.$allocate();
                    o6 = ((api.U6.DeclarationDescriptorNonRootImpl) self).b();
                    o7 = ((api.S6.AnnotatedImpl) self).getAnnotations();
                    o8 = ((api.U6.PropertyDescriptorImpl) self).k();
                    o9 = ((api.U6.PropertyDescriptorImpl) self).getVisibility();
                    i10 = ((api.U6.VariableDescriptorWithInitializerImpl) self).f0();
                    o11 = ((api.U6.DeclarationDescriptorImpl) self).getName();
                    o12 = ((api.U6.DeclarationDescriptorNonRootImpl) self).getSource();
                    o14 = ((api.U6.PropertyDescriptorImpl) self).j();
                    i13 = ((api.c7.JavaPropertyDescriptor) o0).J;
                    o5 = o15;
                    i16 = i13;
                    o13 = o3;
                    arg2 = o15;
                    i15 = i16;
                    o16 = arg4;
                    ((api.c7.JavaPropertyDescriptor) o5).$init(o6, o7, o8, o9, i10, o11, o12, o13, o14, i15, o16);
                    o16 = ((api.U6.PropertyDescriptorImpl) self).O0();
                    if (o16 == null) { block = 12; continue; }
                case 8:
                    o15 = api.U6.PropertyGetterDescriptorImpl.$allocate();
                    o7 = ((api.S6.AnnotatedImpl) o16).getAnnotations();
                    o8 = ((api.U6.PropertyAccessorDescriptorImpl) o16).k();
                    o9 = ((api.U6.PropertyAccessorDescriptorImpl) o16).getVisibility();
                    i10 = ((api.U6.PropertyAccessorDescriptorImpl) o16).S();
                    i11 = ((api.U6.PropertyAccessorDescriptorImpl) o16).isExternal();
                    i12 = ((api.U6.PropertyAccessorDescriptorImpl) o16).isInline();
                    o13 = ((api.U6.PropertyDescriptorImpl) self).j();
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    i14 = 0;
                    o14 = null;
                    block = 11; continue;
                case 10:
                    o5 = ((api.R6.PropertyDescriptor) o3).getGetter();
                    o14 = o5;
                case 11:
                    o17 = ((api.U6.DeclarationDescriptorNonRootImpl) o16).getSource();
                    o5 = o15;
                    o6 = arg2;
                    o4 = o15;
                    o15 = o17;
                    ((api.U6.PropertyGetterDescriptorImpl) o5).$init(o6, o7, o8, o9, i10, i11, i12, o13, o14, o15);
                    o5 = ((api.U6.PropertyAccessorDescriptorImpl) o16).a0();
                    ((api.U6.PropertyAccessorDescriptorImpl) o4).K0(o5);
                    ((api.U6.PropertyGetterDescriptorImpl) o4).N0(o2);
                    block = 13; continue;
                case 12:
                    i4 = 0;
                    o4 = null;
                case 13:
                    o16 = ((api.U6.PropertyDescriptorImpl) self).getSetter();
                    if (o16 == null) { block = 18; continue; }
                case 14:
                    o15 = api.U6.PropertySetterDescriptorImpl.$allocate();
                    o7 = ((api.S6.Annotations$a) o16).getAnnotations();
                    o8 = ((api.R6.MemberDescriptor) o16).k();
                    o9 = ((api.R6.MemberDescriptor) o16).getVisibility();
                    i10 = ((api.R6.PropertyAccessorDescriptor) o16).S();
                    i11 = ((api.R6.MemberDescriptor) o16).isExternal();
                    i12 = ((api.R6.FunctionDescriptor) o16).isInline();
                    o13 = ((api.U6.PropertyDescriptorImpl) self).j();
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    i14 = 0;
                    o14 = null;
                    block = 17; continue;
                case 16:
                    o3 = ((api.R6.PropertyDescriptor) o3).getSetter();
                    o14 = o3;
                case 17:
                    o3 = ((api.R6.DeclarationDescriptorWithSource) o16).getSource();
                    o5 = o15;
                    o6 = arg2;
                    arg4 = o15;
                    o15 = o3;
                    ((api.U6.PropertySetterDescriptorImpl) o5).$init(o6, o7, o8, o9, i10, i11, i12, o13, o14, o15);
                    o3 = ((api.U6.PropertyAccessorDescriptorImpl) arg4).a0();
                    o5 = arg4;
                    ((api.U6.PropertyAccessorDescriptorImpl) o5).K0(o3);
                    o3 = ((api.R6.CallableDescriptor) o16).i();
                    i6 = 0;
                    o6 = null;
                    o3 = ((api.java.util.List) o3).get(i6);
                    o3 = bridge.Runtime.cast(o3, api.R6.ValueParameterDescriptor.class);
                    ((api.U6.PropertySetterDescriptorImpl) o5).O0(o3);
                    o15 = o5;
                    block = 19; continue;
                case 18:
                    i15 = 0;
                    o15 = null;
                case 19:
                    o3 = ((api.U6.PropertyDescriptorImpl) self).l0();
                    o5 = ((api.U6.PropertyDescriptorImpl) self).i0();
                    o7 = arg2;
                    ((api.U6.PropertyDescriptorImpl) o7).S0(o4, o15, o3, o5);
                    i3 = ((api.U6.PropertyDescriptorImpl) self).T0();
                    ((api.U6.PropertyDescriptorImpl) o7).X0(i3);
                    o3 = ((api.U6.VariableDescriptorWithInitializerImpl) o0).o;
                    if (o3 == null) { block = 21; continue; }
                case 20:
                    o4 = ((api.U6.VariableDescriptorWithInitializerImpl) o0).n;
                    ((api.U6.VariableDescriptorWithInitializerImpl) o7).H0(o4, o3);
                case 21:
                    o3 = ((api.U6.PropertyDescriptorImpl) self).e();
                    ((api.U6.PropertyDescriptorImpl) o7).v0(o3);
                    if (o1 != null) { block = 23; continue; }
                case 22:
                    i5 = 0;
                    o5 = null;
                    block = 24; continue;
                case 23:
                    o3 = api.S6.Annotations$g.b;
                    o3 = ((api.S6.Annotations$a$g$a) o3).b();
                    o1 = api.u7.DescriptorFactory.i(o0, o1, o3);
                    o5 = o1;
                case 24:
                    o3 = ((api.U6.PropertyDescriptorImpl) self).getTypeParameters();
                    o4 = ((api.U6.PropertyDescriptorImpl) self).b0();
                    o6 = api.n6.q.m();
                    o1 = o7;
                    o2 = arg3;
                    ((api.U6.PropertyDescriptorImpl) o1).Y0(o2, o3, o4, o5, o6);
                    return o7;
            }
        }
    }

    /** M0(LR6/m;LR6/E;LR6/u;LR6/V;LR6/b$a;Lq7/f;LR6/b0;)LU6/C; */
    public static Object M0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i1 = 0, i6 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    api.c7.JavaPropertyDescriptor.E(i1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i1 = 14;
                    api.c7.JavaPropertyDescriptor.E(i1);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i1 = 15;
                    api.c7.JavaPropertyDescriptor.E(i1);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i1 = 16;
                    api.c7.JavaPropertyDescriptor.E(i1);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i1 = 17;
                    api.c7.JavaPropertyDescriptor.E(i1);
                case 10:
                    if (arg7 != null) { block = 12; continue; }
                case 11:
                    i1 = 18;
                    api.c7.JavaPropertyDescriptor.E(i1);
                case 12:
                    o13 = api.c7.JavaPropertyDescriptor.$allocate();
                    o3 = ((api.S6.AnnotatedImpl) self).getAnnotations();
                    i6 = ((api.U6.VariableDescriptorWithInitializerImpl) self).f0();
                    i11 = ((api.c7.JavaPropertyDescriptor) o0).J;
                    o12 = ((api.c7.JavaPropertyDescriptor) o0).K;
                    o1 = o13;
                    o2 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o7 = arg6;
                    o8 = arg7;
                    o9 = arg4;
                    o10 = arg5;
                    ((api.c7.JavaPropertyDescriptor) o1).$init(o2, o3, o4, o5, i6, o7, o8, o9, o10, i11, o12);
                    return o13;
            }
        }
    }

    /** W(LR6/a$a;)Ljava/lang/Object; */
    public static Object W(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.c7.JavaPropertyDescriptor) self).K;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.m6.Tuples$n) o0).c();
                    o0 = bridge.Runtime.cast(o0, api.R6.CallableDescriptor$a.class);
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.c7.JavaPropertyDescriptor) self).K;
                    arg1 = ((api.m6.Tuples$n) arg1).d();
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** W0(LI7/G;)V */
    public static void W0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 22;
                    api.c7.JavaPropertyDescriptor.E(i0);
                case 2:
                    ((api.c7.JavaPropertyDescriptor) self).L = arg1;
                    return;
            }
        }
    }

    /** isConst()Z */
    public static int isConst(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.VariableDescriptorImpl) self).getType();
                    i1 = ((api.c7.JavaPropertyDescriptor) self).J;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    i1 = api.R6.ConstUtil$j.a(o0);
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    i1 = api.i7.r.i(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    i0 = api.O6.KotlinBuiltIns.v0(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = 1;
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    return i0;
            }
        }
    }
}
