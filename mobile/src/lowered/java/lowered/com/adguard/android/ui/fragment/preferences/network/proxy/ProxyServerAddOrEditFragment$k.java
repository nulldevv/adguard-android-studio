package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k */
public final class ProxyServerAddOrEditFragment$k {
    /** Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/proxy/ProxyServerAddOrEditFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Ljava/lang/String;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$validateInputAndGetOrShowMistake";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = api.N8.o.y(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k) self).e;
                    i3 = api.e.l.Sj;
                    o4 = new api.java.lang.Object[i1];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o2, i3, o4, o5, i6, o7);
                    block = 5; continue;
                case 2:
                    o0 = api.G5.e.n;
                    iA1 = ((api.G5.f) o0).q(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k) self).e;
                    i3 = api.e.l.Uj;
                    o4 = new api.java.lang.Object[i1];
                    i6 = 4;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.i.e(o2, i3, o4, o5, i6, o7);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment$k) self).a(arg1);
        return arg1;
    }
}
