package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) */
public final class HttpsExclusionsFragment$q$b$a {
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object e;
    /** Lkotlin/jvm/internal/G; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lkotlin/jvm/functions/Function2; */
    public Object k;
    /** Lkotlin/jvm/internal/G; */
    public Object l;

    /** <init>(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/G;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lkotlin/jvm/internal/G;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/G;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$input";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = "$isRuleExists";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        o0 = "$addRule";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
        o0 = "$includeSubdomains";
        api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
        o0 = "dialog";
        api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
        o0 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
        arg2 = ((api.kotlin.jvm.internal.Ref$G) arg2).e;
        o1 = arg2;
        o1 = bridge.Runtime.cast(o1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
        arg2 = ((api.kotlin.jvm.internal.Ref$G) arg5).e;
        o4 = arg2;
        o4 = bridge.Runtime.cast(o4, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
        o0 = arg1;
        o2 = arg3;
        o3 = arg4;
        o5 = arg6;
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.E(o0, o1, o2, o3, o4, o5);
        return;
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.ee;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).k;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).l;
        o0 = api.Z1.f.$allocate();
        o2 = o0;
        ((api.Z1.f) o2).$init(o3, o4, o5, o6, o7);
        ((api.D4.Buttons$e) arg1).e(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
