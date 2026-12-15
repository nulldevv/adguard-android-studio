package lowered.com.adguard.android.ui.fragment.statistics;

/** RecentActivityFragment.kt (com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) */
public final class RecentActivityFragment$b$a {
    /** Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment; */
    public Object e;
    public String i;
    public String j;
    public long k;
    public String l;
    public boolean m;
    /** LV2/l$j; */
    public Object n;
    public boolean o;
    public long p;

    /** <init>(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;ZLV2/l$j;ZJ)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, long arg4, Object arg5, int arg6, Object arg7, int arg8, long arg9) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).p = arg9;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLandroid/view/View;)V */
    public static void a(Object arg1, long arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLandroid/view/View;)V */
    public static void c(Object arg1, long arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    iA3 = api.e.f.w0;
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "event_id";
                    ((api.android.os.BaseBundle) o0).putLong(o1, arg2);
                    oA1 = api.e7.Unit.a;
                    api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.M(arg1, iA3, o0);
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (oA1 == null) { block = 12; continue; }
                case 1:
                    oA1 = ((api.androidx.navigation.NavController) oA1).getPreviousBackStackEntry();
                    if (oA1 == null) { block = 12; continue; }
                case 2:
                    oA1 = ((api.androidx.navigation.NavBackStackEntry) oA1).getSavedStateHandle();
                    if (oA1 == null) { block = 12; continue; }
                case 3:
                    oA2 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.J(arg1);
                    iA3 = 0;
                    arg3 = null;
                    if (oA2 == null) { block = 7; continue; }
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) oA2).getEditTextView();
                    if (oA2 == null) { block = 7; continue; }
                case 5:
                    oA2 = ((api.androidx.appcompat.widget.AppCompatEditText) oA2).getText();
                    if (oA2 == null) { block = 7; continue; }
                case 6:
                    oA2 = ((api.java.lang.Object) oA2).$toString();
                    block = 8; continue;
                case 7:
                    oA2 = arg3;
                case 8:
                    o0 = "search query";
                    ((api.androidx.lifecycle.SavedStateHandle) oA1).set(o0, oA2);
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.I(arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 9:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getLayoutManager();
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    arg3 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).onSaveInstanceState();
                case 11:
                    arg1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) oA1).set(arg1, arg3);
                case 12:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.F(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).i;
                    arg1 = ((api.x5.MemCache) arg1).i(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.E5.Icon.class);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.E5.Icon) arg1).a();
                    block = 3; continue;
                case 2:
                    arg1 = arg3;
                case 3:
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    api.p5.StartImage$a.b(arg2, arg1, i0, i1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setMiddleSummary(arg1);
                    iA1 = 1;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setMiddleTitleSingleLine(iA1);
                    arg1 = api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.K();
                    arg3 = api.java.util.Date.$allocate();
                    l0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).k;
                    ((api.java.util.Date) arg3).$init(l0);
                    arg1 = ((api.java.text.DateFormat) arg1).format(arg3);
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).l;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setMiddleTitle(arg3);
                    arg3 = api.com.adguard.mobile.multikit.common.ui.view.construct.support.Ellipsize.Middle;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setMiddleSummaryEllipsize(arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setEndTitle(arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).m;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = api.e.b.G;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setEndTitleColorByAttr(iA1);
                    block = 6; continue;
                case 5:
                    iA1 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT) arg2).setEndTitleColorByAttr(iA1);
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).e;
                    l0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).p;
                    arg3 = api.l2.b0.$allocate();
                    ((api.l2.b0) arg3).$init(arg1, l0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).n;
                    iA1 = ((api.V2.RecentActivityViewModel$j) arg1).getBackgroundId();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).n;
                    iA1 = ((api.V2.RecentActivityViewModel$j) arg1).getBackgroundId();
                    ((api.android.view.View) arg2).setBackgroundResource(iA1);
                case 8:
                    arg1 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).n;
                    i0 = ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).o;
                    api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment.T(arg1, arg2, arg3, i0);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITT.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
