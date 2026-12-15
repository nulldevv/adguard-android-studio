package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a) */
public final class TrackingProtectionFragment$M$a {
    public String e;
    /** Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment; */
    public Object i;

    /** <init>(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a.e(arg1, arg2, arg3, arg4);
        return;
    }

    /** b(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V */
    public static void b(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a.d(arg1, arg2, arg3, arg4);
        return;
    }

    /** d(Ljava/lang/String;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Ly4/b;)V */
    public static void d(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$currentValue";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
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
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setText(arg1);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).getEditTextView();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a) o1).$init(o0);
                    ((api.android.widget.TextView) arg1).addTextChangedListener(o1);
                case 6:
                    iA0 = api.e.f.C1;
                    arg1 = ((api.android.view.View) arg3).findViewById(iA0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    arg3 = api.d2.p.$allocate();
                    ((api.d2.p) arg3).$init(o0, arg2, arg4);
                    ((api.android.view.View) arg1).setOnClickListener(arg3);
                case 8:
                    return;
            }
        }
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Ly4/b;Landroid/view/View;)V */
    public static void e(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg4 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg4);
                    arg4 = "$dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg4);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg4 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).getTrimmedText();
                    if (arg4 != null) { block = 3; continue; }
                case 2:
                    arg4 = "";
                case 3:
                    i0 = api.N8.o.y(arg4);
                    i1 = 1;
                    i0 = i0 ^ i1;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 8; continue; }
                case 4:
                    o0 = api.G5.Networker.n;
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    i0 = api.G5.NetworkerCommonPart.d(o0, arg4, i3, i4, o2);
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    iA1 = api.e.l.QC;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).y(iA1, i1);
                case 7:
                    return;
                case 8:
                    arg1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.M(arg2);
                    i0 = api.N8.o.y(arg4);
                    i0 = i0 ^ i1;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    arg4 = o2;
                case 11:
                    ((api.I2.TrackingProtectionViewModel) arg1).l(arg4);
                    ((api.y4.DialogInterface) arg3).dismiss();
                    arg1 = api.a5.Snack$h.$allocate();
                    arg2 = ((api.androidx.fragment.app.Fragment) arg2).getView();
                    if (arg2 != null) { block = 13; continue; }
                case 12:
                    return;
                case 13:
                    ((api.a5.Snack$h) arg1).$init(arg2);
                    iA1 = api.e.l.IB;
                    arg1 = ((api.a5.AbstractSnackBuilder) arg1).r(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.Snack$h.class);
                    iA1 = -1;
                    arg1 = ((api.a5.AbstractSnackBuilder) arg1).k(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.a5.Snack$h.class);
                    ((api.a5.AbstractSnackBuilder) arg1).y();
                    return;
            }
        }
    }

    /** c(LD4/s;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a) self).i;
        o2 = api.d2.o.$allocate();
        ((api.d2.o) o2).$init(o0, o1);
        ((api.D4.ViewConfiguration$s) arg1).a(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.D4.ViewConfiguration$s.class);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a) self).c(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
