package lowered.M7;

/** AbstractClassDescriptor.java (M7.a) */
public final class AbstractClassDescriptor {
    /** Li8/f; */
    public Object i;
    /** Lz8/i; */
    public Object j;
    /** Lz8/i; */
    public Object k;
    /** Lz8/i; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lz8/n;Li8/f;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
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
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 4:
                    ((api.M7.ModuleAwareClassDescriptor$t) self).$init();
                    ((api.M7.AbstractClassDescriptor) self).i = arg2;
                    arg2 = api.M7.AbstractClassDescriptor$a.$allocate();
                    ((api.M7.AbstractClassDescriptor$a) arg2).$init(self);
                    arg2 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.M7.AbstractClassDescriptor) self).j = arg2;
                    arg2 = api.M7.AbstractClassDescriptor$b.$allocate();
                    ((api.M7.AbstractClassDescriptor$b) arg2).$init(self);
                    arg2 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.M7.AbstractClassDescriptor) self).k = arg2;
                    arg2 = api.M7.AbstractClassDescriptor$c.$allocate();
                    ((api.M7.AbstractClassDescriptor$c) arg2).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.M7.AbstractClassDescriptor) self).l = arg1;
                    return;
            }
        }
    }

    /** A0(I)V */
    public static void A0(int arg1) throws Throwable {
        Object o0 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i14 = 0, i16 = 0, i18 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1;
                    i1 = 20;
                    i2 = 19;
                    i3 = 17;
                    i4 = 16;
                    i5 = 14;
                    i6 = 12;
                    i7 = 9;
                    i8 = 6;
                    i9 = 5;
                    i10 = 4;
                    i11 = 3;
                    i12 = 2;
                    if (i0 == i12) { block = 13; continue; }
                case 1:
                    if (i0 == i11) { block = 13; continue; }
                case 2:
                    if (i0 == i10) { block = 13; continue; }
                case 3:
                    if (i0 == i9) { block = 13; continue; }
                case 4:
                    if (i0 == i8) { block = 13; continue; }
                case 5:
                    if (i0 == i7) { block = 13; continue; }
                case 6:
                    if (i0 == i6) { block = 13; continue; }
                case 7:
                    if (i0 == i5) { block = 13; continue; }
                case 8:
                    if (i0 == i4) { block = 13; continue; }
                case 9:
                    if (i0 == i3) { block = 13; continue; }
                case 10:
                    if (i0 == i2) { block = 13; continue; }
                case 11:
                    if (i0 == i1) { block = 13; continue; }
                case 12:
                    o13 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 14; continue;
                case 13:
                    o13 = "@NotNull method %s.%s must not return null";
                case 14:
                    if (i0 == i12) { block = 27; continue; }
                case 15:
                    if (i0 == i11) { block = 27; continue; }
                case 16:
                    if (i0 == i10) { block = 27; continue; }
                case 17:
                    if (i0 == i9) { block = 27; continue; }
                case 18:
                    if (i0 == i8) { block = 27; continue; }
                case 19:
                    if (i0 == i7) { block = 27; continue; }
                case 20:
                    if (i0 == i6) { block = 27; continue; }
                case 21:
                    if (i0 == i5) { block = 27; continue; }
                case 22:
                    if (i0 == i4) { block = 27; continue; }
                case 23:
                    if (i0 == i3) { block = 27; continue; }
                case 24:
                    if (i0 == i2) { block = 27; continue; }
                case 25:
                    if (i0 == i1) { block = 27; continue; }
                case 26:
                    i14 = i11;
                    block = 28; continue;
                case 27:
                    i14 = i12;
                case 28:
                    o14 = new api.java.lang.Object[i14];
                    o15 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                    i16 = 0;
                    o16 = null;
                    switch (i0) {
                        case 1: block = 35; continue;
                        case 2: block = 34; continue;
                        case 3: block = 34; continue;
                        case 4: block = 34; continue;
                        case 5: block = 34; continue;
                        case 6: block = 34; continue;
                        case 7: block = 33; continue;
                        case 8: block = 32; continue;
                        case 9: block = 34; continue;
                        case 10: block = 31; continue;
                        case 11: block = 32; continue;
                        case 12: block = 34; continue;
                        case 13: block = 33; continue;
                        case 14: block = 34; continue;
                        case 15: block = 31; continue;
                        case 16: block = 34; continue;
                        case 17: block = 34; continue;
                        case 18: block = 30; continue;
                        case 19: block = 34; continue;
                        case 20: block = 34; continue;
                    }
                case 29:
                    o17 = "storageManager";
                    ((Object[]) o14)[i16] = o17;
                    block = 36; continue;
                case 30:
                    o17 = "substitutor";
                    ((Object[]) o14)[i16] = o17;
                    block = 36; continue;
                case 31:
                    o17 = "typeSubstitution";
                    ((Object[]) o14)[i16] = o17;
                    block = 36; continue;
                case 32:
                    o17 = "kotlinTypeRefiner";
                    ((Object[]) o14)[i16] = o17;
                    block = 36; continue;
                case 33:
                    o17 = "typeArguments";
                    ((Object[]) o14)[i16] = o17;
                    block = 36; continue;
                case 34:
                    ((Object[]) o14)[i16] = o15;
                    block = 36; continue;
                case 35:
                    o17 = "name";
                    ((Object[]) o14)[i16] = o17;
                case 36:
                    o16 = "getMemberScope";
                    o17 = "substitute";
                    i18 = 1;
                    if (i0 == i12) { block = 57; continue; }
                case 37:
                    if (i0 == i11) { block = 56; continue; }
                case 38:
                    if (i0 == i10) { block = 55; continue; }
                case 39:
                    if (i0 == i9) { block = 54; continue; }
                case 40:
                    if (i0 == i8) { block = 53; continue; }
                case 41:
                    if (i0 == i7) { block = 52; continue; }
                case 42:
                    if (i0 == i6) { block = 52; continue; }
                case 43:
                    if (i0 == i5) { block = 52; continue; }
                case 44:
                    if (i0 == i4) { block = 52; continue; }
                case 45:
                    if (i0 == i3) { block = 51; continue; }
                case 46:
                    if (i0 == i2) { block = 50; continue; }
                case 47:
                    if (i0 == i1) { block = 49; continue; }
                case 48:
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 49:
                    o15 = "getDefaultType";
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 50:
                    ((Object[]) o14)[i18] = o17;
                    block = 58; continue;
                case 51:
                    o15 = "getUnsubstitutedMemberScope";
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 52:
                    ((Object[]) o14)[i18] = o16;
                    block = 58; continue;
                case 53:
                    o15 = "getContextReceivers";
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 54:
                    o15 = "getThisAsReceiverParameter";
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 55:
                    o15 = "getUnsubstitutedInnerClassesScope";
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 56:
                    o15 = "getOriginal";
                    ((Object[]) o14)[i18] = o15;
                    block = 58; continue;
                case 57:
                    o15 = "getName";
                    ((Object[]) o14)[i18] = o15;
                case 58:
                    switch (i0) {
                        case 2: block = 62; continue;
                        case 3: block = 62; continue;
                        case 4: block = 62; continue;
                        case 5: block = 62; continue;
                        case 6: block = 62; continue;
                        case 7: block = 61; continue;
                        case 8: block = 61; continue;
                        case 9: block = 62; continue;
                        case 10: block = 61; continue;
                        case 11: block = 61; continue;
                        case 12: block = 62; continue;
                        case 13: block = 61; continue;
                        case 14: block = 62; continue;
                        case 15: block = 61; continue;
                        case 16: block = 62; continue;
                        case 17: block = 62; continue;
                        case 18: block = 60; continue;
                        case 19: block = 62; continue;
                        case 20: block = 62; continue;
                    }
                case 59:
                    o15 = "<init>";
                    ((Object[]) o14)[i12] = o15;
                    block = 62; continue;
                case 60:
                    ((Object[]) o14)[i12] = o17;
                    block = 62; continue;
                case 61:
                    ((Object[]) o14)[i12] = o16;
                case 62:
                    o13 = api.java.lang.String.format(o13, o14);
                    if (i0 == i12) { block = 75; continue; }
                case 63:
                    if (i0 == i11) { block = 75; continue; }
                case 64:
                    if (i0 == i10) { block = 75; continue; }
                case 65:
                    if (i0 == i9) { block = 75; continue; }
                case 66:
                    if (i0 == i8) { block = 75; continue; }
                case 67:
                    if (i0 == i7) { block = 75; continue; }
                case 68:
                    if (i0 == i6) { block = 75; continue; }
                case 69:
                    if (i0 == i5) { block = 75; continue; }
                case 70:
                    if (i0 == i4) { block = 75; continue; }
                case 71:
                    if (i0 == i3) { block = 75; continue; }
                case 72:
                    if (i0 == i2) { block = 75; continue; }
                case 73:
                    if (i0 == i1) { block = 75; continue; }
                case 74:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o0).$init(o13);
                    block = 76; continue;
                case 75:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o0).$init(o13);
                case 76:
                    throw (Throwable) o0;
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
                    i1 = 6;
                    api.M7.AbstractClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** F0()LJ7/Y; */
    public static Object F0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractClassDescriptor) self).l;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.J7.ReceiverParameterDescriptor.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.M7.AbstractClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** G(LA8/o0;LB8/g;)Lt8/h; */
    public static Object G(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 11;
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 4:
                    i0 = ((api.A8.TypeSubstitution$o0) arg1).f();
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = ((api.M7.ModuleAwareClassDescriptor$t) self).u0(arg2);
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    iA2 = 12;
                    api.M7.AbstractClassDescriptor.A0(iA2);
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.A8.TypeSubstitutor.g(arg1);
                    o0 = api.t8.SubstitutingScope.$allocate();
                    arg2 = ((api.M7.ModuleAwareClassDescriptor$t) self).u0(arg2);
                    ((api.t8.SubstitutingScope) o0).$init(arg2, arg1);
                    return o0;
            }
        }
    }

    /** G0(LA8/q0;)LJ7/e; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 18;
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 2:
                    i0 = ((api.A8.TypeSubstitutor) arg1).k();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return self;
                case 4:
                    o0 = api.M7.LazySubstitutingClassDescriptor.$allocate();
                    ((api.M7.LazySubstitutingClassDescriptor) o0).$init(self, arg1);
                    return o0;
            }
        }
    }

    /** a()LJ7/e; */
    public static Object a(Object self) throws Throwable {
        return self;
    }

    /** a()LJ7/h; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractClassDescriptor) self).a();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractClassDescriptor) self).a();
        return o0;
    }

    /** c(LA8/q0;)LJ7/n; */
    public static Object c(Object self, Object arg1) throws Throwable {
        arg1 = ((api.M7.AbstractClassDescriptor) self).G0(arg1);
        return arg1;
    }

    /** getName()Li8/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractClassDescriptor) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    api.M7.AbstractClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J7.DeclarationDescriptorVisitor) arg1).a(self, arg2);
        return arg1;
    }

    /** r()LA8/O; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractClassDescriptor) self).j;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 20;
                    api.M7.AbstractClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** s0()Lt8/h; */
    public static Object s0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractClassDescriptor) self).k;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.t8.MemberScope$h.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.M7.AbstractClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** x(LA8/o0;)Lt8/h; */
    public static Object x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 15;
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 2:
                    o0 = api.m8.DescriptorUtils.g(self);
                    o0 = api.q8.DescriptorUtils.o(o0);
                    arg1 = ((api.M7.AbstractClassDescriptor) self).G(arg1, o0);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 16;
                    api.M7.AbstractClassDescriptor.A0(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** x0()Lt8/h; */
    public static Object x0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.m8.DescriptorUtils.g(self);
                    o0 = api.q8.DescriptorUtils.o(o0);
                    o0 = ((api.M7.ModuleAwareClassDescriptor$t) self).u0(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 17;
                    api.M7.AbstractClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }
}
