package lowered.I0;

/** OutboundProxyManagerImpl.kt (I0.f$m$a) */
public final class OutboundProxyManagerImpl$m$a {
    /** LI0/f; */
    public Object e;
    public int i;

    /** <init>(LI0/f;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.I0.OutboundProxyManagerImpl$m$a) self).e = arg1;
        ((api.I0.OutboundProxyManagerImpl$m$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.I0.OutboundProxyManagerImpl$m$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.I0.OutboundProxyManagerImpl$m$a) self).e;
                    o0 = api.I0.OutboundProxyManagerImpl.U0(o0);
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.h.AppsProvider) o0).w(i1);
                    i1 = ((api.I0.OutboundProxyManagerImpl$m$a) self).i;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.I0.OutboundProxyManagerImpl.O2();
                    i0 = ((api.I0.OutboundProxyManagerImpl$m$a) self).i;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(i0);
                    o0 = ", cannot update permissions list";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) arg1).debug(o0);
                    return;
                case 2:
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.z1.PersistentOutboundProxyPermissionBundle.class);
                    o3 = ((api.z1.PersistentOutboundProxyPermissionBundle) o3).getPackageNames();
                    o3 = api.f7.q.d1(o3);
                    o4 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o4).next();
                    i5 = ((api.java.util.Set) o3).contains(o5);
                    if (i5 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = 0;
                    o2 = null;
                case 9:
                    o2 = bridge.Runtime.cast(o2, api.z1.PersistentOutboundProxyPermissionBundle.class);
                    if (o2 == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.java.util.List) arg1).remove(o2);
                    i1 = ((api.I0.OutboundProxyManagerImpl$m$a) self).i;
                    if (iA1 != 0) { block = 13; continue; }
                case 11:
                    arg1 = api.I0.OutboundProxyManagerImpl.O2();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to remove outbound proxy permission for: uid=";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ", group=";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) arg1).debug(o0);
                    block = 13; continue;
                case 12:
                    arg1 = api.I0.OutboundProxyManagerImpl.O2();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No permissions associated with app group ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) arg1).debug(o0);
                case 13:
                    return;
            }
        }
    }
}
