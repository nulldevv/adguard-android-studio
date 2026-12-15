package lowered.com.adguard.android.ui.fragment.protection;

/** UserRulesFragment.kt (com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) */
public final class UserRulesFragment$L$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    public String i;
    /** Lcom/adguard/android/ui/fragment/protection/UserRulesFragment; */
    public Object j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;

    /** <init>(Lkotlin/jvm/internal/G;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).k = arg4;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b.c(arg1, arg2, arg3, arg4, arg5, arg6);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;Lkotlin/jvm/functions/Function1;Landroid/view/View;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$input";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "$lambda";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg6, o0);
                    i0 = api.e.f.d6;
                    arg5 = ((api.android.view.View) arg5).findViewById(i0);
                    ((api.kotlin.jvm.internal.Ref$G) arg1).e = arg5;
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg5 == null) { block = 3; continue; }
                case 1:
                    arg5 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg5).getEditTextView();
                    if (arg5 == null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    i1 = 0;
                    o1 = null;
                    l2 = 0L;
                    api.W4.RequestFocusExtensions.f(arg5, l2, i0, o1);
                case 3:
                    if (arg2 == null) { block = 9; continue; }
                case 4:
                    arg5 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg5 == null) { block = 6; continue; }
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg5).setText(arg2);
                case 6:
                    arg5 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg5 == null) { block = 9; continue; }
                case 7:
                    arg5 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg5).getEditTextView();
                    if (arg5 == null) { block = 9; continue; }
                case 8:
                    iA1 = ((api.java.lang.String) arg2).length();
                    ((api.android.widget.EditText) arg5).setSelection(iA1);
                case 9:
                    arg2 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (arg2 == null) { block = 11; continue; }
                case 10:
                    arg5 = api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b$a) arg5).$init(arg3, arg1, arg6, arg4);
                    api.W4.ConstructLEITExtensions.b(arg2, arg5);
                case 11:
                    return;
            }
        }
    }

    /** b(LD4/s;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).i;
        o2 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).j;
        o3 = ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).k;
        o4 = api.d2.N.$allocate();
        ((api.d2.N) o4).$init(o0, o1, o2, o3);
        ((api.D4.ViewConfiguration$s) arg1).a(o4);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
