package lowered.com.adguard.android.ui.fragment.protection;

/** com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e */
public final class BrowsingSecurityFragment$e {
    /** Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/BrowsingSecurityFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Z)V */
    public static void a(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).i;
                    api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.I(o0, o1);
                    o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.F(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.A2.b) o0).c();
                case 2:
                    if (arg1 == 0) { block = 4; continue; }
                case 3:
                    oA1 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a.FullFunctionalityAvailable;
                    block = 5; continue;
                case 4:
                    oA1 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$a.FullFunctionalityUnavailable;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).e;
                    o0 = api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment.E(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.J5.a) o0).a(oA1);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.adguard.android.ui.fragment.protection.BrowsingSecurityFragment$e) self).a(iA1);
        arg1 = api.e7.E.a;
        return arg1;
    }
}
