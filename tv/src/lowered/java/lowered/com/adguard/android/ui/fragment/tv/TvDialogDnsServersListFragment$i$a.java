package lowered.com.adguard.android.ui.fragment.tv;

/** TvDialogDnsServersListFragment.kt (com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$a) */
public final class TvDialogDnsServersListFragment$i$a {
    public int e;

    /** <init>(I)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$a) self).e = arg1;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(LL3/v$a;Landroid/view/View;LL3/n$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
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
                    iA1 = (arg2 instanceof api.android.widget.TextView ? 1 : 0);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    iA1 = ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$a) self).e;
                    ((api.android.widget.TextView) arg2).setText(iA1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.L3.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.L3.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.tv.TvDialogDnsServersListFragment$i$a) self).a(arg1, arg2, arg3);
        arg1 = api.m6.Unit.a;
        return arg1;
    }
}
