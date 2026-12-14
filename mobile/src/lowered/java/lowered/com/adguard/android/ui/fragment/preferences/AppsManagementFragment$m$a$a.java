package lowered.com.adguard.android.ui.fragment.preferences;

/** com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a */
public final class AppsManagementFragment$m$a$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment; */
    public Object i;
    public boolean j;
    public int k;
    public int l;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/AppsManagementFragment;ZII)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.r) self).$init(iA1);
        return;
    }

    /** a(Landroid/view/View;)Ljava/lang/Integer; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).e;
                    o0 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).i;
                    o0 = api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment.S(o0);
                    o0 = ((api.I2.k) o0).G();
                    ((api.kotlin.jvm.internal.G) arg1).e = o0;
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).j;
                    if (iA1 == 0) { block = 3; continue; }
                case 1:
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).k;
                case 2:
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                    block = 4; continue;
                case 3:
                    iA1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).l;
                    block = 2; continue;
                case 4:
                    return arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.view.View.class);
        arg1 = ((api.com.adguard.android.ui.fragment.preferences.AppsManagementFragment$m$a$a) self).a(arg1);
        return arg1;
    }
}
