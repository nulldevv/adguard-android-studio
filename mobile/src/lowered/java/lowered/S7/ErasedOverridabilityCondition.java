package lowered.S7;

/** ErasedOverridabilityCondition.kt (S7.l) */
public final class ErasedOverridabilityCondition {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a()Lm8/g$a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.m8.ExternalOverridabilityCondition$a.SUCCESS_ONLY;
        return o0;
    }

    /** b(LJ7/a;LJ7/a;LJ7/e;)Lm8/g$b; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "superDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "subDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    iA3 = (arg2 instanceof api.U7.JavaMethodDescriptor ? 1 : 0);
                    if (iA3 == 0) { block = 25; continue; }
                case 1:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.U7.JavaMethodDescriptor.class);
                    o0 = ((api.M7.FunctionDescriptorImpl) arg3).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = 1;
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 25; continue;
                case 3:
                    o0 = api.m8.OverridingUtil.w(arg1, arg2);
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.m8.OverridingUtil$i) o0).c();
                    block = 6; continue;
                case 5:
                    o0 = o3;
                case 6:
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
                case 8:
                    o0 = ((api.M7.FunctionDescriptorImpl) arg3).i();
                    o4 = "getValueParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o4);
                    o0 = api.f7.q.Z(o0);
                    o4 = api.S7.ErasedOverridabilityCondition$b.e;
                    o0 = api.M8.k.y(o0, o4);
                    o4 = ((api.M7.FunctionDescriptorImpl) arg3).getReturnType();
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    o0 = api.M8.k.B(o0, o4);
                    arg3 = ((api.M7.FunctionDescriptorImpl) arg3).e0();
                    if (arg3 == null) { block = 10; continue; }
                case 9:
                    arg3 = ((api.J7.ValueDescriptor) arg3).getType();
                    block = 11; continue;
                case 10:
                    arg3 = o3;
                case 11:
                    arg3 = api.f7.q.q(arg3);
                    arg3 = api.M8.k.A(o0, arg3);
                    arg3 = ((api.M8.Sequence) arg3).iterator();
                case 12:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 16; continue; }
                case 13:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.A8.KotlinType$G.class);
                    o4 = ((api.A8.KotlinType$G) o0).H0();
                    i4 = ((api.java.util.Collection) o4).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 12; continue; }
                case 14:
                    o0 = ((api.A8.KotlinType$G) o0).M0();
                    i0 = (o0 instanceof api.X7.RawType ? 1 : 0);
                    if (i0 != 0) { block = 12; continue; }
                case 15:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
                case 16:
                    arg3 = api.X7.RawSubstitution.$allocate();
                    ((api.X7.RawSubstitution) arg3).$init(o3, i2, o3);
                    arg3 = ((api.A8.TypeSubstitution$o0) arg3).c();
                    arg1 = ((api.J7.Substitutable) arg1).c(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.J7.CallableDescriptor.class);
                    if (arg1 != null) { block = 18; continue; }
                case 17:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
                case 18:
                    iA3 = (arg1 instanceof api.J7.SimpleFunctionDescriptor ? 1 : 0);
                    if (iA3 == 0) { block = 21; continue; }
                case 19:
                    arg3 = arg1;
                    arg3 = bridge.Runtime.cast(arg3, api.J7.SimpleFunctionDescriptor.class);
                    o0 = ((api.J7.CallableDescriptor) arg3).getTypeParameters();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    i0 = i0 ^ i2;
                    if (i0 == 0) { block = 21; continue; }
                case 20:
                    arg1 = ((api.J7.SimpleFunctionDescriptor) arg3).s();
                    arg3 = api.f7.q.m();
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).l(arg3);
                    arg1 = ((api.J7.FunctionDescriptor$a) arg1).build();
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                case 21:
                    arg3 = api.m8.OverridingUtil.f;
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.m8.OverridingUtil) arg3).F(arg1, arg2, i0);
                    arg1 = ((api.m8.OverridingUtil$i) arg1).c();
                    arg2 = "getResult(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    arg2 = api.S7.ErasedOverridabilityCondition$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg2)[iA1];
                    if (iA1 != i2) { block = 23; continue; }
                case 22:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.OVERRIDABLE;
                    block = 24; continue;
                case 23:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.UNKNOWN;
                case 24:
                    return arg1;
                case 25:
                    arg1 = api.m8.ExternalOverridabilityCondition$b.UNKNOWN;
                    return arg1;
            }
        }
    }
}
