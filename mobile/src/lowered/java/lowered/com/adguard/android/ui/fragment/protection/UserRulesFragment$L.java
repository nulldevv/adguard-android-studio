package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$L) */
public final class UserRulesFragment$L {
    public int e;
    public String i;
    public String j;
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object k;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    public int m;

    /** <init>(ILjava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;I)V */
    public static void initialize(Object self, int arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).m = arg6;
        arg1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L.c(arg1, arg2, arg3);
        return;
    }

    /** c(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA0 = api.N8.o.y(arg1);
                    if (iA0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment.N(arg2);
                    arg3 = api.z.EventRefererPage.AddUserRuleDialog;
                    arg2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment) arg2).m0();
                    ((api.M5.TelemetryViewModel) arg1).b(arg3, arg2);
                case 3:
                    return;
            }
        }
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i2 = 0;
        o0 = "$this$defaultDialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.C4.AbstractDialogPackager) arg1).v();
        i1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).e;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.C4.AbstractDialogPackager) arg1).o();
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a.$allocate();
        o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).i;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a) o1).$init(o2);
        ((api.C4.MessageViewPackager$f) o0).j(o1);
        o0 = api.kotlin.jvm.internal.Ref$G.$allocate();
        ((api.kotlin.jvm.internal.Ref$G) o0).$init();
        i1 = api.e.g.n;
        o2 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b.$allocate();
        o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).j;
        o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).k;
        o5 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).l;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) o2).$init(o0, o3, o4, o5);
        ((api.C4.DefaultDialogPackager$b) arg1).C(i1, o2);
        o1 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c.$allocate();
        i2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).m;
        o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).k;
        o4 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).l;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c) o1).$init(i2, o3, o0, o4);
        ((api.C4.DefaultDialogPackager$b) arg1).A(o1);
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).j;
        o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).k;
        o2 = api.d2.L.$allocate();
        ((api.d2.L) o2).$init(o0, o1);
        ((api.C4.AbstractDialogPackager) arg1).x(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
