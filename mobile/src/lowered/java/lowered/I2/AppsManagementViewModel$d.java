package lowered.I2;

/** AppsManagementViewModel.kt (I2.k$d) */
public final class AppsManagementViewModel$d {
    /** Lh/d$d; */
    public Object app;
    /** LX4/a; */
    public Object iconColorStrategy;
    public boolean trafficRoutingEnabled;
    public boolean blockAdsAllowed;
    public boolean adBlockingEnabled;
    public boolean filterTrafficAllowed;
    public boolean httpsFilteringEnabled;
    public boolean proxyEnabled;
    public boolean firewallEnabled;

    /** <init>(Lh/d$d;LX4/a;ZZZZZZZ)V */
    public static void initialize(Object self, Object app, Object iconColorStrategy, int trafficRoutingEnabled, int blockAdsAllowed, int adBlockingEnabled, int filterTrafficAllowed, int httpsFilteringEnabled, int proxyEnabled, int firewallEnabled) throws Throwable {
        Object o0 = null;
        o0 = "app";
        api.kotlin.jvm.internal.Intrinsics.g(app, o0);
        o0 = "iconColorStrategy";
        api.kotlin.jvm.internal.Intrinsics.g(iconColorStrategy, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.AppsManagementViewModel$d) self).app = app;
        ((api.I2.AppsManagementViewModel$d) self).iconColorStrategy = iconColorStrategy;
        ((api.I2.AppsManagementViewModel$d) self).trafficRoutingEnabled = trafficRoutingEnabled;
        ((api.I2.AppsManagementViewModel$d) self).blockAdsAllowed = blockAdsAllowed;
        ((api.I2.AppsManagementViewModel$d) self).adBlockingEnabled = adBlockingEnabled;
        ((api.I2.AppsManagementViewModel$d) self).filterTrafficAllowed = filterTrafficAllowed;
        ((api.I2.AppsManagementViewModel$d) self).httpsFilteringEnabled = httpsFilteringEnabled;
        ((api.I2.AppsManagementViewModel$d) self).proxyEnabled = proxyEnabled;
        ((api.I2.AppsManagementViewModel$d) self).firewallEnabled = firewallEnabled;
        return;
    }

    /** a()Z */
    public static int getAdBlockingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.AppsManagementViewModel$d) self).adBlockingEnabled;
        return i0;
    }

    /** b()Lh/d$d; */
    public static Object getApp(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsManagementViewModel$d) self).app;
        return o0;
    }

    /** c()Z */
    public static int getFilterTrafficAllowed(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.AppsManagementViewModel$d) self).filterTrafficAllowed;
        return i0;
    }

    /** d()Z */
    public static int getFirewallEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.AppsManagementViewModel$d) self).firewallEnabled;
        return i0;
    }

    /** e()Z */
    public static int getHttpsFilteringEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.AppsManagementViewModel$d) self).httpsFilteringEnabled;
        return i0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I2.AppsManagementViewModel$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.AppsManagementViewModel$d.class);
                    o1 = ((api.I2.AppsManagementViewModel$d) self).app;
                    o3 = ((api.I2.AppsManagementViewModel$d) other).app;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.AppsManagementViewModel$d) self).iconColorStrategy;
                    o3 = ((api.I2.AppsManagementViewModel$d) other).iconColorStrategy;
                    if (o1 == o3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).trafficRoutingEnabled;
                    i3 = ((api.I2.AppsManagementViewModel$d) other).trafficRoutingEnabled;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).blockAdsAllowed;
                    i3 = ((api.I2.AppsManagementViewModel$d) other).blockAdsAllowed;
                    if (i1 == i3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).adBlockingEnabled;
                    i3 = ((api.I2.AppsManagementViewModel$d) other).adBlockingEnabled;
                    if (i1 == i3) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).filterTrafficAllowed;
                    i3 = ((api.I2.AppsManagementViewModel$d) other).filterTrafficAllowed;
                    if (i1 == i3) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).httpsFilteringEnabled;
                    i3 = ((api.I2.AppsManagementViewModel$d) other).httpsFilteringEnabled;
                    if (i1 == i3) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).proxyEnabled;
                    i3 = ((api.I2.AppsManagementViewModel$d) other).proxyEnabled;
                    if (i1 == i3) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    i1 = ((api.I2.AppsManagementViewModel$d) self).firewallEnabled;
                    iA1 = ((api.I2.AppsManagementViewModel$d) other).firewallEnabled;
                    if (i1 == iA1) { block = 22; continue; }
                case 21:
                    return i2;
                case 22:
                    return i0;
            }
        }
    }

    /** f()LX4/a; */
    public static Object getIconColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AppsManagementViewModel$d) self).iconColorStrategy;
        return o0;
    }

    /** g()Z */
    public static int getProxyEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.AppsManagementViewModel$d) self).proxyEnabled;
        return i0;
    }

    /** h()Z */
    public static int getTrafficRoutingEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I2.AppsManagementViewModel$d) self).trafficRoutingEnabled;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.I2.AppsManagementViewModel$d) self).app;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.I2.AppsManagementViewModel$d) self).iconColorStrategy;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).trafficRoutingEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).blockAdsAllowed;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).adBlockingEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).filterTrafficAllowed;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).httpsFilteringEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).proxyEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.I2.AppsManagementViewModel$d) self).firewallEnabled;
        i1 = api.java.lang.Boolean.$hashCode(i1);
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        o0 = ((api.I2.AppsManagementViewModel$d) self).app;
        o1 = ((api.I2.AppsManagementViewModel$d) self).iconColorStrategy;
        i2 = ((api.I2.AppsManagementViewModel$d) self).trafficRoutingEnabled;
        i3 = ((api.I2.AppsManagementViewModel$d) self).blockAdsAllowed;
        i4 = ((api.I2.AppsManagementViewModel$d) self).adBlockingEnabled;
        i5 = ((api.I2.AppsManagementViewModel$d) self).filterTrafficAllowed;
        i6 = ((api.I2.AppsManagementViewModel$d) self).httpsFilteringEnabled;
        i7 = ((api.I2.AppsManagementViewModel$d) self).proxyEnabled;
        i8 = ((api.I2.AppsManagementViewModel$d) self).firewallEnabled;
        o9 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o9).$init();
        o10 = "AppToShow(app=";
        ((api.java.lang.StringBuilder) o9).append(o10);
        ((api.java.lang.StringBuilder) o9).append$2(o0);
        o0 = ", iconColorStrategy=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(o1);
        o0 = ", trafficRoutingEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i2);
        o0 = ", blockAdsAllowed=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i3);
        o0 = ", adBlockingEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i4);
        o0 = ", filterTrafficAllowed=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i5);
        o0 = ", httpsFilteringEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i6);
        o0 = ", proxyEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i7);
        o0 = ", firewallEnabled=";
        ((api.java.lang.StringBuilder) o9).append(o0);
        ((api.java.lang.StringBuilder) o9).append$2(i8);
        o0 = ")";
        ((api.java.lang.StringBuilder) o9).append(o0);
        o0 = ((api.java.lang.StringBuilder) o9).$toString();
        return o0;
    }
}
