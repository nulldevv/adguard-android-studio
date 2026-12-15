package lowered.t8;

/** LazyScopeAdapter.kt (t8.g) */
public final class LazyScopeAdapter {
    /** Lz8/i; */
    public Object b;

    /** <init>(Lt7/a;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        o0 = "getScope";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 0;
        o0 = null;
        i1 = 1;
        ((api.t8.LazyScopeAdapter) self).$init(o0, arg1, i1, o0);
        return;
    }

    /** <init>(Lz8/n;Lt7/a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "storageManager";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "getScope";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        ((api.t8.AbstractScopeAdapter) self).$init();
        o0 = api.t8.LazyScopeAdapter$a.$allocate();
        ((api.t8.LazyScopeAdapter$a) o0).$init(arg2);
        arg1 = ((api.z8.StorageManager) arg1).f(o0);
        ((api.t8.LazyScopeAdapter) self).b = arg1;
        return;
    }

    /** <init>(Lz8/n;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 1;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.z8.LockBasedStorageManager.e;
                    oA3 = "NO_LOCKS";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, oA3);
                case 2:
                    ((api.t8.LazyScopeAdapter) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** i()Lt8/h; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t8.LazyScopeAdapter) self).b;
        o0 = ((api.t7.Functions$a) o0).invoke();
        o0 = bridge.Runtime.cast(o0, api.t8.MemberScope$h.class);
        return o0;
    }
}
