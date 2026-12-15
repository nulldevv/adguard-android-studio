package lowered.q8;

/** DescriptorUtils.kt (q8.c$b) */
public final class DescriptorUtils$b {
    /** Lkotlin/jvm/internal/G; */
    public Object a;
    /** Lkotlin/jvm/functions/Function1; */
    public Object b;

    /** <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.q8.DescriptorUtils$b) self).a = arg1;
        ((api.q8.DescriptorUtils$b) self).b = arg2;
        ((api.K8.DFS$b) self).$init();
        return;
    }

    /** a()Ljava/lang/Object; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q8.DescriptorUtils$b) self).f();
        return o0;
    }

    /** b(Ljava/lang/Object;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.J7.CallableMemberDescriptor.class);
        ((api.q8.DescriptorUtils$b) self).d(arg1);
        return;
    }

    /** c(Ljava/lang/Object;)Z */
    public static int c(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.J7.CallableMemberDescriptor.class);
        iA1 = ((api.q8.DescriptorUtils$b) self).e(arg1);
        return iA1;
    }

    /** d(LJ7/b;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.q8.DescriptorUtils$b) self).a;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.q8.DescriptorUtils$b) self).b;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.q8.DescriptorUtils$b) self).a;
                    ((api.kotlin.jvm.internal.Ref$G) o0).e = arg1;
                case 3:
                    return;
            }
        }
    }

    /** e(LJ7/b;)Z */
    public static int e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "current";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.q8.DescriptorUtils$b) self).a;
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** f()LJ7/b; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.q8.DescriptorUtils$b) self).a;
        o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
        o0 = bridge.Runtime.cast(o0, api.J7.CallableMemberDescriptor.class);
        return o0;
    }
}
