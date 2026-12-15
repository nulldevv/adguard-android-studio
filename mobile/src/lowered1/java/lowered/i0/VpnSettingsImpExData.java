package lowered.i0;

/** VpnSettingsImpExData.kt (i0.a) */
public final class VpnSettingsImpExData {
    /** Li0/a$a; */
    public static Object o;
    /** Ljava/lang/Integer; */
    public Object mtu;
    public String ipv4Address;
    /** Ljava/lang/Boolean; */
    public Object includeGateway;
    /** Ljava/lang/Boolean; */
    public Object forceIPv4DefaultRoute;
    /** Ljava/lang/Boolean; */
    public Object forceIPv4ComplexRoute;
    public String ipv6Address;
    /** Ljava/lang/Boolean; */
    public Object writePcap;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.i0.VpnSettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.i0.VpnSettingsImpExData$a) o0).$init(o1);
        api.i0.VpnSettingsImpExData.o = o0;
        return;
    }

    /** <init>(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object mtu, Object ipv4Address, Object includeGateway, Object forceIPv4DefaultRoute, Object forceIPv4ComplexRoute, Object ipv6Address, Object writePcap) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.i0.VpnSettingsImpExData) self).mtu = mtu;
        ((api.i0.VpnSettingsImpExData) self).ipv4Address = ipv4Address;
        ((api.i0.VpnSettingsImpExData) self).includeGateway = includeGateway;
        ((api.i0.VpnSettingsImpExData) self).forceIPv4DefaultRoute = forceIPv4DefaultRoute;
        ((api.i0.VpnSettingsImpExData) self).forceIPv4ComplexRoute = forceIPv4ComplexRoute;
        ((api.i0.VpnSettingsImpExData) self).ipv6Address = ipv6Address;
        ((api.i0.VpnSettingsImpExData) self).writePcap = writePcap;
        return;
    }

    /** a(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Li0/a; */
    public static Object a(Object self, Object mtu, Object ipv4Address, Object includeGateway, Object forceIPv4DefaultRoute, Object forceIPv4ComplexRoute, Object ipv6Address, Object writePcap) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o8 = api.i0.VpnSettingsImpExData.$allocate();
        o0 = o8;
        o1 = mtu;
        o2 = ipv4Address;
        o3 = includeGateway;
        o4 = forceIPv4DefaultRoute;
        o5 = forceIPv4ComplexRoute;
        o6 = ipv6Address;
        o7 = writePcap;
        ((api.i0.VpnSettingsImpExData) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object getForceIPv4ComplexRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).forceIPv4ComplexRoute;
        return o0;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getForceIPv4DefaultRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).forceIPv4DefaultRoute;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getIncludeGateway(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).includeGateway;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getIpv4Address(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).ipv4Address;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.i0.VpnSettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.i0.VpnSettingsImpExData.class);
                    o1 = ((api.i0.VpnSettingsImpExData) self).mtu;
                    o3 = ((api.i0.VpnSettingsImpExData) other).mtu;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.i0.VpnSettingsImpExData) self).ipv4Address;
                    o3 = ((api.i0.VpnSettingsImpExData) other).ipv4Address;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.i0.VpnSettingsImpExData) self).includeGateway;
                    o3 = ((api.i0.VpnSettingsImpExData) other).includeGateway;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.i0.VpnSettingsImpExData) self).forceIPv4DefaultRoute;
                    o3 = ((api.i0.VpnSettingsImpExData) other).forceIPv4DefaultRoute;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.i0.VpnSettingsImpExData) self).forceIPv4ComplexRoute;
                    o3 = ((api.i0.VpnSettingsImpExData) other).forceIPv4ComplexRoute;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.i0.VpnSettingsImpExData) self).ipv6Address;
                    o3 = ((api.i0.VpnSettingsImpExData) other).ipv6Address;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.i0.VpnSettingsImpExData) self).writePcap;
                    other = ((api.i0.VpnSettingsImpExData) other).writePcap;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/String; */
    public static Object getIpv6Address(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).ipv6Address;
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object getMtu(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).mtu;
        return o0;
    }

    /** h()Ljava/lang/Boolean; */
    public static Object getWritePcap(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).writePcap;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.i0.VpnSettingsImpExData) self).mtu;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.i0.VpnSettingsImpExData) self).ipv4Address;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i0.VpnSettingsImpExData) self).includeGateway;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i0.VpnSettingsImpExData) self).forceIPv4DefaultRoute;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i0.VpnSettingsImpExData) self).forceIPv4ComplexRoute;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i0.VpnSettingsImpExData) self).ipv6Address;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.i0.VpnSettingsImpExData) self).writePcap;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = api.L.DataKey.VpnMtu;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).mtu;
        ((api.c4.SerializedJsonView) view).j(o0, o1);
        o0 = api.L.DataKey.VpnIpv4Address;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).ipv4Address;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = api.L.DataKey.VpnIncludeGateway;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).includeGateway;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = api.L.DataKey.VpnForceIPv4DefaultRoute;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).forceIPv4DefaultRoute;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = api.L.DataKey.VpnForceIPv4ComplexRoute;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).forceIPv4ComplexRoute;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = api.L.DataKey.VpnIpv6Address;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).ipv6Address;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = api.L.DataKey.VpnWritePcap;
        o0 = ((api.L.DataKey) o0).getIdentifier();
        o1 = ((api.i0.VpnSettingsImpExData) self).writePcap;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.i0.VpnSettingsImpExData) self).mtu;
        o1 = ((api.i0.VpnSettingsImpExData) self).ipv4Address;
        o2 = ((api.i0.VpnSettingsImpExData) self).includeGateway;
        o3 = ((api.i0.VpnSettingsImpExData) self).forceIPv4DefaultRoute;
        o4 = ((api.i0.VpnSettingsImpExData) self).forceIPv4ComplexRoute;
        o5 = ((api.i0.VpnSettingsImpExData) self).ipv6Address;
        o6 = ((api.i0.VpnSettingsImpExData) self).writePcap;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "VpnSettingsImpExData(mtu=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", ipv4Address=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o1);
        o0 = ", includeGateway=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", forceIPv4DefaultRoute=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", forceIPv4ComplexRoute=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", ipv6Address=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append(o5);
        o0 = ", writePcap=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
