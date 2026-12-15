package lowered.U7;

/** JavaMethodDescriptor.java (U7.e) */
public final class JavaMethodDescriptor {
    /** LJ7/a$a; */
    public static Object N;
    /** LJ7/a$a; */
    public static Object O;
    /** LU7/e$c; */
    public Object L;
    public boolean M;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.U7.JavaMethodDescriptor$a.$allocate();
        ((api.U7.JavaMethodDescriptor$a) o0).$init();
        api.U7.JavaMethodDescriptor.N = o0;
        o0 = api.U7.JavaMethodDescriptor$b.$allocate();
        ((api.U7.JavaMethodDescriptor$b) o0).$init();
        api.U7.JavaMethodDescriptor.O = o0;
        return;
    }

    /** <init>(LJ7/m;LJ7/a0;LK7/g;Li8/f;LJ7/b$a;LJ7/b0;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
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
                    api.U7.JavaMethodDescriptor.G(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 10:
                    ((api.M7.SimpleFunctionDescriptorImpl) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
                    iA1 = 0;
                    arg1 = null;
                    ((api.U7.JavaMethodDescriptor) self).L = arg1;
                    ((api.U7.JavaMethodDescriptor) self).M = arg7;
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o3 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 21;
                    i1 = 18;
                    i2 = 13;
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
                    o6 = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                    i7 = 0;
                    o7 = null;
                    switch (arg1) {
                        case 1: block = 23; continue;
                        case 2: block = 22; continue;
                        case 3: block = 21; continue;
                        case 4: block = 20; continue;
                        case 5: block = 11; continue;
                        case 6: block = 23; continue;
                        case 7: block = 22; continue;
                        case 8: block = 20; continue;
                        case 9: block = 19; continue;
                        case 10: block = 18; continue;
                        case 11: block = 17; continue;
                        case 12: block = 16; continue;
                        case 13: block = 15; continue;
                        case 14: block = 14; continue;
                        case 15: block = 21; continue;
                        case 16: block = 23; continue;
                        case 17: block = 20; continue;
                        case 18: block = 15; continue;
                        case 19: block = 13; continue;
                        case 20: block = 12; continue;
                        case 21: block = 15; continue;
                    }
                case 11:
                    o8 = "containingDeclaration";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 12:
                    o8 = "enhancedReturnType";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 13:
                    o8 = "enhancedValueParameterTypes";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 14:
                    o8 = "newOwner";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 15:
                    ((Object[]) o5)[i7] = o6;
                    block = 24; continue;
                case 16:
                    o8 = "visibility";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 17:
                    o8 = "unsubstitutedValueParameters";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 18:
                    o8 = "typeParameters";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 19:
                    o8 = "contextReceiverParameters";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 20:
                    o8 = "source";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 21:
                    o8 = "kind";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 22:
                    o8 = "name";
                    ((Object[]) o5)[i7] = o8;
                    block = 24; continue;
                case 23:
                    o8 = "annotations";
                    ((Object[]) o5)[i7] = o8;
                case 24:
                    o7 = "initialize";
                    o8 = "createSubstitutedCopy";
                    o9 = "enhance";
                    i10 = 1;
                    if (arg1 == i2) { block = 30; continue; }
                case 25:
                    if (arg1 == i1) { block = 29; continue; }
                case 26:
                    if (arg1 == i0) { block = 28; continue; }
                case 27:
                    ((Object[]) o5)[i10] = o6;
                    block = 31; continue;
                case 28:
                    ((Object[]) o5)[i10] = o9;
                    block = 31; continue;
                case 29:
                    ((Object[]) o5)[i10] = o8;
                    block = 31; continue;
                case 30:
                    ((Object[]) o5)[i10] = o7;
                case 31:
                    switch (arg1) {
                        case 5: block = 36; continue;
                        case 6: block = 36; continue;
                        case 7: block = 36; continue;
                        case 8: block = 36; continue;
                        case 9: block = 35; continue;
                        case 10: block = 35; continue;
                        case 11: block = 35; continue;
                        case 12: block = 35; continue;
                        case 13: block = 37; continue;
                        case 14: block = 34; continue;
                        case 15: block = 34; continue;
                        case 16: block = 34; continue;
                        case 17: block = 34; continue;
                        case 18: block = 37; continue;
                        case 19: block = 33; continue;
                        case 20: block = 33; continue;
                        case 21: block = 37; continue;
                    }
                case 32:
                    o6 = "<init>";
                    ((Object[]) o5)[i4] = o6;
                    block = 37; continue;
                case 33:
                    ((Object[]) o5)[i4] = o9;
                    block = 37; continue;
                case 34:
                    ((Object[]) o5)[i4] = o8;
                    block = 37; continue;
                case 35:
                    ((Object[]) o5)[i4] = o7;
                    block = 37; continue;
                case 36:
                    o6 = "createJavaMethod";
                    ((Object[]) o5)[i4] = o6;
                case 37:
                    o3 = api.java.lang.String.format(o3, o5);
                    if (arg1 == i2) { block = 41; continue; }
                case 38:
                    if (arg1 == i1) { block = 41; continue; }
                case 39:
                    if (arg1 == i0) { block = 41; continue; }
                case 40:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o3);
                    block = 42; continue;
                case 41:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o3);
                case 42:
                    throw (Throwable) oA0;
            }
        }
    }

    /** m1(LJ7/m;LK7/g;Li8/f;LJ7/b0;Z)LU7/e; */
    public static Object m1(Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 6;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 7;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 8;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 8:
                    o0 = api.U7.JavaMethodDescriptor.$allocate();
                    i3 = 0;
                    o3 = null;
                    o6 = api.J7.CallableMemberDescriptor$a.DECLARATION;
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o7 = arg4;
                    i8 = arg5;
                    ((api.U7.JavaMethodDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                    return o0;
            }
        }
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U7.JavaMethodDescriptor) self).L;
        i0 = ((api.U7.JavaMethodDescriptor$c) o0).isSynthesized;
        return i0;
    }

    /** F(LA8/G;Ljava/util/List;LA8/G;Le7/n;)LU7/a; */
    public static Object F(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.U7.JavaMethodDescriptor) self).o1(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.U7.JavaMethodDescriptor) self).n1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** N0()Z */
    public static int N0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U7.JavaMethodDescriptor) self).L;
        i0 = ((api.U7.JavaMethodDescriptor$c) o0).isStable;
        return i0;
    }

    /** l1(LJ7/Y;LJ7/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;LJ7/E;LJ7/u;Ljava/util/Map;)LM7/G; */
    public static Object l1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 10;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 11;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 6:
                    if (arg8 != null) { block = 8; continue; }
                case 7:
                    i0 = 12;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 8:
                    arg1 = ((api.M7.SimpleFunctionDescriptorImpl) self).$parent$l1(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9);
                    arg2 = api.H8.p.a;
                    arg2 = ((api.H8.b) arg2).a(arg1);
                    iA2 = ((api.H8.g) arg2).a();
                    ((api.M7.FunctionDescriptorImpl) self).c1(iA2);
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    iA2 = 13;
                    api.U7.JavaMethodDescriptor.G(iA2);
                case 10:
                    return arg1;
            }
        }
    }

    /** n1(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LU7/e; */
    public static Object n1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 15;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 16;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 17;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 8:
                    o0 = api.U7.JavaMethodDescriptor.$allocate();
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.J7.SimpleFunctionDescriptor.class);
                    if (arg4 == null) { block = 10; continue; }
                case 9:
                    o5 = arg4;
                    block = 11; continue;
                case 10:
                    arg4 = ((api.M7.DeclarationDescriptorImpl) self).getName();
                    block = 9; continue;
                case 11:
                    i8 = ((api.U7.JavaMethodDescriptor) self).M;
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg5;
                    o6 = arg3;
                    o7 = arg6;
                    ((api.U7.JavaMethodDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, i8);
                    iA1 = ((api.U7.JavaMethodDescriptor) self).N0();
                    iA2 = ((api.U7.JavaMethodDescriptor) self).E();
                    ((api.U7.JavaMethodDescriptor) o0).p1(iA1, iA2);
                    return o0;
            }
        }
    }

    /** o1(LA8/G;Ljava/util/List;LA8/G;Le7/n;)LU7/e; */
    public static Object o1(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 20;
                    api.U7.JavaMethodDescriptor.G(i0);
                case 4:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).i();
                    arg2 = api.U7.h.a(arg2, o0, self);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    o0 = api.K7.Annotations$g.a;
                    o0 = ((api.K7.Annotations$a$g$a) o0).b();
                    arg1 = api.m8.DescriptorFactory.i(self, arg1, o0);
                case 7:
                    o0 = ((api.M7.SimpleFunctionDescriptorImpl) self).s();
                    arg2 = ((api.J7.FunctionDescriptor$a) o0).c(arg2);
                    arg2 = ((api.J7.FunctionDescriptor$a) arg2).s(arg3);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg2).m(arg1);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).a();
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).e();
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).build();
                    arg1 = bridge.Runtime.cast(arg1, api.U7.JavaMethodDescriptor.class);
                    if (arg4 == null) { block = 9; continue; }
                case 8:
                    arg2 = ((api.e7.Tuples$n) arg4).c();
                    arg2 = bridge.Runtime.cast(arg2, api.J7.CallableDescriptor$a.class);
                    arg3 = ((api.e7.Tuples$n) arg4).d();
                    ((api.M7.FunctionDescriptorImpl) arg1).R0(arg2, arg3);
                case 9:
                    if (arg1 != null) { block = 11; continue; }
                case 10:
                    iA2 = 21;
                    api.U7.JavaMethodDescriptor.G(iA2);
                case 11:
                    return arg1;
            }
        }
    }

    /** p1(ZZ)V */
    public static void p1(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = api.U7.JavaMethodDescriptor$c.get(arg1, arg2);
        ((api.U7.JavaMethodDescriptor) self).L = oA1;
        return;
    }
}
