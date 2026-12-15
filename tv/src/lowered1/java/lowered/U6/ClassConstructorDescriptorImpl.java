package lowered.U6;

/** ClassConstructorDescriptorImpl.java (U6.f) */
public final class ClassConstructorDescriptorImpl {
    public boolean L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LR6/e;LR6/l;LS6/g;ZLR6/b$a;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 8:
                    o5 = api.q7.SpecialNames.i;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    o6 = arg5;
                    o7 = arg6;
                    ((api.U6.FunctionDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7);
                    ((api.U6.ClassConstructorDescriptorImpl) self).L = arg4;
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
                    i0 = 27;
                    i1 = 21;
                    if (arg1 == i1) { block = 4; continue; }
                case 1:
                    if (arg1 == i0) { block = 4; continue; }
                case 2:
                    switch (arg1) {
                        case 15: block = 4; continue;
                        case 16: block = 4; continue;
                        case 17: block = 4; continue;
                        case 18: block = 4; continue;
                        case 19: block = 4; continue;
                    }
                case 3:
                    o2 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 5; continue;
                case 4:
                    o2 = "@NotNull method %s.%s must not return null";
                case 5:
                    i3 = 2;
                    if (arg1 == i1) { block = 9; continue; }
                case 6:
                    if (arg1 == i0) { block = 9; continue; }
                case 7:
                    switch (arg1) {
                        case 15: block = 9; continue;
                        case 16: block = 9; continue;
                        case 17: block = 9; continue;
                        case 18: block = 9; continue;
                        case 19: block = 9; continue;
                    }
                case 8:
                    i4 = 3;
                    block = 10; continue;
                case 9:
                    i4 = i3;
                case 10:
                    o4 = new api.java.lang.Object[i4];
                    o5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassConstructorDescriptorImpl";
                    i6 = 0;
                    o6 = null;
                    switch (arg1) {
                        case 1: block = 21; continue;
                        case 2: block = 20; continue;
                        case 3: block = 19; continue;
                        case 4: block = 11; continue;
                        case 5: block = 21; continue;
                        case 6: block = 19; continue;
                        case 7: block = 11; continue;
                        case 8: block = 21; continue;
                        case 9: block = 19; continue;
                        case 10: block = 18; continue;
                        case 11: block = 17; continue;
                        case 12: block = 16; continue;
                        case 13: block = 18; continue;
                        case 14: block = 17; continue;
                        case 15: block = 15; continue;
                        case 16: block = 15; continue;
                        case 17: block = 15; continue;
                        case 18: block = 15; continue;
                        case 19: block = 15; continue;
                        case 20: block = 14; continue;
                        case 21: block = 15; continue;
                        case 22: block = 13; continue;
                        case 23: block = 12; continue;
                        case 24: block = 20; continue;
                        case 25: block = 21; continue;
                        case 26: block = 19; continue;
                        case 27: block = 15; continue;
                    }
                case 11:
                    o7 = "containingDeclaration";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 12:
                    o7 = "newOwner";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 13:
                    o7 = "overriddenDescriptors";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 14:
                    o7 = "originalSubstitutor";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 15:
                    ((Object[]) o4)[i6] = o5;
                    block = 22; continue;
                case 16:
                    o7 = "typeParameterDescriptors";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 17:
                    o7 = "visibility";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 18:
                    o7 = "unsubstitutedValueParameters";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 19:
                    o7 = "source";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 20:
                    o7 = "kind";
                    ((Object[]) o4)[i6] = o7;
                    block = 22; continue;
                case 21:
                    o7 = "annotations";
                    ((Object[]) o4)[i6] = o7;
                case 22:
                    i6 = 1;
                    if (arg1 == i1) { block = 31; continue; }
                case 23:
                    if (arg1 == i0) { block = 30; continue; }
                case 24:
                    switch (arg1) {
                        case 15: block = 29; continue;
                        case 16: block = 29; continue;
                        case 17: block = 28; continue;
                        case 18: block = 27; continue;
                        case 19: block = 26; continue;
                    }
                case 25:
                    ((Object[]) o4)[i6] = o5;
                    block = 32; continue;
                case 26:
                    o5 = "getOriginal";
                    ((Object[]) o4)[i6] = o5;
                    block = 32; continue;
                case 27:
                    o5 = "getConstructedClass";
                    ((Object[]) o4)[i6] = o5;
                    block = 32; continue;
                case 28:
                    o5 = "getContainingDeclaration";
                    ((Object[]) o4)[i6] = o5;
                    block = 32; continue;
                case 29:
                    o5 = "calculateContextReceiverParameters";
                    ((Object[]) o4)[i6] = o5;
                    block = 32; continue;
                case 30:
                    o5 = "copy";
                    ((Object[]) o4)[i6] = o5;
                    block = 32; continue;
                case 31:
                    o5 = "getOverriddenDescriptors";
                    ((Object[]) o4)[i6] = o5;
                case 32:
                    switch (arg1) {
                        case 4: block = 39; continue;
                        case 5: block = 39; continue;
                        case 6: block = 39; continue;
                        case 7: block = 38; continue;
                        case 8: block = 38; continue;
                        case 9: block = 38; continue;
                        case 10: block = 37; continue;
                        case 11: block = 37; continue;
                        case 12: block = 37; continue;
                        case 13: block = 37; continue;
                        case 14: block = 37; continue;
                        case 15: block = 40; continue;
                        case 16: block = 40; continue;
                        case 17: block = 40; continue;
                        case 18: block = 40; continue;
                        case 19: block = 40; continue;
                        case 20: block = 36; continue;
                        case 21: block = 40; continue;
                        case 22: block = 35; continue;
                        case 23: block = 34; continue;
                        case 24: block = 34; continue;
                        case 25: block = 34; continue;
                        case 26: block = 34; continue;
                        case 27: block = 40; continue;
                    }
                case 33:
                    o5 = "<init>";
                    ((Object[]) o4)[i3] = o5;
                    block = 40; continue;
                case 34:
                    o5 = "createSubstitutedCopy";
                    ((Object[]) o4)[i3] = o5;
                    block = 40; continue;
                case 35:
                    o5 = "setOverriddenDescriptors";
                    ((Object[]) o4)[i3] = o5;
                    block = 40; continue;
                case 36:
                    o5 = "substitute";
                    ((Object[]) o4)[i3] = o5;
                    block = 40; continue;
                case 37:
                    o5 = "initialize";
                    ((Object[]) o4)[i3] = o5;
                    block = 40; continue;
                case 38:
                    o5 = "createSynthesized";
                    ((Object[]) o4)[i3] = o5;
                    block = 40; continue;
                case 39:
                    o5 = "create";
                    ((Object[]) o4)[i3] = o5;
                case 40:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 44; continue; }
                case 41:
                    if (arg1 == i0) { block = 44; continue; }
                case 42:
                    switch (arg1) {
                        case 15: block = 44; continue;
                        case 16: block = 44; continue;
                        case 17: block = 44; continue;
                        case 18: block = 44; continue;
                        case 19: block = 44; continue;
                    }
                case 43:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 45; continue;
                case 44:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 45:
                    throw (Throwable) oA0;
            }
        }
    }

    /** k1(LR6/e;LS6/g;ZLR6/b0;)LU6/f; */
    public static Object k1(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 4;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 5;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 6;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 6:
                    o0 = api.U6.ClassConstructorDescriptorImpl.$allocate();
                    i3 = 0;
                    o3 = null;
                    o6 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    o7 = arg4;
                    ((api.U6.ClassConstructorDescriptorImpl) o1).$init(o2, o3, o4, i5, o6, o7);
                    return o0;
            }
        }
    }

    /** H0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.ClassConstructorDescriptorImpl) self).j1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I0(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        arg1 = ((api.U6.ClassConstructorDescriptorImpl) self).l1(arg1, arg2, arg3, arg4, arg5, arg6);
        return arg1;
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).i(self, arg2);
        return arg1;
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).a();
        return o0;
    }

    /** a()LR6/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).a();
        return o0;
    }

    /** a()LR6/d; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.FunctionDescriptorImpl) self).$parent$a();
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassConstructorDescriptor.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 19;
                    api.U6.ClassConstructorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** a()LR6/m; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).a();
        return o0;
    }

    /** a()LR6/y; */
    public static Object a$5(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).a();
        return o0;
    }

    /** b()LR6/i; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).m1();
        return o0;
    }

    /** b()LR6/m; */
    public static Object b$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).m1();
        return o0;
    }

    /** c(LI7/q0;)LR6/d; */
    public static Object c(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 20;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 2:
                    arg1 = ((api.U6.FunctionDescriptorImpl) self).$parent$c(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassConstructorDescriptor.class);
                    return arg1;
            }
        }
    }

    /** c(LI7/q0;)LR6/l; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.ClassConstructorDescriptorImpl) self).c(arg1);
        return arg1;
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c$3(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.ClassConstructorDescriptorImpl) self).c(arg1);
        return arg1;
    }

    /** c(LI7/q0;)LR6/y; */
    public static Object c$4(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.ClassConstructorDescriptorImpl) self).c(arg1);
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
                    i1 = 21;
                    api.U6.ClassConstructorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h1()Ljava/util/List; */
    public static Object h1(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ClassConstructorDescriptorImpl) self).m1();
                    o1 = ((api.R6.ClassDescriptor) o0).D0();
                    i1 = ((api.java.util.List) o1).isEmpty();
                    if (i1 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.R6.ClassDescriptor) o0).D0();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 15;
                    api.U6.ClassConstructorDescriptorImpl.E(i1);
                case 3:
                    return o0;
                case 4:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    i1 = 16;
                    api.U6.ClassConstructorDescriptorImpl.E(i1);
                case 6:
                    return o0;
            }
        }
    }

    /** i1()LR6/Y; */
    public static Object i1(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ClassConstructorDescriptorImpl) self).m1();
                    i1 = ((api.R6.ClassifierDescriptorWithTypeParameters) o0).J();
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.R6.ClassDescriptor) o0).b();
                    i1 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    o0 = ((api.R6.ClassDescriptor) o0).F0();
                    return o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** j1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/d; */
    public static Object j1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U6.FunctionDescriptorImpl) self).$parent$H0(arg1, arg2, arg3, arg4, arg5);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassConstructorDescriptor.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA2 = 27;
                    api.U6.ClassConstructorDescriptorImpl.E(iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** l1(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/f; */
    public static Object l1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA2 = 23;
                    api.U6.ClassConstructorDescriptorImpl.E(iA2);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    iA2 = 24;
                    api.U6.ClassConstructorDescriptorImpl.E(iA2);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    iA2 = 25;
                    api.U6.ClassConstructorDescriptorImpl.E(iA2);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    iA2 = 26;
                    api.U6.ClassConstructorDescriptorImpl.E(iA2);
                case 8:
                    o5 = api.R6.CallableMemberDescriptor$a.DECLARATION;
                    if (arg3 == o5) { block = 12; continue; }
                case 9:
                    arg2 = api.R6.CallableMemberDescriptor$a.SYNTHESIZED;
                    if (arg3 != arg2) { block = 11; continue; }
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
                    arg2 = api.U6.ClassConstructorDescriptorImpl.$allocate();
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.R6.ClassDescriptor.class);
                    i4 = ((api.U6.ClassConstructorDescriptorImpl) self).L;
                    o0 = arg2;
                    o2 = self;
                    o3 = arg5;
                    o6 = arg6;
                    ((api.U6.ClassConstructorDescriptorImpl) o0).$init(o1, o2, o3, i4, o5, o6);
                    return arg2;
            }
        }
    }

    /** m1()LR6/e; */
    public static Object m1(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.DeclarationDescriptorNonRootImpl) self).$parent$b();
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 17;
                    api.U6.ClassConstructorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** n1(Ljava/util/List;LR6/u;)LU6/f; */
    public static Object n1(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 13;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 14;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 4:
                    o0 = ((api.U6.ClassConstructorDescriptorImpl) self).m1();
                    o0 = ((api.R6.ClassDescriptor) o0).t();
                    ((api.U6.ClassConstructorDescriptorImpl) self).o1(arg1, arg2, o0);
                    return self;
            }
        }
    }

    /** o1(Ljava/util/List;LR6/u;Ljava/util/List;)LU6/f; */
    public static Object o1(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 11;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 12;
                    api.U6.ClassConstructorDescriptorImpl.E(i0);
                case 6:
                    o3 = ((api.U6.ClassConstructorDescriptorImpl) self).i1();
                    o4 = ((api.U6.ClassConstructorDescriptorImpl) self).h1();
                    i7 = 0;
                    o7 = null;
                    o8 = api.R6.Modality.FINAL;
                    i2 = 0;
                    o2 = null;
                    o1 = self;
                    o5 = arg3;
                    o6 = arg1;
                    o9 = arg2;
                    ((api.U6.FunctionDescriptorImpl) o1).$parent$O0(o2, o3, o4, o5, o6, o7, o8, o9);
                    return self;
            }
        }
    }

    /** t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b; */
    public static Object t0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.ClassConstructorDescriptorImpl) self).j1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** v0(Ljava/util/Collection;)V */
    public static void v0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 22;
                    api.U6.ClassConstructorDescriptorImpl.E(iA1);
                case 2:
                    return;
            }
        }
    }

    /** x()Z */
    public static int x(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.ClassConstructorDescriptorImpl) self).L;
        return i0;
    }

    /** y()LR6/e; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.ClassConstructorDescriptorImpl) self).m1();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 18;
                    api.U6.ClassConstructorDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.ClassConstructorDescriptorImpl) self).a();
        return o0;
    }
}
