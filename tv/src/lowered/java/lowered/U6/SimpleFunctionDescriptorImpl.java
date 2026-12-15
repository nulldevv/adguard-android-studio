package lowered.U6;

/** SimpleFunctionDescriptorImpl.java (U6.G) */
public final class SimpleFunctionDescriptorImpl {

    /** <init>(LR6/m;LR6/a0;LS6/g;Lq7/f;LR6/b$a;LR6/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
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
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 10:
                    ((api.U6.FunctionDescriptorImpl) self).$init(arg1, arg2, arg3, arg4, arg5, arg6);
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 30;
                    i1 = 29;
                    i2 = 24;
                    i3 = 23;
                    i4 = 18;
                    i5 = 13;
                    if (arg1 == i5) { block = 7; continue; }
                case 1:
                    if (arg1 == i4) { block = 7; continue; }
                case 2:
                    if (arg1 == i3) { block = 7; continue; }
                case 3:
                    if (arg1 == i2) { block = 7; continue; }
                case 4:
                    if (arg1 == i1) { block = 7; continue; }
                case 5:
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    o6 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 8; continue;
                case 7:
                    o6 = "@NotNull method %s.%s must not return null";
                case 8:
                    i7 = 2;
                    if (arg1 == i5) { block = 15; continue; }
                case 9:
                    if (arg1 == i4) { block = 15; continue; }
                case 10:
                    if (arg1 == i3) { block = 15; continue; }
                case 11:
                    if (arg1 == i2) { block = 15; continue; }
                case 12:
                    if (arg1 == i1) { block = 15; continue; }
                case 13:
                    if (arg1 == i0) { block = 15; continue; }
                case 14:
                    i8 = 3;
                    block = 16; continue;
                case 15:
                    i8 = i7;
                case 16:
                    o8 = new api.java.lang.Object[i8];
                    o9 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/SimpleFunctionDescriptorImpl";
                    i10 = 0;
                    o10 = null;
                    switch (arg1) {
                        case 1: block = 27; continue;
                        case 2: block = 26; continue;
                        case 3: block = 25; continue;
                        case 4: block = 24; continue;
                        case 5: block = 17; continue;
                        case 6: block = 27; continue;
                        case 7: block = 26; continue;
                        case 8: block = 25; continue;
                        case 9: block = 24; continue;
                        case 10: block = 23; continue;
                        case 11: block = 22; continue;
                        case 12: block = 21; continue;
                        case 13: block = 20; continue;
                        case 14: block = 19; continue;
                        case 15: block = 23; continue;
                        case 16: block = 22; continue;
                        case 17: block = 21; continue;
                        case 18: block = 20; continue;
                        case 19: block = 19; continue;
                        case 20: block = 23; continue;
                        case 21: block = 22; continue;
                        case 22: block = 21; continue;
                        case 23: block = 20; continue;
                        case 24: block = 20; continue;
                        case 25: block = 18; continue;
                        case 26: block = 25; continue;
                        case 27: block = 27; continue;
                        case 28: block = 24; continue;
                        case 29: block = 20; continue;
                        case 30: block = 20; continue;
                    }
                case 17:
                    o11 = "containingDeclaration";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 18:
                    o11 = "newOwner";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 19:
                    o11 = "contextReceiverParameters";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 20:
                    ((Object[]) o8)[i10] = o9;
                    block = 28; continue;
                case 21:
                    o11 = "visibility";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 22:
                    o11 = "unsubstitutedValueParameters";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 23:
                    o11 = "typeParameters";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 24:
                    o11 = "source";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 25:
                    o11 = "kind";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 26:
                    o11 = "name";
                    ((Object[]) o8)[i10] = o11;
                    block = 28; continue;
                case 27:
                    o11 = "annotations";
                    ((Object[]) o8)[i10] = o11;
                case 28:
                    o10 = "initialize";
                    i11 = 1;
                    if (arg1 == i5) { block = 38; continue; }
                case 29:
                    if (arg1 == i4) { block = 38; continue; }
                case 30:
                    if (arg1 == i3) { block = 38; continue; }
                case 31:
                    if (arg1 == i2) { block = 37; continue; }
                case 32:
                    if (arg1 == i1) { block = 36; continue; }
                case 33:
                    if (arg1 == i0) { block = 35; continue; }
                case 34:
                    ((Object[]) o8)[i11] = o9;
                    block = 39; continue;
                case 35:
                    o9 = "newCopyBuilder";
                    ((Object[]) o8)[i11] = o9;
                    block = 39; continue;
                case 36:
                    o9 = "copy";
                    ((Object[]) o8)[i11] = o9;
                    block = 39; continue;
                case 37:
                    o9 = "getOriginal";
                    ((Object[]) o8)[i11] = o9;
                    block = 39; continue;
                case 38:
                    ((Object[]) o8)[i11] = o10;
                case 39:
                    switch (arg1) {
                        case 5: block = 43; continue;
                        case 6: block = 43; continue;
                        case 7: block = 43; continue;
                        case 8: block = 43; continue;
                        case 9: block = 43; continue;
                        case 10: block = 42; continue;
                        case 11: block = 42; continue;
                        case 12: block = 42; continue;
                        case 13: block = 44; continue;
                        case 14: block = 42; continue;
                        case 15: block = 42; continue;
                        case 16: block = 42; continue;
                        case 17: block = 42; continue;
                        case 18: block = 44; continue;
                        case 19: block = 42; continue;
                        case 20: block = 42; continue;
                        case 21: block = 42; continue;
                        case 22: block = 42; continue;
                        case 23: block = 44; continue;
                        case 24: block = 44; continue;
                        case 25: block = 41; continue;
                        case 26: block = 41; continue;
                        case 27: block = 41; continue;
                        case 28: block = 41; continue;
                        case 29: block = 44; continue;
                        case 30: block = 44; continue;
                    }
                case 40:
                    o9 = "<init>";
                    ((Object[]) o8)[i7] = o9;
                    block = 44; continue;
                case 41:
                    o9 = "createSubstitutedCopy";
                    ((Object[]) o8)[i7] = o9;
                    block = 44; continue;
                case 42:
                    ((Object[]) o8)[i7] = o10;
                    block = 44; continue;
                case 43:
                    o9 = "create";
                    ((Object[]) o8)[i7] = o9;
                case 44:
                    o6 = api.java.lang.String.format(o6, o8);
                    if (arg1 == i5) { block = 51; continue; }
                case 45:
                    if (arg1 == i4) { block = 51; continue; }
                case 46:
                    if (arg1 == i3) { block = 51; continue; }
                case 47:
                    if (arg1 == i2) { block = 51; continue; }
                case 48:
                    if (arg1 == i1) { block = 51; continue; }
                case 49:
                    if (arg1 == i0) { block = 51; continue; }
                case 50:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o6);
                    block = 52; continue;
                case 51:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o6);
                case 52:
                    throw (Throwable) oA0;
            }
        }
    }

    /** i1(LR6/m;LS6/g;Lq7/f;LR6/b$a;LR6/b0;)LU6/G; */
    public static Object i1(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 6;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 7;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 8;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 9;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 10:
                    o0 = api.U6.SimpleFunctionDescriptorImpl.$allocate();
                    i3 = 0;
                    o3 = null;
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    ((api.U6.SimpleFunctionDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7);
                    return o0;
            }
        }
    }

    /** H0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.SimpleFunctionDescriptorImpl) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** I0(LR6/m;LR6/y;LR6/b$a;Lq7/f;LS6/g;LR6/b0;)LU6/p; */
    public static Object I0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 25;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 26;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 27;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 6:
                    if (arg6 != null) { block = 8; continue; }
                case 7:
                    i0 = 28;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 8:
                    o0 = api.U6.SimpleFunctionDescriptorImpl.$allocate();
                    o3 = arg2;
                    o3 = bridge.Runtime.cast(o3, api.R6.SimpleFunctionDescriptor.class);
                    if (arg4 == null) { block = 10; continue; }
                case 9:
                    o5 = arg4;
                    block = 11; continue;
                case 10:
                    arg4 = ((api.U6.DeclarationDescriptorImpl) self).getName();
                    block = 9; continue;
                case 11:
                    o1 = o0;
                    o2 = arg1;
                    o4 = arg5;
                    o6 = arg3;
                    o7 = arg6;
                    ((api.U6.SimpleFunctionDescriptorImpl) o1).$init(o2, o3, o4, o5, o6, o7);
                    return o0;
            }
        }
    }

    /** O0(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;)LU6/p; */
    public static Object O0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        arg1 = ((api.U6.SimpleFunctionDescriptorImpl) self).k1(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return arg1;
    }

    /** a()LR6/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.SimpleFunctionDescriptorImpl) self).j1();
        return o0;
    }

    /** a()LR6/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.SimpleFunctionDescriptorImpl) self).j1();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.SimpleFunctionDescriptorImpl) self).j1();
        return o0;
    }

    /** a()LR6/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.SimpleFunctionDescriptorImpl) self).j1();
        return o0;
    }

    /** h1(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/a0; */
    public static Object h1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.U6.FunctionDescriptorImpl) self).$parent$H0(arg1, arg2, arg3, arg4, arg5);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.SimpleFunctionDescriptor.class);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA2 = 29;
                    api.U6.SimpleFunctionDescriptorImpl.E(iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** j1()LR6/a0; */
    public static Object j1(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.FunctionDescriptorImpl) self).$parent$a();
                    o0 = bridge.Runtime.cast(o0, api.R6.SimpleFunctionDescriptor.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 24;
                    api.U6.SimpleFunctionDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** k1(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;)LU6/G; */
    public static Object k1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 15;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 16;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 6:
                    if (arg8 != null) { block = 8; continue; }
                case 7:
                    i0 = 17;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 8:
                    i9 = 0;
                    o9 = null;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o0 = ((api.U6.SimpleFunctionDescriptorImpl) o0).l1(o1, o2, o3, o4, o5, o6, o7, o8, o9);
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    i1 = 18;
                    api.U6.SimpleFunctionDescriptorImpl.E(i1);
                case 10:
                    return o0;
            }
        }
    }

    /** l1(LR6/Y;LR6/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LI7/G;LR6/E;LR6/u;Ljava/util/Map;)LU6/G; */
    public static Object l1(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, Object arg9) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 20;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 21;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 6:
                    if (arg8 != null) { block = 8; continue; }
                case 7:
                    i0 = 22;
                    api.U6.SimpleFunctionDescriptorImpl.E(i0);
                case 8:
                    ((api.U6.FunctionDescriptorImpl) self).$parent$O0(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
                    if (arg9 == null) { block = 11; continue; }
                case 9:
                    iA1 = ((api.java.util.Map) arg9).isEmpty();
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) arg1).$init(arg9);
                    ((api.U6.FunctionDescriptorImpl) self).K = arg1;
                case 11:
                    return self;
            }
        }
    }

    /** s()LR6/y$a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.FunctionDescriptorImpl) self).$parent$s();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 30;
                    api.U6.SimpleFunctionDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** t0(LR6/m;LR6/E;LR6/u;LR6/b$a;Z)LR6/b; */
    public static Object t0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.U6.SimpleFunctionDescriptorImpl) self).h1(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** y0()LR6/p; */
    public static Object y0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.SimpleFunctionDescriptorImpl) self).j1();
        return o0;
    }
}
