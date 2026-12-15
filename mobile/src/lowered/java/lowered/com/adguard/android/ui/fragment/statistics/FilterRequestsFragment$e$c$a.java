package lowered.com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) */
public final class FilterRequestsFragment$e$c$a {
    public int e;
    /** Lt7/a; */
    public Object i;

    /** <init>(ILt7/a;)V */
    public static void initialize(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) self).i = arg2;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lt7/a;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a.c(arg1, arg2);
        return;
    }

    /** c(Lt7/a;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2) throws Throwable {
        arg2 = "$onClick";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.t7.Functions$a) arg1).invoke();
        return;
    }

    /** b(LN4/e0$a;Landroid/view/View;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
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
                    iA1 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) self).e;
                    arg3 = ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) self).i;
                    ((api.android.widget.TextView) arg2).setText(iA1);
                    iA1 = api.com.google.android.material.R$attr.colorPrimary;
                    iA1 = api.com.google.android.material.color.MaterialColors.getColor(arg2, iA1);
                    ((api.android.widget.TextView) arg2).setTextColor(iA1);
                    arg1 = api.l2.P.$allocate();
                    ((api.l2.P) arg1).$init(arg3);
                    ((api.android.view.View) arg2).setOnClickListener(arg1);
                case 5:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.android.view.View.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$e$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
