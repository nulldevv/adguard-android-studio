package lowered.M7;

/** EnumEntrySyntheticClassDescriptor.java (M7.n) */
public final class EnumEntrySyntheticClassDescriptor {
    /** LA8/h0; */
    public Object p;
    /** Lt8/h; */
    public Object q;
    /** Lz8/i; */
    public Object r;
    /** LK7/g; */
    public Object s;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Lz8/n;LJ7/e;LA8/G;Li8/f;Lz8/i;LK7/g;LJ7/b0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 7;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 8;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 9;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 10;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 10:
                    if (arg6 != null) { block = 12; continue; }
                case 11:
                    i0 = 11;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 12:
                    if (arg7 != null) { block = 14; continue; }
                case 13:
                    i0 = 12;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 14:
                    i6 = 0;
                    o6 = null;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg4;
                    o5 = arg7;
                    ((api.M7.ClassDescriptorBase) o1).$init(o2, o3, o4, o5, i6);
                    ((api.M7.EnumEntrySyntheticClassDescriptor) self).s = arg6;
                    arg2 = api.A8.ClassTypeConstructorImpl.$allocate();
                    arg4 = api.java.util.Collections.emptyList();
                    arg3 = api.java.util.Collections.singleton(arg3);
                    ((api.A8.ClassTypeConstructorImpl) arg2).$init(self, arg4, arg3, arg1);
                    ((api.M7.EnumEntrySyntheticClassDescriptor) self).p = arg2;
                    arg2 = api.M7.EnumEntrySyntheticClassDescriptor$a.$allocate();
                    ((api.M7.EnumEntrySyntheticClassDescriptor$a) arg2).$init(self, arg1);
                    ((api.M7.EnumEntrySyntheticClassDescriptor) self).q = arg2;
                    ((api.M7.EnumEntrySyntheticClassDescriptor) self).r = arg5;
                    return;
            }
        }
    }

    /** A0(I)V */
    public static void A0(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 14: block = 2; continue;
                        case 15: block = 2; continue;
                        case 16: block = 2; continue;
                        case 17: block = 2; continue;
                        case 18: block = 2; continue;
                        case 19: block = 2; continue;
                        case 20: block = 2; continue;
                        case 21: block = 2; continue;
                        case 22: block = 2; continue;
                        case 23: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 14: block = 5; continue;
                        case 15: block = 5; continue;
                        case 16: block = 5; continue;
                        case 17: block = 5; continue;
                        case 18: block = 5; continue;
                        case 19: block = 5; continue;
                        case 20: block = 5; continue;
                        case 21: block = 5; continue;
                        case 22: block = 5; continue;
                        case 23: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 16; continue;
                        case 2: block = 15; continue;
                        case 3: block = 14; continue;
                        case 4: block = 13; continue;
                        case 5: block = 12; continue;
                        case 6: block = 7; continue;
                        case 7: block = 11; continue;
                        case 8: block = 10; continue;
                        case 9: block = 15; continue;
                        case 10: block = 14; continue;
                        case 11: block = 13; continue;
                        case 12: block = 12; continue;
                        case 13: block = 9; continue;
                        case 14: block = 8; continue;
                        case 15: block = 8; continue;
                        case 16: block = 8; continue;
                        case 17: block = 8; continue;
                        case 18: block = 8; continue;
                        case 19: block = 8; continue;
                        case 20: block = 8; continue;
                        case 21: block = 8; continue;
                        case 22: block = 8; continue;
                        case 23: block = 8; continue;
                    }
                case 7:
                    o5 = "storageManager";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 8:
                    ((Object[]) o2)[i4] = o3;
                    block = 17; continue;
                case 9:
                    o5 = "kotlinTypeRefiner";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 10:
                    o5 = "supertype";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 11:
                    o5 = "containingClass";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 12:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 13:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 14:
                    o5 = "enumMemberNames";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 15:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 17; continue;
                case 16:
                    o5 = "enumClass";
                    ((Object[]) o2)[i4] = o5;
                case 17:
                    o4 = "getUnsubstitutedMemberScope";
                    i5 = 1;
                    switch (arg1) {
                        case 14: block = 28; continue;
                        case 15: block = 27; continue;
                        case 16: block = 26; continue;
                        case 17: block = 25; continue;
                        case 18: block = 24; continue;
                        case 19: block = 23; continue;
                        case 20: block = 22; continue;
                        case 21: block = 21; continue;
                        case 22: block = 20; continue;
                        case 23: block = 19; continue;
                    }
                case 18:
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 19:
                    o3 = "getSealedSubclasses";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 20:
                    o3 = "getDeclaredTypeParameters";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 21:
                    o3 = "getAnnotations";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 22:
                    o3 = "getVisibility";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 23:
                    o3 = "getModality";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 24:
                    o3 = "getKind";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 25:
                    o3 = "getTypeConstructor";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 26:
                    o3 = "getConstructors";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 27:
                    o3 = "getStaticScope";
                    ((Object[]) o2)[i5] = o3;
                    block = 29; continue;
                case 28:
                    ((Object[]) o2)[i5] = o4;
                case 29:
                    switch (arg1) {
                        case 6: block = 32; continue;
                        case 7: block = 32; continue;
                        case 8: block = 32; continue;
                        case 9: block = 32; continue;
                        case 10: block = 32; continue;
                        case 11: block = 32; continue;
                        case 12: block = 32; continue;
                        case 13: block = 31; continue;
                        case 14: block = 33; continue;
                        case 15: block = 33; continue;
                        case 16: block = 33; continue;
                        case 17: block = 33; continue;
                        case 18: block = 33; continue;
                        case 19: block = 33; continue;
                        case 20: block = 33; continue;
                        case 21: block = 33; continue;
                        case 22: block = 33; continue;
                        case 23: block = 33; continue;
                    }
                case 30:
                    o3 = "create";
                    ((Object[]) o2)[i1] = o3;
                    block = 33; continue;
                case 31:
                    ((Object[]) o2)[i1] = o4;
                    block = 33; continue;
                case 32:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                case 33:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 14: block = 35; continue;
                        case 15: block = 35; continue;
                        case 16: block = 35; continue;
                        case 17: block = 35; continue;
                        case 18: block = 35; continue;
                        case 19: block = 35; continue;
                        case 20: block = 35; continue;
                        case 21: block = 35; continue;
                        case 22: block = 35; continue;
                        case 23: block = 35; continue;
                    }
                case 34:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 36; continue;
                case 35:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 36:
                    throw (Throwable) oA0;
            }
        }
    }

    /** H0(LM7/n;)Lz8/i; */
    public static Object H0(Object arg1) throws Throwable {
        arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor) arg1).r;
        return arg1;
    }

    /** I0(Lz8/n;LJ7/e;Li8/f;Lz8/i;LK7/g;LJ7/b0;)LM7/n; */
    public static Object I0(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 10:
                    if (arg6 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 12:
                    o4 = ((api.J7.ClassDescriptor) arg2).r();
                    o0 = api.M7.EnumEntrySyntheticClassDescriptor.$allocate();
                    o1 = o0;
                    o2 = arg1;
                    o3 = arg2;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o8 = arg6;
                    ((api.M7.EnumEntrySyntheticClassDescriptor) o1).$init(o2, o3, o4, o5, o6, o7, o8);
                    return o0;
            }
        }
    }

    /** B()Z */
    public static int B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** E0()Z */
    public static int E0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** I()Z */
    public static int I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** J()Z */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** K()Z */
    public static int K(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** N()LJ7/d; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** O()Lt8/h; */
    public static Object O(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.t8.MemberScope$b$h$b.b;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 15;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** Q()LJ7/e; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 16;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** getAnnotations()LK7/g; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor) self).s;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 21;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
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
                    o0 = api.J7.DescriptorVisibilities.e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 20;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()LA8/h0; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.EnumEntrySyntheticClassDescriptor) self).p;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 17;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** isInline()Z */
    public static int isInline(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** j()LJ7/f; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.J7.ClassKind.ENUM_ENTRY;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 18;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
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
                    o0 = api.J7.Modality.FINAL;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 19;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** m()Ljava/util/Collection; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 23;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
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
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 22;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** t0()LJ7/i0; */
    public static Object t0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "enum entry ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.M7.AbstractClassDescriptor) self).getName();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** u0(LB8/g;)Lt8/h; */
    public static Object u0(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 13;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(iA1);
                case 2:
                    arg1 = ((api.M7.EnumEntrySyntheticClassDescriptor) self).q;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 14;
                    api.M7.EnumEntrySyntheticClassDescriptor.A0(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** y0()Z */
    public static int y0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }
}
