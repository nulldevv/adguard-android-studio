package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) */
public final class TvDialogDnsServersListFragment$h$a {
    /** Ly4/a; */
    public Object e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment; */
    public Object j;

    /** <init>(Ly4/a;ZLcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/tv/TvDialogDnsServersListFragment;Landroid/view/View;Z)V */
    public static void c(Object arg1, Object arg2, int arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
                    if (arg3 == 0) { block = 3; continue; }
                case 1:
                    arg1 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment.w(arg1);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg2 = null;
                    ((api.androidx.recyclerview.widget.RecyclerView) arg1).scrollToPosition(iA1);
                case 3:
                    return;
            }
        }
    }

    /** b(LL3/v$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITR;LL3/n$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, arg1);
                    iA1 = api.e.j.l3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) arg2).setMiddleTitle(iA1);
                    iA1 = api.e.j.k3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) arg2).setMiddleSummary(iA1);
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).e;
                    arg1 = ((api.y4.Holder) arg1).a();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    arg3 = api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).j;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).e;
                    ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a$a) arg3).$init(o0, o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) arg2).m(iA1, arg3);
                    iA1 = api.e.j.l3;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR) arg2).setCompoundButtonTalkback(iA1);
                    iA1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).i;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).j;
                    arg3 = api.G1.w.$allocate();
                    ((api.G1.w) arg3).$init(arg1);
                    ((api.android.view.View) arg2).setOnFocusChangeListener(arg3);
                case 2:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITR.class);
        arg3 = bridge.Runtime.cast(arg3, api.L3.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$h$a) self).b(arg1, arg2, arg3);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
