package lowered.com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt (com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) */
public final class ExtensionsFragment$w$c$b {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment; */
    public Object i;
    /** Landroidx/fragment/app/FragmentActivity; */
    public Object j;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/fragment/app/FragmentActivity;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Ly4/p;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lkotlin/jvm/internal/G;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;Landroidx/fragment/app/FragmentActivity;Landroid/view/View;Ly4/p;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$extension";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$activity";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, o0);
                    o0 = "dialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg5, o0);
                    arg1 = ((api.kotlin.jvm.internal.Ref$G) arg1).e;
                    arg1 = bridge.Runtime.cast(arg1, api.C.Extension.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    iA4 = api.e.f.N5;
                    arg5 = ((api.android.view.View) arg4).findViewById(iA4);
                    o0 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    i1 = api.e.l.Xh;
                    i2 = api.e.l.Yh;
                    o3 = ((api.C.Extension) arg1).d();
                    o3 = ((api.C.ExtensionMeta) o3).getHomepageUrl();
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.W(arg2, arg5, i1, i2, o3);
                    iA4 = api.e.f.j3;
                    arg5 = ((api.android.view.View) arg4).findViewById(iA4);
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    i1 = api.e.l.Vh;
                    i2 = api.e.l.Wh;
                    o3 = ((api.C.Extension) arg1).d();
                    o3 = ((api.C.ExtensionMeta) o3).getDownloadUrl();
                    i4 = api.android.webkit.URLUtil.isNetworkUrl(o3);
                    if (i4 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i3 = 0;
                    o3 = null;
                case 4:
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.W(arg2, arg5, i1, i2, o3);
                    iA4 = api.e.f.N9;
                    arg5 = ((api.android.view.View) arg4).findViewById(iA4);
                    api.kotlin.jvm.internal.Intrinsics.f(arg5, o0);
                    arg5 = bridge.Runtime.cast(arg5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITIDI.class);
                    i0 = api.e.l.ri;
                    i1 = api.e.l.si;
                    o2 = ((api.C.Extension) arg1).d();
                    o2 = ((api.C.ExtensionMeta) o2).getUpdateUrl();
                    api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.W(arg2, arg5, i0, i1, o2);
                    iA4 = api.e.f.P2;
                    arg4 = ((api.android.view.View) arg4).findViewById(iA4);
                    arg4 = bridge.Runtime.cast(arg4, api.android.widget.TextView.class);
                    arg1 = api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment.I(arg2, arg3, arg1);
                    ((api.android.widget.TextView) arg4).setText(arg1);
                    block = 6; continue;
                case 5:
                    ((api.y4.DialogInterface) arg5).dismiss();
                case 6:
                    return;
            }
        }
    }

    /** b(LE4/e;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = "$this$customView";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).e;
        o1 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).i;
        o2 = ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).j;
        o3 = api.W1.K0.$allocate();
        ((api.W1.K0) o3).$init(o0, o1, o2);
        ((api.E4.ActViewConfiguration$e) arg1).a(o3);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.E4.ActViewConfiguration$e.class);
        ((api.com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
