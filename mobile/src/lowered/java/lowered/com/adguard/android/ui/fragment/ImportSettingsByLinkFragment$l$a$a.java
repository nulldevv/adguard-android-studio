package lowered.com.adguard.android.ui.fragment;

/** ImportSettingsByLinkFragment.kt (com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$a) */
public final class ImportSettingsByLinkFragment$l$a$a {
    /** Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ly4/b;LD4/j;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/ImportSettingsByLinkFragment;Ly4/b;LD4/j;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    ((api.y4.DialogInterface) arg2).dismiss();
                    arg2 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.J(arg1);
                    ((api.I2.ImportSettingsByLinkViewModel) arg2).h();
                    arg1 = api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment.G(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "button";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    iA0 = 0;
                    arg1 = null;
                case 2:
                    ((api.android.view.View) arg1).performClick();
                    return;
            }
        }
    }

    /** b(LD4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "$this$positive";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.D4.Buttons$e) arg1).d();
        i1 = api.e.l.Cl;
        ((api.i5.TextLambdaHolder) o0).h(i1);
        o0 = ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$a) self).e;
        o1 = api.P1.G0.$allocate();
        ((api.P1.G0) o1).$init(o0);
        ((api.D4.Buttons$e) arg1).e(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.Buttons$e.class);
        ((api.com.adguard.android.ui.fragment.ImportSettingsByLinkFragment$l$a$a) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
