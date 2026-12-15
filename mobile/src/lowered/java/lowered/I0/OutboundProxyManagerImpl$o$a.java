package lowered.I0;

/** OutboundProxyManagerImpl.kt (I0.f$o$a) */
public final class OutboundProxyManagerImpl$o$a {
    /** Ljava/util/HashMap; */
    public Object e;
    /** Ljava/util/ArrayList; */
    public Object i;

    /** <init>(Ljava/util/HashMap;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I0.OutboundProxyManagerImpl$o$a) self).e = arg1;
        ((api.I0.OutboundProxyManagerImpl$o$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.I0.OutboundProxyManagerImpl$o$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    ((api.java.util.List) arg1).clear();
                    o0 = ((api.I0.OutboundProxyManagerImpl$o$a) self).e;
                    o0 = ((api.java.util.HashMap) o0).values();
                    o1 = "<get-values>(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.I0.OutboundProxyPermissionBundle.class);
                    o3 = api.z1.PersistentOutboundProxyPermissionBundle.$allocate();
                    o4 = ((api.z1.PersistentOutboundProxyPermissionBundle) o2).getPackageNames();
                    o2 = ((api.z1.PersistentOutboundProxyPermissionBundle) o2).getProcessThroughOutboundProxy();
                    ((api.z1.PersistentOutboundProxyPermissionBundle) o3).$init(o4, o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    o0 = ((api.I0.OutboundProxyManagerImpl$o$a) self).i;
                    o0 = api.f7.q.H0(o1, o0);
                    ((api.java.util.List) arg1).addAll(o0);
                    return;
            }
        }
    }
}
