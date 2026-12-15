package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$E) */
public final class UserRulesFragment$E {
    /** LX2/c$d; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object i;
    /** Lkotlin/jvm/internal/E; */
    public Object j;

    /** <init>(LX2/c$d;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/internal/E;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/S;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$undo";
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
                    if (arg1 == null) { block = 8; continue; }
                case 4:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).e;
                    o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).j;
                    i3 = (o0 instanceof api.X2.UserRulesViewModel$d$b ? 1 : 0);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.N(o1);
                    i1 = ((api.kotlin.jvm.internal.Ref$E) o2).e;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) arg1).getRule();
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) arg1).getEnabled();
                    ((api.X2.UserRulesViewModel) o0).Y(i1, o2, iA1);
                    block = 8; continue;
                case 6:
                    i0 = (o0 instanceof api.X2.UserRulesViewModel$d$a ? 1 : 0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.N(o1);
                    i1 = ((api.kotlin.jvm.internal.Ref$E) o2).e;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) arg1).getRule();
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$d) arg1).getEnabled();
                    ((api.X2.UserRulesViewModel) o0).X(i1, o2, iA1);
                case 8:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.RecyclerEntities$S.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$E) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
