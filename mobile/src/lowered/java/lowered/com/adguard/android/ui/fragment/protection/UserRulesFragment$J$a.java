package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) */
public final class UserRulesFragment$J$a {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object e;
    /** LX2/a; */
    public Object i;
    /** Landroid/net/Uri; */
    public Object j;
    public int k;
    public int l;
    public int m;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;III)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5, int arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o8 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.g.r5;
        o8 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).j;
        i5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).k;
        i6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).l;
        i7 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).m;
        o1 = o8;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a) o1).$init(o2, o3, o4, i5, i6, i7);
        ((api.F4.DefaultActPackager) arg1).l(i0, o8);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.fF;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$b.e;
        ((api.F4.DefaultActPackager) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
