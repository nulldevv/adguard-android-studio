package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) */
public final class ProxyServerFragment$g$a {
    /** LC5/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment; */
    public Object i;

    /** <init>(LC5/b;Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) self).e;
                    o0 = ((api.C5.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.I2.ProxyServerViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) self).i;
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$a) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.I2.ProxyServerViewModel$a) o0).c();
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$g$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.f7.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 8; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.I0.OutboundProxy.class);
                    o5 = api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b.$allocate();
                    o6 = ((api.I2.ProxyServerViewModel$a) o0).d();
                    if (o6 == null) { block = 6; continue; }
                case 5:
                    o6 = ((api.I0.OutboundProxy) o6).getId();
                    block = 7; continue;
                case 6:
                    i6 = 0;
                    o6 = null;
                case 7:
                    o7 = ((api.I0.OutboundProxy) o4).getId();
                    i6 = api.kotlin.jvm.internal.Intrinsics.b(o6, o7);
                    o7 = ((api.I2.ProxyServerViewModel$a) o0).a();
                    ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerFragment$b) o5).$init(o2, o4, i6, o7);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 3; continue;
                case 8:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
