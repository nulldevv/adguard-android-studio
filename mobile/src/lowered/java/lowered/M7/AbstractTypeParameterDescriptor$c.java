package lowered.M7;

/** AbstractTypeParameterDescriptor.java (M7.e$c) */
public final class AbstractTypeParameterDescriptor$c {
    /** LJ7/e0; */
    public Object d;
    /** LM7/e; */
    public Object e;

    /** <init>(LM7/e;Lz8/n;LJ7/e0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i0);
                case 2:
                    ((api.M7.AbstractTypeParameterDescriptor$c) self).e = arg1;
                    ((api.A8.AbstractTypeConstructor) self).$init(arg2);
                    ((api.M7.AbstractTypeParameterDescriptor$c) self).d = arg3;
                    return;
            }
        }
    }

    /** v(I)V */
    public static void v(int arg1) throws Throwable {
        Object o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, oA0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 8;
                    i1 = 5;
                    i2 = 4;
                    i3 = 3;
                    i4 = 2;
                    i5 = 1;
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
                    i7 = i3;
                    block = 16; continue;
                case 15:
                    i7 = i4;
                case 16:
                    o7 = new api.java.lang.Object[i7];
                    o8 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor$TypeParameterTypeConstructor";
                    i9 = 0;
                    o9 = null;
                    switch (arg1) {
                        case 1: block = 21; continue;
                        case 2: block = 21; continue;
                        case 3: block = 21; continue;
                        case 4: block = 21; continue;
                        case 5: block = 21; continue;
                        case 6: block = 20; continue;
                        case 7: block = 19; continue;
                        case 8: block = 21; continue;
                        case 9: block = 18; continue;
                    }
                case 17:
                    o10 = "storageManager";
                    ((Object[]) o7)[i9] = o10;
                    block = 22; continue;
                case 18:
                    o10 = "classifier";
                    ((Object[]) o7)[i9] = o10;
                    block = 22; continue;
                case 19:
                    o10 = "supertypes";
                    ((Object[]) o7)[i9] = o10;
                    block = 22; continue;
                case 20:
                    o10 = "type";
                    ((Object[]) o7)[i9] = o10;
                    block = 22; continue;
                case 21:
                    ((Object[]) o7)[i9] = o8;
                case 22:
                    o9 = "processSupertypesWithoutCycles";
                    if (arg1 == i5) { block = 34; continue; }
                case 23:
                    if (arg1 == i4) { block = 33; continue; }
                case 24:
                    if (arg1 == i3) { block = 32; continue; }
                case 25:
                    if (arg1 == i2) { block = 31; continue; }
                case 26:
                    if (arg1 == i1) { block = 30; continue; }
                case 27:
                    if (arg1 == i0) { block = 29; continue; }
                case 28:
                    ((Object[]) o7)[i5] = o8;
                    block = 35; continue;
                case 29:
                    ((Object[]) o7)[i5] = o9;
                    block = 35; continue;
                case 30:
                    o8 = "getSupertypeLoopChecker";
                    ((Object[]) o7)[i5] = o8;
                    block = 35; continue;
                case 31:
                    o8 = "getBuiltIns";
                    ((Object[]) o7)[i5] = o8;
                    block = 35; continue;
                case 32:
                    o8 = "getDeclarationDescriptor";
                    ((Object[]) o7)[i5] = o8;
                    block = 35; continue;
                case 33:
                    o8 = "getParameters";
                    ((Object[]) o7)[i5] = o8;
                    block = 35; continue;
                case 34:
                    o8 = "computeSupertypes";
                    ((Object[]) o7)[i5] = o8;
                case 35:
                    switch (arg1) {
                        case 1: block = 40; continue;
                        case 2: block = 40; continue;
                        case 3: block = 40; continue;
                        case 4: block = 40; continue;
                        case 5: block = 40; continue;
                        case 6: block = 39; continue;
                        case 7: block = 38; continue;
                        case 8: block = 40; continue;
                        case 9: block = 37; continue;
                    }
                case 36:
                    o8 = "<init>";
                    ((Object[]) o7)[i4] = o8;
                    block = 40; continue;
                case 37:
                    o8 = "isSameClassifier";
                    ((Object[]) o7)[i4] = o8;
                    block = 40; continue;
                case 38:
                    ((Object[]) o7)[i4] = o9;
                    block = 40; continue;
                case 39:
                    o8 = "reportSupertypeLoopError";
                    ((Object[]) o7)[i4] = o8;
                case 40:
                    o6 = api.java.lang.String.format(o6, o7);
                    if (arg1 == i5) { block = 47; continue; }
                case 41:
                    if (arg1 == i4) { block = 47; continue; }
                case 42:
                    if (arg1 == i3) { block = 47; continue; }
                case 43:
                    if (arg1 == i2) { block = 47; continue; }
                case 44:
                    if (arg1 == i1) { block = 47; continue; }
                case 45:
                    if (arg1 == i0) { block = 47; continue; }
                case 46:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o6);
                    block = 48; continue;
                case 47:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o6);
                case 48:
                    throw (Throwable) oA0;
            }
        }
    }

    /** e(LJ7/h;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i0);
                case 2:
                    i0 = (arg1 instanceof api.J7.TypeParameterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    o0 = api.m8.DescriptorEquivalenceForOverrides.a;
                    o1 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
                    arg1 = bridge.Runtime.cast(arg1, api.J7.TypeParameterDescriptor.class);
                    i2 = 1;
                    iA1 = ((api.m8.DescriptorEquivalenceForOverrides) o0).h(o1, arg1, i2);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i2 = 0;
                    o2 = null;
                case 6:
                    return i2;
            }
        }
    }

    /** getParameters()Ljava/util/List; */
    public static Object getParameters(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.Collections.emptyList();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 2;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()Ljava/util/Collection; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
                    o0 = ((api.M7.AbstractTypeParameterDescriptor) o0).I0();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** i()LA8/G; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.C8.ErrorTypeKind.CYCLIC_UPPER_BOUNDS;
        i1 = 0;
        o1 = null;
        o1 = new api.java.lang.String[i1];
        o0 = api.C8.ErrorUtils.d(o0, o1);
        return o0;
    }

    /** l()LJ7/e0; */
    public static Object l(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).d;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** n(Ljava/util/List;)Ljava/util/List; */
    public static Object n(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 7;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i0);
                case 2:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
                    arg1 = ((api.M7.AbstractTypeParameterDescriptor) o0).G0(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 8;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** o()LG7/h; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
                    o0 = api.q8.DescriptorUtils.j(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** r()LJ7/h; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 3;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** s()Z */
    public static int s(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
        o0 = ((api.M7.DeclarationDescriptorImpl) o0).getName();
        o0 = ((api.i8.Name) o0).$toString();
        return o0;
    }

    /** u(LA8/G;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.M7.AbstractTypeParameterDescriptor$c.v(i0);
                case 2:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor$c) self).e;
                    ((api.M7.AbstractTypeParameterDescriptor) o0).H0(arg1);
                    return;
            }
        }
    }
}
