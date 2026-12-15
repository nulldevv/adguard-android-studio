package lowered.C0;

/** OutboundProxyManagerImpl.kt (C0.e$k) */
public final class OutboundProxyManagerImpl$k {
    /** LC0/e; */
    public Object e;

    /** <init>(LC0/e;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.C0.OutboundProxyManagerImpl$k) self).e = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C0.OutboundProxyManagerImpl$k) self).invoke();
        return o0;
    }

    /** invoke()Ljava/util/Map; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i2 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C0.OutboundProxyManagerImpl$k) self).e;
                    o0 = ((api.C0.OutboundProxyManagerImpl) o0).getOutboundProxyPermissionsList();
                    o1 = ((api.C0.OutboundProxyManagerImpl$k) self).e;
                    o1 = api.C0.OutboundProxyManagerImpl.R1(o1);
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.h.AppsProvider) o1).w(i2);
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                    o3 = ((api.java.util.Map) o1).entrySet();
                    o3 = ((api.java.util.Set) o3).iterator();
                case 1:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    i5 = 10;
                    if (i4 == 0) { block = 6; continue; }
                case 2:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map$Entry.class);
                    o6 = ((api.java.util.Map$Entry) o4).getKey();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.Number.class);
                    i6 = ((api.java.lang.Number) o6).intValue();
                    o4 = ((api.java.util.Map$Entry) o4).getValue();
                    o4 = bridge.Runtime.cast(o4, api.java.util.List.class);
                    o7 = api.java.util.ArrayList.$allocate();
                    i5 = api.n6.q.x(o4, i5);
                    ((api.java.util.ArrayList) o7).$init(i5);
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 3:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o8 = api.java.lang.Integer.valueOf(i6);
                    o5 = api.m6.Tuples$t.a(o5, o8);
                    ((api.java.util.Collection) o7).add(o5);
                    block = 3; continue;
                case 5:
                    api.n6.q.C(o2, o7);
                    block = 1; continue;
                case 6:
                    o2 = api.n6.L.s(o2);
                    o3 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o3).$init();
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i6 = ((api.java.util.Iterator) o0).hasNext();
                    if (i6 == 0) { block = 12; continue; }
                case 8:
                    o6 = ((api.java.util.Iterator) o0).next();
                    o6 = bridge.Runtime.cast(o6, api.o1.PersistentOutboundProxyPermissionBundle.class);
                    o7 = ((api.o1.PersistentOutboundProxyPermissionBundle) o6).getPackageNames();
                    o8 = api.java.util.ArrayList.$allocate();
                    i9 = api.n6.q.x(o7, i5);
                    ((api.java.util.ArrayList) o8).$init(i9);
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 9:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 11; continue; }
                case 10:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o10 = ((api.o1.PersistentOutboundProxyPermissionBundle) o6).getProcessThroughOutboundProxy();
                    o9 = api.m6.Tuples$t.a(o9, o10);
                    ((api.java.util.Collection) o8).add(o9);
                    block = 9; continue;
                case 11:
                    api.n6.q.C(o4, o8);
                    block = 7; continue;
                case 12:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 13:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 20; continue; }
                case 14:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.m6.Tuples$n.class);
                    o6 = ((api.m6.Tuples$n) o5).a();
                    o6 = bridge.Runtime.cast(o6, api.java.lang.String.class);
                    o5 = ((api.m6.Tuples$n) o5).b();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Boolean.class);
                    o7 = ((api.java.util.Map) o2).get(o6);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    o8 = ", cannot assemble outbound proxy permission bundle";
                    if (o7 == null) { block = 19; continue; }
                case 15:
                    i9 = ((api.java.lang.Integer) o7).intValue();
                    o10 = ((api.java.util.Map) o1).get(o7);
                    o10 = bridge.Runtime.cast(o10, api.java.util.List.class);
                    if (o10 != null) { block = 17; continue; }
                case 16:
                    o7 = api.C0.OutboundProxyManagerImpl.V1();
                    o10 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o10).$init();
                    o11 = "No group associated with uid ";
                    ((api.java.lang.StringBuilder) o10).append(o11);
                    ((api.java.lang.StringBuilder) o10).append(i9);
                    ((api.java.lang.StringBuilder) o10).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o10).$toString();
                    ((api.F2.Logger) o7).debug(o8);
                    o7 = api.o1.PersistentOutboundProxyPermissionBundle.$allocate();
                    o6 = api.n6.q.e(o6);
                    ((api.o1.PersistentOutboundProxyPermissionBundle) o7).$init(o6, o5);
                    ((api.java.util.ArrayList) o0).add(o7);
                    block = 13; continue;
                case 17:
                    o6 = ((api.java.util.HashMap) o3).get(o7);
                    if (o6 != null) { block = 13; continue; }
                case 18:
                    o6 = api.C0.OutboundProxyPermissionBundle.$allocate();
                    ((api.C0.OutboundProxyPermissionBundle) o6).$init(i9, o10, o5);
                    ((api.java.util.Map) o3).put(o7, o6);
                    block = 13; continue;
                case 19:
                    o7 = api.C0.OutboundProxyManagerImpl.V1();
                    o9 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o9).$init();
                    o10 = "No UID associated with packageName ";
                    ((api.java.lang.StringBuilder) o9).append(o10);
                    ((api.java.lang.StringBuilder) o9).append(o6);
                    ((api.java.lang.StringBuilder) o9).append(o8);
                    o8 = ((api.java.lang.StringBuilder) o9).$toString();
                    ((api.F2.Logger) o7).debug(o8);
                    o7 = api.o1.PersistentOutboundProxyPermissionBundle.$allocate();
                    o6 = api.n6.q.e(o6);
                    ((api.o1.PersistentOutboundProxyPermissionBundle) o7).$init(o6, o5);
                    ((api.java.util.ArrayList) o0).add(o7);
                    block = 13; continue;
                case 20:
                    o1 = ((api.C0.OutboundProxyManagerImpl$k) self).e;
                    o2 = api.C0.OutboundProxyManagerImpl$k$a.$allocate();
                    ((api.C0.OutboundProxyManagerImpl$k$a) o2).$init(o3, o0);
                    api.C0.OutboundProxyManagerImpl.a2(o1, o2);
                    return o3;
            }
        }
    }
}
