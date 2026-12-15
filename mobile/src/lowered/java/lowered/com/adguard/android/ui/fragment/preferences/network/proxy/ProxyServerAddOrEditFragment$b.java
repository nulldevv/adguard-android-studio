package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerAddOrEditFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) */
public final class ProxyServerAddOrEditFragment$b {
    /** Lm7/a; */
    public static Object $ENTRIES;
    /** [Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object[] $VALUES;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b$a; */
    public static Object Companion;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object HTTP;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object HTTPS;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object SOCKS4;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object SOCKS5;
    /** Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public Object type;

    /** $values()[Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object $values() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.HTTP;
        o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.HTTPS;
        o2 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS4;
        o3 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS5;
        o0 = new api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b[] {(api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o0, (api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o1, (api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o2, (api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o3};
        return o0;
    }

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$allocate();
        i1 = 0;
        o1 = null;
        o2 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTP_CONNECT;
        o3 = "HTTP";
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o0).$init(o3, i1, o2);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.HTTP = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$allocate();
        i1 = 1;
        o2 = api.com.adguard.corelibs.network.OutboundProxyMode.HTTPS_CONNECT;
        o3 = "HTTPS";
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o0).$init(o3, i1, o2);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.HTTPS = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$allocate();
        i1 = 2;
        o2 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS4;
        o3 = "SOCKS4";
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o0).$init(o3, i1, o2);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS4 = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$allocate();
        i1 = 3;
        o2 = api.com.adguard.corelibs.network.OutboundProxyMode.SOCKS5;
        o3 = "SOCKS5";
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) o0).$init(o3, i1, o2);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.SOCKS5 = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$values();
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$VALUES = o0;
        o0 = api.m7.EnumEntries$b.a(o0);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$ENTRIES = o0;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b$a) o0).$init(o1);
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.Companion = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILcom/adguard/corelibs/network/OutboundProxyMode;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) self).type = arg3;
        return;
    }

    /** getEntries()Lm7/a; */
    public static Object getEntries() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$ENTRIES;
        return o0;
    }

    /** valueOf(Ljava/lang/String;)Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.class);
        return arg1;
    }

    /** values()[Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment$b; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b.$VALUES;
        o0 = ((api.arrays.api_java_lang_Object$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b[].class);
        return o0;
    }

    /** getType()Lcom/adguard/corelibs/network/OutboundProxyMode; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$b) self).type;
        return o0;
    }
}
