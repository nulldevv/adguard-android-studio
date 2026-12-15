package lowered.H;

/** FirewallManagerImpl.kt (H.y$C) */
public final class FirewallManagerImpl$C {
    /** LH/y; */
    public Object e;
    public int i;

    /** <init>(LH/y;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$C) self).e = arg1;
        ((api.H.FirewallManagerImpl$C) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()LC5/b; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H.FirewallManagerImpl$C) self).e;
                    i1 = ((api.H.FirewallManagerImpl$C) self).i;
                    o2 = api.H.FirewallManagerImpl.S2(o0);
                    o2 = api.f7.q.b1(o2);
                    o3 = api.H.FirewallManagerImpl.K1(o0);
                    o3 = ((api.j3.CacheBox) o3).b();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map.class);
                    i4 = 0;
                    o4 = null;
                    if (o3 == null) { block = 24; continue; }
                case 1:
                    o5 = api.java.lang.Integer.valueOf(i1);
                    o3 = ((api.java.util.Map) o3).get(o5);
                    o3 = bridge.Runtime.cast(o3, api.H.CustomFirewallRuleBundle.class);
                    if (o3 != null) { block = 3; continue; }
                case 2:
                    block = 24; continue;
                case 3:
                    o5 = api.H.FirewallManagerImpl.c2(o0);
                    i6 = 0;
                    o6 = null;
                    o5 = ((api.h.AppsProvider) o5).w(i6);
                    o6 = api.java.lang.Integer.valueOf(i1);
                    o5 = ((api.java.util.Map) o5).get(o6);
                    o5 = bridge.Runtime.cast(o5, api.java.util.List.class);
                    if (o5 != null) { block = 5; continue; }
                case 4:
                    o0 = api.H.FirewallManagerImpl.O2();
                    o0 = ((api.H.FirewallManagerImpl$d) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "No package names associated with uid ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o0).$init(o4);
                    return o0;
                case 5:
                    o6 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 11; continue; }
                case 7:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.z1.PersistentCustomFirewallRuleBundle.class);
                    o8 = ((api.z1.PersistentCustomFirewallRuleBundle) o8).getPackageNames();
                    o8 = api.f7.q.d1(o8);
                    o9 = ((api.java.lang.Iterable) o5).iterator();
                case 8:
                    i10 = ((api.java.util.Iterator) o9).hasNext();
                    if (i10 == 0) { block = 6; continue; }
                case 9:
                    o10 = ((api.java.util.Iterator) o9).next();
                    i10 = ((api.java.util.Set) o8).contains(o10);
                    if (i10 == 0) { block = 8; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o7 = o4;
                case 12:
                    o7 = bridge.Runtime.cast(o7, api.z1.PersistentCustomFirewallRuleBundle.class);
                    if (o7 != null) { block = 14; continue; }
                case 13:
                    o0 = api.H.FirewallManagerImpl.O2();
                    o0 = ((api.H.FirewallManagerImpl$d) o0).a();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "No rules found to be removed for packageNames ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append$2(o5);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o0).$init(o4);
                    return o0;
                case 14:
                    o4 = ((api.z1.PersistentCustomFirewallRuleBundle) o7).getPackageNames();
                    if (o4 == null) { block = 22; continue; }
                case 15:
                    i6 = ((api.java.util.Collection) o4).size();
                    i8 = ((api.java.util.Collection) o5).size();
                    if (i6 == i8) { block = 17; continue; }
                case 16:
                    block = 22; continue;
                case 17:
                    o4 = api.f7.q.b1(o4);
                    o6 = ((api.java.util.Collection) o5).iterator();
                case 18:
                    i8 = ((api.java.util.Iterator) o6).hasNext();
                    if (i8 == 0) { block = 23; continue; }
                case 19:
                    o8 = ((api.java.util.Iterator) o6).next();
                    i9 = ((api.java.util.List) o4).contains(o8);
                    if (i9 != 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    ((api.java.util.List) o4).remove(o8);
                    block = 18; continue;
                case 22:
                    o4 = api.H.FirewallManagerImpl.O2();
                    o4 = ((api.H.FirewallManagerImpl$d) o4).a();
                    o6 = ((api.z1.PersistentCustomFirewallRuleBundle) o7).getPackageNames();
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "App group for uid ";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append(i1);
                    o1 = " has been changed. Old group: ";
                    ((api.java.lang.StringBuilder) o8).append(o1);
                    ((api.java.lang.StringBuilder) o8).append$2(o6);
                    o1 = ", new group: ";
                    ((api.java.lang.StringBuilder) o8).append(o1);
                    ((api.java.lang.StringBuilder) o8).append$2(o5);
                    o1 = ((api.java.lang.StringBuilder) o8).$toString();
                    ((api.C3.Logger) o4).debug(o1);
                case 23:
                    ((api.java.util.List) o2).remove(o7);
                    api.H.FirewallManagerImpl.Eb(o0, o2);
                    o0 = ((api.H.FirewallManagerImpl$C) self).e;
                    o0 = api.H.FirewallManagerImpl.K1(o0);
                    ((api.j3.CacheBox) o0).g();
                    o0 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o0).$init(o3);
                    return o0;
                case 24:
                    o0 = api.H.FirewallManagerImpl.O2();
                    o0 = ((api.H.FirewallManagerImpl$d) o0).a();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to find custom firewall rule bundle for uid ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).debug(o1);
                    o0 = api.C5.OptionalHolder.$allocate();
                    ((api.C5.OptionalHolder) o0).$init(o4);
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.H.FirewallManagerImpl$C) self).a();
        return o0;
    }
}
