package lowered.b2;

/** TvAddUserRuleViewModel.kt (b2.d) */
public final class TvAddUserRuleViewModel {
    /** Lcom/adguard/android/management/filtering/a; */
    public Object filteringManager;
    /** Lw/b; */
    public Object dnsFilteringManager;
    /** Landroid/os/Bundle; */
    public Object savedInstanceState;
    /** Lp2/K; */
    public Object singleThread;

    /** <init>(Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V */
    public static void initialize(Object self, Object filteringManager, Object dnsFilteringManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "filteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(filteringManager, o0);
        o0 = "dnsFilteringManager";
        api.kotlin.jvm.internal.Intrinsics.f(dnsFilteringManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.f(threading, o0);
        ((api.androidx.lifecycle.ViewModel) self).$init();
        ((api.b2.TvAddUserRuleViewModel) self).filteringManager = filteringManager;
        ((api.b2.TvAddUserRuleViewModel) self).dnsFilteringManager = dnsFilteringManager;
        filteringManager = "tv-add-user-rule-view-model";
        filteringManager = ((api.p2.Threading) threading).b(filteringManager);
        ((api.b2.TvAddUserRuleViewModel) self).singleThread = filteringManager;
        return;
    }

    /** a(Lb2/d;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a; */
    public static Object a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.b2.TvAddUserRuleViewModel) arg1).d(arg2, arg3, arg4);
        return arg1;
    }

    /** b(Lb2/d;)Lw/b; */
    public static Object b(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvAddUserRuleViewModel) arg1).dnsFilteringManager;
        return arg1;
    }

    /** c(Lb2/d;)Lcom/adguard/android/management/filtering/a; */
    public static Object c(Object arg1) throws Throwable {
        arg1 = ((api.b2.TvAddUserRuleViewModel) arg1).filteringManager;
        return arg1;
    }

    /** d(Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)Lb2/d$a; */
    public static Object d(Object self, Object rule, Object allRules, Object addRule) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (rule == null) { block = 10; continue; }
                case 1:
                    i0 = api.V7.o.y(rule);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    o0 = api.java.util.Locale.ROOT;
                    o0 = ((api.java.lang.String) rule).toLowerCase(o0);
                    o1 = "toLowerCase(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(allRules, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    allRules = ((api.java.lang.Iterable) allRules).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) allRules).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) allRules).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = api.java.util.Locale.ROOT;
                    o3 = ((api.java.lang.String) o3).toLowerCase(o4);
                    api.kotlin.jvm.internal.Intrinsics.e(o3, o1);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 4; continue;
                case 6:
                    iA2 = ((api.java.util.List) o2).contains(o0);
                    if (iA2 == 0) { block = 9; continue; }
                case 7:
                    iA2 = ((api.b2.TvAddUserRuleViewModel) self).h(rule);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    rule = api.b2.TvAddUserRuleViewModel$a$a.$allocate();
                    allRules = api.b2.TvAddUserRuleViewModel$a$a$a.Duplicate;
                    ((api.b2.TvAddUserRuleViewModel$a$a) rule).$init(allRules);
                    return rule;
                case 9:
                    ((api.kotlin.jvm.functions.Function1) addRule).invoke(rule);
                    rule = api.b2.TvAddUserRuleViewModel$a$b.a;
                    return rule;
                case 10:
                    rule = api.b2.TvAddUserRuleViewModel$a$a.$allocate();
                    allRules = api.b2.TvAddUserRuleViewModel$a$a$a.Empty;
                    ((api.b2.TvAddUserRuleViewModel$a$a) rule).$init(allRules);
                    return rule;
            }
        }
    }

    /** e(Ljava/lang/String;Lc2/a;)Lb2/d$a; */
    public static Object e(Object self, Object rule, Object type) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "type";
        api.kotlin.jvm.internal.Intrinsics.f(type, o0);
        o0 = ((api.b2.TvAddUserRuleViewModel) self).singleThread;
        o1 = api.b2.TvAddUserRuleViewModel$b.$allocate();
        ((api.b2.TvAddUserRuleViewModel$b) o1).$init(type, self, rule);
        rule = api.p2.WorkExecutor$P.a(o0, o1);
        rule = ((api.p2.Future) rule).c();
        rule = bridge.Runtime.cast(rule, api.b2.TvAddUserRuleViewModel$a.class);
        return rule;
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.b2.TvAddUserRuleViewModel) self).savedInstanceState = o0;
        return;
    }

    /** g()Landroid/os/Bundle; */
    public static Object getSavedInstanceState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.b2.TvAddUserRuleViewModel) self).savedInstanceState;
        return o0;
    }

    /** h(Ljava/lang/String;)Z */
    public static int h(Object self, Object rule) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        i0 = 2;
        i1 = 0;
        o1 = null;
        o2 = "!";
        i3 = 0;
        o3 = null;
        iA1 = api.V7.o.K(rule, o2, i3, i0, o1);
        return iA1;
    }

    /** i(Landroid/os/Bundle;)V */
    public static void i(Object self, Object bundle) throws Throwable {
        ((api.b2.TvAddUserRuleViewModel) self).savedInstanceState = bundle;
        return;
    }
}
