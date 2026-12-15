package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$p) */
public final class UserRulesFragment$p {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object e;
    /** LC5/b; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LC5/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p) self).i = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p) self).e;
                    i1 = api.e.f.f5;
                    i2 = api.e.f.H4;
                    i3 = api.e.f.e5;
                    i4 = api.e.f.l5;
                    i5 = api.e.f.m5;
                    o1 = new int[] {i1, i2, i3, i4, i5};
                    i2 = api.e.f.D4;
                    o3 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o3).$init();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$p) self).i;
                    o4 = ((api.C5.OptionalHolder) o4).a();
                    o4 = bridge.Runtime.cast(o4, api.X2.UserRulesViewModel$d.class);
                    i5 = (o4 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 1:
                    o4 = bridge.Runtime.cast(o4, api.X2.UserRulesViewModel$d$a.class);
                    o4 = ((api.X2.UserRulesViewModel$d$a) o4).k();
                    if (o4 == null) { block = 4; continue; }
                case 2:
                    o4 = ((api.I0.OutboundProxy) o4).getId();
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    i4 = ((api.java.lang.Number) o4).intValue();
                    o5 = "current_proxy_id";
                    ((api.android.os.BaseBundle) o3).putInt(o5, i4);
                case 4:
                    o4 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.P(o0, o1, i2, o3);
                    return;
            }
        }
    }
}
