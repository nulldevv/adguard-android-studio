package lowered.X;

/** OutboundProxySettingsImpExData.kt (X.a) */
public final class OutboundProxySettingsImpExData {
    /** LX/a$a; */
    public static Object m;
    /** Ljava/lang/Boolean; */
    public Object outboundProxyEnabled;
    /** Ljava/util/List; */
    public Object proxies;
    /** Ljava/lang/Integer; */
    public Object selectedProxyId;
    /** Ljava/lang/Boolean; */
    public Object allowToFilterDnsRequests;
    /** Ljava/util/List; */
    public Object permissionsList;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.X.OutboundProxySettingsImpExData$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.X.OutboundProxySettingsImpExData$a) o0).$init(o1);
        api.X.OutboundProxySettingsImpExData.m = o0;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V */
    public static void initialize(Object self, Object outboundProxyEnabled, Object proxies, Object selectedProxyId, Object allowToFilterDnsRequests, Object permissionsList) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.X.OutboundProxySettingsImpExData) self).outboundProxyEnabled = outboundProxyEnabled;
        ((api.X.OutboundProxySettingsImpExData) self).proxies = proxies;
        ((api.X.OutboundProxySettingsImpExData) self).selectedProxyId = selectedProxyId;
        ((api.X.OutboundProxySettingsImpExData) self).allowToFilterDnsRequests = allowToFilterDnsRequests;
        ((api.X.OutboundProxySettingsImpExData) self).permissionsList = permissionsList;
        return;
    }

    /** b(LX/a;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;ILjava/lang/Object;)LX/a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA6 = null;
        int iA2 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 1;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.X.OutboundProxySettingsImpExData) arg1).outboundProxyEnabled;
                case 2:
                    iA7 = arg7 & 2;
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.X.OutboundProxySettingsImpExData) arg1).proxies;
                case 4:
                    arg8 = arg3;
                    iA2 = arg7 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.X.OutboundProxySettingsImpExData) arg1).selectedProxyId;
                case 6:
                    o0 = arg4;
                    iA2 = arg7 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.X.OutboundProxySettingsImpExData) arg1).allowToFilterDnsRequests;
                case 8:
                    o1 = arg5;
                    iA2 = arg7 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.X.OutboundProxySettingsImpExData) arg1).permissionsList;
                case 10:
                    o2 = arg6;
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = arg8;
                    arg6 = o0;
                    oA6 = o1;
                    arg8 = o2;
                    arg1 = ((api.X.OutboundProxySettingsImpExData) arg3).a(arg4, arg5, arg6, oA6, arg8);
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)LX/a; */
    public static Object a(Object self, Object outboundProxyEnabled, Object proxies, Object selectedProxyId, Object allowToFilterDnsRequests, Object permissionsList) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o6 = api.X.OutboundProxySettingsImpExData.$allocate();
        o0 = o6;
        o1 = outboundProxyEnabled;
        o2 = proxies;
        o3 = selectedProxyId;
        o4 = allowToFilterDnsRequests;
        o5 = permissionsList;
        ((api.X.OutboundProxySettingsImpExData) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** c()Ljava/lang/Boolean; */
    public static Object getAllowToFilterDnsRequests(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X.OutboundProxySettingsImpExData) self).allowToFilterDnsRequests;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getOutboundProxyEnabled(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X.OutboundProxySettingsImpExData) self).outboundProxyEnabled;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object getPermissionsList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X.OutboundProxySettingsImpExData) self).permissionsList;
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
                    i1 = (other instanceof api.X.OutboundProxySettingsImpExData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.X.OutboundProxySettingsImpExData.class);
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).outboundProxyEnabled;
                    o3 = ((api.X.OutboundProxySettingsImpExData) other).outboundProxyEnabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).proxies;
                    o3 = ((api.X.OutboundProxySettingsImpExData) other).proxies;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).selectedProxyId;
                    o3 = ((api.X.OutboundProxySettingsImpExData) other).selectedProxyId;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).allowToFilterDnsRequests;
                    o3 = ((api.X.OutboundProxySettingsImpExData) other).allowToFilterDnsRequests;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).permissionsList;
                    other = ((api.X.OutboundProxySettingsImpExData) other).permissionsList;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** f()Ljava/util/List; */
    public static Object getProxies(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X.OutboundProxySettingsImpExData) self).proxies;
        return o0;
    }

    /** g()Ljava/lang/Integer; */
    public static Object getSelectedProxyId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X.OutboundProxySettingsImpExData) self).selectedProxyId;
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
                    o0 = ((api.X.OutboundProxySettingsImpExData) self).outboundProxyEnabled;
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
                    o2 = ((api.X.OutboundProxySettingsImpExData) self).proxies;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.X.OutboundProxySettingsImpExData) self).selectedProxyId;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.X.OutboundProxySettingsImpExData) self).allowToFilterDnsRequests;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.X.OutboundProxySettingsImpExData) self).permissionsList;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    o0 = api.J.DataKey.OutboundProxyEnabled;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).outboundProxyEnabled;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = api.J.DataKey.SelectedProxyId;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).selectedProxyId;
                    ((api.f3.SerializedJsonView) view).g(o0, o1);
                    o0 = api.J.DataKey.OutboundProxyAllowToFilterDnsRequests;
                    o0 = ((api.J.DataKey) o0).getIdentifier();
                    o1 = ((api.X.OutboundProxySettingsImpExData) self).allowToFilterDnsRequests;
                    ((api.f3.SerializedJsonView) view).l(o0, o1);
                    o0 = ((api.X.OutboundProxySettingsImpExData) self).proxies;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J.DataKey.OutboundProxiesList;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    ((api.f3.SerializedJsonView) view).m(o1, o0);
                case 2:
                    o0 = ((api.X.OutboundProxySettingsImpExData) self).permissionsList;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.J.DataKey.OutboundProxyPermissionsList;
                    o1 = ((api.J.DataKey) o1).getIdentifier();
                    ((api.f3.SerializedJsonView) view).m(o1, o0);
                case 4:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = ((api.X.OutboundProxySettingsImpExData) self).outboundProxyEnabled;
        o1 = ((api.X.OutboundProxySettingsImpExData) self).proxies;
        o2 = ((api.X.OutboundProxySettingsImpExData) self).selectedProxyId;
        o3 = ((api.X.OutboundProxySettingsImpExData) self).allowToFilterDnsRequests;
        o4 = ((api.X.OutboundProxySettingsImpExData) self).permissionsList;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "OutboundProxySettingsImpExData(outboundProxyEnabled=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append$2(o0);
        o0 = ", proxies=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o1);
        o0 = ", selectedProxyId=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", allowToFilterDnsRequests=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", permissionsList=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
