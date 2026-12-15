package lowered.H;

/** FirewallManagerImpl.kt (H.y$G) */
public final class FirewallManagerImpl$G {
    /** LH/y; */
    public Object e;
    public int i;
    /** Ljava/lang/Boolean; */
    public Object j;

    /** <init>(LH/y;ILjava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.H.FirewallManagerImpl$G) self).e = arg1;
        ((api.H.FirewallManagerImpl$G) self).i = arg2;
        ((api.H.FirewallManagerImpl$G) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.H.FirewallManagerImpl$G) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i2 = 0, i5 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = ((api.H.FirewallManagerImpl$G) o0).e;
                    i2 = ((api.H.FirewallManagerImpl$G) o0).i;
                    o3 = ((api.H.FirewallManagerImpl$G) o0).j;
                    o4 = api.H.FirewallManagerImpl.K1(o1);
                    o4 = ((api.j3.CacheBox) o4).b();
                    o4 = bridge.Runtime.cast(o4, api.java.util.Map.class);
                    i5 = 0;
                    o5 = null;
                    if (o4 == null) { block = 3; continue; }
                case 1:
                    o6 = api.java.lang.Integer.valueOf(i2);
                    o4 = ((api.java.util.Map) o4).get(o6);
                    o4 = bridge.Runtime.cast(o4, api.H.CustomFirewallRuleBundle.class);
                    if (o4 == null) { block = 3; continue; }
                case 2:
                    ((api.z1.PersistentCustomFirewallRuleBundle) o4).setInternetOnCellularIsAllowedWhenScreenTurnedOff(o3);
                    block = 4; continue;
                case 3:
                    o4 = o5;
                case 4:
                    if (o4 == null) { block = 17; continue; }
                case 5:
                    o6 = api.H.FirewallManagerImpl.S2(o1);
                    o6 = api.f7.q.b1(o6);
                    o7 = api.H.FirewallManagerImpl.c2(o1);
                    i8 = 0;
                    o8 = null;
                    o7 = ((api.h.AppsProvider) o7).w(i8);
                    o8 = api.java.lang.Integer.valueOf(i2);
                    o7 = ((api.java.util.Map) o7).get(o8);
                    o9 = o7;
                    o9 = bridge.Runtime.cast(o9, api.java.util.List.class);
                    if (o9 != null) { block = 7; continue; }
                case 6:
                    o1 = api.H.FirewallManagerImpl.O2();
                    o1 = ((api.H.FirewallManagerImpl$d) o1).a();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "No group associated with UID ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ", cannot assemble custom firewall rule bundle";
                    ((api.java.lang.StringBuilder) o3).append(o2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o1).debug(o2);
                    block = 19; continue;
                case 7:
                    o2 = ((api.java.lang.Iterable) o6).iterator();
                case 8:
                    i7 = ((api.java.util.Iterator) o2).hasNext();
                    if (i7 == 0) { block = 13; continue; }
                case 9:
                    o7 = ((api.java.util.Iterator) o2).next();
                    o8 = o7;
                    o8 = bridge.Runtime.cast(o8, api.z1.PersistentCustomFirewallRuleBundle.class);
                    o8 = ((api.z1.PersistentCustomFirewallRuleBundle) o8).getPackageNames();
                    o8 = api.f7.q.d1(o8);
                    o10 = ((api.java.lang.Iterable) o9).iterator();
                case 10:
                    i11 = ((api.java.util.Iterator) o10).hasNext();
                    if (i11 == 0) { block = 8; continue; }
                case 11:
                    o11 = ((api.java.util.Iterator) o10).next();
                    i11 = ((api.java.util.Set) o8).contains(o11);
                    if (i11 == 0) { block = 10; continue; }
                case 12:
                    o5 = o7;
                case 13:
                    o5 = bridge.Runtime.cast(o5, api.z1.PersistentCustomFirewallRuleBundle.class);
                    if (o5 != null) { block = 15; continue; }
                case 14:
                    o2 = api.z1.PersistentCustomFirewallRuleBundle.$allocate();
                    i15 = 62;
                    i16 = 0;
                    o16 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o8 = o2;
                    ((api.z1.PersistentCustomFirewallRuleBundle) o8).$init(o9, o10, o11, o12, o13, o14, i15, o16);
                    ((api.z1.PersistentCustomFirewallRuleBundle) o2).setInternetOnCellularIsAllowedWhenScreenTurnedOff(o3);
                    ((api.java.util.List) o6).add(o2);
                    block = 16; continue;
                case 15:
                    ((api.z1.PersistentCustomFirewallRuleBundle) o4).setInternetOnCellularIsAllowedWhenScreenTurnedOff(o3);
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) o4).getInternetOnCellularIsAllowed();
                    ((api.z1.PersistentCustomFirewallRuleBundle) o5).setInternetOnCellularIsAllowed(o2);
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) o4).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    ((api.z1.PersistentCustomFirewallRuleBundle) o5).setInternetOnCellularIsAllowedWhenScreenTurnedOff(o2);
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) o4).getInternetOnWiFiIsAllowed();
                    ((api.z1.PersistentCustomFirewallRuleBundle) o5).setInternetOnWiFiIsAllowed(o2);
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) o4).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    ((api.z1.PersistentCustomFirewallRuleBundle) o5).setInternetOnWiFiIsAllowedWhenScreenTurnedOff(o2);
                    o2 = ((api.z1.PersistentCustomFirewallRuleBundle) o4).getInternetRoamingState();
                    ((api.z1.PersistentCustomFirewallRuleBundle) o5).setInternetRoamingState(o2);
                case 16:
                    api.H.FirewallManagerImpl.Eb(o1, o6);
                    block = 18; continue;
                case 17:
                    o4 = api.H.CustomFirewallRuleBundle.$allocate();
                    ((api.H.CustomFirewallRuleBundle) o4).$init(i2);
                    ((api.z1.PersistentCustomFirewallRuleBundle) o4).setInternetOnCellularIsAllowedWhenScreenTurnedOff(o3);
                    o3 = api.e7.Unit.a;
                    api.H.FirewallManagerImpl.z(o1, i2, o4);
                case 18:
                    o1 = api.H.FirewallManagerImpl.K1(o1);
                    ((api.j3.CacheBox) o1).g();
                case 19:
                    return;
            }
        }
    }
}
