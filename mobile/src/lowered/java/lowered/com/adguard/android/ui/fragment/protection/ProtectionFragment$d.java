package lowered.com.adguard.android.ui.fragment.protection;

/** ProtectionFragment.kt (com.adguard.android.ui.fragment.protection.ProtectionFragment$d) */
public final class ProtectionFragment$d {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/protection/ProtectionFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i5 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).e;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o0 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i1 = api.e.b.E;
                    iA1 = api.y3.ColorExtensions.a(arg1, i1);
                    i1 = 0;
                    o1 = null;
                    arg1 = api.y3.ColorExtensions.c(iA1, i1);
                    o2 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d.$allocate();
                    o3 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).e;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d) o2).$init(o3, o4);
                    o3 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).e;
                    o5 = "showPromoActivity";
                    o6 = api.e7.Tuples$t.a(o5, o2);
                    o6 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o6};
                    ((api.j5.CustomizableLinkMovementMethod) o3).$init(o4, o6);
                    o4 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o6 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).e;
                    o2 = api.e7.Tuples$t.a(o5, o2);
                    o2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o2};
                    ((api.j5.CustomizableLinkMovementMethod) o4).$init(o6, o2);
                    o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).e;
                    o2 = ((api.android.view.View) o2).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o0);
                    i0 = api.e.l.Z3;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o5};
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    i5 = 2;
                    arg1 = api.java.util.Arrays.copyOf(arg1, i5);
                    arg1 = ((api.android.content.Context) o2).getString(i0, arg1);
                    i0 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i0);
                case 3:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.G(o0);
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).setMiddleNote2(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).setMiddleNoteMovementMethod(o3);
                    o3 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$a) o3).$init(o0, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).u(i1, o3);
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    o0 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.A(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).setMiddleNote2(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).setMiddleNoteMovementMethod(o4);
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$b) arg1).$init(o0, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) o0).u(i1, arg1);
                case 7:
                    o3 = api.h5.Animation.a;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.D(arg1);
                    i0 = 1;
                    o4 = new api.android.view.View[i0];
                    ((Object[]) o4)[i1] = arg1;
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment.E(arg1);
                    o6 = new api.android.view.View[] {(api.android.view.View) arg1};
                    o8 = api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$c.$allocate();
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d) self).i;
                    ((api.com.adguard.android.ui.fragment.protection.ProtectionFragment$d$c) o8).$init(arg1);
                    i5 = 1;
                    i7 = 1;
                    ((api.h5.Animation) o3).o(o4, i5, o6, i7, o8);
                    return;
            }
        }
    }
}
