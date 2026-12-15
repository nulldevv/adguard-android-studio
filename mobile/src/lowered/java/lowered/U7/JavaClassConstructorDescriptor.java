package lowered.U7;

/** JavaClassConstructorDescriptor.java (U7.b) */
public final class JavaClassConstructorDescriptor {
    /** Ljava/lang/Boolean; */
    public Object M;
    /** Ljava/lang/Boolean; */
    public Object N;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LJ7/e;LU7/b;LK7/g;ZLJ7/b$a;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 8:
                    ((api.M7.ClassConstructorDescriptorImpl) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
                    iA1 = 0;
                    arg1 = null;
                    ((api.U7.JavaClassConstructorDescriptor) self).M = arg1;
                    ((api.U7.JavaClassConstructorDescriptor) self).N = arg1;
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 18;
                    i1 = 11;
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
                    o5 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                    i6 = 0;
                    o6 = null;
                    switch (arg1) {
                        case 1: block = 17; continue;
                        case 2: block = 16; continue;
                        case 3: block = 15; continue;
                        case 4: block = 9; continue;
                        case 5: block = 17; continue;
                        case 6: block = 15; continue;
                        case 7: block = 14; continue;
                        case 8: block = 16; continue;
                        case 9: block = 17; continue;
                        case 10: block = 15; continue;
                        case 11: block = 13; continue;
                        case 12: block = 14; continue;
                        case 13: block = 16; continue;
                        case 14: block = 12; continue;
                        case 15: block = 17; continue;
                        case 16: block = 11; continue;
                        case 17: block = 10; continue;
                        case 18: block = 13; continue;
                    }
                case 9:
                    o7 = "containingDeclaration";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 10:
                    o7 = "enhancedReturnType";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 11:
                    o7 = "enhancedValueParameterTypes";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 12:
                    o7 = "sourceElement";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 13:
                    ((Object[]) o4)[i6] = o5;
                    block = 18; continue;
                case 14:
                    o7 = "newOwner";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 15:
                    o7 = "source";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 16:
                    o7 = "kind";
                    ((Object[]) o4)[i6] = o7;
                    block = 18; continue;
                case 17:
                    o7 = "annotations";
                    ((Object[]) o4)[i6] = o7;
                case 18:
                    o6 = "createSubstitutedCopy";
                    o7 = "enhance";
                    i8 = 1;
                    if (arg1 == i1) { block = 22; continue; }
                case 19:
                    if (arg1 == i0) { block = 21; continue; }
                case 20:
                    ((Object[]) o4)[i8] = o5;
                    block = 23; continue;
                case 21:
                    ((Object[]) o4)[i8] = o7;
                    block = 23; continue;
                case 22:
                    ((Object[]) o4)[i8] = o6;
                case 23:
                    switch (arg1) {
                        case 4: block = 28; continue;
                        case 5: block = 28; continue;
                        case 6: block = 28; continue;
                        case 7: block = 27; continue;
                        case 8: block = 27; continue;
                        case 9: block = 27; continue;
                        case 10: block = 27; continue;
                        case 11: block = 29; continue;
                        case 12: block = 26; continue;
                        case 13: block = 26; continue;
                        case 14: block = 26; continue;
                        case 15: block = 26; continue;
                        case 16: block = 25; continue;
                        case 17: block = 25; continue;
                        case 18: block = 29; continue;
                    }
                case 24:
                    o5 = "<init>";
                    ((Object[]) o4)[i3] = o5;
                    block = 29; continue;
                case 25:
                    ((Object[]) o4)[i3] = o7;
                    block = 29; continue;
                case 26:
                    o5 = "createDescriptor";
                    ((Object[]) o4)[i3] = o5;
                    block = 29; continue;
                case 27:
                    ((Object[]) o4)[i3] = o6;
                    block = 29; continue;
                case 28:
                    o5 = "createJavaConstructor";
                    ((Object[]) o4)[i3] = o5;
                case 29:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 32; continue; }
                case 30:
                    if (arg1 == i0) { block = 32; continue; }
                case 31:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 33; continue;
                case 32:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 33:
                    throw (Throwable) oA0;
            }
        }
    }

    /** q1(LJ7/e;LK7/g;ZLJ7/b0;)LU7/b; */
    public static Object q1(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 5;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 6;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 6:
                    o0 = api.U7.JavaClassConstructorDescriptor.$allocate();
                    i3 = 0;
                    o3 = null;
                    o6 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    o7 = arg4;
                    ((api.U7.JavaClassConstructorDescriptor) o1).$init(o2, o3, o4, i5, o6, o7);
                    return o0;
            }
        }
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U7.JavaClassConstructorDescriptor) self).N;
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** F(LA8/G;Ljava/util/List;LA8/G;Le7/n;)LU7/a; */
    public static Object F(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.U7.JavaClassConstructorDescriptor) self).s1(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.U7.JavaClassConstructorDescriptor) self).r1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** N0()Z */
    public static int N0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U7.JavaClassConstructorDescriptor) self).M;
        i0 = ((api.java.lang.Boolean) o0).booleanValue();
        return i0;
    }

    /** V0(Z)V */
    public static void V0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.U7.JavaClassConstructorDescriptor) self).M = oA1;
        return;
    }

    /** W0(Z)V */
    public static void W0(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Boolean.valueOf(arg1);
        ((api.U7.JavaClassConstructorDescriptor) self).N = oA1;
        return;
    }

    /** l1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/f; */
    public static Object l1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.U7.JavaClassConstructorDescriptor) self).r1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** p1(LJ7/e;LU7/b;LJ7/b$a;LJ7/b0;LK7/g;)LU7/b; */
    public static Object p1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 14;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 15;
                    api.U7.JavaClassConstructorDescriptor.G(i0);
                case 8:
                    o0 = api.U7.JavaClassConstructorDescriptor.$allocate();
                    i5 = ((api.M7.ClassConstructorDescriptorImpl) self).L;
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg5;
                    o6 = arg3;
                    o7 = arg4;
                    ((api.U7.JavaClassConstructorDescriptor) o1).$init(o2, o3, o4, i5, o6, o7);
                    return o0;
            }
        }
    }

    /** r1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LU7/b; */
    public static Object r1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA4 = 7;
                    api.U7.JavaClassConstructorDescriptor.G(iA4);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    iA4 = 8;
                    api.U7.JavaClassConstructorDescriptor.G(iA4);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    iA4 = 9;
                    api.U7.JavaClassConstructorDescriptor.G(iA4);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    iA4 = 10;
                    api.U7.JavaClassConstructorDescriptor.G(iA4);
                case 8:
                    arg4 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    if (arg3 == arg4) { block = 12; continue; }
                case 9:
                    arg4 = api.J7.CallableMemberDescriptor$a.SYNTHESIZED;
                    if (arg3 != arg4) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    arg5 = "Attempt at creating a constructor that is not a declaration: \ncopy from: ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    ((api.java.lang.StringBuilder) arg4).append$2(self);
                    arg5 = "\nnewOwner: ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg1);
                    arg1 = "\nkind: ";
                    ((api.java.lang.StringBuilder) arg4).append(arg1);
                    ((api.java.lang.StringBuilder) arg4).append$2(arg3);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 12:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.J7.ClassDescriptor.class);
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.U7.JavaClassConstructorDescriptor.class);
                    o0 = self;
                    o3 = arg3;
                    o4 = arg6;
                    o5 = arg5;
                    arg1 = ((api.U7.JavaClassConstructorDescriptor) o0).p1(o1, o2, o3, o4, o5);
                    iA2 = ((api.U7.JavaClassConstructorDescriptor) self).N0();
                    ((api.U7.JavaClassConstructorDescriptor) arg1).V0(iA2);
                    iA2 = ((api.U7.JavaClassConstructorDescriptor) self).E();
                    ((api.U7.JavaClassConstructorDescriptor) arg1).W0(iA2);
                    return arg1;
            }
        }
    }

    /** s1(LA8/G;Ljava/util/List;LA8/G;Le7/n;)LU7/b; */
    public static Object s1(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i2 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg1;
                    o1 = arg2;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i2 = 16;
                    api.U7.JavaClassConstructorDescriptor.G(i2);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i2 = 17;
                    api.U7.JavaClassConstructorDescriptor.G(i2);
                case 4:
                    o4 = ((api.M7.ClassConstructorDescriptorImpl) self).m1();
                    o6 = ((api.M7.FunctionDescriptorImpl) self).j();
                    o8 = ((api.K7.AnnotatedImpl) self).getAnnotations();
                    o9 = ((api.M7.DeclarationDescriptorNonRootImpl) self).getSource();
                    i5 = 0;
                    o5 = null;
                    i7 = 0;
                    o7 = null;
                    o3 = self;
                    o2 = ((api.U7.JavaClassConstructorDescriptor) o3).r1(o4, o5, o6, o7, o8, o9);
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    o4 = o0;
                    block = 8; continue;
                case 7:
                    o3 = api.K7.Annotations$g.a;
                    o3 = ((api.K7.Annotations$a$g$a) o3).b();
                    o0 = api.m8.DescriptorFactory.i(o2, arg1, o3);
                    block = 6; continue;
                case 8:
                    o5 = ((api.M7.FunctionDescriptorImpl) self).Z();
                    o6 = api.f7.q.m();
                    o7 = ((api.M7.FunctionDescriptorImpl) self).getTypeParameters();
                    o0 = ((api.M7.FunctionDescriptorImpl) self).i();
                    o8 = api.U7.h.a(arg2, o0, o2);
                    o10 = ((api.M7.FunctionDescriptorImpl) self).k();
                    o11 = ((api.M7.FunctionDescriptorImpl) self).getVisibility();
                    o3 = o2;
                    o9 = arg3;
                    ((api.M7.FunctionDescriptorImpl) o3).O0(o4, o5, o6, o7, o8, o9, o10, o11);
                    if (arg4 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.e7.Tuples$n) arg4).c();
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableDescriptor$a.class);
                    o1 = ((api.e7.Tuples$n) arg4).d();
                    ((api.M7.FunctionDescriptorImpl) o2).R0(o0, o1);
                case 10:
                    return o2;
            }
        }
    }
}
