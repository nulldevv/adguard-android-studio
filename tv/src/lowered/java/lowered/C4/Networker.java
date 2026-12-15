package lowered.C4;

/** Networker.android.kt (C4.e) */
public final class Networker {
    /** LC4/e; */
    public static Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C4.Networker.$allocate();
        ((api.C4.Networker) o0).$init();
        api.C4.Networker.n = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.C4.NetworkerCommonPart) self).$init();
        return;
    }

    /** s(LC4/e;[BZILjava/lang/Object;)Ljava/net/InetAddress; */
    public static Object s(Object arg1, Object arg2, int arg3, int arg4, Object arg5) throws Throwable {
        Object oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg3 = 0;
                    oA2 = null;
                case 2:
                    arg1 = ((api.C4.Networker) arg1).r(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** A(Ljava/net/InetAddress;Z)Z */
    public static int A(Object self, Object arg1, int arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == 0) { block = 2; continue; }
                case 1:
                    arg2 = (arg1 instanceof api.java.net.Inet6Address ? 1 : 0);
                    if (arg2 == 0) { block = 6; continue; }
                case 2:
                    arg2 = ((api.java.net.InetAddress) arg1).isLinkLocalAddress();
                    if (arg2 != 0) { block = 6; continue; }
                case 3:
                    arg2 = ((api.java.net.InetAddress) arg1).isSiteLocalAddress();
                    if (arg2 != 0) { block = 6; continue; }
                case 4:
                    iA1 = ((api.java.net.InetAddress) arg1).isLoopbackAddress();
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    iA1 = 1;
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                case 7:
                    return iA1;
            }
        }
    }

    /** B(Ljava/net/NetworkInterface;)Z */
    public static int B(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
                case 1:
                    try {
                        iA1 = ((api.java.net.NetworkInterface) arg1).isUp();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    o1 = "The error occurred while check is network interface is up and running";
                    ((api.F2.Logger) o0).error(o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** C(Ljava/net/NetworkInterface;Z)Z */
    public static int C(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.net.NetworkInterface) arg1).isLoopback();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.java.net.NetworkInterface) arg1).getInterfaceAddresses();
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    o0 = ((api.java.net.NetworkInterface) arg1).getInterfaceAddresses();
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.net.InterfaceAddress.class);
                    o2 = ((api.java.net.InterfaceAddress) o2).getAddress();
                    o3 = ((api.java.net.NetworkInterface) arg1).getDisplayName();
                    i3 = ((api.C4.Networker) self).I(o3);
                    if (i3 != 0) { block = 5; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    i2 = ((api.C4.Networker) self).A(o2, arg2);
                    if (i2 == 0) { block = 5; continue; }
                case 8:
                    i2 = ((api.C4.Networker) self).B(arg1);
                    if (i2 == 0) { block = 5; continue; }
                case 9:
                    iA1 = 1;
                    return iA1;
                case 10:
                    return i1;
            }
        }
    }

    /** D()Z */
    public static int D(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.net.NetworkInterface.getNetworkInterfaces();
                    o1 = "getNetworkInterfaces(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o0 = api.java.util.Collections.list(o0);
                    o1 = "list(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.java.util.Collection) o0).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.net.NetworkInterface.class);
                    o3 = api.C4.Networker.n;
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    i4 = ((api.C4.Networker) o3).B(o1);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    o4 = ((api.java.net.NetworkInterface) o1).getDisplayName();
                    i4 = ((api.C4.Networker) o3).I(o4);
                    if (i4 != 0) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.net.NetworkInterface) o1).getDisplayName();
                    i1 = ((api.C4.Networker) o3).H(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 8:
                    i2 = 1;
                case 9:
                    return i2;
            }
        }
    }

    /** E(Ljava/lang/String;)Z */
    public static int E(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C4.Networker) self).I(arg1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    iA1 = ((api.C4.Networker) self).H(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** F(Ljava/net/NetworkInterface;)V */
    public static void F(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = ((api.C4.Networker) self).B(arg1);
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = ((api.java.net.NetworkInterface) arg1).getDisplayName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = " (";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ((api.java.net.NetworkInterface) arg1).getName();
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = ")";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = " mtu=";
        ((api.java.lang.StringBuilder) o1).append(o2);
        o2 = "append(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o1 = ((api.C4.Networker) self).p(o1, arg1);
        o3 = " isUp=";
        ((api.java.lang.StringBuilder) o1).append(o3);
        ((api.java.lang.StringBuilder) o1).append$3(i0);
        api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
        o0 = " addresses=";
        arg1 = ((api.C4.Networker) self).n(o1, o0, arg1);
        o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
        o1 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o1).$init();
        o2 = "Interface data: ";
        ((api.java.lang.StringBuilder) o1).append(o2);
        ((api.java.lang.StringBuilder) o1).append$2(arg1);
        arg1 = ((api.java.lang.StringBuilder) o1).$toString();
        ((api.F2.Logger) o0).info(arg1);
        return;
    }

    /** G(Landroid/net/ConnectivityManager;)V */
    public static void G(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null;
        int i1 = 0, i2 = 0, i3 = 0, i9 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.android.net.ConnectivityManager) arg1).getAllNetworks();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    o4 = "Networks count: ";
                    ((api.java.lang.StringBuilder) o3).append(o4);
                    ((api.java.lang.StringBuilder) o3).append(i2);
                    o2 = ((api.java.lang.StringBuilder) o3).$toString();
                    ((api.F2.Logger) o1).info(o2);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 2:
                    if (i3 >= i1) { block = 7; continue; }
                case 3:
                    o4 = ((Object[]) o0)[i3];
                    o5 = arg1;
                    o6 = ((api.android.net.ConnectivityManager) o5).getLinkProperties(o4);
                    if (o6 != null) { block = 5; continue; }
                case 4:
                    o6 = api.C4.Networker.n;
                    o6 = ((api.C4.NetworkerCommonPart) o6).getLOG();
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Can\'t get link properties for the network: ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    o4 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.F2.Logger) o6).info(o4);
                    block = 6; continue;
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.c(o6);
                    o7 = api.C4.Networker.n;
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    o9 = "id=";
                    ((api.java.lang.StringBuilder) o8).append(o9);
                    ((api.java.lang.StringBuilder) o8).append$2(o4);
                    o4 = "append(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    i9 = 10;
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o10 = "name=";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    o10 = ((api.android.net.LinkProperties) o6).getInterfaceName();
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o10 = " mtu=";
                    o8 = ((api.C4.Networker) o7).o(o8, o10, o6);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o10 = " domains=[";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    o10 = ((api.android.net.LinkProperties) o6).getDomains();
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    o10 = "]";
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o11 = " privateDns=";
                    o12 = " privateDnsActive=";
                    o8 = ((api.C4.Networker) o7).q(o8, o11, o12, o6);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o11 = " dnsServers=[";
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    o11 = ((api.android.net.LinkProperties) o6).getDnsServers();
                    o12 = "getDnsServers(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o12);
                    o12 = new api.java.net.InetAddress[i2];
                    o13 = ((api.java.util.Collection) o11).toArray(o12);
                    i20 = 62;
                    i21 = 0;
                    o21 = null;
                    o14 = "; ";
                    i15 = 0;
                    o15 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    i18 = 0;
                    o18 = null;
                    i19 = 0;
                    o19 = null;
                    o11 = api.n6.i.b0(o13, o14, o15, o16, i17, o18, o19, i20, o21);
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o11 = " routes=[";
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    o11 = ((api.android.net.LinkProperties) o6).getRoutes();
                    o12 = "getRoutes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o11, o12);
                    o12 = new api.android.net.RouteInfo[i2];
                    o13 = ((api.java.util.Collection) o11).toArray(o12);
                    o14 = "; ";
                    o11 = api.n6.i.b0(o13, o14, o15, o16, i17, o18, o19, i20, o21);
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o11 = " httpProxy=";
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    o11 = ((api.android.net.LinkProperties) o6).getHttpProxy();
                    ((api.java.lang.StringBuilder) o8).append$2(o11);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o11 = " addresses=[";
                    ((api.java.lang.StringBuilder) o8).append(o11);
                    o6 = ((api.android.net.LinkProperties) o6).getLinkAddresses();
                    o11 = "getLinkAddresses(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o6, o11);
                    o11 = new api.android.net.LinkAddress[i2];
                    o12 = ((api.java.util.Collection) o6).toArray(o11);
                    i19 = 62;
                    i20 = 0;
                    o20 = null;
                    o13 = "; ";
                    i14 = 0;
                    o14 = null;
                    i16 = 0;
                    o16 = null;
                    i17 = 0;
                    o17 = null;
                    o6 = api.n6.i.b0(o12, o13, o14, o15, i16, o17, o18, i19, o20);
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append(o10);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    ((api.java.lang.StringBuilder) o8).append$2(i9);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o4);
                    o4 = ((api.C4.NetworkerCommonPart) o7).getLOG();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Network: ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o8);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.F2.Logger) o4).info(o6);
                case 6:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 7:
                    return;
                case 8:
                    o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    o1 = "No networks from Connectivity Manager, nothing to log";
                    ((api.F2.Logger) o0).warn(o1);
                    return;
            }
        }
    }

    /** H(Ljava/lang/String;)Z */
    public static int H(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = "ppp";
                    i1 = 1;
                    iA1 = api.V7.o.I(arg1, o0, i1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** I(Ljava/lang/String;)Z */
    public static int I(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    o0 = "tun";
                    i1 = 1;
                    iA1 = api.V7.o.I(arg1, o0, i1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** n(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/net/NetworkInterface;)Ljava/lang/StringBuilder; */
    public static Object n(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.net.NetworkInterface) arg3).getInterfaceAddresses();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) o0).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = ((api.java.net.NetworkInterface) arg3).getInterfaceAddresses();
                    arg3 = "getInterfaceAddresses(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, arg3);
                    iA3 = 0;
                    arg3 = null;
                    arg3 = new api.java.net.InterfaceAddress[iA3];
                    o0 = ((api.java.util.Collection) arg2).toArray(arg3);
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = "; ";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    arg2 = api.n6.i.b0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                case 4:
                    return arg1;
            }
        }
    }

    /** o(Ljava/lang/StringBuilder;Ljava/lang/String;Landroid/net/LinkProperties;)Ljava/lang/StringBuilder; */
    public static Object o(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.AndroidVersion.a;
                    i0 = ((api.n2.AndroidVersion) o0).isAndroidQOrNewer();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    iA2 = api.C4.d.a(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** p(Ljava/lang/StringBuilder;Ljava/net/NetworkInterface;)Ljava/lang/StringBuilder; */
    public static Object p(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        iA2 = ((api.java.net.NetworkInterface) arg2).getMTU();
                        ((api.java.lang.StringBuilder) arg1).append(iA2);
                        api.kotlin.jvm.internal.Intrinsics.c(arg1);
                    } catch (caught.api.java.net.SocketException error) {
                        caughtError = error;
                        block = 1; continue;
                    }
                case 1:
                    return arg1;
            }
        }
    }

    /** q(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Landroid/net/LinkProperties;)Ljava/lang/StringBuilder; */
    public static Object q(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        arg2 = ((api.android.net.LinkProperties) arg4).getPrivateDnsServerName();
        ((api.java.lang.StringBuilder) arg1).append(arg2);
        ((api.java.lang.StringBuilder) arg1).append(arg3);
        iA2 = ((api.android.net.LinkProperties) arg4).isPrivateDnsActive();
        ((api.java.lang.StringBuilder) arg1).append$3(iA2);
        return arg1;
    }

    /** r([BZ)Ljava/net/InetAddress; */
    public static Object r(Object self, Object address, int log) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "address";
                    api.kotlin.jvm.internal.Intrinsics.f(address, o0);
                case 1:
                    try {
                        address = api.java.net.InetAddress.getByAddress(address);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 6; continue;
                case 3:
                    if (log == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    address = api.java.util.Arrays.$toString(address);
                    o0 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(address, o0);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Can\'t create InetAddress for ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(address);
                    address = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.F2.Logger) oA2).error(address);
                case 5:
                    iA1 = 0;
                    address = null;
                case 6:
                    return address;
            }
        }
    }

    /** t(Ljava/net/InetSocketAddress;)Ljava/lang/String; */
    public static Object t(Object self, Object inetSocketAddress) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inetSocketAddress";
                    api.kotlin.jvm.internal.Intrinsics.f(inetSocketAddress, o0);
                    o0 = ((api.java.net.InetSocketAddress) inetSocketAddress).getAddress();
                    o0 = ((api.java.net.InetAddress) o0).getHostAddress();
                    i1 = ((api.java.net.InetSocketAddress) inetSocketAddress).getPort();
                    inetSocketAddress = ((api.java.net.InetSocketAddress) inetSocketAddress).getAddress();
                    iA1 = (inetSocketAddress instanceof api.java.net.Inet6Address ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    inetSocketAddress = api.V7.Regex$k.$allocate();
                    o2 = "((?::0\\b){2,}):?(?!\\S*\\b\\1:0\\b)(\\S*)";
                    ((api.V7.Regex$k) inetSocketAddress).$init(o2);
                    o2 = "::$2";
                    inetSocketAddress = ((api.V7.Regex$k) inetSocketAddress).f(o0, o2);
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o2 = "[";
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(inetSocketAddress);
                    inetSocketAddress = "]";
                    ((api.java.lang.StringBuilder) o0).append(inetSocketAddress);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                case 2:
                    inetSocketAddress = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) inetSocketAddress).$init();
                    ((api.java.lang.StringBuilder) inetSocketAddress).append(o0);
                    o0 = ":";
                    ((api.java.lang.StringBuilder) inetSocketAddress).append(o0);
                    ((api.java.lang.StringBuilder) inetSocketAddress).append(i1);
                    inetSocketAddress = ((api.java.lang.StringBuilder) inetSocketAddress).$toString();
                    return inetSocketAddress;
            }
        }
    }

    /** u()Ljava/util/List; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    o1 = "Request \'log network interfaces\' received";
                    ((api.F2.Logger) o0).info(o1);
                    o0 = api.java.net.NetworkInterface.getNetworkInterfaces();
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.java.util.Collections.list(o0);
                    o1 = "list(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.net.NetworkInterface.class);
                    o3 = api.C4.Networker.n;
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    ((api.C4.Networker) o3).F(o2);
                    block = 3; continue;
                case 5:
                    return o0;
                case 6:
                    o0 = api.n6.q.m();
                    o1 = api.C4.Networker.n;
                    o1 = ((api.C4.NetworkerCommonPart) o1).getLOG();
                    o2 = "There are no network interfaces";
                    ((api.F2.Logger) o1).warn(o2);
                    return o0;
            }
        }
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    o1 = "Active IPv6 network interface is searching by network interfaces";
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = ((api.C4.Networker) self).u();
                    o0 = api.A2.CollectionExtensions.b(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.C4.Networker.n;
                    o0 = ((api.C4.NetworkerCommonPart) o0).getLOG();
                    o2 = "No network interfaces available";
                    ((api.F2.Logger) o0).debug(o2);
                    return i1;
                case 2:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.net.NetworkInterface.class);
                    o3 = api.C4.Networker.n;
                    i4 = 1;
                    i5 = ((api.C4.Networker) o3).C(o2, i4);
                    if (i5 == 0) { block = 3; continue; }
                case 5:
                    o0 = ((api.C4.NetworkerCommonPart) o3).getLOG();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Valid IPv6 network interface has been found: ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.Logger) o0).debug(o1);
                    return i4;
                case 6:
                    o0 = api.C4.Networker.n;
                    o0 = ((api.C4.NetworkerCommonPart) o0).getLOG();
                    o2 = "No valid IPv6 network interfaces available";
                    ((api.F2.Logger) o0).debug(o2);
                    return i1;
            }
        }
    }

    /** w(Landroid/content/Context;)Z */
    public static int w(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o0);
                    o0 = api.android.net.ConnectivityManager.class;
                    context = api.androidx.core.content.ContextCompat.getSystemService(context, o0);
                    context = bridge.Runtime.cast(context, api.android.net.ConnectivityManager.class);
                    if (context != null) { block = 2; continue; }
                case 1:
                    context = ((api.C4.NetworkerCommonPart) self).getLOG();
                    o0 = "Failed to get ConnectivityManager to check if there are any active IPv6 network interfaces";
                    ((api.F2.Logger) context).debug(o0);
                    iA1 = ((api.C4.Networker) self).v();
                    return iA1;
                case 2:
                    o0 = ((api.android.net.ConnectivityManager) context).getAllNetworks();
                    o1 = "getAllNetworks(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.C4.Networker) self).x(context, o2);
                    block = 12; continue;
                case 4:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 5:
                    if (i4 >= i1) { block = 9; continue; }
                case 6:
                    o5 = ((Object[]) o0)[i4];
                    o6 = api.C4.Networker.n;
                    i6 = ((api.C4.Networker) o6).x(context, o5);
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    o2 = o5;
                    block = 9; continue;
                case 8:
                    i4 = i4 + 1;
                    block = 5; continue;
                case 9:
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    iA1 = 1;
                    block = 12; continue;
                case 11:
                    iA1 = i3;
                case 12:
                    return iA1;
            }
        }
    }

    /** x(Landroid/net/ConnectivityManager;Landroid/net/Network;)Z */
    public static int x(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    o1 = "Active IPv6 network interface is searching by ConnectivityManager";
                    ((api.F2.Logger) o0).debug(o1);
                    o0 = ((api.C4.NetworkerCommonPart) self).getLOG();
                    i0 = ((api.F2.Logger) o0).isDebugEnabled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.C4.Networker) self).G(arg1);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.android.net.ConnectivityManager) arg1).getActiveNetwork();
                    block = 5; continue;
                case 4:
                    o0 = arg2;
                case 5:
                    o1 = ((api.android.net.ConnectivityManager) arg1).getNetworkCapabilities(o0);
                    arg1 = ((api.android.net.ConnectivityManager) arg1).getLinkProperties(o0);
                    arg1 = api.m6.Tuples$t.a(o1, arg1);
                    o0 = ((api.m6.Tuples$n) arg1).a();
                    o0 = bridge.Runtime.cast(o0, api.android.net.NetworkCapabilities.class);
                    arg1 = ((api.m6.Tuples$n) arg1).b();
                    arg1 = bridge.Runtime.cast(arg1, api.android.net.LinkProperties.class);
                    i1 = 0;
                    o1 = null;
                    if (arg1 != null) { block = 8; continue; }
                case 6:
                    arg1 = api.C4.Networker.n;
                    arg1 = ((api.C4.NetworkerCommonPart) arg1).getLOG();
                    o0 = "Failed to get link properties for active network";
                    ((api.F2.Logger) arg1).debug(o0);
                case 7:
                    arg1 = o1;
                    block = 14; continue;
                case 8:
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.C4.Networker.n;
                    arg1 = ((api.C4.NetworkerCommonPart) arg1).getLOG();
                    o0 = "Failed to get network capabilities for active network";
                    ((api.F2.Logger) arg1).debug(o0);
                    block = 7; continue;
                case 10:
                    i0 = api.A2.NetworkCapabilitiesExtensions.a(o0);
                    if (i0 != 0) { block = 12; continue; }
                case 11:
                    arg1 = api.C4.Networker.n;
                    arg1 = ((api.C4.NetworkerCommonPart) arg1).getLOG();
                    o0 = "Active network is not connected to the internet";
                    ((api.F2.Logger) arg1).debug(o0);
                    block = 7; continue;
                case 12:
                    o0 = api.C4.Networker.n;
                    o2 = ((api.android.net.LinkProperties) arg1).getInterfaceName();
                    i2 = ((api.C4.Networker) o0).E(o2);
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.C4.NetworkerCommonPart) o0).getLOG();
                    arg1 = ((api.android.net.LinkProperties) arg1).getInterfaceName();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Ignore result for VPN interface ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) o0).debug(arg1);
                    block = 7; continue;
                case 14:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 22; continue; }
                case 15:
                    o1 = api.C4.Networker.n;
                    i2 = ((api.C4.Networker) o1).y(arg1);
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    iA1 = ((api.C4.Networker) o1).z(arg1);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    i0 = 1;
                case 18:
                    arg1 = ((api.C4.NetworkerCommonPart) o1).getLOG();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    o1 = "has";
                    block = 21; continue;
                case 20:
                    o1 = "does not have";
                case 21:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "The network ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    arg2 = " ";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    arg2 = " an IPv6 interface";
                    ((api.java.lang.StringBuilder) o2).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.F2.Logger) arg1).debug(arg2);
                case 22:
                    return i0;
            }
        }
    }

    /** y(Landroid/net/LinkProperties;)Z */
    public static int y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.net.LinkProperties) arg1).getDnsServers();
                    o0 = "getDnsServers(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.java.net.InetAddress.class);
                    o1 = ((api.java.net.InetAddress) o1).getHostAddress();
                    if (o1 == null) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 4:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 5:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    i1 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    o3 = api.C4.Networker.n;
                    i2 = ((api.C4.NetworkerCommonPart) o3).h(o2, i1);
                    if (i2 == 0) { block = 5; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i0 = 0;
                    o0 = null;
                case 9:
                    if (o0 == null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = 0;
                    o1 = null;
                case 12:
                    return i1;
            }
        }
    }

    /** z(Landroid/net/LinkProperties;)Z */
    public static int z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.net.LinkProperties) arg1).getLinkAddresses();
                    o0 = "getLinkAddresses(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(arg1, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    o1 = bridge.Runtime.cast(o1, api.android.net.LinkAddress.class);
                    o1 = ((api.android.net.LinkAddress) o1).getAddress();
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    i1 = 1;
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o2 = o0;
                    o2 = bridge.Runtime.cast(o2, api.java.net.InetAddress.class);
                    o3 = api.C4.Networker.n;
                    api.kotlin.jvm.internal.Intrinsics.c(o2);
                    i2 = ((api.C4.Networker) o3).A(o2, i1);
                    if (i2 == 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = 0;
                    o1 = null;
                case 11:
                    return i1;
            }
        }
    }
}
