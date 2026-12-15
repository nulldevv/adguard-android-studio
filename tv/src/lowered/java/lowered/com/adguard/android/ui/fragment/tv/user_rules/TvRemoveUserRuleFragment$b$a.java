package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvRemoveUserRuleFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) */
public final class TvRemoveUserRuleFragment$b$a {
    public String e;
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment; */
    public Object i;
    /** Lc2/a; */
    public Object j;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Lc2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ljava/lang/String;Lc2/a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Ljava/lang/String;Lc2/a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg4);
        arg4 = "$rule";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg4);
        arg4 = "$userRulesType";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg4);
        arg1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment.u(arg1);
        ((api.b2.TvRemoveUserRuleViewModel) arg1).i(arg2, arg3);
        return;
    }

    /** b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL3/n$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
        arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).e;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
        iA1 = 1;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitleSingleLine(iA1);
        iA3 = api.e.d.k;
        i0 = 2;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        api.j4.EndImage$a.a(arg2, iA3, i2, i0, o1);
        arg3 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).j;
        o2 = api.M1.d.$allocate();
        ((api.M1.d) o2).$init(arg3, o0, o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o2);
        ((api.android.view.View) arg2).setFocusable(iA1);
        ((api.android.view.View) arg2).setFocusableInTouchMode(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.L3.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
