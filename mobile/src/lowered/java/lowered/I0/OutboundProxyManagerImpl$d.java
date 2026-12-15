package lowered.I0;

/** OutboundProxyManagerImpl.kt (I0.f$d) */
public final class OutboundProxyManagerImpl$d {
    public boolean defaultAllowToFilterDnsRequests;
    public boolean defaultOutboundProxyEnabled;
    /** Ljava/util/List; */
    public Object defaultProxies;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.f7.q.m();
        ((api.I0.OutboundProxyManagerImpl$d) self).defaultProxies = o0;
        return;
    }

    /** a()Z */
    public static int getDefaultAllowToFilterDnsRequests(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.OutboundProxyManagerImpl$d) self).defaultAllowToFilterDnsRequests;
        return i0;
    }

    /** b()Z */
    public static int getDefaultOutboundProxyEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.I0.OutboundProxyManagerImpl$d) self).defaultOutboundProxyEnabled;
        return i0;
    }

    /** c()Ljava/util/List; */
    public static Object getDefaultProxies(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I0.OutboundProxyManagerImpl$d) self).defaultProxies;
        return o0;
    }
}
