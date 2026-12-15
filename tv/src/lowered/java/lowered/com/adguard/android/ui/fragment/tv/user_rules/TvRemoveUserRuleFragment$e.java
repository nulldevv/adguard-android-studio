package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvRemoveUserRuleFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) */
public final class TvRemoveUserRuleFragment$e {
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment; */
    public Object e;
    /** Ly4/b; */
    public Object i;
    /** Lc2/a; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ly4/b;Lc2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LL3/k;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$linearRecycler";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a.$allocate();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).e;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).j;
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) o0).$init(o1, o2, o3);
                    ((api.L3.AbstractRecyclerPackager) arg1).n(o0);
                    o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$b.e;
                    ((api.L3.AbstractRecyclerPackager) arg1).m(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).e;
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getView();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = api.e.e.m1;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.recyclerview.widget.RecyclerView.class);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    o0 = api.U1.ScrollUpFinishHelper.$allocate();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    ((api.U1.ScrollUpFinishHelper) o0).$init(i3, i1, o2);
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).addOnScrollListener(o0);
                case 3:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.LinearRecyclerPackager$k.class);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e) self).a(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
