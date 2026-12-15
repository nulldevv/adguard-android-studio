package lowered.F;

/** FirewallManagerImpl.kt (F.y$j) */
public final class FirewallManagerImpl$j {
    /** LF/y; */
    public Object e;
    public int i;
    /** Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType; */
    public Object j;
    public boolean k;
    public boolean l;

    /** <init>(LF/y;ILcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;ZZ)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.F.FirewallManagerImpl$j) self).e = arg1;
        ((api.F.FirewallManagerImpl$j) self).i = arg2;
        ((api.F.FirewallManagerImpl$j) self).j = arg3;
        ((api.F.FirewallManagerImpl$j) self).k = arg4;
        ((api.F.FirewallManagerImpl$j) self).l = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.F.FirewallManagerImpl$j) self).invoke();
        return o0;
    }

    /** invoke()Lm6/n; */
    public static Object invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.F.FirewallManagerImpl$j) self).e;
                    o0 = api.F.FirewallManagerImpl.S1(o0);
                    o0 = ((api.m2.CacheBox) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.util.Map.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 34; continue; }
                case 1:
                    i2 = ((api.F.FirewallManagerImpl$j) self).i;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o0 = ((api.java.util.Map) o0).get(o2);
                    o0 = bridge.Runtime.cast(o0, api.F.CustomFirewallRuleBundle.class);
                    if (o0 == null) { block = 34; continue; }
                case 2:
                    o2 = ((api.F.FirewallManagerImpl$j) self).e;
                    o3 = ((api.F.FirewallManagerImpl$j) self).j;
                    i4 = ((api.F.FirewallManagerImpl$j) self).k;
                    i5 = ((api.F.FirewallManagerImpl$j) self).l;
                    i2 = ((api.F.FirewallManagerImpl) o2).getCustomRulesEnabled();
                    if (i2 != 0) { block = 5; continue; }
                case 3:
                    o0 = api.F.FirewallManagerImpl.V1();
                    o0 = ((api.F.FirewallManagerImpl$d) o0).a();
                    o2 = "Cannot choose \'custom app rule firewall strategy\' since custom rules are disabled";
                    ((api.F2.Logger) o0).debug(o2);
                case 4:
                    o0 = o1;
                    block = 32; continue;
                case 5:
                    if (i4 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.o1.PersistentCustomFirewallRuleBundle) o0).getInternetRoamingState();
                    o4 = api.java.lang.Boolean.TRUE;
                    i4 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i4 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.F.FirewallStrategies$c.$allocate();
                    ((api.F.FirewallStrategies$c) o0).$init(o3);
                    block = 32; continue;
                case 8:
                    o4 = api.java.lang.Boolean.FALSE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.F.FirewallStrategies$m.$allocate();
                    ((api.F.FirewallStrategies$m) o0).$init(o3);
                    block = 32; continue;
                case 10:
                    o2 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                    o4 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Any;
                    o2 = new api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType[] {(api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o2, (api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o4};
                    i2 = api.A2.EnumExtensions.a(o3, o2);
                    if (i2 == 0) { block = 21; continue; }
                case 11:
                    o2 = ((api.o1.PersistentCustomFirewallRuleBundle) o0).getInternetOnCellularIsAllowed();
                    o4 = api.java.lang.Boolean.TRUE;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    o0 = api.F.FirewallStrategies$a.$allocate();
                    ((api.F.FirewallStrategies$a) o0).$init(o3);
                    block = 32; continue;
                case 13:
                    o6 = api.java.lang.Boolean.FALSE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o6);
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o0 = api.F.FirewallStrategies$k.$allocate();
                    ((api.F.FirewallStrategies$k) o0).$init(o3);
                    block = 32; continue;
                case 15:
                    o0 = ((api.o1.PersistentCustomFirewallRuleBundle) o0).getInternetOnCellularIsAllowedWhenScreenTurnedOff();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, o4);
                    if (i2 == 0) { block = 18; continue; }
                case 16:
                    if (i5 == 0) { block = 4; continue; }
                case 17:
                    o0 = api.F.FirewallStrategies$b.$allocate();
                    ((api.F.FirewallStrategies$b) o0).$init(o3);
                    block = 32; continue;
                case 18:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o6);
                    if (i0 == 0) { block = 4; continue; }
                case 19:
                    if (i5 == 0) { block = 4; continue; }
                case 20:
                    o0 = api.F.FirewallStrategies$l.$allocate();
                    ((api.F.FirewallStrategies$l) o0).$init(o3);
                    block = 32; continue;
                case 21:
                    o2 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
                    o2 = new api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType[] {(api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o2, (api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o4};
                    i2 = api.A2.EnumExtensions.a(o3, o2);
                    if (i2 == 0) { block = 4; continue; }
                case 22:
                    o2 = ((api.o1.PersistentCustomFirewallRuleBundle) o0).getInternetOnWiFiIsAllowed();
                    o4 = api.java.lang.Boolean.TRUE;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o2, o4);
                    if (i6 == 0) { block = 24; continue; }
                case 23:
                    o0 = api.F.FirewallStrategies$d.$allocate();
                    ((api.F.FirewallStrategies$d) o0).$init(o3);
                    block = 32; continue;
                case 24:
                    o6 = api.java.lang.Boolean.FALSE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o2, o6);
                    if (i2 == 0) { block = 26; continue; }
                case 25:
                    o0 = api.F.FirewallStrategies$n.$allocate();
                    ((api.F.FirewallStrategies$n) o0).$init(o3);
                    block = 32; continue;
                case 26:
                    o0 = ((api.o1.PersistentCustomFirewallRuleBundle) o0).getInternetOnWiFiIsAllowedWhenScreenTurnedOff();
                    i2 = api.kotlin.jvm.internal.Intrinsics.a(o0, o4);
                    if (i2 == 0) { block = 29; continue; }
                case 27:
                    if (i5 == 0) { block = 4; continue; }
                case 28:
                    o0 = api.F.FirewallStrategies$e.$allocate();
                    ((api.F.FirewallStrategies$e) o0).$init(o3);
                    block = 32; continue;
                case 29:
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o6);
                    if (i0 == 0) { block = 4; continue; }
                case 30:
                    if (i5 == 0) { block = 4; continue; }
                case 31:
                    o0 = api.F.FirewallStrategies$o.$allocate();
                    ((api.F.FirewallStrategies$o) o0).$init(o3);
                case 32:
                    if (o0 == null) { block = 34; continue; }
                case 33:
                    o1 = o0;
                    block = 60; continue;
                case 34:
                    o0 = ((api.F.FirewallManagerImpl$j) self).e;
                    o2 = ((api.F.FirewallManagerImpl$j) self).j;
                    i3 = ((api.F.FirewallManagerImpl$j) self).k;
                    i4 = ((api.F.FirewallManagerImpl$j) self).l;
                    o5 = api.F.FirewallManagerImpl.X1(o0);
                    i0 = ((api.F.FirewallManagerImpl) o0).getGlobalRuleEnabled();
                    if (i0 != 0) { block = 36; continue; }
                case 35:
                    o0 = api.F.FirewallManagerImpl.V1();
                    o0 = ((api.F.FirewallManagerImpl$d) o0).a();
                    o2 = "Cannot choose \'global firewall strategy\' since global rule is disabled";
                    ((api.F2.Logger) o0).debug(o2);
                    block = 60; continue;
                case 36:
                    if (i3 == 0) { block = 42; continue; }
                case 37:
                    i0 = ((api.F.GlobalFirewallRule) o5).e();
                    i1 = 1;
                    if (i0 != i1) { block = 39; continue; }
                case 38:
                    o0 = api.F.FirewallStrategies$h.$allocate();
                    ((api.F.FirewallStrategies$h) o0).$init(o2);
                    block = 33; continue;
                case 39:
                    if (i0 != 0) { block = 41; continue; }
                case 40:
                    o0 = api.F.FirewallStrategies$r.$allocate();
                    ((api.F.FirewallStrategies$r) o0).$init(o2);
                    block = 33; continue;
                case 41:
                    o0 = api.m6.NoWhenBranchMatchedException.$allocate();
                    ((api.m6.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 42:
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
                    o3 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Any;
                    o0 = new api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType[] {(api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o0, (api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o3};
                    i0 = api.A2.EnumExtensions.a(o2, o0);
                    if (i0 == 0) { block = 51; continue; }
                case 43:
                    i0 = ((api.F.GlobalFirewallRule) o5).a();
                    if (i0 != 0) { block = 45; continue; }
                case 44:
                    o0 = api.F.FirewallStrategies$p.$allocate();
                    ((api.F.FirewallStrategies$p) o0).$init(o2);
                    block = 33; continue;
                case 45:
                    i0 = ((api.F.GlobalFirewallRule) o5).b();
                    if (i0 != 0) { block = 48; continue; }
                case 46:
                    if (i4 == 0) { block = 48; continue; }
                case 47:
                    o0 = api.F.FirewallStrategies$q.$allocate();
                    ((api.F.FirewallStrategies$q) o0).$init(o2);
                    block = 33; continue;
                case 48:
                    if (i4 == 0) { block = 50; continue; }
                case 49:
                    o0 = api.F.FirewallStrategies$g.$allocate();
                    ((api.F.FirewallStrategies$g) o0).$init(o2);
                    block = 33; continue;
                case 50:
                    o0 = api.F.FirewallStrategies$f.$allocate();
                    ((api.F.FirewallStrategies$f) o0).$init(o2);
                    block = 33; continue;
                case 51:
                    o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
                    o0 = new api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType[] {(api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o0, (api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType) o3};
                    i0 = api.A2.EnumExtensions.a(o2, o0);
                    if (i0 == 0) { block = 60; continue; }
                case 52:
                    i0 = ((api.F.GlobalFirewallRule) o5).c();
                    if (i0 != 0) { block = 54; continue; }
                case 53:
                    o0 = api.F.FirewallStrategies$s.$allocate();
                    ((api.F.FirewallStrategies$s) o0).$init(o2);
                    block = 33; continue;
                case 54:
                    i0 = ((api.F.GlobalFirewallRule) o5).d();
                    if (i0 != 0) { block = 57; continue; }
                case 55:
                    if (i4 == 0) { block = 57; continue; }
                case 56:
                    o0 = api.F.FirewallStrategies$t.$allocate();
                    ((api.F.FirewallStrategies$t) o0).$init(o2);
                    block = 33; continue;
                case 57:
                    if (i4 == 0) { block = 59; continue; }
                case 58:
                    o0 = api.F.FirewallStrategies$j.$allocate();
                    ((api.F.FirewallStrategies$j) o0).$init(o2);
                    block = 33; continue;
                case 59:
                    o0 = api.F.FirewallStrategies$i.$allocate();
                    ((api.F.FirewallStrategies$i) o0).$init(o2);
                    block = 33; continue;
                case 60:
                    o0 = ((api.F.FirewallManagerImpl$j) self).j;
                    o0 = api.m6.Tuples$t.a(o1, o0);
                    return o0;
            }
        }
    }
}
