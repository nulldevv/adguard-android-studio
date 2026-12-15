package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$w) */
public final class UserRulesFragment$w {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object e;
    /** LX2/c$d; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$action";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) arg1).getRule();
                    o3 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w$a) o3).$init(o1, o0, arg1);
                    api.com.adguard.android.ui.fragment.protection.UserRulesFragment.c0(o0, o1, o2, o3);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$w) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
