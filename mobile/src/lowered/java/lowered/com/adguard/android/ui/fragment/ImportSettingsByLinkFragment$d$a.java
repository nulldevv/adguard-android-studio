package lowered.com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt (com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) */
public final class ImportSettingsByLinkFragment$d$a {
    public boolean e;
    /** Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment; */
    public Object i;

    /** <init>(ZLcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) self).i = arg2;
        arg1 = 0;
        oA1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) self).e;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) self).i;
                    o0 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.G(o0);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "button";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 3:
                    ((api.android.view.View) o0).performClick();
                    block = 5; continue;
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$d$a) self).i;
                    api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.Q(o0);
                case 5:
                    return;
            }
        }
    }
}
