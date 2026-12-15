package lowered.u7;

/** overridingUtils.kt (u7.n) */
public final class n {

    /** a(Ljava/util/Collection;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "descriptorByHandle";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    i0 = ((api.java.util.Collection) arg1).size();
                    i1 = 1;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    o0 = api.java.util.LinkedList.$allocate();
                    ((api.java.util.LinkedList) o0).$init(arg1);
                    arg1 = api.S7.SmartSet.j;
                    arg1 = ((api.S7.SmartSet$b) arg1).a();
                case 3:
                    i2 = ((api.java.util.Collection) o0).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 14; continue; }
                case 4:
                    o2 = api.n6.q.m0(o0);
                    o3 = api.S7.SmartSet.j;
                    o3 = ((api.S7.SmartSet$b) o3).a();
                    o4 = api.u7.n$a.$allocate();
                    ((api.u7.n$a) o4).$init(o3);
                    o2 = api.u7.OverridingUtil.q(o2, o0, arg2, o4);
                    o4 = "extractMembersOverridableInBothWays(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o4);
                    i4 = ((api.java.util.Collection) o2).size();
                    if (i4 != i1) { block = 7; continue; }
                case 5:
                    i4 = ((api.java.util.AbstractCollection) o3).isEmpty();
                    if (i4 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.n6.q.L0(o2);
                    o3 = "single(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.S7.SmartSet) arg1).add(o2);
                    block = 3; continue;
                case 7:
                    o4 = api.u7.OverridingUtil.L(o2, arg2);
                    o5 = "selectMostSpecificMember(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o5);
                    o5 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o4);
                    o5 = bridge.Runtime.cast(o5, api.R6.CallableDescriptor.class);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 8:
                    i6 = ((api.java.util.Iterator) o2).hasNext();
                    if (i6 == 0) { block = 11; continue; }
                case 9:
                    o6 = ((api.java.util.Iterator) o2).next();
                    api.kotlin.jvm.internal.Intrinsics.c(o6);
                    o7 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o6);
                    o7 = bridge.Runtime.cast(o7, api.R6.CallableDescriptor.class);
                    i7 = api.u7.OverridingUtil.B(o5, o7);
                    if (i7 != 0) { block = 8; continue; }
                case 10:
                    ((api.java.util.Collection) o3).add(o6);
                    block = 8; continue;
                case 11:
                    i2 = ((api.java.util.Collection) o3).isEmpty();
                    i2 = i2 ^ i1;
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    ((api.java.util.AbstractCollection) arg1).addAll(o3);
                case 13:
                    ((api.S7.SmartSet) arg1).add(o4);
                    block = 3; continue;
                case 14:
                    return arg1;
            }
        }
    }
}
