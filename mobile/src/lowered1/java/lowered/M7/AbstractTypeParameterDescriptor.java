package lowered.M7;

/** AbstractTypeParameterDescriptor.java (M7.e) */
public abstract class AbstractTypeParameterDescriptor {
    /** LA8/x0; */
    public Object l;
    public boolean m;
    public int n;
    /** Lz8/i; */
    public Object o;
    /** Lz8/i; */
    public Object p;
    /** Lz8/n; */
    public Object q;

    /** H0(LA8/G;)V */
    public abstract void H0(Object arg1);

    /** I0()Ljava/util/List; */
    public abstract Object I0();

    /** <init>(Lz8/n;LJ7/m;LK7/g;Li8/f;LA8/x0;ZILJ7/b0;LJ7/e0;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, int arg7, Object arg8, Object arg9) throws Throwable {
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
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 2;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 6:
                    if (arg4 != null) { block = 8; continue; }
                case 7:
                    i0 = 3;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 8:
                    if (arg5 != null) { block = 10; continue; }
                case 9:
                    i0 = 4;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 10:
                    if (arg8 != null) { block = 12; continue; }
                case 11:
                    i0 = 5;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 12:
                    if (arg9 != null) { block = 14; continue; }
                case 13:
                    i0 = 6;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 14:
                    ((api.M7.DeclarationDescriptorNonRootImpl) self).$init(arg2, arg3, arg4, arg8);
                    ((api.M7.AbstractTypeParameterDescriptor) self).l = arg5;
                    ((api.M7.AbstractTypeParameterDescriptor) self).m = arg6;
                    ((api.M7.AbstractTypeParameterDescriptor) self).n = arg7;
                    arg2 = api.M7.AbstractTypeParameterDescriptor$a.$allocate();
                    ((api.M7.AbstractTypeParameterDescriptor$a) arg2).$init(self, arg1, arg9);
                    arg2 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.M7.AbstractTypeParameterDescriptor) self).o = arg2;
                    arg2 = api.M7.AbstractTypeParameterDescriptor$b.$allocate();
                    ((api.M7.AbstractTypeParameterDescriptor$b) arg2).$init(self, arg4);
                    arg2 = ((api.z8.StorageManager) arg1).f(arg2);
                    ((api.M7.AbstractTypeParameterDescriptor) self).p = arg2;
                    ((api.M7.AbstractTypeParameterDescriptor) self).q = arg1;
                    return;
            }
        }
    }

    /** G(I)V */
    public static void G(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 11: block = 2; continue;
                        case 12: block = 1; continue;
                        case 13: block = 2; continue;
                        case 14: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 5; continue;
                        case 14: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractTypeParameterDescriptor";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 15; continue;
                        case 2: block = 14; continue;
                        case 3: block = 13; continue;
                        case 4: block = 12; continue;
                        case 5: block = 11; continue;
                        case 6: block = 10; continue;
                        case 7: block = 9; continue;
                        case 8: block = 9; continue;
                        case 9: block = 9; continue;
                        case 10: block = 9; continue;
                        case 11: block = 9; continue;
                        case 12: block = 8; continue;
                        case 13: block = 9; continue;
                        case 14: block = 9; continue;
                    }
                case 7:
                    o5 = "storageManager";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 8:
                    o5 = "bounds";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 9:
                    ((Object[]) o2)[i4] = o3;
                    block = 16; continue;
                case 10:
                    o5 = "supertypeLoopChecker";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 11:
                    o5 = "source";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 12:
                    o5 = "variance";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 13:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 14:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                    block = 16; continue;
                case 15:
                    o5 = "containingDeclaration";
                    ((Object[]) o2)[i4] = o5;
                case 16:
                    o4 = "processBoundsWithoutCycles";
                    i5 = 1;
                    switch (arg1) {
                        case 7: block = 24; continue;
                        case 8: block = 23; continue;
                        case 9: block = 22; continue;
                        case 10: block = 21; continue;
                        case 11: block = 20; continue;
                        case 12: block = 17; continue;
                        case 13: block = 19; continue;
                        case 14: block = 18; continue;
                    }
                case 17:
                    ((Object[]) o2)[i5] = o3;
                    block = 25; continue;
                case 18:
                    o3 = "getStorageManager";
                    ((Object[]) o2)[i5] = o3;
                    block = 25; continue;
                case 19:
                    ((Object[]) o2)[i5] = o4;
                    block = 25; continue;
                case 20:
                    o3 = "getOriginal";
                    ((Object[]) o2)[i5] = o3;
                    block = 25; continue;
                case 21:
                    o3 = "getDefaultType";
                    ((Object[]) o2)[i5] = o3;
                    block = 25; continue;
                case 22:
                    o3 = "getTypeConstructor";
                    ((Object[]) o2)[i5] = o3;
                    block = 25; continue;
                case 23:
                    o3 = "getUpperBounds";
                    ((Object[]) o2)[i5] = o3;
                    block = 25; continue;
                case 24:
                    o3 = "getVariance";
                    ((Object[]) o2)[i5] = o3;
                case 25:
                    switch (arg1) {
                        case 7: block = 28; continue;
                        case 8: block = 28; continue;
                        case 9: block = 28; continue;
                        case 10: block = 28; continue;
                        case 11: block = 28; continue;
                        case 12: block = 27; continue;
                        case 13: block = 28; continue;
                        case 14: block = 28; continue;
                    }
                case 26:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 28; continue;
                case 27:
                    ((Object[]) o2)[i1] = o4;
                case 28:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 7: block = 30; continue;
                        case 8: block = 30; continue;
                        case 9: block = 30; continue;
                        case 10: block = 30; continue;
                        case 11: block = 30; continue;
                        case 12: block = 29; continue;
                        case 13: block = 30; continue;
                        case 14: block = 30; continue;
                    }
                case 29:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 31; continue;
                case 30:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 31:
                    throw (Throwable) oA0;
            }
        }
    }

    /** A0()LJ7/p; */
    public static Object A0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeParameterDescriptor) self).a();
        return o0;
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.AbstractTypeParameterDescriptor) self).m;
        return i0;
    }

    /** G0(Ljava/util/List;)Ljava/util/List; */
    public static Object G0(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.M7.AbstractTypeParameterDescriptor.G(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** a()LJ7/g0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.DeclarationDescriptorNonRootImpl) self).$parent$A0();
                    o0 = bridge.Runtime.cast(o0, api.J7.TypeParameterDescriptor.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.M7.AbstractTypeParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** a()LJ7/h; */
    public static Object a$2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeParameterDescriptor) self).a();
        return o0;
    }

    /** a()LJ7/m; */
    public static Object a$3(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.M7.AbstractTypeParameterDescriptor) self).a();
        return o0;
    }

    /** b0()Lz8/n; */
    public static Object b0(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 14;
                    api.M7.AbstractTypeParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** f()I */
    public static int f(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.M7.AbstractTypeParameterDescriptor) self).n;
        return i0;
    }

    /** g0()Z */
    public static int g0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** getUpperBounds()Ljava/util/List; */
    public static Object getUpperBounds(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor) self).h();
                    o0 = bridge.Runtime.cast(o0, api.M7.AbstractTypeParameterDescriptor$c.class);
                    o0 = ((api.A8.AbstractTypeConstructor) o0).m();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 8;
                    api.M7.AbstractTypeParameterDescriptor.G(i1);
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
                    o0 = ((api.M7.AbstractTypeParameterDescriptor) self).o;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.A8.TypeConstructor.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 9;
                    api.M7.AbstractTypeParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** n()LA8/x0; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.M7.AbstractTypeParameterDescriptor) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 7;
                    api.M7.AbstractTypeParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** p0(LJ7/o;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object p0(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.J7.DeclarationDescriptorVisitor) arg1).d(self, arg2);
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
                    o0 = ((api.M7.AbstractTypeParameterDescriptor) self).p;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$O.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 10;
                    api.M7.AbstractTypeParameterDescriptor.G(i1);
                case 2:
                    return o0;
            }
        }
    }
}
