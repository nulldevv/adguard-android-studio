package lowered.S7;

/** JavaIncompatibilityRulesOverridabilityCondition.kt (S7.t) */
public final class JavaIncompatibilityRulesOverridabilityCondition {
    /** LS7/t$a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S7.JavaIncompatibilityRulesOverridabilityCondition$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S7.JavaIncompatibilityRulesOverridabilityCondition$a) o0).$init(o1);
        api.S7.JavaIncompatibilityRulesOverridabilityCondition.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lm8/g$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.m8.ExternalOverridabilityCondition$a.CONFLICTS_ONLY;
        return o0;
    }

    /** b(LJ7/a;LJ7/a;LJ7/e;)Lm8/g$b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "superDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "subDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    iA3 = ((api.S7.JavaIncompatibilityRulesOverridabilityCondition) self).c(arg1, arg2, arg3);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.INCOMPATIBLE;
                    return arg1;
                case 2:
                    arg3 = api.S7.JavaIncompatibilityRulesOverridabilityCondition.a;
                    iA1 = ((api.S7.JavaIncompatibilityRulesOverridabilityCondition$a) arg3).a(arg1, arg2);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.INCOMPATIBLE;
                    return arg1;
                case 4:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
            }
        }
    }

    /** c(LJ7/a;LJ7/a;LJ7/e;)Z */
    public static int c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.J7.CallableMemberDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 30; continue; }
                case 1:
                    i0 = (arg2 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 2:
                    i0 = api.G7.KotlinBuiltIns.g0(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 30; continue;
                case 4:
                    o0 = api.S7.f.o;
                    arg2 = bridge.Runtime.cast(arg2, api.J7.FunctionDescriptor.class);
                    o2 = ((api.J7.Named) arg2).getName();
                    o3 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i0 = ((api.S7.f) o0).l(o2);
                    if (i0 != 0) { block = 7; continue; }
                case 5:
                    o0 = api.S7.SpecialGenericSignatures.a;
                    o2 = ((api.J7.Named) arg2).getName();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i0 = ((api.S7.SpecialGenericSignatures$a) o0).k(o2);
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
                    o0 = api.S7.H.e(o0);
                    i2 = (arg1 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.J7.FunctionDescriptor.class);
                    block = 10; continue;
                case 9:
                    o4 = o3;
                case 10:
                    i5 = 1;
                    if (o4 == null) { block = 13; continue; }
                case 11:
                    i6 = ((api.J7.FunctionDescriptor) arg2).q0();
                    i4 = ((api.J7.FunctionDescriptor) o4).q0();
                    if (i6 != i4) { block = 13; continue; }
                case 12:
                    i4 = i5;
                    block = 14; continue;
                case 13:
                    i4 = i1;
                case 14:
                    i4 = i4 ^ i5;
                    if (i4 == 0) { block = 18; continue; }
                case 15:
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    i4 = ((api.J7.FunctionDescriptor) arg2).q0();
                    if (i4 != 0) { block = 18; continue; }
                case 17:
                    return i5;
                case 18:
                    i4 = (arg3 instanceof api.U7.JavaClassDescriptor ? 1 : 0);
                    if (i4 == 0) { block = 30; continue; }
                case 19:
                    o4 = ((api.J7.FunctionDescriptor) arg2).Y();
                    if (o4 == null) { block = 21; continue; }
                case 20:
                    block = 30; continue;
                case 21:
                    if (o0 == null) { block = 30; continue; }
                case 22:
                    iA3 = api.S7.H.f(arg3, o0);
                    if (iA3 == 0) { block = 24; continue; }
                case 23:
                    block = 30; continue;
                case 24:
                    iA3 = (o0 instanceof api.J7.FunctionDescriptor ? 1 : 0);
                    if (iA3 == 0) { block = 29; continue; }
                case 25:
                    if (i2 == 0) { block = 29; continue; }
                case 26:
                    o0 = bridge.Runtime.cast(o0, api.J7.FunctionDescriptor.class);
                    arg3 = api.S7.f.k(o0);
                    if (arg3 == null) { block = 29; continue; }
                case 27:
                    iA3 = 2;
                    arg2 = api.b8.y.c(arg2, i1, i1, iA3, o3);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.FunctionDescriptor.class);
                    arg1 = ((api.J7.FunctionDescriptor) arg1).a();
                    o0 = "getOriginal(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = api.b8.y.c(arg1, i1, i1, iA3, o3);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(arg2, arg1);
                    if (iA1 == 0) { block = 29; continue; }
                case 28:
                    return i1;
                case 29:
                    return i5;
                case 30:
                    return i1;
            }
        }
    }
}
