package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvRemoveUserRuleFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) */
public final class TvRemoveUserRuleFragment$e$a {
    /** Ly4/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment; */
    public Object i;
    /** Lc2/a; */
    public Object j;

    /** <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/user_rules/TvRemoveUserRuleFragment;Lc2/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).e;
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.b2.TvRemoveUserRuleViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.b2.TvRemoveUserRuleViewModel$a) o0).a();
                    o1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).i;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$e$a) self).j;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o0, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvRemoveUserRuleFragment$b) o5).$init(o1, o4, o2);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 3; continue;
                case 5:
                    ((api.java.util.List) arg1).addAll(o3);
                    return;
            }
        }
    }
}
