package lowered.com.adguard.android.ui.fragment.preferences.network.https;

/** HttpsExclusionsFragment.kt (com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) */
public final class HttpsExclusionsFragment$r$b$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    public String i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment; */
    public Object k;
    /** Lt7/o; */
    public Object l;
    /** Lkotlin/jvm/internal/G; */
    public Object m;

    /** <init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/internal/G;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).m = arg6;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/internal/G;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a.c(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lt7/o;Lkotlin/jvm/internal/G;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$rule";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$isRuleExists";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "$editRule";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "$includeSubdomains";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg7, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg8, o0);
                    arg8 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg8 = bridge.Runtime.cast(arg8, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg8 == null) { block = 20; continue; }
                case 1:
                    arg8 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg8).getTrimmedText();
                    if (arg8 != null) { block = 3; continue; }
                case 2:
                    block = 20; continue;
                case 3:
                    i0 = api.N8.o.y(arg8);
                    i1 = 1;
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA1 = api.e.l.Zd;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(iA1, i1);
                case 6:
                    return;
                case 7:
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(arg8, arg2);
                    if (i0 != 0) { block = 12; continue; }
                case 8:
                    arg3 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg8);
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Boolean.class);
                    iA2 = ((api.java.lang.Boolean) arg3).booleanValue();
                    if (iA2 == 0) { block = 12; continue; }
                case 9:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA1 = api.e.l.Yd;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(iA1, i1);
                case 11:
                    return;
                case 12:
                    arg3 = api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment.K(arg4);
                    iA2 = ((api.S2.HttpsExclusionsViewModel) arg3).d(arg8);
                    if (iA2 != 0) { block = 16; continue; }
                case 13:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg1 == null) { block = 15; continue; }
                case 14:
                    iA1 = api.e.l.ae;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(iA1, i1);
                case 15:
                    return;
                case 16:
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg6).e;
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
                    if (arg1 == null) { block = 18; continue; }
                case 17:
                    iA0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg1).isChecked();
                    block = 19; continue;
                case 18:
                    iA0 = 0;
                    arg1 = null;
                case 19:
                    arg1 = api.java.lang.Boolean.valueOf(iA0);
                    ((api.t7.Functions$o) arg5).invoke(arg2, arg8, arg1);
                    ((api.y4.DialogInterface) arg7).dismiss();
                    return;
                case 20:
                    ((api.y4.DialogInterface) arg7).dismiss();
                    return;
            }
        }
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.ge;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o3 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).e;
        o4 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).i;
        o5 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).j;
        o6 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).k;
        o7 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).l;
        o8 = ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).m;
        o0 = api.Z1.h.$allocate();
        o2 = o0;
        ((api.Z1.h) o2).$init(o3, o4, o5, o6, o7, o8);
        ((api.D4.Buttons$e) arg1).e(o0);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
