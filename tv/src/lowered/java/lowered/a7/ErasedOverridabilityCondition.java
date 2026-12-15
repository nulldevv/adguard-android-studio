package lowered.a7;

/** ErasedOverridabilityCondition.kt (a7.l) */
public final class ErasedOverridabilityCondition {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LR6/a;LR6/a;LR6/e;)Lu7/g$b; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "superDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg3);
                    arg3 = "subDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg3);
                    iA3 = (arg2 instanceof api.c7.JavaMethodDescriptor ? 1 : 0);
                    if (iA3 == 0) { block = 25; continue; }
                case 1:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.c7.JavaMethodDescriptor.class);
                    o0 = ((api.U6.FunctionDescriptorImpl) arg3).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 25; continue;
                case 3:
                    o0 = api.u7.OverridingUtil.w(arg1, arg2);
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.u7.OverridingUtil$i) o0).c();
                    block = 6; continue;
                case 5:
                    o0 = o3;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.u7.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
                case 8:
                    o0 = ((api.U6.FunctionDescriptorImpl) arg3).i();
                    o4 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    o0 = api.n6.q.Z(o0);
                    o4 = api.a7.ErasedOverridabilityCondition$b.e;
                    o0 = api.U7.k.y(o0, o4);
                    o4 = ((api.U6.FunctionDescriptorImpl) arg3).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    o0 = api.U7.k.B(o0, o4);
                    arg3 = ((api.U6.FunctionDescriptorImpl) arg3).h0();
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    arg3 = ((api.R6.ValueDescriptor) arg3).getType();
                    block = 11; continue;
                case 10:
                    arg3 = o3;
                case 11:
                    arg3 = api.n6.q.q(arg3);
                    arg3 = api.U7.k.A(o0, arg3);
                    arg3 = ((api.U7.Sequence) arg3).iterator();
                case 12:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.I7.KotlinType$G.class);
                    o4 = ((api.I7.KotlinType$G) o0).H0();
                    i4 = ((api.java.util.Collection) o4).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 12; continue; }
                case 14:
                    o0 = ((api.I7.KotlinType$G) o0).M0();
                    i0 = (o0 instanceof api.f7.RawType ? 1 : 0);
                    if (i0 != 0) { block = 12; continue; }
                case 15:
                    arg1 = api.u7.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
                case 16:
                    arg3 = api.f7.RawSubstitution.$allocate();
                    ((api.f7.RawSubstitution) arg3).$init(o3, i2, o3);
                    arg3 = ((api.I7.TypeSubstitution$o0) arg3).c();
                    arg1 = ((api.R6.Substitutable) arg1).c(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.R6.CallableDescriptor.class);
                    if (arg1 != null) { block = 18; continue; }
                case 17:
                    arg1 = api.u7.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
                case 18:
                    iA3 = (arg1 instanceof api.R6.SimpleFunctionDescriptor ? 1 : 0);
                    if (iA3 == 0) { block = 21; continue; }
                case 19:
                    arg3 = arg1;
                    arg3 = bridge.Runtime.cast(arg3, api.R6.SimpleFunctionDescriptor.class);
                    o0 = ((api.R6.CallableDescriptor) arg3).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.R6.SimpleFunctionDescriptor) arg3).s();
                    arg3 = api.n6.q.m();
                    arg1 = ((api.R6.FunctionDescriptor$a) arg1).o(arg3);
                    arg1 = ((api.R6.FunctionDescriptor$a) arg1).build();
                    api.kotlin.jvm.internal.Intrinsics.c(arg1);
                case 21:
                    arg3 = api.u7.OverridingUtil.f;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.u7.OverridingUtil) arg3).F(arg1, arg2, i0);
                    arg1 = ((api.u7.OverridingUtil$i) arg1).c();
                    arg2 = "getResult(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    arg2 = api.a7.ErasedOverridabilityCondition$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    if (iA1 != i2) { block = 23; continue; }
                case 22:
                    arg1 = api.u7.ExternalOverridabilityCondition$b.OVERRIDABLE;
                    block = 24; continue;
                case 23:
                    arg1 = api.u7.ExternalOverridabilityCondition$b.UNKNOWN;
                case 24:
                    return arg1;
                case 25:
                    arg1 = api.u7.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
            }
        }
    }

    /** b()Lu7/g$a; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.u7.ExternalOverridabilityCondition$a.SUCCESS_ONLY;
        return o0;
    }
}
