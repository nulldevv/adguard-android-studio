package lowered.I0;

/** OutboundProxyManagerImpl.kt (I0.f$q$a) */
public final class OutboundProxyManagerImpl$q$a {
    /** Ljava/util/List; */
    public Object e;
    /** LI0/f; */
    public Object i;
    public boolean j;

    /** <init>(Ljava/util/List;LI0/f;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        ((api.I0.OutboundProxyManagerImpl$q$a) self).e = arg1;
        ((api.I0.OutboundProxyManagerImpl$q$a) self).i = arg2;
        ((api.I0.OutboundProxyManagerImpl$q$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.I0.OutboundProxyManagerImpl$q$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "list";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.I0.OutboundProxyManagerImpl$q$a) self).e;
                    o1 = ((api.I0.OutboundProxyManagerImpl$q$a) self).i;
                    i2 = ((api.I0.OutboundProxyManagerImpl$q$a) self).j;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 12; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Number.class);
                    i3 = ((api.java.lang.Number) o3).intValue();
                    o4 = api.I0.OutboundProxyManagerImpl.U0(o1);
                    i5 = 0;
                    o5 = null;
                    o4 = ((api.h.AppsProvider) o4).w(i5);
                    o5 = api.java.lang.Integer.valueOf(i3);
                    o4 = ((api.java.util.Map) o4).get(o5);
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    if (o4 != null) { block = 4; continue; }
                case 3:
                    o4 = api.I0.OutboundProxyManagerImpl.O2();
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(i3);
                    o3 = ", cannot update permissions list";
                    ((api.java.lang.StringBuilder) o5).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).debug(o3);
                    block = 1; continue;
                case 4:
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                case 5:
                    i5 = ((api.java.util.Iterator) o3).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 6:
                    o5 = ((api.java.util.Iterator) o3).next();
                    o6 = o5;
                    o6 = bridge.Runtime.cast(o6, api.z1.PersistentOutboundProxyPermissionBundle.class);
                    o6 = ((api.z1.PersistentOutboundProxyPermissionBundle) o6).getPackageNames();
                    o6 = api.f7.q.d1(o6);
                    o7 = ((api.java.lang.Iterable) o4).iterator();
                case 7:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 5; continue; }
                case 8:
                    o8 = ((api.java.util.Iterator) o7).next();
                    i8 = ((api.java.util.Set) o6).contains(o8);
                    if (i8 == 0) { block = 7; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i5 = 0;
                    o5 = null;
                case 11:
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentOutboundProxyPermissionBundle.class);
                    o3 = api.kotlin.jvm.internal.TypeIntrinsics.a(arg1);
                    ((api.java.util.Collection) o3).remove(o5);
                    o3 = api.z1.PersistentOutboundProxyPermissionBundle.$allocate();
                    o5 = api.java.lang.Boolean.valueOf(i2);
                    ((api.z1.PersistentOutboundProxyPermissionBundle) o3).$init(o4, o5);
                    ((api.java.util.List) arg1).add(o3);
                    block = 1; continue;
                case 12:
                    arg1 = ((api.I0.OutboundProxyManagerImpl$q$a) self).i;
                    arg1 = api.I0.OutboundProxyManagerImpl.S2(arg1);
                    ((api.j3.CacheBox) arg1).g();
                    return;
            }
        }
    }
}
