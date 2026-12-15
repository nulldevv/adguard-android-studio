package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a) */
public final class TrackingProtectionFragment$N$a {
    public int e;
    /** Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment; */
    public Object i;

    /** <init>(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a) self).i = arg2;
        arg1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V */
    public static void a(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a.d(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a.e(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(ILcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V */
    public static void d(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    i0 = api.e.f.d6;
                    o0 = ((api.android.view.View) arg3).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA0 = api.java.lang.String.valueOf(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(oA0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    oA0 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (oA0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a) o1).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) oA0).addTextChangedListener(o1);
                case 6:
                    arg1 = api.e.f.C1;
                    oA0 = ((api.android.view.View) arg3).findViewById(arg1);
                    oA0 = bridge.Runtime.cast(oA0, api.android.widget.Button.class);
                    if (oA0 == null) { block = 8; continue; }
                case 7:
                    arg3 = api.d2.r.$allocate();
                    ((api.d2.r) arg3).$init(o0, arg2, arg4);
                    ((api.android.view.View) oA0).setOnClickListener(arg3);
                case 8:
                    return;
            }
        }
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    if (arg1 == null) { block = 6; continue; }
                case 2:
                    arg1 = api.N8.o.m(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    iA0 = ((api.java.lang.Integer) arg1).intValue();
                    arg4 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(arg2);
                    ((api.I2.TrackingProtectionViewModel) arg4).C(iA0);
                    ((api.y4.DialogInterface) arg3).dismiss();
                    arg1 = api.a5.Snack$h.$allocate();
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).getView();
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    ((api.a5.Snack$h) arg1).$init(arg2);
                    iA1 = api.e.l.IB;
                    arg1 = ((api.a5.AbstractSnackBuilder) arg1).r(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.Snack$h.class);
                    iA1 = -1;
                    arg1 = ((api.a5.AbstractSnackBuilder) arg1).k(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) arg1).y();
                case 6:
                    return;
            }
        }
    }

    /** c(LD4/s;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        i0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a) self).i;
        o2 = api.d2.q.$allocate();
        ((api.d2.q) o2).$init(i0, o1);
        ((api.D4.ViewConfiguration$s) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
