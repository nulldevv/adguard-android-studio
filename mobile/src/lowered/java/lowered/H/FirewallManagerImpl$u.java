package lowered.H;

/** FirewallManagerImpl.kt (H.y$u) */
public final class FirewallManagerImpl$u {
    /** Lz1/l; */
    public Object e;

    /** <init>(Lz1/l;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$u) self).e = arg1;
        iA1 = 2;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(ILjava/util/List;)Ljava/lang/Boolean; */
    public static Object a(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = "packageNames";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, oA1);
                    oA1 = ((api.H.FirewallManagerImpl$u) self).e;
                    oA1 = ((api.z1.PersistentCustomFirewallRuleBundle) oA1).getPackageNames();
                    oA1 = api.f7.q.d1(oA1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    i0 = ((api.java.util.Set) oA1).contains(o0);
                    if (i0 == 0) { block = 1; continue; }
                case 3:
                    arg1 = 1;
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA1 = null;
                case 5:
                    oA1 = api.java.lang.Boolean.valueOf(arg1);
                    return oA1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA1 = ((api.java.lang.Number) arg1).intValue();
        arg2 = bridge.Runtime.cast(arg2, api.java.util.List.class);
        arg1 = ((api.H.FirewallManagerImpl$u) self).a(iA1, arg2);
        return arg1;
    }
}
