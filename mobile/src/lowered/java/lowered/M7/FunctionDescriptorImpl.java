package lowered.M7;

/** FunctionDescriptorImpl.java (M7.p) */
public abstract class FunctionDescriptorImpl {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    /** Ljava/util/Collection; */
    public Object F;
    /** Lt7/a; */
    public volatile Object G;
    /** LJ7/y; */
    public Object H;
    /** LJ7/b$a; */
    public Object I;
    /** LJ7/y; */
    public Object J;
    /** Ljava/util/Map; */
    public Object K;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    /** LA8/G; */
    public Object n;
    /** Ljava/util/List; */
    public Object o;
    /** LJ7/Y; */
    public Object p;
    /** LJ7/Y; */
    public Object q;
    /** LJ7/E; */
    public Object r;
    /** LJ7/u; */
    public Object s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    /** I0(LJ7/m;LJ7/y;LJ7/b$a;Li8/f;LK7/g;LJ7/b0;)LM7/p; */
    public abstract Object I0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6);

    /** <init>(LJ7/m;LJ7/y;LK7/g;Li8/f;LJ7/b$a;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    i1 = 1;
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 4:
                    if (arg4 != null) { block = 6; continue; }
                case 5:
                    i2 = 2;
                    api.M7.FunctionDescriptorImpl.G(i2);
                case 6:
                    if (arg5 != null) { block = 8; continue; }
                case 7:
                    i2 = 3;
                    api.M7.FunctionDescriptorImpl.G(i2);
                case 8:
                    if (arg6 != null) { block = 10; continue; }
                case 9:
                    i2 = 4;
                    api.M7.FunctionDescriptorImpl.G(i2);
                case 10:
                    ((api.M7.DeclarationDescriptorNonRootImpl) self).$init(arg1, arg3, arg4, arg6);
                    arg1 = api.J7.DescriptorVisibilities.i;
                    ((api.M7.FunctionDescriptorImpl) self).s = arg1;
                    ((api.M7.FunctionDescriptorImpl) self).t = i0;
                    ((api.M7.FunctionDescriptorImpl) self).u = i0;
                    ((api.M7.FunctionDescriptorImpl) self).v = i0;
                    ((api.M7.FunctionDescriptorImpl) self).w = i0;
                    ((api.M7.FunctionDescriptorImpl) self).x = i0;
                    ((api.M7.FunctionDescriptorImpl) self).y = i0;
                    ((api.M7.FunctionDescriptorImpl) self).z = i0;
                    ((api.M7.FunctionDescriptorImpl) self).A = i0;
                    ((api.M7.FunctionDescriptorImpl) self).B = i0;
                    ((api.M7.FunctionDescriptorImpl) self).C = i0;
                    ((api.M7.FunctionDescriptorImpl) self).D = i1;
                    ((api.M7.FunctionDescriptorImpl) self).E = i0;
                    iA1 = 0;
                    arg1 = null;
                    ((api.M7.FunctionDescriptorImpl) self).F = arg1;
                    ((api.M7.FunctionDescriptorImpl) self).G = arg1;
                    ((api.M7.FunctionDescriptorImpl) self).J = arg1;
                    ((api.M7.FunctionDescriptorImpl) self).K = arg1;
                    if (arg2 != null) { block = 12; continue; }
                case 11:
                    arg2 = self;
                case 12:
                    ((api.M7.FunctionDescriptorImpl) self).H = arg2;
                    ((api.M7.FunctionDescriptorImpl) self).I = arg5;
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 9: block = 2; continue;
                        case 10: block = 1; continue;
                        case 11: block = 1; continue;
                        case 12: block = 1; continue;
                        case 13: block = 2; continue;
                        case 14: block = 2; continue;
                        case 15: block = 2; continue;
                        case 16: block = 2; continue;
                        case 17: block = 1; continue;
                        case 18: block = 2; continue;
                        case 19: block = 2; continue;
                        case 20: block = 2; continue;
                        case 21: block = 2; continue;
                        case 22: block = 1; continue;
                        case 23: block = 2; continue;
                        case 24: block = 1; continue;
                        case 25: block = 1; continue;
                        case 26: block = 2; continue;
                        case 27: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 9: block = 5; continue;
                        case 10: block = 4; continue;
                        case 11: block = 4; continue;
                        case 12: block = 4; continue;
                        case 13: block = 5; continue;
                        case 14: block = 5; continue;
                        case 15: block = 5; continue;
                        case 16: block = 5; continue;
                        case 17: block = 4; continue;
                        case 18: block = 5; continue;
                        case 19: block = 5; continue;
                        case 20: block = 5; continue;
                        case 21: block = 5; continue;
                        case 22: block = 4; continue;
                        case 23: block = 5; continue;
                        case 24: block = 4; continue;
                        case 25: block = 4; continue;
                        case 26: block = 5; continue;
                        case 27: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 22; continue;
                        case 2: block = 21; continue;
                        case 3: block = 20; continue;
                        case 4: block = 19; continue;
                        case 5: block = 18; continue;
                        case 6: block = 17; continue;
                        case 7: block = 16; continue;
                        case 8: block = 15; continue;
                        case 9: block = 14; continue;
                        case 10: block = 15; continue;
                        case 11: block = 13; continue;
                        case 12: block = 12; continue;
                        case 13: block = 14; continue;
                        case 14: block = 14; continue;
                        case 15: block = 14; continue;
                        case 16: block = 14; continue;
                        case 17: block = 11; continue;
                        case 18: block = 14; continue;
                        case 19: block = 14; continue;
                        case 20: block = 14; continue;
                        case 21: block = 14; continue;
                        case 22: block = 10; continue;
                        case 23: block = 14; continue;
                        case 24: block = 9; continue;
                        case 25: block = 8; continue;
                        case 26: block = 14; continue;
                        case 27: block = 14; continue;
                        case 28: block = 16; continue;
                        case 29: block = 9; continue;
                        case 30: block = 16; continue;
                        case 31: block = 9; continue;
                    }
                case 7:
                    o5 = "containingDeclaration";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 8:
                    o5 = "configuration";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 9:
                    o5 = "substitutor";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 10:
                    o5 = "originalSubstitutor";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 11:
                    o5 = "overriddenDescriptors";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 12:
                    o5 = "extensionReceiverParameter";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 13:
                    o5 = "unsubstitutedReturnType";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 14:
                    ((Object[]) o2)[i4] = o3;
                    block = 23; continue;
                case 15:
                    o5 = "visibility";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 16:
                    o5 = "unsubstitutedValueParameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 17:
                    o5 = "typeParameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 18:
                    o5 = "contextReceiverParameters";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 19:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 20:
                    o5 = "kind";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 21:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 23; continue;
                case 22:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                case 23:
                    o4 = "initialize";
                    o5 = "newCopyBuilder";
                    i6 = 1;
                    switch (arg1) {
                        case 9: block = 36; continue;
                        case 10: block = 24; continue;
                        case 11: block = 24; continue;
                        case 12: block = 24; continue;
                        case 13: block = 35; continue;
                        case 14: block = 34; continue;
                        case 15: block = 33; continue;
                        case 16: block = 32; continue;
                        case 17: block = 24; continue;
                        case 18: block = 31; continue;
                        case 19: block = 30; continue;
                        case 20: block = 29; continue;
                        case 21: block = 28; continue;
                        case 22: block = 24; continue;
                        case 23: block = 27; continue;
                        case 24: block = 24; continue;
                        case 25: block = 24; continue;
                        case 26: block = 26; continue;
                        case 27: block = 25; continue;
                    }
                case 24:
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 25:
                    o3 = "getSourceToUseForCopy";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 26:
                    o3 = "copy";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 27:
                    ((Object[]) o2)[i6] = o5;
                    block = 37; continue;
                case 28:
                    o3 = "getKind";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 29:
                    o3 = "getOriginal";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 30:
                    o3 = "getValueParameters";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 31:
                    o3 = "getTypeParameters";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 32:
                    o3 = "getVisibility";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 33:
                    o3 = "getModality";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 34:
                    o3 = "getOverriddenDescriptors";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 35:
                    o3 = "getContextReceiverParameters";
                    ((Object[]) o2)[i6] = o3;
                    block = 37; continue;
                case 36:
                    ((Object[]) o2)[i6] = o4;
                case 37:
                    switch (arg1) {
                        case 5: block = 47; continue;
                        case 6: block = 47; continue;
                        case 7: block = 47; continue;
                        case 8: block = 47; continue;
                        case 9: block = 48; continue;
                        case 10: block = 46; continue;
                        case 11: block = 45; continue;
                        case 12: block = 44; continue;
                        case 13: block = 48; continue;
                        case 14: block = 48; continue;
                        case 15: block = 48; continue;
                        case 16: block = 48; continue;
                        case 17: block = 43; continue;
                        case 18: block = 48; continue;
                        case 19: block = 48; continue;
                        case 20: block = 48; continue;
                        case 21: block = 48; continue;
                        case 22: block = 42; continue;
                        case 23: block = 48; continue;
                        case 24: block = 41; continue;
                        case 25: block = 40; continue;
                        case 26: block = 48; continue;
                        case 27: block = 48; continue;
                        case 28: block = 39; continue;
                        case 29: block = 39; continue;
                        case 30: block = 39; continue;
                        case 31: block = 39; continue;
                    }
                case 38:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 39:
                    o3 = "getSubstitutedValueParameters";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 40:
                    o3 = "doSubstitute";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 41:
                    ((Object[]) o2)[i1] = o5;
                    block = 48; continue;
                case 42:
                    o3 = "substitute";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 43:
                    o3 = "setOverriddenDescriptors";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 44:
                    o3 = "setExtensionReceiverParameter";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 45:
                    o3 = "setReturnType";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 46:
                    o3 = "setVisibility";
                    ((Object[]) o2)[i1] = o3;
                    block = 48; continue;
                case 47:
                    ((Object[]) o2)[i1] = o4;
                case 48:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 9: block = 50; continue;
                        case 10: block = 49; continue;
                        case 11: block = 49; continue;
                        case 12: block = 49; continue;
                        case 13: block = 50; continue;
                        case 14: block = 50; continue;
                        case 15: block = 50; continue;
                        case 16: block = 50; continue;
                        case 17: block = 49; continue;
                        case 18: block = 50; continue;
                        case 19: block = 50; continue;
                        case 20: block = 50; continue;
                        case 21: block = 50; continue;
                        case 22: block = 49; continue;
                        case 23: block = 50; continue;
                        case 24: block = 49; continue;
                        case 25: block = 49; continue;
                        case 26: block = 50; continue;
                        case 27: block = 50; continue;
                    }
                case 49:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 51; continue;
                case 50:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 51:
                    throw (Throwable) oA0;
            }
        }
    }

    /** G0(LM7/p;)LJ7/Y; */
    public static Object G0(Object arg1) throws Throwable {
        arg1 = ((api.M7.FunctionDescriptorImpl) arg1).q;
        return arg1;
    }

    /** L0(LJ7/y;Ljava/util/List;LA8/q0;)Ljava/util/List; */
    public static Object L0(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 28;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    i0 = 29;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 4:
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    arg1 = api.M7.FunctionDescriptorImpl.M0(o1, o2, o3, i4, i5, o6);
                    return arg1;
            }
        }
    }

    /** M0(LJ7/y;Ljava/util/List;LA8/q0;ZZ[Z)Ljava/util/List; */
    public static Object M0(Object arg1, Object arg2, Object arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o15 = null, o16 = null, o17 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i1 = 30;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i1 = 31;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 4:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) arg2).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.java.util.List) arg2).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 26; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.J7.ValueParameterDescriptor.class);
                    o4 = ((api.J7.ValueDescriptor) o3).getType();
                    o5 = api.A8.Variance.IN_VARIANCE;
                    o11 = ((api.A8.TypeSubstitutor) o0).p(o4, o5);
                    o4 = ((api.J7.ValueParameterDescriptor) o3).d0();
                    i6 = 0;
                    o6 = null;
                    if (o4 != null) { block = 8; continue; }
                case 7:
                    o15 = o6;
                    block = 9; continue;
                case 8:
                    o5 = ((api.A8.TypeSubstitutor) o0).p(o4, o5);
                    o15 = o5;
                case 9:
                    if (o11 != null) { block = 11; continue; }
                case 10:
                    return o6;
                case 11:
                    o5 = ((api.J7.ValueDescriptor) o3).getType();
                    if (o11 != o5) { block = 13; continue; }
                case 12:
                    if (o4 == o15) { block = 15; continue; }
                case 13:
                    if (arg6 == null) { block = 15; continue; }
                case 14:
                    i4 = 0;
                    o4 = null;
                    i5 = 1;
                    ((byte[]) arg6)[i4] = (byte) i5;
                case 15:
                    i4 = (o3 instanceof api.M7.ValueParameterDescriptorImpl$b ? 1 : 0);
                    if (i4 == 0) { block = 17; continue; }
                case 16:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.M7.ValueParameterDescriptorImpl$b.class);
                    o4 = ((api.M7.ValueParameterDescriptorImpl$b) o4).K0();
                    o5 = api.M7.FunctionDescriptorImpl$b.$allocate();
                    ((api.M7.FunctionDescriptorImpl$b) o5).$init(o4);
                    o17 = o5;
                    block = 18; continue;
                case 17:
                    o17 = o6;
                case 18:
                    if (arg4 == 0) { block = 20; continue; }
                case 19:
                    o7 = o6;
                    block = 21; continue;
                case 20:
                    o7 = o3;
                case 21:
                    i8 = ((api.J7.ValueParameterDescriptor) o3).f();
                    o9 = ((api.K7.Annotations$a) o3).getAnnotations();
                    o10 = ((api.J7.Named) o3).getName();
                    i12 = ((api.J7.ValueParameterDescriptor) o3).m0();
                    i13 = ((api.J7.ValueParameterDescriptor) o3).W();
                    i14 = ((api.J7.ValueParameterDescriptor) o3).U();
                    if (arg5 == 0) { block = 24; continue; }
                case 22:
                    o3 = ((api.J7.DeclarationDescriptorWithSource) o3).getSource();
                case 23:
                    o16 = o3;
                    block = 25; continue;
                case 24:
                    o3 = api.J7.SourceElement.a;
                    block = 23; continue;
                case 25:
                    o6 = arg1;
                    o3 = api.M7.ValueParameterDescriptorImpl.H0(o6, o7, i8, o9, o10, o11, i12, i13, i14, o15, o16, o17);
                    ((api.java.util.List) o1).add(o3);
                    block = 5; continue;
                case 26:
                    return o1;
            }
        }
    }

    /** a1(LJ7/y;)V */
    public static void a1(Object self, Object arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).J = arg1;
        return;
    }

    /** A0()LJ7/p; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).a();
        return o0;
    }

    /** C0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/b; */
    public static Object C0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        arg1 = ((api.M7.FunctionDescriptorImpl) self).H0(arg1, arg2, arg3, arg4, arg5);
        return arg1;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).E;
        return i0;
    }

    /** H0(LJ7/m;LJ7/E;LJ7/u;LJ7/b$a;Z)LJ7/y; */
    public static Object H0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).s();
                    arg1 = ((api.J7.FunctionDescriptor$a) o0).j(arg1);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).q(arg2);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).k(arg3);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).g(arg4);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).i(arg5);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).build();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA2 = 26;
                    api.M7.FunctionDescriptorImpl.G(iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).y;
        return i0;
    }

    /** J0(LM7/p$c;)LJ7/y; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i9 = 0, i11 = 0, i12 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = arg1;
                    if (o8 != null) { block = 2; continue; }
                case 1:
                    i0 = 25;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    i9 = 1;
                    o10 = new boolean[i9];
                    o0 = api.M7.FunctionDescriptorImpl$c.v(arg1);
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o0 = ((api.K7.AnnotatedImpl) self).getAnnotations();
                    o1 = api.M7.FunctionDescriptorImpl$c.v(arg1);
                    o0 = api.K7.Annotations$i.a(o0, o1);
                case 4:
                    o5 = o0;
                    block = 6; continue;
                case 5:
                    o0 = ((api.K7.AnnotatedImpl) self).getAnnotations();
                    block = 4; continue;
                case 6:
                    o1 = ((api.M7.FunctionDescriptorImpl$c) o8).b;
                    o2 = ((api.M7.FunctionDescriptorImpl$c) o8).e;
                    o3 = ((api.M7.FunctionDescriptorImpl$c) o8).f;
                    o4 = ((api.M7.FunctionDescriptorImpl$c) o8).l;
                    i0 = ((api.M7.FunctionDescriptorImpl$c) o8).o;
                    o6 = ((api.M7.FunctionDescriptorImpl) o7).K0(i0, o2);
                    o0 = self;
                    o6 = ((api.M7.FunctionDescriptorImpl) o0).I0(o1, o2, o3, o4, o5, o6);
                    o0 = api.M7.FunctionDescriptorImpl$c.w(arg1);
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).getTypeParameters();
                    block = 9; continue;
                case 8:
                    o0 = api.M7.FunctionDescriptorImpl$c.w(arg1);
                case 9:
                    i11 = 0;
                    o11 = null;
                    i1 = ((byte[]) o10)[i11];
                    i2 = ((api.java.util.List) o0).isEmpty();
                    i2 = i2 ^ i9;
                    i1 = i1 | i2;
                    ((byte[]) o10)[i11] = (byte) i1;
                    o15 = api.java.util.ArrayList.$allocate();
                    i1 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o15).$init(i1);
                    o1 = ((api.M7.FunctionDescriptorImpl$c) o8).a;
                    o14 = api.A8.DescriptorSubstitutor.c(o0, o1, o6, o15, o10);
                    i12 = 0;
                    o12 = null;
                    if (o14 != null) { block = 11; continue; }
                case 10:
                    return o12;
                case 11:
                    o13 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o13).$init();
                    o0 = ((api.M7.FunctionDescriptorImpl$c) o8).h;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    if (i0 != 0) { block = 20; continue; }
                case 12:
                    o0 = ((api.M7.FunctionDescriptorImpl$c) o8).h;
                    o0 = ((api.java.util.List) o0).iterator();
                    i1 = i11;
                case 13:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 14:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.ReceiverParameterDescriptor.class);
                    o3 = ((api.J7.ValueDescriptor) o2).getType();
                    o4 = api.A8.Variance.IN_VARIANCE;
                    o3 = ((api.A8.TypeSubstitutor) o14).p(o3, o4);
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    return o12;
                case 16:
                    o4 = ((api.J7.ReceiverParameterDescriptor) o2).getValue();
                    o4 = bridge.Runtime.cast(o4, api.u8.ImplicitReceiver.class);
                    o4 = ((api.u8.ImplicitReceiver) o4).a();
                    o5 = ((api.K7.Annotations$a) o2).getAnnotations();
                    i16 = i1 + 1;
                    o1 = api.m8.DescriptorFactory.b(o6, o3, o4, o5, i1);
                    ((api.java.util.List) o13).add(o1);
                    i1 = ((byte[]) o10)[i11];
                    o2 = ((api.J7.ValueDescriptor) o2).getType();
                    if (o3 == o2) { block = 18; continue; }
                case 17:
                    i2 = i9;
                    block = 19; continue;
                case 18:
                    i2 = i11;
                case 19:
                    i1 = i1 | i2;
                    ((byte[]) o10)[i11] = (byte) i1;
                    i1 = i16;
                    block = 13; continue;
                case 20:
                    o0 = ((api.M7.FunctionDescriptorImpl$c) o8).i;
                    if (o0 == null) { block = 27; continue; }
                case 21:
                    o0 = ((api.J7.ValueDescriptor) o0).getType();
                    o1 = api.A8.Variance.IN_VARIANCE;
                    o0 = ((api.A8.TypeSubstitutor) o14).p(o0, o1);
                    if (o0 != null) { block = 23; continue; }
                case 22:
                    return o12;
                case 23:
                    o1 = api.M7.ReceiverParameterDescriptorImpl.$allocate();
                    o2 = api.u8.ExtensionReceiver.$allocate();
                    o3 = ((api.M7.FunctionDescriptorImpl$c) o8).i;
                    o3 = ((api.J7.ReceiverParameterDescriptor) o3).getValue();
                    ((api.u8.ExtensionReceiver) o2).$init(o6, o0, o3);
                    o3 = ((api.M7.FunctionDescriptorImpl$c) o8).i;
                    o3 = ((api.K7.Annotations$a) o3).getAnnotations();
                    ((api.M7.ReceiverParameterDescriptorImpl) o1).$init(o6, o2, o3);
                    i2 = ((byte[]) o10)[i11];
                    o3 = ((api.M7.FunctionDescriptorImpl$c) o8).i;
                    o3 = ((api.J7.ValueDescriptor) o3).getType();
                    if (o0 == o3) { block = 25; continue; }
                case 24:
                    i0 = i9;
                    block = 26; continue;
                case 25:
                    i0 = i11;
                case 26:
                    i0 = i0 | i2;
                    ((byte[]) o10)[i11] = (byte) i0;
                    o16 = o1;
                    block = 28; continue;
                case 27:
                    o16 = o12;
                case 28:
                    o0 = ((api.M7.FunctionDescriptorImpl$c) o8).j;
                    if (o0 == null) { block = 35; continue; }
                case 29:
                    o0 = ((api.J7.ReceiverParameterDescriptor) o0).c(o14);
                    if (o0 != null) { block = 31; continue; }
                case 30:
                    return o12;
                case 31:
                    i1 = ((byte[]) o10)[i11];
                    o2 = ((api.M7.FunctionDescriptorImpl$c) o8).j;
                    if (o0 == o2) { block = 33; continue; }
                case 32:
                    i2 = i9;
                    block = 34; continue;
                case 33:
                    i2 = i11;
                case 34:
                    i1 = i1 | i2;
                    ((byte[]) o10)[i11] = (byte) i1;
                    o17 = o0;
                    block = 36; continue;
                case 35:
                    o17 = o12;
                case 36:
                    o1 = ((api.M7.FunctionDescriptorImpl$c) o8).g;
                    i3 = ((api.M7.FunctionDescriptorImpl$c) o8).p;
                    i4 = ((api.M7.FunctionDescriptorImpl$c) o8).o;
                    o0 = o6;
                    o2 = o14;
                    o5 = o10;
                    o0 = api.M7.FunctionDescriptorImpl.M0(o0, o1, o2, i3, i4, o5);
                    if (o0 != null) { block = 38; continue; }
                case 37:
                    return o12;
                case 38:
                    o1 = ((api.M7.FunctionDescriptorImpl$c) o8).k;
                    o2 = api.A8.Variance.OUT_VARIANCE;
                    o1 = ((api.A8.TypeSubstitutor) o14).p(o1, o2);
                    if (o1 != null) { block = 40; continue; }
                case 39:
                    return o12;
                case 40:
                    i2 = ((byte[]) o10)[i11];
                    o3 = ((api.M7.FunctionDescriptorImpl$c) o8).k;
                    if (o1 == o3) { block = 42; continue; }
                case 41:
                    i3 = i9;
                    block = 43; continue;
                case 42:
                    i3 = i11;
                case 43:
                    i2 = i2 | i3;
                    ((byte[]) o10)[i11] = (byte) i2;
                    if (i2 != 0) { block = 46; continue; }
                case 44:
                    i2 = ((api.M7.FunctionDescriptorImpl$c) o8).w;
                    if (i2 == 0) { block = 46; continue; }
                case 45:
                    return o7;
                case 46:
                    o2 = ((api.M7.FunctionDescriptorImpl$c) o8).c;
                    o3 = ((api.M7.FunctionDescriptorImpl$c) o8).d;
                    o11 = o6;
                    o12 = o16;
                    o4 = o13;
                    o13 = o17;
                    o5 = o14;
                    o14 = o4;
                    o16 = o0;
                    o17 = o1;
                    o18 = o2;
                    o19 = o3;
                    ((api.M7.FunctionDescriptorImpl) o11).O0(o12, o13, o14, o15, o16, o17, o18, o19);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).t;
                    ((api.M7.FunctionDescriptorImpl) o6).c1(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).u;
                    ((api.M7.FunctionDescriptorImpl) o6).Z0(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).v;
                    ((api.M7.FunctionDescriptorImpl) o6).U0(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).w;
                    ((api.M7.FunctionDescriptorImpl) o6).b1(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).x;
                    ((api.M7.FunctionDescriptorImpl) o6).f1(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).C;
                    ((api.M7.FunctionDescriptorImpl) o6).e1(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).y;
                    ((api.M7.FunctionDescriptorImpl) o6).T0(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).z;
                    ((api.M7.FunctionDescriptorImpl) o6).S0(i0);
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).D;
                    ((api.M7.FunctionDescriptorImpl) o6).V0(i0);
                    i0 = api.M7.FunctionDescriptorImpl$c.x(arg1);
                    ((api.M7.FunctionDescriptorImpl) o6).Y0(i0);
                    i0 = api.M7.FunctionDescriptorImpl$c.y(arg1);
                    ((api.M7.FunctionDescriptorImpl) o6).X0(i0);
                    o0 = api.M7.FunctionDescriptorImpl$c.z(arg1);
                    if (o0 == null) { block = 48; continue; }
                case 47:
                    o0 = api.M7.FunctionDescriptorImpl$c.z(arg1);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 49; continue;
                case 48:
                    i0 = ((api.M7.FunctionDescriptorImpl) o7).E;
                case 49:
                    ((api.M7.FunctionDescriptorImpl) o6).W0(i0);
                    o0 = api.M7.FunctionDescriptorImpl$c.A(arg1);
                    i0 = ((api.java.util.Map) o0).isEmpty();
                    if (i0 == 0) { block = 51; continue; }
                case 50:
                    o0 = ((api.M7.FunctionDescriptorImpl) o7).K;
                    if (o0 == null) { block = 59; continue; }
                case 51:
                    o0 = api.M7.FunctionDescriptorImpl$c.A(arg1);
                    o1 = ((api.M7.FunctionDescriptorImpl) o7).K;
                    if (o1 == null) { block = 56; continue; }
                case 52:
                    o1 = ((api.java.util.Map) o1).entrySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                case 53:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 56; continue; }
                case 54:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.util.Map$Entry.class);
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    i3 = ((api.java.util.Map) o0).containsKey(o3);
                    if (i3 != 0) { block = 53; continue; }
                case 55:
                    o3 = ((api.java.util.Map$Entry) o2).getKey();
                    o2 = ((api.java.util.Map$Entry) o2).getValue();
                    ((api.java.util.Map) o0).put(o3, o2);
                    block = 53; continue;
                case 56:
                    i1 = ((api.java.util.Map) o0).size();
                    if (i1 != i9) { block = 58; continue; }
                case 57:
                    o1 = ((api.java.util.Map) o0).keySet();
                    o1 = ((api.java.util.Set) o1).iterator();
                    o1 = ((api.java.util.Iterator) o1).next();
                    o0 = ((api.java.util.Map) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                    o0 = ((api.java.util.Iterator) o0).next();
                    o0 = api.java.util.Collections.singletonMap(o1, o0);
                    ((api.M7.FunctionDescriptorImpl) o6).K = o0;
                    block = 59; continue;
                case 58:
                    ((api.M7.FunctionDescriptorImpl) o6).K = o0;
                case 59:
                    i0 = ((api.M7.FunctionDescriptorImpl$c) o8).n;
                    if (i0 != 0) { block = 61; continue; }
                case 60:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).Y();
                    if (o0 == null) { block = 65; continue; }
                case 61:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).Y();
                    if (o0 == null) { block = 63; continue; }
                case 62:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).Y();
                    block = 64; continue;
                case 63:
                    o0 = o7;
                case 64:
                    o0 = ((api.J7.FunctionDescriptor) o0).c(o5);
                    ((api.M7.FunctionDescriptorImpl) o6).a1(o0);
                case 65:
                    i0 = ((api.M7.FunctionDescriptorImpl$c) o8).m;
                    if (i0 == 0) { block = 72; continue; }
                case 66:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).a();
                    o0 = ((api.J7.FunctionDescriptor) o0).e();
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 != 0) { block = 72; continue; }
                case 67:
                    o0 = ((api.M7.FunctionDescriptorImpl$c) o8).a;
                    i0 = ((api.A8.TypeSubstitution$o0) o0).f();
                    if (i0 == 0) { block = 71; continue; }
                case 68:
                    o0 = ((api.M7.FunctionDescriptorImpl) o7).G;
                    if (o0 == null) { block = 70; continue; }
                case 69:
                    ((api.M7.FunctionDescriptorImpl) o6).G = o0;
                    block = 72; continue;
                case 70:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).e();
                    ((api.M7.FunctionDescriptorImpl) o6).r0(o0);
                    block = 72; continue;
                case 71:
                    o0 = api.M7.FunctionDescriptorImpl$a.$allocate();
                    ((api.M7.FunctionDescriptorImpl$a) o0).$init(o7, o5);
                    ((api.M7.FunctionDescriptorImpl) o6).G = o0;
                case 72:
                    return o6;
            }
        }
    }

    /** K0(ZLJ7/y;)LJ7/b0; */
    public static Object K0(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg2 = ((api.M7.FunctionDescriptorImpl) self).a();
                case 4:
                    oA1 = ((api.J7.DeclarationDescriptorWithSource) arg2).getSource();
                    block = 6; continue;
                case 5:
                    oA1 = api.J7.SourceElement.a;
                case 6:
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    iA2 = 27;
                    api.M7.FunctionDescriptorImpl.G(iA2);
                case 8:
                    return oA1;
            }
        }
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).x;
        return i0;
    }

    /** N0()Z */
    public static int N0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).D;
        return i0;
    }

    /** O0(LJ7/Y;LJ7/Y;Ljava/util/List;Ljava/util/List;Ljava/util/List;LA8/G;LJ7/E;LJ7/u;)LM7/p; */
    public static Object O0(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    if (arg4 != null) { block = 4; continue; }
                case 3:
                    i0 = 6;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 4:
                    if (arg5 != null) { block = 6; continue; }
                case 5:
                    i0 = 7;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 6:
                    if (arg8 != null) { block = 8; continue; }
                case 7:
                    i0 = 8;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 8:
                    o0 = api.f7.q.Z0(arg4);
                    ((api.M7.FunctionDescriptorImpl) self).l = o0;
                    o0 = api.f7.q.Z0(arg5);
                    ((api.M7.FunctionDescriptorImpl) self).m = o0;
                    ((api.M7.FunctionDescriptorImpl) self).n = arg6;
                    ((api.M7.FunctionDescriptorImpl) self).r = arg7;
                    ((api.M7.FunctionDescriptorImpl) self).s = arg8;
                    ((api.M7.FunctionDescriptorImpl) self).p = arg1;
                    ((api.M7.FunctionDescriptorImpl) self).q = arg2;
                    ((api.M7.FunctionDescriptorImpl) self).o = arg3;
                    iA1 = 0;
                    arg1 = null;
                    iA2 = iA1;
                case 9:
                    iA3 = ((api.java.util.List) arg4).size();
                    arg6 = " but position is ";
                    if (iA2 >= iA3) { block = 13; continue; }
                case 10:
                    arg3 = ((api.java.util.List) arg4).get(iA2);
                    arg3 = bridge.Runtime.cast(arg3, api.J7.TypeParameterDescriptor.class);
                    iA7 = ((api.J7.TypeParameterDescriptor) arg3).f();
                    if (iA7 != iA2) { block = 12; continue; }
                case 11:
                    iA2 = iA2 + 1;
                    block = 9; continue;
                case 12:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    ((api.java.lang.StringBuilder) arg4).append$2(arg3);
                    arg5 = " index is ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    iA3 = ((api.J7.TypeParameterDescriptor) arg3).f();
                    ((api.java.lang.StringBuilder) arg4).append(iA3);
                    ((api.java.lang.StringBuilder) arg4).append(arg6);
                    ((api.java.lang.StringBuilder) arg4).append(iA2);
                    arg2 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    iA2 = ((api.java.util.List) arg5).size();
                    if (iA1 >= iA2) { block = 17; continue; }
                case 14:
                    arg2 = ((api.java.util.List) arg5).get(iA1);
                    arg2 = bridge.Runtime.cast(arg2, api.J7.ValueParameterDescriptor.class);
                    iA3 = ((api.J7.ValueParameterDescriptor) arg2).f();
                    if (iA3 != iA1) { block = 16; continue; }
                case 15:
                    iA1 = iA1 + 1;
                    block = 13; continue;
                case 16:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    arg4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg4).$init();
                    ((api.java.lang.StringBuilder) arg4).append$2(arg2);
                    arg5 = "index is ";
                    ((api.java.lang.StringBuilder) arg4).append(arg5);
                    iA2 = ((api.J7.ValueParameterDescriptor) arg2).f();
                    ((api.java.lang.StringBuilder) arg4).append(iA2);
                    ((api.java.lang.StringBuilder) arg4).append(arg6);
                    ((api.java.lang.StringBuilder) arg4).append(iA1);
                    arg1 = ((api.java.lang.StringBuilder) arg4).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 17:
                    return self;
            }
        }
    }

    /** P0(LA8/q0;)LM7/p$c; */
    public static Object P0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 24;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    o0 = api.M7.FunctionDescriptorImpl$c.$allocate();
                    o3 = ((api.A8.TypeSubstitutor) arg1).j();
                    o4 = ((api.M7.DeclarationDescriptorNonRootImpl) self).b();
                    o5 = ((api.M7.FunctionDescriptorImpl) self).k();
                    o6 = ((api.M7.FunctionDescriptorImpl) self).getVisibility();
                    o7 = ((api.M7.FunctionDescriptorImpl) self).j();
                    o8 = ((api.M7.FunctionDescriptorImpl) self).i();
                    o9 = ((api.M7.FunctionDescriptorImpl) self).j0();
                    o10 = ((api.M7.FunctionDescriptorImpl) self).e0();
                    o11 = ((api.M7.FunctionDescriptorImpl) self).getReturnType();
                    i12 = 0;
                    o12 = null;
                    o1 = o0;
                    o2 = self;
                    ((api.M7.FunctionDescriptorImpl$c) o1).$init(o2, o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
                    return o0;
            }
        }
    }

    /** Q0()V */
    public static void Q0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).G;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    ((api.M7.FunctionDescriptorImpl) self).F = o0;
                    i0 = 0;
                    o0 = null;
                    ((api.M7.FunctionDescriptorImpl) self).G = o0;
                case 2:
                    return;
            }
        }
    }

    /** R0(LJ7/a$a;Ljava/lang/Object;)V */
    public static void R0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).K;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    ((api.M7.FunctionDescriptorImpl) self).K = o0;
                case 2:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).K;
                    ((api.java.util.Map) o0).put(arg1, arg2);
                    return;
            }
        }
    }

    /** S0(Z)V */
    public static void S0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).z = arg1;
        return;
    }

    /** T0(Z)V */
    public static void T0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).y = arg1;
        return;
    }

    /** U0(Z)V */
    public static void U0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).v = arg1;
        return;
    }

    /** V0(Z)V */
    public static void V0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).D = arg1;
        return;
    }

    /** W0(Z)V */
    public static void W0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).E = arg1;
        return;
    }

    /** X0(Z)V */
    public static void X0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).B = arg1;
        return;
    }

    /** Y()LJ7/y; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).J;
        return o0;
    }

    /** Y0(Z)V */
    public static void Y0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).A = arg1;
        return;
    }

    /** Z()LJ7/Y; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).q;
        return o0;
    }

    /** Z0(Z)V */
    public static void Z0(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).u = arg1;
        return;
    }

    /** a()LJ7/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).a();
        return o0;
    }

    /** a()LJ7/b; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).a();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).a();
        return o0;
    }

    /** a()LJ7/y; */
    public static Object a$4(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).H;
                    if (o0 != self) { block = 2; continue; }
                case 1:
                    o0 = self;
                    block = 3; continue;
                case 2:
                    o0 = ((api.J7.FunctionDescriptor) o0).a();
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i1 = 20;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 5:
                    return o0;
            }
        }
    }

    /** b1(Z)V */
    public static void b1(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).w = arg1;
        return;
    }

    /** c(LA8/q0;)LJ7/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.M7.FunctionDescriptorImpl) self).c(arg1);
        return arg1;
    }

    /** c(LA8/q0;)LJ7/y; */
    public static Object c$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 22;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    i0 = ((api.A8.TypeSubstitutor) arg1).k();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    arg1 = ((api.M7.FunctionDescriptorImpl) self).P0(arg1);
                    o0 = ((api.M7.FunctionDescriptorImpl) self).a();
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) arg1).N(o0);
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) arg1).P();
                    i0 = 1;
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) arg1).J(i0);
                    arg1 = ((api.M7.FunctionDescriptorImpl$c) arg1).build();
                    return arg1;
            }
        }
    }

    /** c1(Z)V */
    public static void c1(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).t = arg1;
        return;
    }

    /** d1(LA8/G;)V */
    public static void d1(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 11;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    ((api.M7.FunctionDescriptorImpl) self).n = arg1;
                    return;
            }
        }
    }

    /** e()Ljava/util/Collection; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.M7.FunctionDescriptorImpl) self).Q0();
                    o0 = ((api.M7.FunctionDescriptorImpl) self).F;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = api.java.util.Collections.emptyList();
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i1 = 14;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 5:
                    return o0;
            }
        }
    }

    /** e0()LJ7/Y; */
    public static Object e0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).p;
        return o0;
    }

    /** e1(Z)V */
    public static void e1(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).C = arg1;
        return;
    }

    /** f1(Z)V */
    public static void f1(Object self, int arg1) throws Throwable {
        ((api.M7.FunctionDescriptorImpl) self).x = arg1;
        return;
    }

    /** g1(LJ7/u;)V */
    public static void g1(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    ((api.M7.FunctionDescriptorImpl) self).s = arg1;
                    return;
            }
        }
    }

    /** getReturnType()LA8/G; */
    public static Object getReturnType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.FunctionDescriptorImpl) self).n;
        return o0;
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).l;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "typeParameters == null for ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(self);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
            }
        }
    }

    /** getVisibility()LJ7/u; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 16;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 19;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).v;
        return i0;
    }

    /** isInfix()Z */
    public static int isInfix(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M7.FunctionDescriptorImpl) self).u;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).a();
                    o0 = ((api.J7.FunctionDescriptor) o0).e();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.FunctionDescriptor.class);
                    i2 = ((api.J7.FunctionDescriptor) o2).isInfix();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).w;
        return i0;
    }

    /** isOperator()Z */
    public static int isOperator(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.M7.FunctionDescriptorImpl) self).t;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).a();
                    o0 = ((api.J7.FunctionDescriptor) o0).e();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.J7.FunctionDescriptor.class);
                    i2 = ((api.J7.FunctionDescriptor) o2).isOperator();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    return i1;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isSuspend()Z */
    public static int isSuspend(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).C;
        return i0;
    }

    /** j()LJ7/b$a; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).I;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 21;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** j0()Ljava/util/List; */
    public static Object j0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).o;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 13;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** k()LJ7/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).r;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 15;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J7.DeclarationDescriptorVisitor) arg1).l(self, arg2);
        return arg1;
    }

    /** q0()Z */
    public static int q0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).A;
        return i0;
    }

    /** r0(Ljava/util/Collection;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 17;
                    api.M7.FunctionDescriptorImpl.G(i0);
                case 2:
                    ((api.M7.FunctionDescriptorImpl) self).F = arg1;
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.J7.FunctionDescriptor.class);
                    i0 = ((api.J7.FunctionDescriptor) o0).w0();
                    if (i0 == 0) { block = 3; continue; }
                case 5:
                    iA1 = 1;
                    ((api.M7.FunctionDescriptorImpl) self).B = iA1;
                case 6:
                    return;
            }
        }
    }

    /** s()LJ7/y$a; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.A8.TypeSubstitutor.b;
                    o0 = ((api.M7.FunctionDescriptorImpl) self).P0(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 23;
                    api.M7.FunctionDescriptorImpl.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** v(LJ7/a$a;)Ljava/lang/Object; */
    public static Object v(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.FunctionDescriptorImpl) self).K;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    return arg1;
            }
        }
    }

    /** w0()Z */
    public static int w0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).B;
        return i0;
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.FunctionDescriptorImpl) self).z;
        return i0;
    }
}
