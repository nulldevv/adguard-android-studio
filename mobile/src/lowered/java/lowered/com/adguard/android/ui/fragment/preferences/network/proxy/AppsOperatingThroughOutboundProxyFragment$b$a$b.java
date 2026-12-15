package lowered.com.adguard.android.ui.fragment.preferences.network.proxy;

/** AppsOperatingThroughOutboundProxyFragment.kt (com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b) */
public final class AppsOperatingThroughOutboundProxyFragment$b$a$b {
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS; */
    public Object e;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b) self).e;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.e.e.k0;
                    block = 3; continue;
                case 2:
                    arg1 = api.e.e.h0;
                case 3:
                    i1 = 2;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    api.p5.MiddleImage$a.a(o0, arg1, i3, i1, o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b) self).a(iA1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
