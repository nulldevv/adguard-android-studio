package lowered.U6;

/** TypeParameterDescriptorImpl.java (U6.K) */
public final class TypeParameterDescriptorImpl {
    /** Lkotlin/jvm/functions/Function1; */
    public Object r;
    /** Ljava/util/List; */
    public Object s;
    public boolean t;

    /** <init>(LR6/m;LS6/g;ZLI7/x0;Lq7/f;ILR6/b0;Lkotlin/jvm/functions/Function1;LR6/e0;LH7/n;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o10 = self;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 20;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 21;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 22;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 8:
                    if (arg7 != null) { block = 10; continue; }
                case 9:
                    i0 = 23;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 10:
                    if (arg9 != null) { block = 12; continue; }
                case 11:
                    i0 = 24;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 12:
                    if (arg10 != null) { block = 14; continue; }
                case 13:
                    i0 = 25;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 14:
                    o0 = self;
                    o1 = arg10;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg5;
                    o5 = arg4;
                    i6 = arg3;
                    i7 = arg6;
                    o8 = arg7;
                    o9 = arg9;
                    ((api.U6.AbstractTypeParameterDescriptor) o0).$init(o1, o2, o3, o4, o5, i6, i7, o8, o9);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 1;
                    ((api.java.util.ArrayList) o0).$init(i1);
                    ((api.U6.TypeParameterDescriptorImpl) o10).s = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.U6.TypeParameterDescriptorImpl) o10).t = i0;
                    o0 = arg8;
                    ((api.U6.TypeParameterDescriptorImpl) o10).r = o0;
                    return;
            }
        }
    }

    /** E(I)V */
    public static void E(int arg1) throws Throwable {
        Object o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA0 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 28;
                    i1 = 5;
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
                    o5 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/TypeParameterDescriptorImpl";
                    i6 = 0;
                    o6 = null;
                    switch (arg1) {
                        case 1: block = 19; continue;
                        case 2: block = 18; continue;
                        case 3: block = 17; continue;
                        case 4: block = 16; continue;
                        case 5: block = 15; continue;
                        case 6: block = 9; continue;
                        case 7: block = 19; continue;
                        case 8: block = 18; continue;
                        case 9: block = 17; continue;
                        case 10: block = 14; continue;
                        case 11: block = 16; continue;
                        case 12: block = 9; continue;
                        case 13: block = 19; continue;
                        case 14: block = 18; continue;
                        case 15: block = 17; continue;
                        case 16: block = 14; continue;
                        case 17: block = 13; continue;
                        case 18: block = 16; continue;
                        case 19: block = 9; continue;
                        case 20: block = 19; continue;
                        case 21: block = 18; continue;
                        case 22: block = 17; continue;
                        case 23: block = 14; continue;
                        case 24: block = 12; continue;
                        case 25: block = 16; continue;
                        case 26: block = 11; continue;
                        case 27: block = 10; continue;
                        case 28: block = 15; continue;
                    }
                case 9:
                    o7 = "containingDeclaration";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 10:
                    o7 = "type";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 11:
                    o7 = "bound";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 12:
                    o7 = "supertypeLoopsChecker";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 13:
                    o7 = "supertypeLoopsResolver";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 14:
                    o7 = "source";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 15:
                    ((Object[]) o4)[i6] = o5;
                    block = 20; continue;
                case 16:
                    o7 = "storageManager";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 17:
                    o7 = "name";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 18:
                    o7 = "variance";
                    ((Object[]) o4)[i6] = o7;
                    block = 20; continue;
                case 19:
                    o7 = "annotations";
                    ((Object[]) o4)[i6] = o7;
                case 20:
                    o6 = "createWithDefaultBound";
                    i7 = 1;
                    if (arg1 == i1) { block = 24; continue; }
                case 21:
                    if (arg1 == i0) { block = 23; continue; }
                case 22:
                    ((Object[]) o4)[i7] = o5;
                    block = 25; continue;
                case 23:
                    o5 = "resolveUpperBounds";
                    ((Object[]) o4)[i7] = o5;
                    block = 25; continue;
                case 24:
                    ((Object[]) o4)[i7] = o6;
                case 25:
                    switch (arg1) {
                        case 5: block = 31; continue;
                        case 6: block = 30; continue;
                        case 7: block = 30; continue;
                        case 8: block = 30; continue;
                        case 9: block = 30; continue;
                        case 10: block = 30; continue;
                        case 11: block = 30; continue;
                        case 12: block = 30; continue;
                        case 13: block = 30; continue;
                        case 14: block = 30; continue;
                        case 15: block = 30; continue;
                        case 16: block = 30; continue;
                        case 17: block = 30; continue;
                        case 18: block = 30; continue;
                        case 19: block = 29; continue;
                        case 20: block = 29; continue;
                        case 21: block = 29; continue;
                        case 22: block = 29; continue;
                        case 23: block = 29; continue;
                        case 24: block = 29; continue;
                        case 25: block = 29; continue;
                        case 26: block = 28; continue;
                        case 27: block = 27; continue;
                        case 28: block = 31; continue;
                    }
                case 26:
                    ((Object[]) o4)[i3] = o6;
                    block = 31; continue;
                case 27:
                    o5 = "reportSupertypeLoopError";
                    ((Object[]) o4)[i3] = o5;
                    block = 31; continue;
                case 28:
                    o5 = "addUpperBound";
                    ((Object[]) o4)[i3] = o5;
                    block = 31; continue;
                case 29:
                    o5 = "<init>";
                    ((Object[]) o4)[i3] = o5;
                    block = 31; continue;
                case 30:
                    o5 = "createForFurtherModification";
                    ((Object[]) o4)[i3] = o5;
                case 31:
                    o2 = api.java.lang.String.format(o2, o4);
                    if (arg1 == i1) { block = 34; continue; }
                case 32:
                    if (arg1 == i0) { block = 34; continue; }
                case 33:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o2);
                    block = 35; continue;
                case 34:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o2);
                case 35:
                    throw (Throwable) oA0;
            }
        }
    }

    /** M0(LR6/m;LS6/g;ZLI7/x0;Lq7/f;ILR6/b0;LH7/n;)LU6/K; */
    public static Object M0(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i2 = 0, i5 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 7;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 8;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 9;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 8:
                    if (arg7 != null) { block = 10; continue; }
                case 9:
                    i0 = 10;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 10:
                    if (arg8 != null) { block = 12; continue; }
                case 11:
                    i0 = 11;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 12:
                    i7 = 0;
                    o7 = null;
                    o8 = api.R6.SupertypeLoopChecker$a.a;
                    o0 = arg1;
                    o1 = arg2;
                    i2 = arg3;
                    o3 = arg4;
                    o4 = arg5;
                    i5 = arg6;
                    o6 = arg7;
                    o9 = arg8;
                    o0 = api.U6.TypeParameterDescriptorImpl.N0(o0, o1, i2, o3, o4, i5, o6, o7, o8, o9);
                    return o0;
            }
        }
    }

    /** N0(LR6/m;LS6/g;ZLI7/x0;Lq7/f;ILR6/b0;Lkotlin/jvm/functions/Function1;LR6/e0;LH7/n;)LU6/K; */
    public static Object N0(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 14;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 15;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 8:
                    if (arg7 != null) { block = 10; continue; }
                case 9:
                    i0 = 16;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 10:
                    if (arg9 != null) { block = 12; continue; }
                case 11:
                    i0 = 17;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 12:
                    if (arg10 != null) { block = 14; continue; }
                case 13:
                    i0 = 18;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 14:
                    o11 = api.U6.TypeParameterDescriptorImpl.$allocate();
                    o0 = o11;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o7 = arg7;
                    o8 = arg8;
                    o9 = arg9;
                    o10 = arg10;
                    ((api.U6.TypeParameterDescriptorImpl) o0).$init(o1, o2, i3, o4, o5, i6, o7, o8, o9, o10);
                    return o11;
            }
        }
    }

    /** O0(LR6/m;LS6/g;ZLI7/x0;Lq7/f;ILH7/n;)LR6/g0; */
    public static Object O0(Object arg1, Object arg2, int arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i0 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 8:
                    if (arg7 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 10:
                    o7 = api.R6.SourceElement.a;
                    o1 = arg1;
                    o2 = arg2;
                    i3 = arg3;
                    o4 = arg4;
                    o5 = arg5;
                    i6 = arg6;
                    o8 = arg7;
                    arg2 = api.U6.TypeParameterDescriptorImpl.M0(o1, o2, i3, o4, o5, i6, o7, o8);
                    arg1 = api.y7.DescriptorUtils.j(arg1);
                    arg1 = ((api.O6.KotlinBuiltIns) arg1).y();
                    ((api.U6.TypeParameterDescriptorImpl) arg2).J0(arg1);
                    ((api.U6.TypeParameterDescriptorImpl) arg2).S0();
                    return arg2;
            }
        }
    }

    /** H0(LI7/G;)V */
    public static void H0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 27;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 2:
                    o0 = ((api.U6.TypeParameterDescriptorImpl) self).r;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    return;
            }
        }
    }

    /** I0()Ljava/util/List; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.U6.TypeParameterDescriptorImpl) self).K0();
                    o0 = ((api.U6.TypeParameterDescriptorImpl) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 28;
                    api.U6.TypeParameterDescriptorImpl.E(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** J0(LI7/G;)V */
    public static void J0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 26;
                    api.U6.TypeParameterDescriptorImpl.E(i0);
                case 2:
                    ((api.U6.TypeParameterDescriptorImpl) self).L0();
                    ((api.U6.TypeParameterDescriptorImpl) self).P0(arg1);
                    return;
            }
        }
    }

    /** K0()V */
    public static void K0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U6.TypeParameterDescriptorImpl) self).t;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type parameter descriptor is not initialized: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.U6.TypeParameterDescriptorImpl) self).R0();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** L0()V */
    public static void L0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.U6.TypeParameterDescriptorImpl) self).t;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Type parameter descriptor is already initialized: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.U6.TypeParameterDescriptorImpl) self).R0();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** P0(LI7/G;)V */
    public static void P0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.I7.KotlinType$I.a(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.U6.TypeParameterDescriptorImpl) self).s;
                    ((api.java.util.List) o0).add(arg1);
                    return;
            }
        }
    }

    /** Q0()Z */
    public static int Q0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.U6.TypeParameterDescriptorImpl) self).t;
        return i0;
    }

    /** R0()Ljava/lang/String; */
    public static Object R0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.U6.DeclarationDescriptorImpl) self).getName();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = " declared in ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.U6.DeclarationDescriptorNonRootImpl) self).b();
        o1 = api.u7.DescriptorUtils.m(o1);
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** S0()V */
    public static void S0(Object self) throws Throwable {
        int i0 = 0;
        ((api.U6.TypeParameterDescriptorImpl) self).L0();
        i0 = 1;
        ((api.U6.TypeParameterDescriptorImpl) self).t = i0;
        return;
    }
}
