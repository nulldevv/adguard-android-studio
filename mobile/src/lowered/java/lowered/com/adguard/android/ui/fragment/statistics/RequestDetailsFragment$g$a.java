package lowered.com.adguard.android.ui.fragment.statistics;

/** RequestDetailsFragment.kt (com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) */
public final class RequestDetailsFragment$g$a {
    public int e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment; */
    public Object j;
    /** LH/w; */
    public Object k;
    public int l;

    /** <init>(IZLcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;LH/w;I)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).l = arg5;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/statistics/RequestDetailsFragment;ZLH/w;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$firewallBlockingStrategy";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    if (arg2 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.e.l.ix;
                case 2:
                    i2 = i0;
                    block = 4; continue;
                case 3:
                    i0 = api.e.l.fx;
                    block = 2; continue;
                case 4:
                    if (arg2 == 0) { block = 7; continue; }
                case 5:
                    arg2 = api.e.l.hx;
                case 6:
                    i3 = arg2;
                    block = 8; continue;
                case 7:
                    arg2 = api.e.l.ex;
                    block = 6; continue;
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.d(arg5);
                    o1 = arg1;
                    o4 = arg3;
                    i5 = arg4;
                    o6 = arg5;
                    api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment.R(o1, i2, i3, o4, i5, o6);
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    arg2 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg2);
                    iA2 = api.e.f.r8;
                    arg2 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    iA3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).e;
                    o0 = ((api.android.view.View) arg2).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = api.e.b.G;
                    i0 = api.y3.ColorExtensions.a(o0, i2);
                    i2 = 0;
                    o2 = null;
                    o0 = api.y3.ColorExtensions.c(i0, i2);
                    o2 = ((api.android.view.View) arg2).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o1);
                    i1 = api.e.l.jx;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o0 = api.y3.StringExtensions.a(o2, i1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle2(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(iA3);
                case 2:
                    iA2 = api.e.f.C1;
                    arg1 = ((api.N4.UniversalViewHolder$a) arg1).b(iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    if (arg1 == null) { block = 7; continue; }
                case 3:
                    iA2 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).i;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).j;
                    o0 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).k;
                    i1 = ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).l;
                    if (iA2 == 0) { block = 5; continue; }
                case 4:
                    i2 = api.e.l.gx;
                    block = 6; continue;
                case 5:
                    i2 = api.e.l.dx;
                case 6:
                    ((api.android.widget.TextView) arg1).setText(i2);
                    o2 = api.l2.l0.$allocate();
                    ((api.l2.l0) o2).$init(arg3, iA2, o0, i1);
                    ((api.android.view.View) arg1).setOnClickListener(o2);
                case 7:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.RequestDetailsFragment$g$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
