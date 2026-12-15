package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) */
public final class UserRulesFragment$I$a {
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object e;
    /** LX2/a; */
    public Object i;
    /** Landroid/net/Uri; */
    public Object j;
    public int k;
    public int l;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/a;Landroid/net/Uri;II)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LF4/c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0;
        o0 = "$this$defaultAct";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = api.e.g.r5;
        o7 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).e;
        o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).i;
        o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).j;
        i5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).k;
        i6 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).l;
        o1 = o7;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a) o1).$init(o2, o3, o4, i5, i6);
        ((api.F4.DefaultActPackager) arg1).l(i0, o7);
        o0 = ((api.F4.DefaultActPackager) arg1).j();
        i1 = api.e.l.ZE;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$b.e;
        ((api.F4.DefaultActPackager) arg1).d(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.F4.DefaultActPackager.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
