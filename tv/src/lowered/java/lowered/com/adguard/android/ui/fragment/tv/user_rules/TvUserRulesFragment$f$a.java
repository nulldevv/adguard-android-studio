package lowered.com.adguard.android.ui.fragment.tv.user_rules;

/** TvUserRulesFragment.kt (com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) */
public final class TvUserRulesFragment$f$a {
    /** Ly4/b; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment; */
    public Object i;
    /** LL3/k; */
    public Object j;

    /** <init>(Ly4/b;Lcom/adguard/android/ui/fragment/tv/user_rules/TvUserRulesFragment;LL3/k;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).invoke(arg1);
        arg1 = api.m6.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/util/List;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$entities";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).e;
                    o0 = ((api.y4.OptionalHolder) o0).a();
                    o0 = bridge.Runtime.cast(o0, api.b2.TvUserRulesViewModel$a.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).i;
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$a) o1).$init(o2);
                    ((api.java.util.List) arg1).add(o1);
                    o1 = ((api.b2.TvUserRulesViewModel$a) o0).a();
                    o2 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).i;
                    o3 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(o1, i4);
                    ((api.java.util.ArrayList) o3).$init(i4);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 7; continue; }
                case 4:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    o5 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c.$allocate();
                    o6 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment.w(o2);
                    if (o6 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o7 = ((api.b2.TvUserRulesViewModel$a) o0).b();
                    i7 = ((api.java.util.List) o7).contains(o4);
                    i7 = i7 ^ 1;
                    ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$c) o5).$init(o2, o6, o4, i7);
                    ((api.java.util.Collection) o3).add(o5);
                    block = 3; continue;
                case 7:
                    ((api.java.util.List) arg1).addAll(o3);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a) self).j;
                    o0 = api.com.adguard.android.ui.fragment.tv.user_rules.TvUserRulesFragment$f$a$a.e;
                    ((api.L3.AbstractRecyclerPackager) arg1).m(o0);
                    return;
            }
        }
    }
}
