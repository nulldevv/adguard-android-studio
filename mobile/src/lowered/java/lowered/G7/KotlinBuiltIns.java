package lowered.G7;

/** KotlinBuiltIns.java (G7.h) */
public final class KotlinBuiltIns {
    /** Li8/f; */
    public static Object g;
    /** LM7/x; */
    public Object a;
    /** Lz8/i; */
    public Object b;
    /** Lz8/i; */
    public Object c;
    /** Lz8/i; */
    public Object d;
    /** Lz8/g; */
    public Object e;
    /** Lz8/n; */
    public Object f;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = "<built-ins module>";
        o0 = api.i8.Name.m(o0);
        api.G7.KotlinBuiltIns.g = o0;
        return;
    }

    /** <init>(Lz8/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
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
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    ((api.java.lang.Object) self).$init();
                    ((api.G7.KotlinBuiltIns) self).f = arg1;
                    o0 = api.G7.KotlinBuiltIns$a.$allocate();
                    ((api.G7.KotlinBuiltIns$a) o0).$init(self);
                    o0 = ((api.z8.StorageManager) arg1).f(o0);
                    ((api.G7.KotlinBuiltIns) self).d = o0;
                    o0 = api.G7.KotlinBuiltIns$b.$allocate();
                    ((api.G7.KotlinBuiltIns$b) o0).$init(self);
                    o0 = ((api.z8.StorageManager) arg1).f(o0);
                    ((api.G7.KotlinBuiltIns) self).c = o0;
                    o0 = api.G7.KotlinBuiltIns$c.$allocate();
                    ((api.G7.KotlinBuiltIns$c) o0).$init(self);
                    arg1 = ((api.z8.StorageManager) arg1).h(o0);
                    ((api.G7.KotlinBuiltIns) self).e = arg1;
                    return;
            }
        }
    }

    /** A(LA8/G;LJ7/H;)LA8/G; */
    public static Object A(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 72;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 73;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    return o0;
                case 6:
                    o1 = api.G7.UnsignedType$o.a;
                    o2 = ((api.J7.Named) arg1).getName();
                    i2 = ((api.G7.UnsignedType$o) o1).b(o2);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    return o0;
                case 8:
                    arg1 = api.q8.DescriptorUtils.k(arg1);
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    return o0;
                case 10:
                    arg1 = ((api.G7.UnsignedType$o) o1).a(arg1);
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    return o0;
                case 12:
                    arg1 = api.J7.x.a(arg2, arg1);
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    return o0;
                case 14:
                    arg1 = ((api.J7.ClassDescriptor) arg1).r();
                    return arg1;
            }
        }
    }

    /** A0(LA8/G;)Z */
    public static int A0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 130;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.F0;
                    o0 = ((api.i8.FqName) o0).j();
                    iA0 = api.G7.KotlinBuiltIns.i0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** B0(LJ7/m;)Z */
    public static int B0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 10;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    i0 = (arg1 instanceof api.J7.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.PackageFragmentDescriptor.class);
                    arg1 = ((api.J7.PackageFragmentDescriptor) arg1).d();
                    o0 = api.G7.StandardNames.x;
                    iA0 = ((api.i8.FqName) arg1).i(o0);
                    return iA0;
                case 5:
                    arg1 = ((api.J7.DeclarationDescriptor) arg1).b();
                    block = 2; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** C0(LA8/G;)Z */
    public static int C0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 143;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.f;
                    iA0 = api.G7.KotlinBuiltIns.m0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** D0(LA8/G;)Z */
    public static int D0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 133;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    i0 = api.G7.KotlinBuiltIns.x0(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 3:
                    i0 = api.G7.KotlinBuiltIns.A0(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 4:
                    i0 = api.G7.KotlinBuiltIns.y0(arg1);
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    iA0 = api.G7.KotlinBuiltIns.z0(arg1);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    block = 9; continue;
                case 8:
                    iA0 = 1;
                case 9:
                    return iA0;
            }
        }
    }

    /** N(LA8/G;)LG7/i; */
    public static Object N(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 93;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = api.G7.KotlinBuiltIns.P(arg1);
                case 5:
                    return arg1;
            }
        }
    }

    /** P(LJ7/m;)LG7/i; */
    public static Object P(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 78;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.J0;
                    o1 = ((api.J7.Named) arg1).getName();
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.G7.StandardNames$a.L0;
                    arg1 = api.m8.DescriptorUtils.m(arg1);
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.G7.PrimitiveType.class);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** S(LJ7/m;)LG7/i; */
    public static Object S(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 77;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.I0;
                    o1 = ((api.J7.Named) arg1).getName();
                    i0 = ((api.java.util.Set) o0).contains(o1);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.G7.StandardNames$a.K0;
                    arg1 = api.m8.DescriptorUtils.m(arg1);
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.G7.PrimitiveType.class);
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA0 = null;
        int i1 = 0, i2 = 0, i4 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 3: block = 2; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                        case 7: block = 2; continue;
                        case 8: block = 2; continue;
                        case 9: block = 1; continue;
                        case 10: block = 1; continue;
                        case 11: block = 2; continue;
                        case 12: block = 1; continue;
                        case 13: block = 2; continue;
                        case 14: block = 1; continue;
                        case 15: block = 2; continue;
                        case 16: block = 1; continue;
                        case 17: block = 1; continue;
                        case 18: block = 2; continue;
                        case 19: block = 2; continue;
                        case 20: block = 2; continue;
                        case 21: block = 2; continue;
                        case 22: block = 2; continue;
                        case 23: block = 2; continue;
                        case 24: block = 2; continue;
                        case 25: block = 2; continue;
                        case 26: block = 2; continue;
                        case 27: block = 2; continue;
                        case 28: block = 2; continue;
                        case 29: block = 2; continue;
                        case 30: block = 2; continue;
                        case 31: block = 2; continue;
                        case 32: block = 2; continue;
                        case 33: block = 2; continue;
                        case 34: block = 2; continue;
                        case 35: block = 2; continue;
                        case 36: block = 2; continue;
                        case 37: block = 2; continue;
                        case 38: block = 2; continue;
                        case 39: block = 2; continue;
                        case 40: block = 2; continue;
                        case 41: block = 2; continue;
                        case 42: block = 2; continue;
                        case 43: block = 2; continue;
                        case 44: block = 2; continue;
                        case 45: block = 2; continue;
                        case 46: block = 2; continue;
                        case 47: block = 1; continue;
                        case 48: block = 2; continue;
                        case 49: block = 2; continue;
                        case 50: block = 2; continue;
                        case 51: block = 2; continue;
                        case 52: block = 2; continue;
                        case 53: block = 2; continue;
                        case 54: block = 1; continue;
                        case 55: block = 2; continue;
                        case 56: block = 2; continue;
                        case 57: block = 2; continue;
                        case 58: block = 2; continue;
                        case 59: block = 2; continue;
                        case 60: block = 2; continue;
                        case 61: block = 2; continue;
                        case 62: block = 2; continue;
                        case 63: block = 2; continue;
                        case 64: block = 2; continue;
                        case 65: block = 2; continue;
                        case 66: block = 2; continue;
                        case 67: block = 2; continue;
                        case 68: block = 1; continue;
                        case 69: block = 2; continue;
                        case 70: block = 2; continue;
                        case 71: block = 2; continue;
                        case 72: block = 1; continue;
                        case 73: block = 1; continue;
                        case 74: block = 1; continue;
                        case 75: block = 2; continue;
                        case 76: block = 1; continue;
                        case 77: block = 1; continue;
                        case 78: block = 1; continue;
                        case 79: block = 1; continue;
                        case 80: block = 1; continue;
                        case 81: block = 1; continue;
                        case 82: block = 2; continue;
                        case 83: block = 1; continue;
                        case 84: block = 1; continue;
                        case 85: block = 2; continue;
                        case 86: block = 1; continue;
                        case 87: block = 2; continue;
                        case 88: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 3: block = 5; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 5; continue;
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                        case 10: block = 4; continue;
                        case 11: block = 5; continue;
                        case 12: block = 4; continue;
                        case 13: block = 5; continue;
                        case 14: block = 4; continue;
                        case 15: block = 5; continue;
                        case 16: block = 4; continue;
                        case 17: block = 4; continue;
                        case 18: block = 5; continue;
                        case 19: block = 5; continue;
                        case 20: block = 5; continue;
                        case 21: block = 5; continue;
                        case 22: block = 5; continue;
                        case 23: block = 5; continue;
                        case 24: block = 5; continue;
                        case 25: block = 5; continue;
                        case 26: block = 5; continue;
                        case 27: block = 5; continue;
                        case 28: block = 5; continue;
                        case 29: block = 5; continue;
                        case 30: block = 5; continue;
                        case 31: block = 5; continue;
                        case 32: block = 5; continue;
                        case 33: block = 5; continue;
                        case 34: block = 5; continue;
                        case 35: block = 5; continue;
                        case 36: block = 5; continue;
                        case 37: block = 5; continue;
                        case 38: block = 5; continue;
                        case 39: block = 5; continue;
                        case 40: block = 5; continue;
                        case 41: block = 5; continue;
                        case 42: block = 5; continue;
                        case 43: block = 5; continue;
                        case 44: block = 5; continue;
                        case 45: block = 5; continue;
                        case 46: block = 5; continue;
                        case 47: block = 4; continue;
                        case 48: block = 5; continue;
                        case 49: block = 5; continue;
                        case 50: block = 5; continue;
                        case 51: block = 5; continue;
                        case 52: block = 5; continue;
                        case 53: block = 5; continue;
                        case 54: block = 4; continue;
                        case 55: block = 5; continue;
                        case 56: block = 5; continue;
                        case 57: block = 5; continue;
                        case 58: block = 5; continue;
                        case 59: block = 5; continue;
                        case 60: block = 5; continue;
                        case 61: block = 5; continue;
                        case 62: block = 5; continue;
                        case 63: block = 5; continue;
                        case 64: block = 5; continue;
                        case 65: block = 5; continue;
                        case 66: block = 5; continue;
                        case 67: block = 5; continue;
                        case 68: block = 4; continue;
                        case 69: block = 5; continue;
                        case 70: block = 5; continue;
                        case 71: block = 5; continue;
                        case 72: block = 4; continue;
                        case 73: block = 4; continue;
                        case 74: block = 4; continue;
                        case 75: block = 5; continue;
                        case 76: block = 4; continue;
                        case 77: block = 4; continue;
                        case 78: block = 4; continue;
                        case 79: block = 4; continue;
                        case 80: block = 4; continue;
                        case 81: block = 4; continue;
                        case 82: block = 5; continue;
                        case 83: block = 4; continue;
                        case 84: block = 4; continue;
                        case 85: block = 5; continue;
                        case 86: block = 4; continue;
                        case 87: block = 5; continue;
                        case 88: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/builtins/KotlinBuiltIns";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 25; continue;
                        case 2: block = 24; continue;
                        case 3: block = 23; continue;
                        case 4: block = 23; continue;
                        case 5: block = 23; continue;
                        case 6: block = 23; continue;
                        case 7: block = 23; continue;
                        case 8: block = 23; continue;
                        case 9: block = 22; continue;
                        case 10: block = 22; continue;
                        case 11: block = 23; continue;
                        case 12: block = 21; continue;
                        case 13: block = 23; continue;
                        case 14: block = 20; continue;
                        case 15: block = 23; continue;
                        case 16: block = 19; continue;
                        case 17: block = 19; continue;
                        case 18: block = 23; continue;
                        case 19: block = 23; continue;
                        case 20: block = 23; continue;
                        case 21: block = 23; continue;
                        case 22: block = 23; continue;
                        case 23: block = 23; continue;
                        case 24: block = 23; continue;
                        case 25: block = 23; continue;
                        case 26: block = 23; continue;
                        case 27: block = 23; continue;
                        case 28: block = 23; continue;
                        case 29: block = 23; continue;
                        case 30: block = 23; continue;
                        case 31: block = 23; continue;
                        case 32: block = 23; continue;
                        case 33: block = 23; continue;
                        case 34: block = 23; continue;
                        case 35: block = 23; continue;
                        case 36: block = 23; continue;
                        case 37: block = 23; continue;
                        case 38: block = 23; continue;
                        case 39: block = 23; continue;
                        case 40: block = 23; continue;
                        case 41: block = 23; continue;
                        case 42: block = 23; continue;
                        case 43: block = 23; continue;
                        case 44: block = 23; continue;
                        case 45: block = 23; continue;
                        case 46: block = 23; continue;
                        case 47: block = 18; continue;
                        case 48: block = 23; continue;
                        case 49: block = 23; continue;
                        case 50: block = 23; continue;
                        case 51: block = 23; continue;
                        case 52: block = 23; continue;
                        case 53: block = 23; continue;
                        case 54: block = 19; continue;
                        case 55: block = 23; continue;
                        case 56: block = 23; continue;
                        case 57: block = 23; continue;
                        case 58: block = 23; continue;
                        case 59: block = 23; continue;
                        case 60: block = 23; continue;
                        case 61: block = 23; continue;
                        case 62: block = 23; continue;
                        case 63: block = 23; continue;
                        case 64: block = 23; continue;
                        case 65: block = 23; continue;
                        case 66: block = 23; continue;
                        case 67: block = 23; continue;
                        case 68: block = 17; continue;
                        case 69: block = 23; continue;
                        case 70: block = 23; continue;
                        case 71: block = 23; continue;
                        case 72: block = 16; continue;
                        case 73: block = 25; continue;
                        case 74: block = 15; continue;
                        case 75: block = 23; continue;
                        case 76: block = 14; continue;
                        case 77: block = 22; continue;
                        case 78: block = 22; continue;
                        case 79: block = 13; continue;
                        case 80: block = 12; continue;
                        case 81: block = 11; continue;
                        case 82: block = 23; continue;
                        case 83: block = 13; continue;
                        case 84: block = 12; continue;
                        case 85: block = 23; continue;
                        case 86: block = 12; continue;
                        case 87: block = 23; continue;
                        case 88: block = 23; continue;
                        case 89: block = 19; continue;
                        case 90: block = 22; continue;
                        case 91: block = 19; continue;
                        case 92: block = 19; continue;
                        case 93: block = 19; continue;
                        case 94: block = 19; continue;
                        case 95: block = 19; continue;
                        case 96: block = 19; continue;
                        case 97: block = 22; continue;
                        case 98: block = 19; continue;
                        case 99: block = 21; continue;
                        case 100: block = 19; continue;
                        case 101: block = 21; continue;
                        case 102: block = 10; continue;
                        case 103: block = 21; continue;
                        case 104: block = 22; continue;
                        case 105: block = 21; continue;
                        case 106: block = 19; continue;
                        case 107: block = 21; continue;
                        case 108: block = 22; continue;
                        case 109: block = 22; continue;
                        case 110: block = 19; continue;
                        case 111: block = 19; continue;
                        case 112: block = 19; continue;
                        case 113: block = 9; continue;
                        case 114: block = 19; continue;
                        case 115: block = 19; continue;
                        case 116: block = 19; continue;
                        case 117: block = 19; continue;
                        case 118: block = 19; continue;
                        case 119: block = 19; continue;
                        case 120: block = 19; continue;
                        case 121: block = 19; continue;
                        case 122: block = 19; continue;
                        case 123: block = 19; continue;
                        case 124: block = 19; continue;
                        case 125: block = 19; continue;
                        case 126: block = 19; continue;
                        case 127: block = 19; continue;
                        case 128: block = 19; continue;
                        case 129: block = 19; continue;
                        case 130: block = 19; continue;
                        case 131: block = 19; continue;
                        case 132: block = 19; continue;
                        case 133: block = 19; continue;
                        case 134: block = 19; continue;
                        case 135: block = 19; continue;
                        case 136: block = 21; continue;
                        case 137: block = 19; continue;
                        case 138: block = 19; continue;
                        case 139: block = 19; continue;
                        case 140: block = 19; continue;
                        case 141: block = 19; continue;
                        case 142: block = 19; continue;
                        case 143: block = 19; continue;
                        case 144: block = 22; continue;
                        case 145: block = 19; continue;
                        case 146: block = 19; continue;
                        case 147: block = 22; continue;
                        case 148: block = 22; continue;
                        case 149: block = 19; continue;
                        case 150: block = 22; continue;
                        case 151: block = 19; continue;
                        case 152: block = 19; continue;
                        case 153: block = 19; continue;
                        case 154: block = 19; continue;
                        case 155: block = 19; continue;
                        case 156: block = 19; continue;
                        case 157: block = 19; continue;
                        case 158: block = 22; continue;
                        case 159: block = 22; continue;
                        case 160: block = 22; continue;
                        case 161: block = 22; continue;
                        case 162: block = 8; continue;
                        case 163: block = 19; continue;
                    }
                case 7:
                    o5 = "storageManager";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 8:
                    o5 = "declarationDescriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 9:
                    o5 = "classDescriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 10:
                    o5 = "typeConstructor";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 11:
                    o5 = "annotations";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 12:
                    o5 = "argument";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 13:
                    o5 = "projectionType";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 14:
                    o5 = "kotlinType";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 15:
                    o5 = "primitiveType";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 16:
                    o5 = "notNullArrayType";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 17:
                    o5 = "arrayType";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 18:
                    o5 = "classSimpleName";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 19:
                    o5 = "type";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 20:
                    o5 = "simpleName";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 21:
                    o5 = "fqName";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 22:
                    o5 = "descriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 23:
                    ((Object[]) o2)[i4] = o3;
                    block = 26; continue;
                case 24:
                    o5 = "computation";
                    ((Object[]) o2)[i4] = o5;
                    block = 26; continue;
                case 25:
                    o5 = "module";
                    ((Object[]) o2)[i4] = o5;
                case 26:
                    o4 = "getBuiltInClassByFqName";
                    o5 = "getBuiltInClassByName";
                    o6 = "getBuiltInTypeByClassName";
                    o7 = "getPrimitiveKotlinType";
                    o8 = "getArrayElementType";
                    o9 = "getPrimitiveArrayKotlinType";
                    o10 = "getArrayType";
                    o11 = "getEnumType";
                    i12 = 1;
                    switch (arg1) {
                        case 3: block = 89; continue;
                        case 4: block = 88; continue;
                        case 5: block = 87; continue;
                        case 6: block = 86; continue;
                        case 7: block = 85; continue;
                        case 8: block = 84; continue;
                        case 9: block = 27; continue;
                        case 10: block = 27; continue;
                        case 11: block = 83; continue;
                        case 12: block = 27; continue;
                        case 13: block = 82; continue;
                        case 14: block = 27; continue;
                        case 15: block = 81; continue;
                        case 16: block = 27; continue;
                        case 17: block = 27; continue;
                        case 18: block = 80; continue;
                        case 19: block = 79; continue;
                        case 20: block = 78; continue;
                        case 21: block = 77; continue;
                        case 22: block = 76; continue;
                        case 23: block = 75; continue;
                        case 24: block = 74; continue;
                        case 25: block = 73; continue;
                        case 26: block = 72; continue;
                        case 27: block = 71; continue;
                        case 28: block = 70; continue;
                        case 29: block = 69; continue;
                        case 30: block = 68; continue;
                        case 31: block = 67; continue;
                        case 32: block = 66; continue;
                        case 33: block = 65; continue;
                        case 34: block = 64; continue;
                        case 35: block = 63; continue;
                        case 36: block = 62; continue;
                        case 37: block = 61; continue;
                        case 38: block = 60; continue;
                        case 39: block = 59; continue;
                        case 40: block = 58; continue;
                        case 41: block = 57; continue;
                        case 42: block = 56; continue;
                        case 43: block = 55; continue;
                        case 44: block = 54; continue;
                        case 45: block = 53; continue;
                        case 46: block = 52; continue;
                        case 47: block = 27; continue;
                        case 48: block = 51; continue;
                        case 49: block = 50; continue;
                        case 50: block = 49; continue;
                        case 51: block = 48; continue;
                        case 52: block = 47; continue;
                        case 53: block = 46; continue;
                        case 54: block = 27; continue;
                        case 55: block = 45; continue;
                        case 56: block = 44; continue;
                        case 57: block = 43; continue;
                        case 58: block = 42; continue;
                        case 59: block = 41; continue;
                        case 60: block = 40; continue;
                        case 61: block = 39; continue;
                        case 62: block = 38; continue;
                        case 63: block = 37; continue;
                        case 64: block = 36; continue;
                        case 65: block = 35; continue;
                        case 66: block = 34; continue;
                        case 67: block = 33; continue;
                        case 68: block = 27; continue;
                        case 69: block = 32; continue;
                        case 70: block = 32; continue;
                        case 71: block = 32; continue;
                        case 72: block = 27; continue;
                        case 73: block = 27; continue;
                        case 74: block = 27; continue;
                        case 75: block = 31; continue;
                        case 76: block = 27; continue;
                        case 77: block = 27; continue;
                        case 78: block = 27; continue;
                        case 79: block = 27; continue;
                        case 80: block = 27; continue;
                        case 81: block = 27; continue;
                        case 82: block = 30; continue;
                        case 83: block = 27; continue;
                        case 84: block = 27; continue;
                        case 85: block = 30; continue;
                        case 86: block = 27; continue;
                        case 87: block = 29; continue;
                        case 88: block = 28; continue;
                    }
                case 27:
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 28:
                    o3 = "getAnnotationType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 29:
                    ((Object[]) o2)[i12] = o11;
                    block = 90; continue;
                case 30:
                    ((Object[]) o2)[i12] = o10;
                    block = 90; continue;
                case 31:
                    ((Object[]) o2)[i12] = o9;
                    block = 90; continue;
                case 32:
                    ((Object[]) o2)[i12] = o8;
                    block = 90; continue;
                case 33:
                    o3 = "getIterableType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 34:
                    o3 = "getStringType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 35:
                    o3 = "getUnitType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 36:
                    o3 = "getBooleanType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 37:
                    o3 = "getCharType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 38:
                    o3 = "getDoubleType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 39:
                    o3 = "getFloatType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 40:
                    o3 = "getLongType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 41:
                    o3 = "getIntType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 42:
                    o3 = "getShortType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 43:
                    o3 = "getByteType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 44:
                    o3 = "getNumberType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 45:
                    ((Object[]) o2)[i12] = o7;
                    block = 90; continue;
                case 46:
                    o3 = "getDefaultBound";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 47:
                    o3 = "getNullableAnyType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 48:
                    o3 = "getAnyType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 49:
                    o3 = "getNullableNothingType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 50:
                    o3 = "getNothingType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 51:
                    ((Object[]) o2)[i12] = o6;
                    block = 90; continue;
                case 52:
                    o3 = "getMutableListIterator";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 53:
                    o3 = "getListIterator";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 54:
                    o3 = "getMutableMapEntry";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 55:
                    o3 = "getMapEntry";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 56:
                    o3 = "getMutableMap";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 57:
                    o3 = "getMap";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 58:
                    o3 = "getMutableSet";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 59:
                    o3 = "getSet";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 60:
                    o3 = "getMutableList";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 61:
                    o3 = "getList";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 62:
                    o3 = "getMutableCollection";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 63:
                    o3 = "getCollection";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 64:
                    o3 = "getMutableIterator";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 65:
                    o3 = "getMutableIterable";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 66:
                    o3 = "getIterable";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 67:
                    o3 = "getIterator";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 68:
                    o3 = "getKMutableProperty2";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 69:
                    o3 = "getKMutableProperty1";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 70:
                    o3 = "getKMutableProperty0";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 71:
                    o3 = "getKProperty2";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 72:
                    o3 = "getKProperty1";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 73:
                    o3 = "getKProperty0";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 74:
                    o3 = "getKProperty";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 75:
                    o3 = "getKCallable";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 76:
                    o3 = "getKType";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 77:
                    o3 = "getKClass";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 78:
                    o3 = "getKSuspendFunction";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 79:
                    o3 = "getKFunction";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 80:
                    o3 = "getSuspendFunction";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 81:
                    ((Object[]) o2)[i12] = o5;
                    block = 90; continue;
                case 82:
                    ((Object[]) o2)[i12] = o4;
                    block = 90; continue;
                case 83:
                    o3 = "getBuiltInsPackageScope";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 84:
                    o3 = "getBuiltInPackagesImportedByDefault";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 85:
                    o3 = "getBuiltInsModule";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 86:
                    o3 = "getStorageManager";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 87:
                    o3 = "getClassDescriptorFactories";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 88:
                    o3 = "getPlatformDependentDeclarationFilter";
                    ((Object[]) o2)[i12] = o3;
                    block = 90; continue;
                case 89:
                    o3 = "getAdditionalClassPartsProvider";
                    ((Object[]) o2)[i12] = o3;
                case 90:
                    switch (arg1) {
                        case 1: block = 171; continue;
                        case 2: block = 170; continue;
                        case 3: block = 172; continue;
                        case 4: block = 172; continue;
                        case 5: block = 172; continue;
                        case 6: block = 172; continue;
                        case 7: block = 172; continue;
                        case 8: block = 172; continue;
                        case 9: block = 169; continue;
                        case 10: block = 168; continue;
                        case 11: block = 172; continue;
                        case 12: block = 167; continue;
                        case 13: block = 172; continue;
                        case 14: block = 166; continue;
                        case 15: block = 172; continue;
                        case 16: block = 165; continue;
                        case 17: block = 164; continue;
                        case 18: block = 172; continue;
                        case 19: block = 172; continue;
                        case 20: block = 172; continue;
                        case 21: block = 172; continue;
                        case 22: block = 172; continue;
                        case 23: block = 172; continue;
                        case 24: block = 172; continue;
                        case 25: block = 172; continue;
                        case 26: block = 172; continue;
                        case 27: block = 172; continue;
                        case 28: block = 172; continue;
                        case 29: block = 172; continue;
                        case 30: block = 172; continue;
                        case 31: block = 172; continue;
                        case 32: block = 172; continue;
                        case 33: block = 172; continue;
                        case 34: block = 172; continue;
                        case 35: block = 172; continue;
                        case 36: block = 172; continue;
                        case 37: block = 172; continue;
                        case 38: block = 172; continue;
                        case 39: block = 172; continue;
                        case 40: block = 172; continue;
                        case 41: block = 172; continue;
                        case 42: block = 172; continue;
                        case 43: block = 172; continue;
                        case 44: block = 172; continue;
                        case 45: block = 172; continue;
                        case 46: block = 172; continue;
                        case 47: block = 163; continue;
                        case 48: block = 172; continue;
                        case 49: block = 172; continue;
                        case 50: block = 172; continue;
                        case 51: block = 172; continue;
                        case 52: block = 172; continue;
                        case 53: block = 172; continue;
                        case 54: block = 162; continue;
                        case 55: block = 172; continue;
                        case 56: block = 172; continue;
                        case 57: block = 172; continue;
                        case 58: block = 172; continue;
                        case 59: block = 172; continue;
                        case 60: block = 172; continue;
                        case 61: block = 172; continue;
                        case 62: block = 172; continue;
                        case 63: block = 172; continue;
                        case 64: block = 172; continue;
                        case 65: block = 172; continue;
                        case 66: block = 172; continue;
                        case 67: block = 172; continue;
                        case 68: block = 161; continue;
                        case 69: block = 172; continue;
                        case 70: block = 172; continue;
                        case 71: block = 172; continue;
                        case 72: block = 160; continue;
                        case 73: block = 160; continue;
                        case 74: block = 159; continue;
                        case 75: block = 172; continue;
                        case 76: block = 158; continue;
                        case 77: block = 157; continue;
                        case 78: block = 156; continue;
                        case 79: block = 155; continue;
                        case 80: block = 155; continue;
                        case 81: block = 155; continue;
                        case 82: block = 172; continue;
                        case 83: block = 155; continue;
                        case 84: block = 155; continue;
                        case 85: block = 172; continue;
                        case 86: block = 154; continue;
                        case 87: block = 172; continue;
                        case 88: block = 172; continue;
                        case 89: block = 153; continue;
                        case 90: block = 152; continue;
                        case 91: block = 152; continue;
                        case 92: block = 151; continue;
                        case 93: block = 150; continue;
                        case 94: block = 157; continue;
                        case 95: block = 149; continue;
                        case 96: block = 148; continue;
                        case 97: block = 147; continue;
                        case 98: block = 146; continue;
                        case 99: block = 146; continue;
                        case 100: block = 146; continue;
                        case 101: block = 146; continue;
                        case 102: block = 145; continue;
                        case 103: block = 145; continue;
                        case 104: block = 144; continue;
                        case 105: block = 144; continue;
                        case 106: block = 143; continue;
                        case 107: block = 143; continue;
                        case 108: block = 142; continue;
                        case 109: block = 141; continue;
                        case 110: block = 141; continue;
                        case 111: block = 140; continue;
                        case 112: block = 139; continue;
                        case 113: block = 140; continue;
                        case 114: block = 138; continue;
                        case 115: block = 137; continue;
                        case 116: block = 136; continue;
                        case 117: block = 135; continue;
                        case 118: block = 134; continue;
                        case 119: block = 133; continue;
                        case 120: block = 132; continue;
                        case 121: block = 131; continue;
                        case 122: block = 130; continue;
                        case 123: block = 129; continue;
                        case 124: block = 128; continue;
                        case 125: block = 127; continue;
                        case 126: block = 126; continue;
                        case 127: block = 125; continue;
                        case 128: block = 124; continue;
                        case 129: block = 123; continue;
                        case 130: block = 122; continue;
                        case 131: block = 121; continue;
                        case 132: block = 120; continue;
                        case 133: block = 119; continue;
                        case 134: block = 118; continue;
                        case 135: block = 117; continue;
                        case 136: block = 117; continue;
                        case 137: block = 116; continue;
                        case 138: block = 115; continue;
                        case 139: block = 114; continue;
                        case 140: block = 113; continue;
                        case 141: block = 112; continue;
                        case 142: block = 111; continue;
                        case 143: block = 110; continue;
                        case 144: block = 109; continue;
                        case 145: block = 108; continue;
                        case 146: block = 107; continue;
                        case 147: block = 106; continue;
                        case 148: block = 105; continue;
                        case 149: block = 105; continue;
                        case 150: block = 104; continue;
                        case 151: block = 104; continue;
                        case 152: block = 103; continue;
                        case 153: block = 102; continue;
                        case 154: block = 101; continue;
                        case 155: block = 100; continue;
                        case 156: block = 99; continue;
                        case 157: block = 98; continue;
                        case 158: block = 97; continue;
                        case 159: block = 96; continue;
                        case 160: block = 95; continue;
                        case 161: block = 94; continue;
                        case 162: block = 93; continue;
                        case 163: block = 92; continue;
                    }
                case 91:
                    o3 = "<init>";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 92:
                    o3 = "isNotNullOrNullableFunctionSupertype";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 93:
                    o3 = "isDeprecated";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 94:
                    o3 = "isCloneable";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 95:
                    o3 = "isNonPrimitiveArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 96:
                    o3 = "isKClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 97:
                    o3 = "isThrowable";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 98:
                    o3 = "isThrowableOrNullableThrowable";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 99:
                    o3 = "isIterableOrNullableIterable";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 100:
                    o3 = "isMapOrNullableMap";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 101:
                    o3 = "isSetOrNullableSet";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 102:
                    o3 = "isListOrNullableList";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 103:
                    o3 = "isCollectionOrNullableCollection";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 104:
                    o3 = "isComparable";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 105:
                    o3 = "isEnum";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 106:
                    o3 = "isMemberOfAny";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 107:
                    o3 = "isBooleanOrSubtype";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 108:
                    o3 = "isUnitOrNullableUnit";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 109:
                    o3 = "mayReturnNonUnitValue";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 110:
                    o3 = "isUnit";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 111:
                    o3 = "isDefaultBound";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 112:
                    o3 = "isNullableAny";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 113:
                    o3 = "isAnyOrNullableAny";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 114:
                    o3 = "isNothingOrNullableNothing";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 115:
                    o3 = "isNullableNothing";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 116:
                    o3 = "isNothing";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 117:
                    o3 = "isConstructedFromGivenClassAndNotNullable";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 118:
                    o3 = "isDoubleOrNullableDouble";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 119:
                    o3 = "isUnsignedArrayType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 120:
                    o3 = "isULongArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 121:
                    o3 = "isUIntArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 122:
                    o3 = "isUShortArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 123:
                    o3 = "isUByteArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 124:
                    o3 = "isULong";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 125:
                    o3 = "isUInt";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 126:
                    o3 = "isUShort";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 127:
                    o3 = "isUByte";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 128:
                    o3 = "isDouble";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 129:
                    o3 = "isFloatOrNullableFloat";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 130:
                    o3 = "isFloat";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 131:
                    o3 = "isShort";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 132:
                    o3 = "isLongOrNullableLong";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 133:
                    o3 = "isLong";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 134:
                    o3 = "isByte";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 135:
                    o3 = "isInt";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 136:
                    o3 = "isCharOrNullableChar";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 137:
                    o3 = "isChar";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 138:
                    o3 = "isNumber";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 139:
                    o3 = "isBooleanOrNullableBoolean";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 140:
                    o3 = "isBoolean";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 141:
                    o3 = "isAny";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 142:
                    o3 = "isSpecialClassWithNoSupertypes";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 143:
                    o3 = "isNotNullConstructedFromGivenClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 144:
                    o3 = "classFqNameEquals";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 145:
                    o3 = "isTypeConstructorForGivenClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 146:
                    o3 = "isConstructedFromGivenClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 147:
                    o3 = "isPrimitiveClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 148:
                    o3 = "isPrimitiveTypeOrNullablePrimitiveType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 149:
                    o3 = "isPrimitiveType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 150:
                    o3 = "getPrimitiveArrayElementType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 151:
                    o3 = "isPrimitiveArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 152:
                    o3 = "isArrayOrPrimitiveArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 153:
                    o3 = "isArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 154:
                    ((Object[]) o2)[i1] = o11;
                    block = 172; continue;
                case 155:
                    ((Object[]) o2)[i1] = o10;
                    block = 172; continue;
                case 156:
                    o3 = "getPrimitiveArrayType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 157:
                    o3 = "getPrimitiveType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 158:
                    o3 = "getPrimitiveArrayKotlinTypeByPrimitiveKotlinType";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 159:
                    ((Object[]) o2)[i1] = o9;
                    block = 172; continue;
                case 160:
                    o3 = "getElementTypeForUnsignedArray";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 161:
                    ((Object[]) o2)[i1] = o8;
                    block = 172; continue;
                case 162:
                    ((Object[]) o2)[i1] = o7;
                    block = 172; continue;
                case 163:
                    ((Object[]) o2)[i1] = o6;
                    block = 172; continue;
                case 164:
                    o3 = "getPrimitiveArrayClassDescriptor";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 165:
                    o3 = "getPrimitiveClassDescriptor";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 166:
                    ((Object[]) o2)[i1] = o5;
                    block = 172; continue;
                case 167:
                    ((Object[]) o2)[i1] = o4;
                    block = 172; continue;
                case 168:
                    o3 = "isUnderKotlinPackage";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 169:
                    o3 = "isBuiltIn";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 170:
                    o3 = "setPostponedBuiltinsModuleComputation";
                    ((Object[]) o2)[i1] = o3;
                    block = 172; continue;
                case 171:
                    o3 = "setBuiltInsModule";
                    ((Object[]) o2)[i1] = o3;
                case 172:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 3: block = 174; continue;
                        case 4: block = 174; continue;
                        case 5: block = 174; continue;
                        case 6: block = 174; continue;
                        case 7: block = 174; continue;
                        case 8: block = 174; continue;
                        case 9: block = 173; continue;
                        case 10: block = 173; continue;
                        case 11: block = 174; continue;
                        case 12: block = 173; continue;
                        case 13: block = 174; continue;
                        case 14: block = 173; continue;
                        case 15: block = 174; continue;
                        case 16: block = 173; continue;
                        case 17: block = 173; continue;
                        case 18: block = 174; continue;
                        case 19: block = 174; continue;
                        case 20: block = 174; continue;
                        case 21: block = 174; continue;
                        case 22: block = 174; continue;
                        case 23: block = 174; continue;
                        case 24: block = 174; continue;
                        case 25: block = 174; continue;
                        case 26: block = 174; continue;
                        case 27: block = 174; continue;
                        case 28: block = 174; continue;
                        case 29: block = 174; continue;
                        case 30: block = 174; continue;
                        case 31: block = 174; continue;
                        case 32: block = 174; continue;
                        case 33: block = 174; continue;
                        case 34: block = 174; continue;
                        case 35: block = 174; continue;
                        case 36: block = 174; continue;
                        case 37: block = 174; continue;
                        case 38: block = 174; continue;
                        case 39: block = 174; continue;
                        case 40: block = 174; continue;
                        case 41: block = 174; continue;
                        case 42: block = 174; continue;
                        case 43: block = 174; continue;
                        case 44: block = 174; continue;
                        case 45: block = 174; continue;
                        case 46: block = 174; continue;
                        case 47: block = 173; continue;
                        case 48: block = 174; continue;
                        case 49: block = 174; continue;
                        case 50: block = 174; continue;
                        case 51: block = 174; continue;
                        case 52: block = 174; continue;
                        case 53: block = 174; continue;
                        case 54: block = 173; continue;
                        case 55: block = 174; continue;
                        case 56: block = 174; continue;
                        case 57: block = 174; continue;
                        case 58: block = 174; continue;
                        case 59: block = 174; continue;
                        case 60: block = 174; continue;
                        case 61: block = 174; continue;
                        case 62: block = 174; continue;
                        case 63: block = 174; continue;
                        case 64: block = 174; continue;
                        case 65: block = 174; continue;
                        case 66: block = 174; continue;
                        case 67: block = 174; continue;
                        case 68: block = 173; continue;
                        case 69: block = 174; continue;
                        case 70: block = 174; continue;
                        case 71: block = 174; continue;
                        case 72: block = 173; continue;
                        case 73: block = 173; continue;
                        case 74: block = 173; continue;
                        case 75: block = 174; continue;
                        case 76: block = 173; continue;
                        case 77: block = 173; continue;
                        case 78: block = 173; continue;
                        case 79: block = 173; continue;
                        case 80: block = 173; continue;
                        case 81: block = 173; continue;
                        case 82: block = 174; continue;
                        case 83: block = 173; continue;
                        case 84: block = 173; continue;
                        case 85: block = 174; continue;
                        case 86: block = 173; continue;
                        case 87: block = 174; continue;
                        case 88: block = 174; continue;
                    }
                case 173:
                    oA0 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA0).$init(o0);
                    block = 175; continue;
                case 174:
                    oA0 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) oA0).$init(o0);
                case 175:
                    throw (Throwable) oA0;
            }
        }
    }

    /** a0(LJ7/e;)Z */
    public static int a0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 109;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.b;
                    iA0 = api.G7.KotlinBuiltIns.e(arg1, o0);
                    return iA0;
            }
        }
    }

    /** b(LG7/h;Ljava/lang/String;)LA8/O; */
    public static Object b(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.G7.KotlinBuiltIns) arg1).q(arg2);
        return arg1;
    }

    /** b0(LA8/G;)Z */
    public static int b0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 140;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.b;
                    iA0 = api.G7.KotlinBuiltIns.h0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** c(LG7/h;)LM7/x; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.G7.KotlinBuiltIns) arg1).a;
        return arg1;
    }

    /** c0(LA8/G;)Z */
    public static int c0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 89;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.i;
                    iA0 = api.G7.KotlinBuiltIns.h0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** d(LG7/h;LM7/x;)LM7/x; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        ((api.G7.KotlinBuiltIns) arg1).a = arg2;
        return arg2;
    }

    /** d0(LA8/G;)Z */
    public static int d0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 91;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    i0 = api.G7.KotlinBuiltIns.c0(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    iA0 = api.G7.KotlinBuiltIns.q0(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                case 7:
                    return iA0;
            }
        }
    }

    /** e(LJ7/h;Li8/d;)Z */
    public static int e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 104;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 105;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    o0 = ((api.J7.Named) arg1).getName();
                    o1 = ((api.i8.FqNameUnsafe) arg2).i();
                    i0 = ((api.i8.Name) o0).$equals(o1);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    arg1 = api.m8.DescriptorUtils.m(arg1);
                    iA0 = ((api.i8.FqNameUnsafe) arg2).$equals(arg1);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    iA0 = 1;
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return iA0;
            }
        }
    }

    /** e0(LJ7/e;)Z */
    public static int e0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 90;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.i;
                    i0 = api.G7.KotlinBuiltIns.e(arg1, o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    arg1 = api.G7.KotlinBuiltIns.P(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                case 7:
                    return iA0;
            }
        }
    }

    /** f0(LA8/G;)Z */
    public static int f0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 111;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.j;
                    iA0 = api.G7.KotlinBuiltIns.i0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** g0(LJ7/m;)Z */
    public static int g0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 9;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.BuiltInsPackageFragment.class;
                    i1 = 0;
                    o1 = null;
                    arg1 = api.m8.DescriptorUtils.r(arg1, o0, i1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** h0(LA8/G;Li8/d;)Z */
    public static int h0(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 98;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 99;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    iA0 = api.G7.KotlinBuiltIns.w0(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** i0(LA8/G;Li8/d;)Z */
    public static int i0(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 135;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 136;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    iA1 = api.G7.KotlinBuiltIns.h0(arg1, arg2);
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    iA0 = ((api.A8.KotlinType$G) arg1).K0();
                    if (iA0 != 0) { block = 7; continue; }
                case 6:
                    iA0 = 1;
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return iA0;
            }
        }
    }

    /** j0(LA8/G;)Z */
    public static int j0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 142;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    iA0 = api.G7.KotlinBuiltIns.p0(arg1);
                    return iA0;
            }
        }
    }

    /** k0(LJ7/m;)Z */
    public static int k0(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 162;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = ((api.J7.DeclarationDescriptor) arg1).a();
                    o0 = ((api.K7.Annotations$a) o0).getAnnotations();
                    o1 = api.G7.StandardNames$a.y;
                    i0 = ((api.K7.Annotations$g) o0).E0(o1);
                    i1 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = (arg1 instanceof api.J7.PropertyDescriptor ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.PropertyDescriptor.class);
                    i0 = ((api.J7.VariableDescriptor) arg1).c0();
                    o3 = ((api.J7.PropertyDescriptor) arg1).getGetter();
                    arg1 = ((api.J7.PropertyDescriptor) arg1).getSetter();
                    if (o3 == null) { block = 11; continue; }
                case 6:
                    i3 = api.G7.KotlinBuiltIns.k0(o3);
                    if (i3 == 0) { block = 11; continue; }
                case 7:
                    if (i0 == 0) { block = 12; continue; }
                case 8:
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    iA0 = api.G7.KotlinBuiltIns.k0(arg1);
                    if (iA0 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = i2;
                case 12:
                    return i1;
                case 13:
                    return i2;
            }
        }
    }

    /** l0(LJ7/e;)Z */
    public static int l0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 159;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.j0;
                    iA0 = api.G7.KotlinBuiltIns.e(arg1, o0);
                    return iA0;
            }
        }
    }

    /** m0(LA8/G;Li8/d;)Z */
    public static int m0(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 106;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 107;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    i0 = ((api.A8.KotlinType$G) arg1).K0();
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    iA0 = api.G7.KotlinBuiltIns.h0(arg1, arg2);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    iA0 = 1;
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return iA0;
            }
        }
    }

    /** n0(LA8/G;)Z */
    public static int n0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 137;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    i0 = api.G7.KotlinBuiltIns.o0(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = api.A8.TypeUtils.l(arg1);
                    if (iA0 != 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** o0(LA8/G;)Z */
    public static int o0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 139;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.c;
                    iA0 = api.G7.KotlinBuiltIns.h0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** p0(LA8/G;)Z */
    public static int p0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 141;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    i0 = api.G7.KotlinBuiltIns.b0(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA0 = ((api.A8.KotlinType$G) arg1).K0();
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** q0(LA8/G;)Z */
    public static int q0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 92;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    arg1 = api.G7.KotlinBuiltIns.P(arg1);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** r0(LJ7/e;)Z */
    public static int r0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 97;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = api.G7.KotlinBuiltIns.S(arg1);
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                case 5:
                    return iA0;
            }
        }
    }

    /** s0(LA8/G;)Z */
    public static int s0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 95;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    i0 = ((api.A8.KotlinType$G) arg1).K0();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    iA0 = api.G7.KotlinBuiltIns.t0(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** t0(LA8/G;)Z */
    public static int t0(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 96;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = ((api.A8.KotlinType$G) arg1).J0();
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    iA0 = api.G7.KotlinBuiltIns.r0(arg1);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    iA0 = 1;
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                case 6:
                    return iA0;
            }
        }
    }

    /** u0(LJ7/e;)Z */
    public static int u0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 108;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.b;
                    i0 = api.G7.KotlinBuiltIns.e(arg1, o0);
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    o0 = api.G7.StandardNames$a.c;
                    iA0 = api.G7.KotlinBuiltIns.e(arg1, o0);
                    if (iA0 == 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    iA0 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 6:
                    iA0 = 1;
                case 7:
                    return iA0;
            }
        }
    }

    /** v0(LA8/G;)Z */
    public static int v0(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = api.G7.StandardNames$a.h;
                    iA0 = api.G7.KotlinBuiltIns.m0(arg1, o0);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** w0(LA8/h0;Li8/d;)Z */
    public static int w0(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 102;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 103;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    arg1 = ((api.A8.TypeConstructor) arg1).r();
                    i0 = (arg1 instanceof api.J7.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    iA0 = api.G7.KotlinBuiltIns.e(arg1, arg2);
                    if (iA0 == 0) { block = 7; continue; }
                case 6:
                    iA0 = 1;
                    block = 8; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                case 8:
                    return iA0;
            }
        }
    }

    /** x0(LA8/G;)Z */
    public static int x0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 129;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.E0;
                    o0 = ((api.i8.FqName) o0).j();
                    iA0 = api.G7.KotlinBuiltIns.i0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** y0(LA8/G;)Z */
    public static int y0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 131;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.G0;
                    o0 = ((api.i8.FqName) o0).j();
                    iA0 = api.G7.KotlinBuiltIns.i0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** z0(LA8/G;)Z */
    public static int z0(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 132;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = api.G7.StandardNames$a.H0;
                    o0 = ((api.i8.FqName) o0).j();
                    iA0 = api.G7.KotlinBuiltIns.i0(arg1, o0);
                    return iA0;
            }
        }
    }

    /** B()LA8/O; */
    public static Object B(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.FLOAT;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 61;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** C(I)LJ7/e; */
    public static Object C(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.G7.StandardNames.b(arg1);
        oA1 = ((api.G7.KotlinBuiltIns) self).p(oA1);
        return oA1;
    }

    /** D()LA8/O; */
    public static Object D(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.INT;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 59;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** E()LJ7/e; */
    public static Object E(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.StandardNames$a.j0;
                    o0 = ((api.i8.FqNameUnsafe) o0).l();
                    o0 = ((api.G7.KotlinBuiltIns) self).o(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 21;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** E0(LM7/x;)V */
    public static void E0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = ((api.G7.KotlinBuiltIns) self).f;
                    o1 = api.G7.KotlinBuiltIns$d.$allocate();
                    ((api.G7.KotlinBuiltIns$d) o1).$init(self, arg1);
                    ((api.z8.StorageManager) o0).e(o1);
                    return;
            }
        }
    }

    /** F()LA8/O; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.LONG;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 60;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** G()LJ7/e; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Nothing";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** H()LA8/O; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).G();
                    o0 = ((api.J7.ClassDescriptor) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 49;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** I()LA8/O; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).i();
                    i1 = 1;
                    o0 = ((api.A8.KotlinType$O) o0).Q0(i1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 52;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** J()LA8/O; */
    public static Object J(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).H();
                    i1 = 1;
                    o0 = ((api.A8.KotlinType$O) o0).Q0(i1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 50;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** K()LJ7/e; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Number";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** L()LA8/O; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).K();
                    o0 = ((api.J7.ClassDescriptor) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 56;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** M()LL7/c; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L7.PlatformDependentDeclarationFilter$b.a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 4;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** O(LG7/i;)LA8/O; */
    public static Object O(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 74;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = ((api.G7.KotlinBuiltIns) self).c;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.G7.KotlinBuiltIns$e.class);
                    o0 = ((api.G7.KotlinBuiltIns$e) o0).a;
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.KotlinType$O.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 75;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** Q(LG7/i;)LJ7/e; */
    public static Object Q(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = ((api.G7.PrimitiveType) arg1).getTypeName();
                    arg1 = ((api.i8.Name) arg1).d();
                    arg1 = ((api.G7.KotlinBuiltIns) self).p(arg1);
                    return arg1;
            }
        }
    }

    /** R(LG7/i;)LA8/O; */
    public static Object R(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 54;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = ((api.G7.KotlinBuiltIns) self).Q(arg1);
                    arg1 = ((api.J7.ClassDescriptor) arg1).r();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 55;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** T()LA8/O; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.SHORT;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 58;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** U()Lz8/n; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).f;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 6;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** V()LJ7/e; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null;
        o0 = "String";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** W()LA8/O; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).V();
                    o0 = ((api.J7.ClassDescriptor) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 66;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** X(I)LJ7/e; */
    public static Object X(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.StandardNames.q;
                    oA1 = api.G7.StandardNames.d(arg1);
                    oA1 = api.i8.Name.j(oA1);
                    oA1 = ((api.i8.FqName) o0).c(oA1);
                    oA1 = ((api.G7.KotlinBuiltIns) self).o(oA1);
                    if (oA1 != null) { block = 2; continue; }
                case 1:
                    i0 = 18;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    return oA1;
            }
        }
    }

    /** Y()LJ7/e; */
    public static Object Y(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Unit";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** Z()LA8/O; */
    public static Object Z(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).Y();
                    o0 = ((api.J7.ClassDescriptor) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 65;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** f(Z)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, oA1 = null;
        int i3 = 0, i8 = 0;
        o0 = api.M7.ModuleDescriptorImpl$x.$allocate();
        o1 = api.G7.KotlinBuiltIns.g;
        o2 = ((api.G7.KotlinBuiltIns) self).f;
        i3 = 0;
        o3 = null;
        ((api.M7.ModuleDescriptorImpl$x) o0).$init(o1, o2, self, o3);
        ((api.G7.KotlinBuiltIns) self).a = o0;
        o1 = api.G7.BuiltInsLoader.a;
        o2 = ((api.G7.BuiltInsLoader$a) o1).a();
        o3 = ((api.G7.KotlinBuiltIns) self).f;
        o4 = ((api.G7.KotlinBuiltIns) self).a;
        o5 = ((api.G7.KotlinBuiltIns) self).v();
        o6 = ((api.G7.KotlinBuiltIns) self).M();
        o7 = ((api.G7.KotlinBuiltIns) self).g();
        i8 = arg1;
        oA1 = ((api.G7.BuiltInsLoader) o2).a(o3, o4, o5, o6, o7, i8);
        ((api.M7.ModuleDescriptorImpl$x) o0).P0(oA1);
        oA1 = ((api.G7.KotlinBuiltIns) self).a;
        o0 = new api.M7.ModuleDescriptorImpl$x[] {(api.M7.ModuleDescriptorImpl$x) oA1};
        ((api.M7.ModuleDescriptorImpl$x) oA1).V0(o0);
        return;
    }

    /** g()LL7/a; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.L7.AdditionalClassPartsProvider$a.a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 3;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** h()LJ7/e; */
    public static Object h(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Any";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** i()LA8/O; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).h();
                    o0 = ((api.J7.ClassDescriptor) o0).r();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 51;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** j()LJ7/e; */
    public static Object j(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Array";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** k(LA8/G;)LA8/G; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 68;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    i0 = api.G7.KotlinBuiltIns.c0(arg1);
                    if (i0 == 0) { block = 8; continue; }
                case 3:
                    o0 = ((api.A8.KotlinType$G) arg1).H0();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 1;
                    if (i0 != i1) { block = 7; continue; }
                case 4:
                    arg1 = ((api.A8.KotlinType$G) arg1).H0();
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.java.util.List) arg1).get(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.A8.TypeProjection.class);
                    arg1 = ((api.A8.TypeProjection) arg1).getType();
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    i0 = 69;
                    api.G7.KotlinBuiltIns.a(i0);
                case 6:
                    return arg1;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) arg1).$init();
                    throw (Throwable) arg1;
                case 8:
                    o0 = api.A8.TypeUtils.n(arg1);
                    o1 = ((api.G7.KotlinBuiltIns) self).c;
                    o1 = ((api.t7.Functions$a) o1).invoke();
                    o1 = bridge.Runtime.cast(o1, api.G7.KotlinBuiltIns$e.class);
                    o1 = ((api.G7.KotlinBuiltIns$e) o1).c;
                    o1 = ((api.java.util.Map) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.A8.KotlinType$G.class);
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    return o1;
                case 10:
                    o1 = api.m8.DescriptorUtils.h(o0);
                    if (o1 == null) { block = 13; continue; }
                case 11:
                    o0 = api.G7.KotlinBuiltIns.A(o0, o1);
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    return o0;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "not array: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** l(LA8/x0;LA8/G;)LA8/O; */
    public static Object l(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 83;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 84;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    o0 = api.K7.Annotations$g.a;
                    o0 = ((api.K7.Annotations$a$g$a) o0).b();
                    arg1 = ((api.G7.KotlinBuiltIns) self).m(arg1, arg2, o0);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    iA2 = 85;
                    api.G7.KotlinBuiltIns.a(iA2);
                case 6:
                    return arg1;
            }
        }
    }

    /** m(LA8/x0;LA8/G;LK7/g;)LA8/O; */
    public static Object m(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 79;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 80;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    i0 = 81;
                    api.G7.KotlinBuiltIns.a(i0);
                case 6:
                    o0 = api.A8.TypeProjectionImpl.$allocate();
                    ((api.A8.TypeProjectionImpl) o0).$init(arg1, arg2);
                    arg1 = api.java.util.Collections.singletonList(o0);
                    arg2 = api.A8.TypeAttributes$e0.b(arg3);
                    arg3 = ((api.G7.KotlinBuiltIns) self).j();
                    arg1 = api.A8.KotlinTypeFactory$H.g(arg2, arg3, arg1);
                    if (arg1 != null) { block = 8; continue; }
                case 7:
                    iA2 = 82;
                    api.G7.KotlinBuiltIns.a(iA2);
                case 8:
                    return arg1;
            }
        }
    }

    /** n()LA8/O; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.BOOLEAN;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 64;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** o(Li8/c;)LJ7/e; */
    public static Object o(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 12;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = ((api.G7.KotlinBuiltIns) self).r();
                    o1 = api.R7.LookupLocation$d.FROM_BUILTINS;
                    arg1 = api.J7.s.d(o0, arg1, o1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 13;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** p(Ljava/lang/String;)LJ7/e; */
    public static Object p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 14;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    o0 = ((api.G7.KotlinBuiltIns) self).e;
                    arg1 = api.i8.Name.j(arg1);
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.ClassDescriptor.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 15;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/String;)LA8/O; */
    public static Object q(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 47;
                    api.G7.KotlinBuiltIns.a(i0);
                case 2:
                    arg1 = ((api.G7.KotlinBuiltIns) self).p(arg1);
                    arg1 = ((api.J7.ClassDescriptor) arg1).r();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 48;
                    api.G7.KotlinBuiltIns.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** r()LM7/x; */
    public static Object r(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).a;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.G7.KotlinBuiltIns) self).b;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.M7.ModuleDescriptorImpl$x.class);
                    ((api.G7.KotlinBuiltIns) self).a = o0;
                case 2:
                    o0 = ((api.G7.KotlinBuiltIns) self).a;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    i1 = 7;
                    api.G7.KotlinBuiltIns.a(i1);
                case 4:
                    return o0;
            }
        }
    }

    /** s()Lt8/h; */
    public static Object s(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).r();
                    o1 = api.G7.StandardNames.y;
                    o0 = ((api.M7.ModuleDescriptorImpl$x) o0).n0(o1);
                    o0 = ((api.J7.PackageViewDescriptor) o0).p();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 11;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** t()LA8/O; */
    public static Object t(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.BYTE;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 57;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** u()LA8/O; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.CHAR;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 63;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** v()Ljava/lang/Iterable; */
    public static Object v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.H7.BuiltInFictitiousFunctionClassFactory.$allocate();
                    o1 = ((api.G7.KotlinBuiltIns) self).f;
                    o2 = ((api.G7.KotlinBuiltIns) self).r();
                    ((api.H7.BuiltInFictitiousFunctionClassFactory) o0).$init(o1, o2);
                    o0 = api.java.util.Collections.singletonList(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 5;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** w()LJ7/e; */
    public static Object w(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.StandardNames$a.V;
                    o0 = ((api.G7.KotlinBuiltIns) self).o(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 35;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** x()LJ7/e; */
    public static Object x(Object self) throws Throwable {
        Object o0 = null;
        o0 = "Comparable";
        o0 = ((api.G7.KotlinBuiltIns) self).p(o0);
        return o0;
    }

    /** y()LA8/O; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.G7.KotlinBuiltIns) self).I();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 53;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }

    /** z()LA8/O; */
    public static Object z(Object self) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.G7.PrimitiveType.DOUBLE;
                    o0 = ((api.G7.KotlinBuiltIns) self).R(o0);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i1 = 62;
                    api.G7.KotlinBuiltIns.a(i1);
                case 2:
                    return o0;
            }
        }
    }
}
