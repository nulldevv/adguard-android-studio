package lowered.a7;

/** JavaIncompatibilityRulesOverridabilityCondition.kt (a7.t$a) */
public final class JavaIncompatibilityRulesOverridabilityCondition$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.a7.JavaIncompatibilityRulesOverridabilityCondition$a) self).$init();
        return;
    }

    /** a(LR6/a;LR6/a;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "superDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "subDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = (arg2 instanceof api.c7.JavaMethodDescriptor ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = (arg1 instanceof api.R6.FunctionDescriptor ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.c7.JavaMethodDescriptor.class);
                    o2 = ((api.U6.FunctionDescriptorImpl) o0).i();
                    ((api.java.util.List) o2).size();
                    arg1 = bridge.Runtime.cast(arg1, api.R6.FunctionDescriptor.class);
                    o2 = ((api.R6.CallableDescriptor) arg1).i();
                    ((api.java.util.List) o2).size();
                    o0 = ((api.U6.SimpleFunctionDescriptorImpl) o0).j1();
                    o0 = ((api.R6.CallableDescriptor) o0).i();
                    o2 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    o3 = ((api.R6.FunctionDescriptor) arg1).a();
                    o3 = ((api.R6.CallableDescriptor) o3).i();
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o2);
                    o0 = api.n6.q.h1(o0, o3);
                    o0 = ((api.java.util.List) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.m6.Tuples$n.class);
                    o3 = ((api.m6.Tuples$n) o2).a();
                    o3 = bridge.Runtime.cast(o3, api.R6.ValueParameterDescriptor.class);
                    o2 = ((api.m6.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.R6.ValueParameterDescriptor.class);
                    o4 = arg2;
                    o4 = bridge.Runtime.cast(o4, api.R6.FunctionDescriptor.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    o3 = ((api.a7.JavaIncompatibilityRulesOverridabilityCondition$a) self).c(o4, o3);
                    i3 = (o3 instanceof api.j7.o$d ? 1 : 0);
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    o2 = ((api.a7.JavaIncompatibilityRulesOverridabilityCondition$a) self).c(arg1, o2);
                    i2 = (o2 instanceof api.j7.o$d ? 1 : 0);
                    if (i3 == i2) { block = 4; continue; }
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** b(LR6/y;)Z */
    public static int b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.R6.CallableDescriptor) arg1).i();
                    i0 = ((api.java.util.List) o0).size();
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == i2) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.R6.FunctionDescriptor) arg1).b();
                    i3 = (o0 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    i4 = 0;
                    o4 = null;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.R6.ClassDescriptor.class);
                    block = 5; continue;
                case 4:
                    o0 = o4;
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return i1;
                case 7:
                    arg1 = ((api.R6.CallableDescriptor) arg1).i();
                    o3 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o3);
                    arg1 = api.n6.q.M0(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.ValueParameterDescriptor.class);
                    arg1 = ((api.R6.ValueDescriptor) arg1).getType();
                    arg1 = ((api.I7.KotlinType$G) arg1).J0();
                    arg1 = ((api.I7.TypeConstructor) arg1).q();
                    i3 = (arg1 instanceof api.R6.ClassDescriptor ? 1 : 0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o4 = arg1;
                    o4 = bridge.Runtime.cast(o4, api.R6.ClassDescriptor.class);
                case 9:
                    if (o4 != null) { block = 11; continue; }
                case 10:
                    return i1;
                case 11:
                    iA1 = api.O6.KotlinBuiltIns.r0(o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 12:
                    arg1 = api.y7.DescriptorUtils.l(o0);
                    o0 = api.y7.DescriptorUtils.l(o4);
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(arg1, o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    i1 = i2;
                case 14:
                    return i1;
            }
        }
    }

    /** c(LR6/y;LR6/k0;)Lj7/o; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.j7.y.e(arg1);
                    o1 = "getType(...)";
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.a7.JavaIncompatibilityRulesOverridabilityCondition$a) self).b(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.R6.ValueDescriptor) arg2).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = api.j7.y.g(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.R6.ValueDescriptor) arg2).getType();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o1);
                    arg1 = api.N7.TypeUtils.w(arg1);
                    arg1 = api.j7.y.g(arg1);
                case 5:
                    return arg1;
            }
        }
    }
}
