package lowered.y1;

/** Extensions.kt (y1.e) */
public final class Extensions {
    /** LC3/n; */
    public static Object LOG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.C3.LoggerFactory.a;
        o1 = "VpnBuilder";
        o0 = ((api.C3.LoggerFactory) o0).a(o1);
        api.y1.Extensions.LOG = o0;
        return;
    }

    /** a(Landroid/net/VpnService$Builder;LT3/a;)Landroid/net/VpnService$Builder; */
    public static Object a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = " uid=";
                    o1 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = "excludedApps";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o1);
                    arg2 = ((api.T3.ExcludedApps) arg2).getAppsMap();
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map$Entry.class);
                    o2 = ((api.java.util.Map$Entry) o1).getKey();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o1 = ((api.java.util.Map$Entry) o1).getValue();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i1 = ((api.java.lang.Number) o1).intValue();
                case 3:
                    try {
                        o3 = api.y1.Extensions.LOG;
                        o4 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o4).$init();
                        o5 = "Excluding app from VPN: name=";
                        ((api.java.lang.StringBuilder) o4).append(o5);
                        ((api.java.lang.StringBuilder) o4).append(o2);
                        ((api.java.lang.StringBuilder) o4).append(o0);
                        ((api.java.lang.StringBuilder) o4).append(i1);
                        o4 = ((api.java.lang.StringBuilder) o4).$toString();
                        ((api.C3.Logger) o3).info(o4);
                        ((api.android.net.VpnService$Builder) arg1).addDisallowedApplication(o2);
                    } catch (caught.api.android.content.pm.PackageManager$NameNotFoundException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o3 = caughtError;
                    o4 = api.y1.Extensions.LOG;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Cannot exclude app with name=";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    ((api.java.lang.StringBuilder) o5).append(i1);
                    o1 = " due to error";
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.Logger) o4).warn(o1, o3);
                    block = 1; continue;
                case 6:
                    return arg1;
            }
        }
    }

    /** b(Landroid/net/VpnService$Builder;Z)Landroid/net/VpnService$Builder; */
    public static Object b(Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    oA1 = "198.18.53.53";
                    ((api.android.net.VpnService$Builder) arg1).addDnsServer(oA1);
                    i0 = 32;
                    arg1 = ((api.android.net.VpnService$Builder) arg1).addRoute(oA1, i0);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** c(Landroid/net/VpnService$Builder;Landroid/content/Context;Ly1/g;)Landroid/net/VpnService$Builder; */
    public static Object c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "applicationContext";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.y1.SupportClasses$g) arg3).l();
                    i1 = 32;
                    ((api.android.net.VpnService$Builder) arg1).addAddress(o0, i1);
                    i0 = ((api.y1.SupportClasses$g) arg3).j();
                    o2 = "addRoute(...)";
                    i3 = 0;
                    o3 = null;
                    o4 = "0.0.0.0";
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.y1.Extensions.LOG;
                    arg3 = "VPN is configured to use the default IPv4 route 0.0.0.0/0 ";
                    ((api.C3.Logger) arg2).info(arg3);
                    arg1 = ((api.android.net.VpnService$Builder) arg1).addRoute(o4, i3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    return arg1;
                case 2:
                    i0 = ((api.y1.SupportClasses$g) arg3).i();
                    if (i0 != 0) { block = 5; continue; }
                case 3:
                    o0 = api.Y2.AndroidWorkaroundUtils.a;
                    i0 = ((api.Y2.AndroidWorkaroundUtils) o0).a(arg2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.y1.Extensions.LOG;
                    arg3 = "Using default IPv4 routes in the Maxima Telecom Wi-Fi network";
                    ((api.C3.Logger) arg2).info(arg3);
                    arg1 = ((api.android.net.VpnService$Builder) arg1).addRoute(o4, i3);
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o2);
                    return arg1;
                case 5:
                    i0 = ((api.y1.SupportClasses$g) arg3).k();
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 16; continue; }
                case 6:
                    o0 = "wifi";
                    arg2 = ((api.android.content.Context) arg2).getSystemService(o0);
                    i0 = (arg2 instanceof api.android.net.wifi.WifiManager ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    arg2 = bridge.Runtime.cast(arg2, api.android.net.wifi.WifiManager.class);
                    block = 9; continue;
                case 8:
                    arg2 = o2;
                case 9:
                    if (arg2 == null) { block = 12; continue; }
                case 10:
                    arg2 = ((api.android.net.wifi.WifiManager) arg2).getDhcpInfo();
                    if (arg2 == null) { block = 12; continue; }
                case 11:
                    api.kotlin.jvm.internal.Intrinsics.d(arg2);
                    o0 = api.G5.Networker.n;
                    iA1 = ((api.android.net.DhcpInfo) arg2).gateway;
                    arg2 = ((api.G5.NetworkerCommonPart) o0).a(iA1);
                    block = 13; continue;
                case 12:
                    arg2 = o2;
                case 13:
                    o0 = api.y1.Extensions.LOG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "VPN is configured to use the complex IPv4 route ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(arg2);
                    o4 = "/32";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    o3 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o0).info(o3);
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    o0 = api.N3.CidrRange.k;
                    o2 = ((api.N3.CidrRange$a) o0).d(arg2, i1);
                case 15:
                    arg2 = api.y1.Extensions.g(arg3, o2);
                    api.y1.Extensions.e(arg1, arg2);
                    block = 17; continue;
                case 16:
                    iA1 = 2;
                    arg2 = api.y1.Extensions.h(arg3, o2, iA1, o2);
                    api.y1.Extensions.e(arg1, arg2);
                case 17:
                    arg2 = api.y1.Extensions.LOG;
                    arg3 = "Network routes added successfully";
                    ((api.C3.Logger) arg2).info(arg3);
                    return arg1;
            }
        }
    }

    /** d(Landroid/net/VpnService$Builder;Ly1/g;)Landroid/net/VpnService$Builder; */
    public static Object d(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    i0 = ((api.y1.SupportClasses$g) arg2).n();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg2 = api.y1.Extensions.LOG;
                    o0 = "IPv6 filtering is disabled by the VPN configuration";
                    ((api.C3.Logger) arg2).info(o0);
                    block = 5; continue;
                case 2:
                    i0 = ((api.y1.SupportClasses$g) arg2).a();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    arg2 = api.y1.Extensions.LOG;
                    o0 = "No active IPv6 interfaces, do nothing";
                    ((api.C3.Logger) arg2).info(o0);
                    block = 5; continue;
                case 4:
                    o0 = api.y1.Extensions.LOG;
                    o1 = ((api.y1.SupportClasses$g) arg2).m();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "VPN is configured to use the following IPv6 address: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = "/64";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    o0 = ((api.y1.SupportClasses$g) arg2).m();
                    i1 = 64;
                    ((api.android.net.VpnService$Builder) arg1).addAddress(o0, i1);
                    arg2 = api.y1.Extensions.i(arg2);
                    api.y1.Extensions.e(arg1, arg2);
                case 5:
                    return arg1;
            }
        }
    }

    /** e(Landroid/net/VpnService$Builder;Ljava/util/List;)V */
    public static void e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "routes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.y1.Extensions.LOG;
                    i1 = ((api.java.util.List) arg2).size();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Adding ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(i1);
                    o1 = " routes to the VPN";
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o0).info(o1);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.N3.CidrRange.class);
                    o1 = api.y1.Extensions.LOG;
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Adding route ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).debug(o2);
                    o2 = ((api.N3.CidrRange) o0).getAddressAsString();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Routs \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = "\' is null";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).warn(o0);
                    block = 1; continue;
                case 4:
                    try {
                        i1 = ((api.N3.CidrRange) o0).getPrefixLen();
                        ((api.android.net.VpnService$Builder) arg1).addRoute(o2, i1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 1; continue;
                case 6:
                    o1 = caughtError;
                    o2 = api.y1.Extensions.LOG;
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Cannot add route ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.C3.Logger) o2).error(o0, o1);
                    block = 1; continue;
                case 7:
                    return;
            }
        }
    }

    /** f(Landroid/content/Context;)Landroid/app/PendingIntent; */
    public static Object f(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.android.content.Context) arg1).getPackageManager();
        o1 = ((api.android.content.Context) arg1).getPackageName();
        o0 = ((api.android.content.pm.PackageManager) o0).getLaunchIntentForPackage(o1);
        arg1 = ((api.android.content.Context) arg1).getApplicationContext();
        i1 = 0;
        o1 = null;
        i2 = api.x3.PendingIntentExtensions.a(i1);
        arg1 = api.android.app.PendingIntent.getActivity(arg1, i1, o0, i2);
        o0 = "getActivity(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** g(Ly1/g;LN3/b;)Ljava/util/List; */
    public static Object g(Object configuration, Object gatewayAddress) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N3.CidrRange.k;
                    o1 = "0.0.0.0";
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.N3.CidrRange$a) o0).d(o1, i2);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    configuration = api.f7.q.m();
                    gatewayAddress = api.y1.Extensions.LOG;
                    o0 = "Can\'t create CIDR range by \'0.0.0.0:0\'";
                    ((api.C3.Logger) gatewayAddress).warn(o0);
                    return configuration;
                case 2:
                    configuration = ((api.y1.SupportClasses$g) configuration).g();
                    configuration = api.y1.Extensions.l(configuration);
                    configuration = ((api.N3.CidrRange$a) o0).e(o1, configuration);
                    configuration = api.f7.q.b1(configuration);
                    if (gatewayAddress == null) { block = 8; continue; }
                case 3:
                    o0 = ((api.java.lang.Iterable) configuration).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.N3.CidrRange.class);
                    i1 = ((api.N3.CidrRange) o1).e(gatewayAddress);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    return configuration;
                case 7:
                    ((api.java.util.List) configuration).add(gatewayAddress);
                case 8:
                    return configuration;
            }
        }
    }

    /** h(Ly1/g;LN3/b;ILjava/lang/Object;)Ljava/util/List; */
    public static Object h(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                case 2:
                    arg1 = api.y1.Extensions.g(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** i(Ly1/g;)Ljava/util/List; */
    public static Object i(Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.N3.CidrRange.k;
                    o1 = "::0";
                    i2 = 0;
                    o2 = null;
                    o1 = ((api.N3.CidrRange$a) o0).d(o1, i2);
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    configuration = api.f7.q.m();
                    o0 = api.y1.Extensions.LOG;
                    o1 = "Can\'t create CIDR range with \'::0:0\'";
                    ((api.C3.Logger) o0).warn(o1);
                    return configuration;
                case 2:
                    o2 = "64:ff9b::";
                    i3 = 96;
                    o2 = ((api.N3.CidrRange$a) o0).d(o2, i3);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    configuration = api.f7.q.m();
                    o0 = api.y1.Extensions.LOG;
                    o1 = "Can\'t create CIDR range with \'64:ff9b:::96\'";
                    ((api.C3.Logger) o0).warn(o1);
                    return configuration;
                case 4:
                    configuration = ((api.y1.SupportClasses$g) configuration).h();
                    configuration = api.y1.Extensions.l(configuration);
                    o1 = new api.N3.CidrRange[] {(api.N3.CidrRange) o1, (api.N3.CidrRange) o2};
                    o1 = api.f7.q.p(o1);
                    configuration = ((api.N3.CidrRange$a) o0).f(o1, configuration);
                    return configuration;
            }
        }
    }

    /** j(Landroid/net/VpnService$Builder;)Landroid/net/VpnService$Builder; */
    public static Object j(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = 0;
        o0 = null;
        arg1 = ((api.android.net.VpnService$Builder) arg1).setUnderlyingNetworks(o0);
        o0 = "setUnderlyingNetworks(...)";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        return arg1;
    }

    /** k(Landroid/net/VpnService$Builder;)Landroid/net/VpnService$Builder; */
    public static Object k(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.k3.AndroidVersion.a;
                    i0 = ((api.k3.AndroidVersion) o0).isAndroidQOrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    arg1 = api.y1.d.a(arg1, i0);
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** l(Ljava/util/List;)Ljava/util/List; */
    public static Object l(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 8; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                case 3:
                    try {
                        o2 = api.N3.CidrRange.k;
                        o1 = ((api.N3.CidrRange$a) o2).c(o1);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = caughtError;
                    o3 = api.y1.Extensions.LOG;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Cannot convert line to CidrRange: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o3).warn(o1, o2);
                    i1 = 0;
                    o1 = null;
                case 6:
                    if (o1 == null) { block = 1; continue; }
                case 7:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 8:
                    return o0;
            }
        }
    }
}
