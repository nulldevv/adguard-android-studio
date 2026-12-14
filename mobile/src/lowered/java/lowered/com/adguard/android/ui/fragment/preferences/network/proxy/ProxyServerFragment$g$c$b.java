package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$b */
public final class ProxyServerFragment$g$c$b {
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment$g$c$b; */
    public static Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$b.$allocate();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$b) o0).$init();
        api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$b.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2;
        ((api.kotlin.jvm.internal.r) self).$init(i0);
        return;
    }

    /** a(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean; */
    public static Object a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$filterWithNormalizedQuery";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "query";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b) arg1).j();
                    if (arg1 == null) { block = 8; continue; }
                case 5:
                    arg1 = ((api.I0.c) arg1).f();
                    if (arg1 == null) { block = 8; continue; }
                case 6:
                    i2 = 2;
                    iA1 = api.N8.o.P(arg1, arg2, i0, i2, o1);
                    iA2 = 1;
                    if (iA1 != iA2) { block = 8; continue; }
                case 7:
                    i0 = iA2;
                case 8:
                    arg1 = api.java.lang.Boolean.valueOf(i0);
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.S.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$c$b) self).a(arg1, arg2);
        return arg1;
    }
}
