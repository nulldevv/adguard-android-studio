package lowered.U6;

/** LazySubstitutingClassDescriptor.java (U6.s) */
public final class LazySubstitutingClassDescriptor {
    /** LU6/t; */
    public Object i;
    /** LI7/q0; */
    public Object j;
    /** LI7/q0; */
    public Object k;
    /** Ljava/util/List; */
    public Object l;
    /** Ljava/util/List; */
    public Object m;
    /** LI7/h0; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(LU6/t;LI7/q0;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.U6.ModuleAwareClassDescriptor$t) self).$init();
        ((api.U6.LazySubstitutingClassDescriptor) self).i = arg1;
        ((api.U6.LazySubstitutingClassDescriptor) self).j = arg2;
        return;
    }

    /** G0(LU6/s;LI7/O;)LI7/O; */
    public static Object G0(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.U6.LazySubstitutingClassDescriptor) arg1).J0(arg2);
        return arg1;
    }

    /** y0(I)V */
    public static void y0(int arg1) throws Throwable {
        Object o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i11 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 23;
                    i1 = 13;
                    i2 = 10;
                    i3 = 8;
                    i4 = 6;
                    i5 = 5;
                    i6 = 3;
                    i7 = 2;
                    if (arg1 == i7) { block = 9; continue; }
                case 1:
                    if (arg1 == i6) { block = 9; continue; }
                case 2:
                    if (arg1 == i5) { block = 9; continue; }
                case 3:
                    if (arg1 == i4) { block = 9; continue; }
                case 4:
                    if (arg1 == i3) { block = 9; continue; }
                case 5:
                    if (arg1 == i2) { block = 9; continue; }
                case 6:
                    if (arg1 == i1) { block = 9; continue; }
                case 7:
                    if (arg1 == i0) { block = 9; continue; }
                case 8:
                    o8 = "@NotNull method %s.%s must not return null";
                    block = 10; continue;
                case 9:
                    o8 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                case 10:
                    if (arg1 == i7) { block = 19; continue; }
                case 11:
                    if (arg1 == i6) { block = 19; continue; }
                case 12:
                    if (arg1 == i5) { block = 19; continue; }
                case 13:
                    if (arg1 == i4) { block = 19; continue; }
                case 14:
                    if (arg1 == i3) { block = 19; continue; }
                case 15:
                    if (arg1 == i2) { block = 19; continue; }
                case 16:
                    if (arg1 == i1) { block = 19; continue; }
                case 17:
                    if (arg1 == i0) { block = 19; continue; }
                case 18:
                    i9 = i7;
                    block = 20; continue;
                case 19:
                    i9 = i6;
                case 20:
                    o9 = new api.java.lang.Object[i9];
                    o10 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                    i11 = 0;
                    o11 = null;
                    if (arg1 == i7) { block = 32; continue; }
                case 21:
                    if (arg1 == i6) { block = 31; continue; }
                case 22:
                    if (arg1 == i5) { block = 30; continue; }
                case 23:
                    if (arg1 == i4) { block = 31; continue; }
                case 24:
                    if (arg1 == i3) { block = 32; continue; }
                case 25:
                    if (arg1 == i2) { block = 30; continue; }
                case 26:
                    if (arg1 == i1) { block = 31; continue; }
                case 27:
                    if (arg1 == i0) { block = 29; continue; }
                case 28:
                    ((Object[]) o9)[i11] = o10;
                    block = 33; continue;
                case 29:
                    o12 = "substitutor";
                    ((Object[]) o9)[i11] = o12;
                    block = 33; continue;
                case 30:
                    o12 = "typeSubstitution";
                    ((Object[]) o9)[i11] = o12;
                    block = 33; continue;
                case 31:
                    o12 = "kotlinTypeRefiner";
                    ((Object[]) o9)[i11] = o12;
                    block = 33; continue;
                case 32:
                    o12 = "typeArguments";
                    ((Object[]) o9)[i11] = o12;
                case 33:
                    o11 = "getMemberScope";
                    o12 = "getUnsubstitutedMemberScope";
                    o13 = "substitute";
                    i14 = 1;
                    switch (arg1) {
                        case 2: block = 53; continue;
                        case 3: block = 53; continue;
                        case 4: block = 52; continue;
                        case 5: block = 53; continue;
                        case 6: block = 53; continue;
                        case 7: block = 52; continue;
                        case 8: block = 53; continue;
                        case 9: block = 52; continue;
                        case 10: block = 53; continue;
                        case 11: block = 52; continue;
                        case 12: block = 51; continue;
                        case 13: block = 53; continue;
                        case 14: block = 51; continue;
                        case 15: block = 50; continue;
                        case 16: block = 49; continue;
                        case 17: block = 48; continue;
                        case 18: block = 47; continue;
                        case 19: block = 46; continue;
                        case 20: block = 45; continue;
                        case 21: block = 44; continue;
                        case 22: block = 43; continue;
                        case 23: block = 53; continue;
                        case 24: block = 42; continue;
                        case 25: block = 41; continue;
                        case 26: block = 40; continue;
                        case 27: block = 39; continue;
                        case 28: block = 38; continue;
                        case 29: block = 37; continue;
                        case 30: block = 36; continue;
                        case 31: block = 35; continue;
                    }
                case 34:
                    o10 = "getTypeConstructor";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 35:
                    o10 = "getSealedSubclasses";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 36:
                    o10 = "getDeclaredTypeParameters";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 37:
                    o10 = "getSource";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 38:
                    o10 = "getUnsubstitutedInnerClassesScope";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 39:
                    o10 = "getVisibility";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 40:
                    o10 = "getModality";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 41:
                    o10 = "getKind";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 42:
                    ((Object[]) o9)[i14] = o13;
                    block = 54; continue;
                case 43:
                    o10 = "getContainingDeclaration";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 44:
                    o10 = "getOriginal";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 45:
                    o10 = "getName";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 46:
                    o10 = "getAnnotations";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 47:
                    o10 = "getConstructors";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 48:
                    o10 = "getContextReceivers";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 49:
                    o10 = "getDefaultType";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 50:
                    o10 = "getStaticScope";
                    ((Object[]) o9)[i14] = o10;
                    block = 54; continue;
                case 51:
                    ((Object[]) o9)[i14] = o12;
                    block = 54; continue;
                case 52:
                    ((Object[]) o9)[i14] = o11;
                    block = 54; continue;
                case 53:
                    ((Object[]) o9)[i14] = o10;
                case 54:
                    if (arg1 == i7) { block = 65; continue; }
                case 55:
                    if (arg1 == i6) { block = 65; continue; }
                case 56:
                    if (arg1 == i5) { block = 65; continue; }
                case 57:
                    if (arg1 == i4) { block = 65; continue; }
                case 58:
                    if (arg1 == i3) { block = 65; continue; }
                case 59:
                    if (arg1 == i2) { block = 65; continue; }
                case 60:
                    if (arg1 == i1) { block = 64; continue; }
                case 61:
                    if (arg1 == i0) { block = 63; continue; }
                case 62:
                    block = 66; continue;
                case 63:
                    ((Object[]) o9)[i7] = o13;
                    block = 66; continue;
                case 64:
                    ((Object[]) o9)[i7] = o12;
                    block = 66; continue;
                case 65:
                    ((Object[]) o9)[i7] = o11;
                case 66:
                    o8 = api.java.lang.String.format(o8, o9);
                    if (arg1 == i7) { block = 75; continue; }
                case 67:
                    if (arg1 == i6) { block = 75; continue; }
                case 68:
                    if (arg1 == i5) { block = 75; continue; }
                case 69:
                    if (arg1 == i4) { block = 75; continue; }
                case 70:
                    if (arg1 == i3) { block = 75; continue; }
                case 71:
                    if (arg1 == i2) { block = 75; continue; }
                case 72:
                    if (arg1 == i1) { block = 75; continue; }
                case 73:
                    if (arg1 == i0) { block = 75; continue; }
                case 74:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o8);
                    block = 76; continue;
                case 75:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o8);
                case 76:
                    throw (Throwable) oA0;
            }
        }
    }

    /** B0()LB7/h; */
    public static Object B0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = api.u7.DescriptorUtils.g(o0);
                    o0 = api.y7.DescriptorUtils.o(o0);
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).n0(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 12;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** C0()Z */
    public static int C0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.MemberDescriptor) o0).C0();
        return i0;
    }

    /** D(LI7/o0;)LB7/h; */
    public static Object D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 2:
                    o0 = api.u7.DescriptorUtils.g(self);
                    o0 = api.y7.DescriptorUtils.o(o0);
                    arg1 = ((api.U6.LazySubstitutingClassDescriptor) self).E(arg1, o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 11;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** D0()Ljava/util/List; */
    public static Object D0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 17;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** E(LI7/o0;LJ7/g;)LB7/h; */
    public static Object E(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 6;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 4:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    arg1 = ((api.U6.ModuleAwareClassDescriptor$t) o0).E(arg1, arg2);
                    arg2 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    iA2 = ((api.I7.TypeSubstitutor) arg2).k();
                    if (iA2 == 0) { block = 8; continue; }
                case 5:
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA2 = 7;
                    api.U6.LazySubstitutingClassDescriptor.y0(iA2);
                case 7:
                    return arg1;
                case 8:
                    arg2 = api.B7.SubstitutingScope.$allocate();
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    ((api.B7.SubstitutingScope) arg2).$init(arg1, o0);
                    return arg2;
            }
        }
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.ClassDescriptor) o0).E0();
        return i0;
    }

    /** F0()LR6/Y; */
    public static Object F0(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        ((api.java.lang.UnsupportedOperationException) o0).$init();
        throw (Throwable) o0;
    }

    /** G()Z */
    public static int G(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.ClassDescriptor) o0).G();
        return i0;
    }

    /** H0()LI7/q0; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).k;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    i0 = ((api.I7.TypeSubstitutor) o0).k();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    ((api.U6.LazySubstitutingClassDescriptor) self).k = o0;
                    block = 4; continue;
                case 3:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassifierDescriptor) o0).h();
                    o0 = ((api.I7.TypeConstructor) o0).getParameters();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    ((api.U6.LazySubstitutingClassDescriptor) self).l = o1;
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    o1 = ((api.I7.TypeSubstitutor) o1).j();
                    o2 = ((api.U6.LazySubstitutingClassDescriptor) self).l;
                    o0 = api.I7.DescriptorSubstitutor.b(o0, o1, self, o2);
                    ((api.U6.LazySubstitutingClassDescriptor) self).k = o0;
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).l;
                    o1 = api.U6.LazySubstitutingClassDescriptor$a.$allocate();
                    ((api.U6.LazySubstitutingClassDescriptor$a) o1).$init(self);
                    o0 = api.n6.q.i0(o0, o1);
                    ((api.U6.LazySubstitutingClassDescriptor) self).m = o0;
                case 4:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).k;
                    return o0;
            }
        }
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.MemberDescriptor) o0).I();
        return i0;
    }

    /** I0(LI7/q0;)LR6/e; */
    public static Object I0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 23;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 2:
                    i0 = ((api.I7.TypeSubstitutor) arg1).k();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.U6.LazySubstitutingClassDescriptor.$allocate();
                    arg1 = ((api.I7.TypeSubstitutor) arg1).j();
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    o1 = ((api.I7.TypeSubstitutor) o1).j();
                    arg1 = api.I7.TypeSubstitutor.h(arg1, o1);
                    ((api.U6.LazySubstitutingClassDescriptor) o0).$init(self, arg1);
                    return o0;
            }
        }
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.ClassifierDescriptorWithTypeParameters) o0).J();
        return i0;
    }

    /** J0(LI7/O;)LI7/O; */
    public static Object J0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    i0 = ((api.I7.TypeSubstitutor) o0).k();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    o1 = api.I7.Variance.INVARIANT;
                    arg1 = ((api.I7.TypeSubstitutor) o0).p(arg1, o1);
                    arg1 = bridge.Runtime.cast(arg1, api.I7.KotlinType$O.class);
                case 4:
                    return arg1;
            }
        }
    }

    /** N(LR6/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object N(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.R6.DeclarationDescriptorVisitor) arg1).j(self, arg2);
        return arg1;
    }

    /** O()LR6/d; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        o0 = ((api.R6.ClassDescriptor) o0).O();
        return o0;
    }

    /** P()LB7/h; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).P();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 15;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** R()LR6/e; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        o0 = ((api.R6.ClassDescriptor) o0).R();
        return o0;
    }

    /** a()LR6/e; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).a();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 21;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** a()LR6/h; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).a();
        return o0;
    }

    /** a()LR6/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).a();
        return o0;
    }

    /** b()LR6/m; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).b();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 22;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** c(LI7/q0;)LR6/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.U6.LazySubstitutingClassDescriptor) self).I0(arg1);
        return arg1;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).g();
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassConstructorDescriptor.class);
                    o3 = ((api.R6.FunctionDescriptor) o2).s();
                    o4 = ((api.R6.ClassConstructorDescriptor) o2).a();
                    o3 = ((api.R6.FunctionDescriptor$a) o3).g(o4);
                    o4 = ((api.R6.MemberDescriptor) o2).k();
                    o3 = ((api.R6.FunctionDescriptor$a) o3).e(o4);
                    o4 = ((api.R6.MemberDescriptor) o2).getVisibility();
                    o3 = ((api.R6.FunctionDescriptor$a) o3).c(o4);
                    o2 = ((api.R6.CallableMemberDescriptor) o2).j();
                    o2 = ((api.R6.FunctionDescriptor$a) o3).r(o2);
                    i3 = 0;
                    o3 = null;
                    o2 = ((api.R6.FunctionDescriptor$a) o2).l(i3);
                    o2 = ((api.R6.FunctionDescriptor$a) o2).build();
                    o2 = bridge.Runtime.cast(o2, api.R6.ClassConstructorDescriptor.class);
                    o3 = ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    o2 = ((api.R6.ClassConstructorDescriptor) o2).c(o3);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** getAnnotations()LS6/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.S6.Annotations$a) o0).getAnnotations();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 19;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getName()Lq7/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.Named) o0).getName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 20;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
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
                    i1 = 29;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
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
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).getVisibility();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 27;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()LI7/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassifierDescriptor) o0).h();
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    i1 = ((api.I7.TypeSubstitutor) o1).k();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i1 = 0;
                    o1 = null;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 3:
                    return o0;
                case 4:
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).n;
                    if (o1 != null) { block = 9; continue; }
                case 5:
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    o0 = ((api.I7.TypeConstructor) o0).o();
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.Collection) o0).size();
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 6:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.I7.KotlinType$G.class);
                    o4 = api.I7.Variance.INVARIANT;
                    o3 = ((api.I7.TypeSubstitutor) o1).p(o3, o4);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 6; continue;
                case 8:
                    o0 = api.I7.ClassTypeConstructorImpl.$allocate();
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).l;
                    o3 = api.H7.LockBasedStorageManager.e;
                    ((api.I7.ClassTypeConstructorImpl) o0).$init(self, o1, o2, o3);
                    ((api.U6.LazySubstitutingClassDescriptor) self).n = o0;
                case 9:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).n;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    i1 = 1;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 11:
                    return o0;
            }
        }
    }

    /** isExternal()Z */
    public static int isExternal(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.MemberDescriptor) o0).isExternal();
        return i0;
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.ClassDescriptor) o0).isInline();
        return i0;
    }

    /** j()LR6/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).j();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 25;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** k()LR6/E; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).k();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 26;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** l()Ljava/util/Collection; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).l();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 31;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** n0(LJ7/g;)LB7/h; */
    public static Object n0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 13;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 2:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    arg1 = ((api.U6.ModuleAwareClassDescriptor$t) o0).n0(arg1);
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).j;
                    i0 = ((api.I7.TypeSubstitutor) o0).k();
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    i0 = 14;
                    api.U6.LazySubstitutingClassDescriptor.y0(i0);
                case 5:
                    return arg1;
                case 6:
                    o0 = api.B7.SubstitutingScope.$allocate();
                    o1 = ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    ((api.B7.SubstitutingScope) o0).$init(arg1, o1);
                    return o0;
            }
        }
    }

    /** r()LI7/O; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).h();
                    o0 = ((api.I7.TypeConstructor) o0).getParameters();
                    o0 = api.I7.TypeUtils.g(o0);
                    o1 = api.I7.TypeAttributeTranslator$o.a;
                    o2 = ((api.U6.LazySubstitutingClassDescriptor) self).getAnnotations();
                    i3 = 0;
                    o3 = null;
                    o1 = ((api.I7.TypeAttributeTranslator$o) o1).a(o2, o3, o3);
                    o2 = ((api.U6.LazySubstitutingClassDescriptor) self).h();
                    i3 = 0;
                    o3 = null;
                    o4 = ((api.U6.LazySubstitutingClassDescriptor) self).B0();
                    o0 = api.I7.KotlinTypeFactory$H.k(o1, o2, o0, i3, o4);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 16;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** t()Ljava/util/List; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.U6.LazySubstitutingClassDescriptor) self).H0();
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).m;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 30;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.ClassDescriptor) o0).v();
        return i0;
    }

    /** w0()LB7/h; */
    public static Object w0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).w0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 28;
                    api.U6.LazySubstitutingClassDescriptor.y0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** x0()LR6/i0; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
                    o0 = ((api.R6.ClassDescriptor) o0).x0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o1 = api.U6.LazySubstitutingClassDescriptor$b.$allocate();
                    ((api.U6.LazySubstitutingClassDescriptor$b) o1).$init(self);
                    o0 = ((api.R6.ValueClassRepresentation) o0).c(o1);
                    return o0;
            }
        }
    }

    /** z()Z */
    public static int z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.U6.LazySubstitutingClassDescriptor) self).i;
        i0 = ((api.R6.ClassDescriptor) o0).z();
        return i0;
    }
}
