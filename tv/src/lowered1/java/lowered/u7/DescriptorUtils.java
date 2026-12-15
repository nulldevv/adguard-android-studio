package lowered.u7;

/** DescriptorUtils.java (u7.f) */
public final class DescriptorUtils {
    /** Lq7/c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.q7.FqName.$allocate();
        o1 = "kotlin.jvm.JvmName";
        ((api.q7.FqName) o0).$init(o1);
        api.u7.DescriptorUtils.a = o0;
        return;
    }

    /** A(LR6/m;)Z */
    public static int A(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.R6.ClassKind.ENUM_CLASS;
        iA0 = api.u7.DescriptorUtils.D(arg1, o0);
        return iA0;
    }

    /** B(LR6/m;)Z */
    public static int B(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 36;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = api.R6.ClassKind.ENUM_ENTRY;
                    iA0 = api.u7.DescriptorUtils.D(arg1, o0);
                    return iA0;
            }
        }
    }

    /** C(LR6/m;)Z */
    public static int C(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.R6.ClassKind.INTERFACE;
        iA0 = api.u7.DescriptorUtils.D(arg1, o0);
        return iA0;
    }

    /** D(LR6/m;LR6/f;)Z */
    public static int D(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 37;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).j();
                    if (arg1 != arg2) { block = 5; continue; }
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

    /** E(LR6/m;)Z */
    public static int E(Object arg1) throws Throwable {
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    i1 = api.u7.DescriptorUtils.u(arg1);
                    if (i1 != 0) { block = 7; continue; }
                case 4:
                    i1 = api.u7.DescriptorUtils.y(arg1);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    block = 2; continue;
                case 7:
                    return i0;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** F(LI7/G;LR6/m;)Z */
    public static int F(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 30;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 31;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    if (arg1 == null) { block = 9; continue; }
                case 5:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).a();
                    i0 = (arg1 instanceof api.R6.ClassifierDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 6:
                    i0 = (arg2 instanceof api.R6.ClassifierDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.R6.ClassifierDescriptor.class);
                    arg2 = ((api.R6.ClassifierDescriptor) arg2).h();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassifierDescriptor.class);
                    arg1 = ((api.R6.ClassifierDescriptor) arg1).h();
                    iA0 = ((api.java.lang.Object) arg2).$equals(arg1);
                    if (iA0 == 0) { block = 9; continue; }
                case 8:
                    iA0 = 1;
                    return iA0;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** G(LR6/m;)Z */
    public static int G(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.ClassKind.CLASS;
                    i0 = api.u7.DescriptorUtils.D(arg1, o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.R6.ClassKind.INTERFACE;
                    i0 = api.u7.DescriptorUtils.D(arg1, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).k();
                    o0 = api.R6.Modality.SEALED;
                    if (arg1 != o0) { block = 4; continue; }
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

    /** H(LR6/e;LR6/e;)Z */
    public static int H(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 28;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 29;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    arg1 = ((api.R6.ClassDescriptor) arg1).r();
                    arg2 = ((api.R6.ClassDescriptor) arg2).a();
                    iA0 = api.u7.DescriptorUtils.I(arg1, arg2);
                    return iA0;
            }
        }
    }

    /** I(LI7/G;LR6/m;)Z */
    public static int I(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 32;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 33;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    i0 = api.u7.DescriptorUtils.F(arg1, arg2);
                    i1 = 1;
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).o();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    i0 = api.u7.DescriptorUtils.I(o0, arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 9:
                    return i1;
                case 10:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }

    /** J(LR6/m;)Z */
    public static int J(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    iA0 = (arg1 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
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

    /** K(LR6/l0;LI7/G;)Z */
    public static int K(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 66;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 67;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    i0 = ((api.R6.VariableDescriptor) arg1).f0();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 15; continue; }
                case 5:
                    i0 = api.I7.KotlinType$I.a(arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 15; continue;
                case 7:
                    i0 = api.I7.TypeUtils.b(arg2);
                    i2 = 1;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    arg1 = api.y7.DescriptorUtils.j(arg1);
                    i0 = api.O6.KotlinBuiltIns.s0(arg2);
                    if (i0 != 0) { block = 14; continue; }
                case 10:
                    o0 = api.J7.KotlinTypeChecker.a;
                    o3 = ((api.O6.KotlinBuiltIns) arg1).W();
                    i3 = ((api.J7.KotlinTypeChecker) o0).b(o3, arg2);
                    if (i3 != 0) { block = 14; continue; }
                case 11:
                    o3 = ((api.O6.KotlinBuiltIns) arg1).K();
                    o3 = ((api.R6.ClassDescriptor) o3).r();
                    i3 = ((api.J7.KotlinTypeChecker) o0).b(o3, arg2);
                    if (i3 != 0) { block = 14; continue; }
                case 12:
                    arg1 = ((api.O6.KotlinBuiltIns) arg1).i();
                    iA0 = ((api.J7.KotlinTypeChecker) o0).b(arg1, arg2);
                    if (iA0 != 0) { block = 14; continue; }
                case 13:
                    iA0 = api.O6.UnsignedType$o.d(arg2);
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    i1 = i2;
                case 15:
                    return i1;
            }
        }
    }

    /** L(LR6/b;)LR6/b; */
    public static Object L(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 59;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = ((api.R6.CallableMemberDescriptor) arg1).j();
                    o1 = api.R6.CallableMemberDescriptor$a.FAKE_OVERRIDE;
                    if (o0 != o1) { block = 6; continue; }
                case 3:
                    o0 = ((api.R6.CallableMemberDescriptor) arg1).e();
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 != 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.util.Collection) o0).iterator();
                    arg1 = ((api.java.util.Iterator) arg1).next();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.CallableMemberDescriptor.class);
                    block = 2; continue;
                case 5:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Fake override should have at least one overridden descriptor: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    return arg1;
            }
        }
    }

    /** M(LR6/q;)LR6/q; */
    public static Object M(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 64;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = (arg1 instanceof api.R6.CallableMemberDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.CallableMemberDescriptor.class);
                    arg1 = api.u7.DescriptorUtils.L(arg1);
                    return arg1;
                case 4:
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    i0 = 65;
                    api.u7.DescriptorUtils.a(i0);
                case 6:
                    return arg1;
            }
        }
    }

    /** a(I)V */
    public static void a(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i4 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    switch (arg1) {
                        case 4: block = 2; continue;
                        case 7: block = 2; continue;
                        case 9: block = 2; continue;
                        case 10: block = 2; continue;
                        case 12: block = 2; continue;
                        case 22: block = 2; continue;
                        case 40: block = 2; continue;
                        case 42: block = 2; continue;
                        case 43: block = 2; continue;
                        case 47: block = 2; continue;
                        case 49: block = 2; continue;
                        case 50: block = 2; continue;
                        case 51: block = 2; continue;
                        case 52: block = 2; continue;
                        case 53: block = 2; continue;
                        case 60: block = 2; continue;
                        case 62: block = 2; continue;
                        case 63: block = 2; continue;
                        case 65: block = 2; continue;
                        case 72: block = 2; continue;
                        case 76: block = 2; continue;
                        case 83: block = 2; continue;
                        case 84: block = 2; continue;
                        case 86: block = 2; continue;
                        case 89: block = 2; continue;
                        case 94: block = 2; continue;
                        case 96: block = 2; continue;
                    }
                case 1:
                    o0 = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                    block = 3; continue;
                case 2:
                    o0 = "@NotNull method %s.%s must not return null";
                case 3:
                    i1 = 2;
                    switch (arg1) {
                        case 4: block = 5; continue;
                        case 7: block = 5; continue;
                        case 9: block = 5; continue;
                        case 10: block = 5; continue;
                        case 12: block = 5; continue;
                        case 22: block = 5; continue;
                        case 40: block = 5; continue;
                        case 42: block = 5; continue;
                        case 43: block = 5; continue;
                        case 47: block = 5; continue;
                        case 49: block = 5; continue;
                        case 50: block = 5; continue;
                        case 51: block = 5; continue;
                        case 52: block = 5; continue;
                        case 53: block = 5; continue;
                        case 60: block = 5; continue;
                        case 62: block = 5; continue;
                        case 63: block = 5; continue;
                        case 65: block = 5; continue;
                        case 72: block = 5; continue;
                        case 76: block = 5; continue;
                        case 83: block = 5; continue;
                        case 84: block = 5; continue;
                        case 86: block = 5; continue;
                        case 89: block = 5; continue;
                        case 94: block = 5; continue;
                        case 96: block = 5; continue;
                    }
                case 4:
                    i2 = 3;
                    block = 6; continue;
                case 5:
                    i2 = i1;
                case 6:
                    o2 = new api.java.lang.Object[i2];
                    o3 = "kotlin/reflect/jvm/internal/impl/resolve/DescriptorUtils";
                    i4 = 0;
                    o4 = null;
                    switch (arg1) {
                        case 1: block = 31; continue;
                        case 2: block = 31; continue;
                        case 3: block = 31; continue;
                        case 4: block = 30; continue;
                        case 5: block = 31; continue;
                        case 6: block = 31; continue;
                        case 7: block = 30; continue;
                        case 8: block = 31; continue;
                        case 9: block = 30; continue;
                        case 10: block = 30; continue;
                        case 11: block = 31; continue;
                        case 12: block = 30; continue;
                        case 13: block = 31; continue;
                        case 14: block = 31; continue;
                        case 15: block = 31; continue;
                        case 16: block = 29; continue;
                        case 17: block = 28; continue;
                        case 18: block = 27; continue;
                        case 19: block = 27; continue;
                        case 20: block = 26; continue;
                        case 21: block = 31; continue;
                        case 22: block = 30; continue;
                        case 23: block = 31; continue;
                        case 24: block = 31; continue;
                        case 25: block = 25; continue;
                        case 26: block = 24; continue;
                        case 27: block = 23; continue;
                        case 28: block = 24; continue;
                        case 29: block = 23; continue;
                        case 30: block = 22; continue;
                        case 31: block = 21; continue;
                        case 32: block = 22; continue;
                        case 33: block = 23; continue;
                        case 34: block = 31; continue;
                        case 35: block = 31; continue;
                        case 36: block = 31; continue;
                        case 37: block = 20; continue;
                        case 38: block = 19; continue;
                        case 39: block = 19; continue;
                        case 40: block = 30; continue;
                        case 41: block = 19; continue;
                        case 42: block = 30; continue;
                        case 43: block = 30; continue;
                        case 44: block = 19; continue;
                        case 45: block = 22; continue;
                        case 46: block = 18; continue;
                        case 47: block = 30; continue;
                        case 48: block = 19; continue;
                        case 49: block = 30; continue;
                        case 50: block = 30; continue;
                        case 51: block = 30; continue;
                        case 52: block = 30; continue;
                        case 53: block = 30; continue;
                        case 54: block = 19; continue;
                        case 55: block = 17; continue;
                        case 56: block = 16; continue;
                        case 57: block = 31; continue;
                        case 58: block = 31; continue;
                        case 59: block = 31; continue;
                        case 60: block = 30; continue;
                        case 61: block = 31; continue;
                        case 62: block = 30; continue;
                        case 63: block = 30; continue;
                        case 64: block = 31; continue;
                        case 65: block = 30; continue;
                        case 66: block = 15; continue;
                        case 67: block = 22; continue;
                        case 68: block = 19; continue;
                        case 69: block = 19; continue;
                        case 70: block = 19; continue;
                        case 71: block = 14; continue;
                        case 72: block = 30; continue;
                        case 73: block = 13; continue;
                        case 74: block = 12; continue;
                        case 75: block = 11; continue;
                        case 76: block = 30; continue;
                        case 77: block = 19; continue;
                        case 78: block = 19; continue;
                        case 79: block = 10; continue;
                        case 80: block = 10; continue;
                        case 81: block = 10; continue;
                        case 82: block = 31; continue;
                        case 83: block = 30; continue;
                        case 84: block = 30; continue;
                        case 85: block = 9; continue;
                        case 86: block = 30; continue;
                        case 87: block = 9; continue;
                        case 88: block = 8; continue;
                        case 89: block = 30; continue;
                        case 90: block = 9; continue;
                        case 91: block = 8; continue;
                        case 92: block = 9; continue;
                        case 93: block = 8; continue;
                        case 94: block = 30; continue;
                        case 95: block = 31; continue;
                        case 96: block = 30; continue;
                        case 97: block = 31; continue;
                    }
                case 7:
                    o5 = "containingDeclaration";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 8:
                    o5 = "name";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 9:
                    o5 = "scope";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 10:
                    o5 = "annotated";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 11:
                    o5 = "memberDescriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 12:
                    o5 = "result";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 13:
                    o5 = "current";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 14:
                    o5 = "f";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 15:
                    o5 = "variable";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 16:
                    o5 = "location";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 17:
                    o5 = "innerClassName";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 18:
                    o5 = "typeConstructor";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 19:
                    o5 = "classDescriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 20:
                    o5 = "classKind";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 21:
                    o5 = "other";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 22:
                    o5 = "type";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 23:
                    o5 = "superClass";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 24:
                    o5 = "subClass";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 25:
                    o5 = "declarationDescriptor";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 26:
                    o5 = "kotlinType";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 27:
                    o5 = "aClass";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 28:
                    o5 = "second";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 29:
                    o5 = "first";
                    ((Object[]) o2)[i4] = o5;
                    block = 32; continue;
                case 30:
                    ((Object[]) o2)[i4] = o3;
                    block = 32; continue;
                case 31:
                    o5 = "descriptor";
                    ((Object[]) o2)[i4] = o5;
                case 32:
                    o4 = "getFqNameUnsafe";
                    o5 = "getFqNameFromTopLevelClass";
                    o6 = "getClassIdForNonLocalClass";
                    o7 = "getContainingModule";
                    o8 = "getSuperclassDescriptors";
                    o9 = "getSuperClassType";
                    o10 = "getClassDescriptorForTypeConstructor";
                    o11 = "getDefaultConstructorVisibility";
                    o12 = "unwrapFakeOverride";
                    o13 = "unwrapSubstitutionOverride";
                    o14 = "unwrapFakeOverrideToAnyDeclaration";
                    o15 = "getAllOverriddenDescriptors";
                    o16 = "getAllOverriddenDeclarations";
                    o17 = "getContainingSourceFile";
                    o18 = "getAllDescriptors";
                    o19 = "getFunctionByName";
                    o20 = "getPropertyByName";
                    o21 = "getDirectMember";
                    i22 = 1;
                    switch (arg1) {
                        case 4: block = 52; continue;
                        case 7: block = 51; continue;
                        case 9: block = 50; continue;
                        case 10: block = 50; continue;
                        case 12: block = 49; continue;
                        case 22: block = 48; continue;
                        case 40: block = 47; continue;
                        case 42: block = 46; continue;
                        case 43: block = 46; continue;
                        case 47: block = 45; continue;
                        case 49: block = 44; continue;
                        case 50: block = 44; continue;
                        case 51: block = 44; continue;
                        case 52: block = 44; continue;
                        case 53: block = 44; continue;
                        case 60: block = 43; continue;
                        case 62: block = 42; continue;
                        case 63: block = 42; continue;
                        case 65: block = 41; continue;
                        case 72: block = 40; continue;
                        case 76: block = 39; continue;
                        case 83: block = 38; continue;
                        case 84: block = 38; continue;
                        case 86: block = 37; continue;
                        case 89: block = 36; continue;
                        case 94: block = 35; continue;
                        case 96: block = 34; continue;
                    }
                case 33:
                    ((Object[]) o2)[i22] = o3;
                    block = 53; continue;
                case 34:
                    ((Object[]) o2)[i22] = o21;
                    block = 53; continue;
                case 35:
                    ((Object[]) o2)[i22] = o20;
                    block = 53; continue;
                case 36:
                    ((Object[]) o2)[i22] = o19;
                    block = 53; continue;
                case 37:
                    ((Object[]) o2)[i22] = o18;
                    block = 53; continue;
                case 38:
                    ((Object[]) o2)[i22] = o17;
                    block = 53; continue;
                case 39:
                    ((Object[]) o2)[i22] = o16;
                    block = 53; continue;
                case 40:
                    ((Object[]) o2)[i22] = o15;
                    block = 53; continue;
                case 41:
                    ((Object[]) o2)[i22] = o14;
                    block = 53; continue;
                case 42:
                    ((Object[]) o2)[i22] = o13;
                    block = 53; continue;
                case 43:
                    ((Object[]) o2)[i22] = o12;
                    block = 53; continue;
                case 44:
                    ((Object[]) o2)[i22] = o11;
                    block = 53; continue;
                case 45:
                    ((Object[]) o2)[i22] = o10;
                    block = 53; continue;
                case 46:
                    ((Object[]) o2)[i22] = o9;
                    block = 53; continue;
                case 47:
                    ((Object[]) o2)[i22] = o8;
                    block = 53; continue;
                case 48:
                    ((Object[]) o2)[i22] = o7;
                    block = 53; continue;
                case 49:
                    ((Object[]) o2)[i22] = o6;
                    block = 53; continue;
                case 50:
                    ((Object[]) o2)[i22] = o5;
                    block = 53; continue;
                case 51:
                    ((Object[]) o2)[i22] = o4;
                    block = 53; continue;
                case 52:
                    o3 = "getFqNameSafe";
                    ((Object[]) o2)[i22] = o3;
                case 53:
                    switch (arg1) {
                        case 1: block = 110; continue;
                        case 2: block = 109; continue;
                        case 3: block = 108; continue;
                        case 4: block = 111; continue;
                        case 5: block = 107; continue;
                        case 6: block = 106; continue;
                        case 7: block = 111; continue;
                        case 8: block = 105; continue;
                        case 9: block = 111; continue;
                        case 10: block = 111; continue;
                        case 11: block = 104; continue;
                        case 12: block = 111; continue;
                        case 13: block = 103; continue;
                        case 14: block = 102; continue;
                        case 15: block = 101; continue;
                        case 16: block = 100; continue;
                        case 17: block = 100; continue;
                        case 18: block = 99; continue;
                        case 19: block = 99; continue;
                        case 20: block = 98; continue;
                        case 21: block = 97; continue;
                        case 22: block = 111; continue;
                        case 23: block = 98; continue;
                        case 24: block = 96; continue;
                        case 25: block = 95; continue;
                        case 26: block = 94; continue;
                        case 27: block = 94; continue;
                        case 28: block = 93; continue;
                        case 29: block = 93; continue;
                        case 30: block = 92; continue;
                        case 31: block = 92; continue;
                        case 32: block = 91; continue;
                        case 33: block = 91; continue;
                        case 34: block = 90; continue;
                        case 35: block = 89; continue;
                        case 36: block = 88; continue;
                        case 37: block = 87; continue;
                        case 38: block = 86; continue;
                        case 39: block = 85; continue;
                        case 40: block = 111; continue;
                        case 41: block = 84; continue;
                        case 42: block = 111; continue;
                        case 43: block = 111; continue;
                        case 44: block = 83; continue;
                        case 45: block = 82; continue;
                        case 46: block = 81; continue;
                        case 47: block = 111; continue;
                        case 48: block = 80; continue;
                        case 49: block = 111; continue;
                        case 50: block = 111; continue;
                        case 51: block = 111; continue;
                        case 52: block = 111; continue;
                        case 53: block = 111; continue;
                        case 54: block = 79; continue;
                        case 55: block = 79; continue;
                        case 56: block = 79; continue;
                        case 57: block = 78; continue;
                        case 58: block = 77; continue;
                        case 59: block = 76; continue;
                        case 60: block = 111; continue;
                        case 61: block = 75; continue;
                        case 62: block = 111; continue;
                        case 63: block = 111; continue;
                        case 64: block = 74; continue;
                        case 65: block = 111; continue;
                        case 66: block = 73; continue;
                        case 67: block = 73; continue;
                        case 68: block = 72; continue;
                        case 69: block = 71; continue;
                        case 70: block = 70; continue;
                        case 71: block = 69; continue;
                        case 72: block = 111; continue;
                        case 73: block = 68; continue;
                        case 74: block = 68; continue;
                        case 75: block = 67; continue;
                        case 76: block = 111; continue;
                        case 77: block = 66; continue;
                        case 78: block = 65; continue;
                        case 79: block = 64; continue;
                        case 80: block = 63; continue;
                        case 81: block = 62; continue;
                        case 82: block = 61; continue;
                        case 83: block = 111; continue;
                        case 84: block = 111; continue;
                        case 85: block = 60; continue;
                        case 86: block = 111; continue;
                        case 87: block = 59; continue;
                        case 88: block = 59; continue;
                        case 89: block = 111; continue;
                        case 90: block = 58; continue;
                        case 91: block = 58; continue;
                        case 92: block = 57; continue;
                        case 93: block = 57; continue;
                        case 94: block = 111; continue;
                        case 95: block = 56; continue;
                        case 96: block = 111; continue;
                        case 97: block = 55; continue;
                    }
                case 54:
                    o3 = "getDispatchReceiverParameterIfNeeded";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 55:
                    o3 = "isMethodOfAny";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 56:
                    ((Object[]) o2)[i1] = o21;
                    block = 111; continue;
                case 57:
                    ((Object[]) o2)[i1] = o20;
                    block = 111; continue;
                case 58:
                    o3 = "getFunctionByNameOrNull";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 59:
                    ((Object[]) o2)[i1] = o19;
                    block = 111; continue;
                case 60:
                    ((Object[]) o2)[i1] = o18;
                    block = 111; continue;
                case 61:
                    ((Object[]) o2)[i1] = o17;
                    block = 111; continue;
                case 62:
                    o3 = "hasJvmNameAnnotation";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 63:
                    o3 = "findJvmNameAnnotation";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 64:
                    o3 = "getJvmName";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 65:
                    o3 = "canHaveDeclaredConstructors";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 66:
                    o3 = "isSingletonOrAnonymousObject";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 67:
                    ((Object[]) o2)[i1] = o16;
                    block = 111; continue;
                case 68:
                    o3 = "collectAllOverriddenDescriptors";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 69:
                    ((Object[]) o2)[i1] = o15;
                    block = 111; continue;
                case 70:
                    o3 = "classCanHaveOpenMembers";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 71:
                    o3 = "classCanHaveAbstractDeclaration";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 72:
                    o3 = "classCanHaveAbstractFakeOverride";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 73:
                    o3 = "shouldRecordInitializerForProperty";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 74:
                    ((Object[]) o2)[i1] = o14;
                    block = 111; continue;
                case 75:
                    ((Object[]) o2)[i1] = o13;
                    block = 111; continue;
                case 76:
                    ((Object[]) o2)[i1] = o12;
                    block = 111; continue;
                case 77:
                    o3 = "isTopLevelOrInnerClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 78:
                    o3 = "isStaticNestedClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 79:
                    o3 = "getInnerClassByName";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 80:
                    ((Object[]) o2)[i1] = o11;
                    block = 111; continue;
                case 81:
                    ((Object[]) o2)[i1] = o10;
                    block = 111; continue;
                case 82:
                    o3 = "getClassDescriptorForType";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 83:
                    o3 = "getSuperClassDescriptor";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 84:
                    ((Object[]) o2)[i1] = o9;
                    block = 111; continue;
                case 85:
                    ((Object[]) o2)[i1] = o8;
                    block = 111; continue;
                case 86:
                    o3 = "hasAbstractMembers";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 87:
                    o3 = "isKindOf";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 88:
                    o3 = "isEnumEntry";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 89:
                    o3 = "isAnonymousFunction";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 90:
                    o3 = "isAnonymousObject";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 91:
                    o3 = "isSubtypeOfClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 92:
                    o3 = "isSameClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 93:
                    o3 = "isSubclass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 94:
                    o3 = "isDirectSubclass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 95:
                    o3 = "isAncestor";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 96:
                    o3 = "getContainingClass";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 97:
                    ((Object[]) o2)[i1] = o7;
                    block = 111; continue;
                case 98:
                    o3 = "getContainingModuleOrNull";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 99:
                    o3 = "getParentOfType";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 100:
                    o3 = "areInSameModule";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 101:
                    o3 = "isStaticDeclaration";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 102:
                    o3 = "isOverride";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 103:
                    o3 = "isExtension";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 104:
                    ((Object[]) o2)[i1] = o6;
                    block = 111; continue;
                case 105:
                    ((Object[]) o2)[i1] = o5;
                    block = 111; continue;
                case 106:
                    ((Object[]) o2)[i1] = o4;
                    block = 111; continue;
                case 107:
                    o3 = "getFqNameSafeIfPossible";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 108:
                    o3 = "getFqNameSafe";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 109:
                    o3 = "getFqName";
                    ((Object[]) o2)[i1] = o3;
                    block = 111; continue;
                case 110:
                    o3 = "isLocal";
                    ((Object[]) o2)[i1] = o3;
                case 111:
                    o0 = api.java.lang.String.format(o0, o2);
                    switch (arg1) {
                        case 4: block = 113; continue;
                        case 7: block = 113; continue;
                        case 9: block = 113; continue;
                        case 10: block = 113; continue;
                        case 12: block = 113; continue;
                        case 22: block = 113; continue;
                        case 40: block = 113; continue;
                        case 42: block = 113; continue;
                        case 43: block = 113; continue;
                        case 47: block = 113; continue;
                        case 49: block = 113; continue;
                        case 50: block = 113; continue;
                        case 51: block = 113; continue;
                        case 52: block = 113; continue;
                        case 53: block = 113; continue;
                        case 60: block = 113; continue;
                        case 62: block = 113; continue;
                        case 63: block = 113; continue;
                        case 65: block = 113; continue;
                        case 72: block = 113; continue;
                        case 76: block = 113; continue;
                        case 83: block = 113; continue;
                        case 84: block = 113; continue;
                        case 86: block = 113; continue;
                        case 89: block = 113; continue;
                        case 94: block = 113; continue;
                        case 96: block = 113; continue;
                    }
                case 112:
                    o1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) o1).$init(o0);
                    block = 114; continue;
                case 113:
                    o1 = api.java.lang.IllegalStateException.$allocate();
                    ((api.java.lang.IllegalStateException) o1).$init(o0);
                case 114:
                    throw (Throwable) o1;
            }
        }
    }

    /** b(LR6/m;LR6/m;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 16;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 17;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    arg1 = api.u7.DescriptorUtils.g(arg1);
                    arg2 = api.u7.DescriptorUtils.g(arg2);
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    return iA0;
            }
        }
    }

    /** c(LR6/a;Ljava/util/Set;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 73;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 74;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    i0 = ((api.java.util.Set) arg2).contains(arg1);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = ((api.R6.CallableDescriptor) arg1).a();
                    arg1 = ((api.R6.CallableDescriptor) arg1).e();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 7:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.R6.CallableDescriptor.class);
                    o0 = ((api.R6.CallableDescriptor) o0).a();
                    api.u7.DescriptorUtils.c(o0, arg2);
                    ((api.java.util.Set) arg2).add(o0);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** d(LR6/a;)Ljava/util/Set; */
    public static Object d(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 71;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) o0).$init();
                    arg1 = ((api.R6.CallableDescriptor) arg1).a();
                    api.u7.DescriptorUtils.c(arg1, o0);
                    return o0;
            }
        }
    }

    /** e(LI7/G;)LR6/e; */
    public static Object e(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 45;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = api.u7.DescriptorUtils.f(arg1);
                    return arg1;
            }
        }
    }

    /** f(LI7/h0;)LR6/e; */
    public static Object f(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 46;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 47;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** g(LR6/m;)LR6/H; */
    public static Object g(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 21;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    arg1 = api.u7.DescriptorUtils.i(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 22;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** h(LI7/G;)LR6/H; */
    public static Object h(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 20;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 4:
                    arg1 = api.u7.DescriptorUtils.i(arg1);
                    return arg1;
            }
        }
    }

    /** i(LR6/m;)LR6/H; */
    public static Object i(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 23;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg1 == null) { block = 8; continue; }
                case 3:
                    i0 = (arg1 instanceof api.R6.ModuleDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ModuleDescriptor.class);
                    return arg1;
                case 5:
                    i0 = (arg1 instanceof api.R6.PackageViewDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageViewDescriptor.class);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).s0();
                    return arg1;
                case 7:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    block = 2; continue;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** j(LR6/m;)LR6/c0; */
    public static Object j(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 82;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = (arg1 instanceof api.R6.PropertySetterDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PropertySetterDescriptor.class);
                    arg1 = ((api.R6.PropertyAccessorDescriptor) arg1).z0();
                case 4:
                    i0 = (arg1 instanceof api.R6.DeclarationDescriptorWithSource ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.DeclarationDescriptorWithSource.class);
                    arg1 = ((api.R6.DeclarationDescriptorWithSource) arg1).getSource();
                    arg1 = ((api.R6.SourceElement) arg1).a();
                    if (arg1 != null) { block = 7; continue; }
                case 6:
                    i0 = 83;
                    api.u7.DescriptorUtils.a(i0);
                case 7:
                    return arg1;
                case 8:
                    arg1 = api.R6.c0.a;
                    if (arg1 != null) { block = 10; continue; }
                case 9:
                    i0 = 84;
                    api.u7.DescriptorUtils.a(i0);
                case 10:
                    return arg1;
            }
        }
    }

    /** k(LR6/e;Z)LR6/u; */
    public static Object k(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 48;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = ((api.R6.ClassDescriptor) arg1).j();
                    o1 = api.R6.ClassKind.ENUM_CLASS;
                    if (o0 == o1) { block = 20; continue; }
                case 3:
                    i0 = ((api.R6.ClassKind) o0).isSingleton();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 20; continue;
                case 5:
                    i0 = api.u7.DescriptorUtils.G(arg1);
                    if (i0 == 0) { block = 13; continue; }
                case 6:
                    if (arg2 == 0) { block = 10; continue; }
                case 7:
                    arg1 = api.R6.DescriptorVisibilities.c;
                    if (arg1 != null) { block = 9; continue; }
                case 8:
                    arg2 = 50;
                    api.u7.DescriptorUtils.a(arg2);
                case 9:
                    return arg1;
                case 10:
                    arg1 = api.R6.DescriptorVisibilities.a;
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    arg2 = 51;
                    api.u7.DescriptorUtils.a(arg2);
                case 12:
                    return arg1;
                case 13:
                    iA0 = api.u7.DescriptorUtils.u(arg1);
                    if (iA0 == 0) { block = 17; continue; }
                case 14:
                    arg1 = api.R6.DescriptorVisibilities.l;
                    if (arg1 != null) { block = 16; continue; }
                case 15:
                    arg2 = 52;
                    api.u7.DescriptorUtils.a(arg2);
                case 16:
                    return arg1;
                case 17:
                    arg1 = api.R6.DescriptorVisibilities.e;
                    if (arg1 != null) { block = 19; continue; }
                case 18:
                    arg2 = 53;
                    api.u7.DescriptorUtils.a(arg2);
                case 19:
                    return arg1;
                case 20:
                    arg1 = api.R6.DescriptorVisibilities.a;
                    if (arg1 != null) { block = 22; continue; }
                case 21:
                    arg2 = 49;
                    api.u7.DescriptorUtils.a(arg2);
                case 22:
                    return arg1;
            }
        }
    }

    /** l(LR6/m;)LR6/Y; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    arg1 = ((api.R6.ClassDescriptor) arg1).F0();
                    return arg1;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** m(LR6/m;)Lq7/d; */
    public static Object m(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 2;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = api.u7.DescriptorUtils.o(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.q7.FqName) o0).j();
                    block = 5; continue;
                case 4:
                    arg1 = api.u7.DescriptorUtils.p(arg1);
                case 5:
                    return arg1;
            }
        }
    }

    /** n(LR6/m;)Lq7/c; */
    public static Object n(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 3;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = api.u7.DescriptorUtils.o(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.u7.DescriptorUtils.p(arg1);
                    o0 = ((api.q7.FqNameUnsafe) arg1).l();
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    iA0 = 4;
                    api.u7.DescriptorUtils.a(iA0);
                case 7:
                    return o0;
            }
        }
    }

    /** o(LR6/m;)Lq7/c; */
    public static Object o(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 5;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = (arg1 instanceof api.R6.ModuleDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 10; continue; }
                case 3:
                    i0 = api.K7.ErrorUtils.m(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    i0 = (arg1 instanceof api.R6.PackageViewDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageViewDescriptor.class);
                    arg1 = ((api.R6.PackageViewDescriptor) arg1).d();
                    return arg1;
                case 7:
                    i0 = (arg1 instanceof api.R6.PackageFragmentDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.PackageFragmentDescriptor.class);
                    arg1 = ((api.R6.PackageFragmentDescriptor) arg1).d();
                    return arg1;
                case 9:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 10:
                    arg1 = api.q7.FqName.c;
                    return arg1;
            }
        }
    }

    /** p(LR6/m;)Lq7/d; */
    public static Object p(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 6;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    o0 = ((api.R6.DeclarationDescriptor) arg1).b();
                    o0 = api.u7.DescriptorUtils.m(o0);
                    arg1 = ((api.R6.Named) arg1).getName();
                    arg1 = ((api.q7.FqNameUnsafe) o0).c(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    i0 = 7;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    return arg1;
            }
        }
    }

    /** q(LR6/m;Ljava/lang/Class;)LR6/m; */
    public static Object q(Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 18;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = 1;
                    arg1 = api.u7.DescriptorUtils.r(arg1, arg2, i0);
                    return arg1;
            }
        }
    }

    /** r(LR6/m;Ljava/lang/Class;Z)LR6/m; */
    public static Object r(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = 19;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                case 6:
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    arg3 = ((api.java.lang.Class) arg2).isInstance(arg1);
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    return arg1;
                case 9:
                    arg1 = ((api.R6.DeclarationDescriptor) arg1).b();
                    block = 6; continue;
                case 10:
                    return o0;
            }
        }
    }

    /** s(LR6/e;)LR6/e; */
    public static Object s(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 44;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    arg1 = ((api.R6.ClassifierDescriptor) arg1).h();
                    arg1 = ((api.I7.TypeConstructor) arg1).o();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    o0 = api.u7.DescriptorUtils.e(o0);
                    o1 = ((api.R6.ClassDescriptor) o0).j();
                    o2 = api.R6.ClassKind.INTERFACE;
                    if (o1 == o2) { block = 3; continue; }
                case 5:
                    return o0;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** t(LR6/m;)Z */
    public static int t(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.R6.ClassKind.ANNOTATION_CLASS;
        iA0 = api.u7.DescriptorUtils.D(arg1, o0);
        return iA0;
    }

    /** u(LR6/m;)Z */
    public static int u(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 34;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    i0 = api.u7.DescriptorUtils.v(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    arg1 = ((api.R6.Named) arg1).getName();
                    o0 = api.q7.SpecialNames.b;
                    iA0 = ((api.q7.Name) arg1).$equals(o0);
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

    /** v(LR6/m;)Z */
    public static int v(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = api.R6.ClassKind.CLASS;
        iA0 = api.u7.DescriptorUtils.D(arg1, o0);
        return iA0;
    }

    /** w(LR6/m;)Z */
    public static int w(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.u7.DescriptorUtils.v(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA0 = api.u7.DescriptorUtils.A(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** x(LR6/m;)Z */
    public static int x(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.R6.ClassKind.OBJECT;
                    i0 = api.u7.DescriptorUtils.D(arg1, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ClassDescriptor.class);
                    iA0 = ((api.R6.ClassDescriptor) arg1).v();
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

    /** y(LR6/m;)Z */
    public static int y(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.R6.DeclarationDescriptorWithVisibility ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.R6.DeclarationDescriptorWithVisibility.class);
                    arg1 = ((api.R6.DeclarationDescriptorWithVisibility) arg1).getVisibility();
                    o0 = api.R6.DescriptorVisibilities.f;
                    if (arg1 != o0) { block = 3; continue; }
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

    /** z(LR6/e;LR6/e;)Z */
    public static int z(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    i0 = 26;
                    api.u7.DescriptorUtils.a(i0);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    i0 = 27;
                    api.u7.DescriptorUtils.a(i0);
                case 4:
                    arg1 = ((api.R6.ClassifierDescriptor) arg1).h();
                    arg1 = ((api.I7.TypeConstructor) arg1).o();
                    arg1 = ((api.java.util.Collection) arg1).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    o1 = ((api.R6.ClassDescriptor) arg2).a();
                    i0 = api.u7.DescriptorUtils.F(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 7:
                    iA0 = 1;
                    return iA0;
                case 8:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }
}
