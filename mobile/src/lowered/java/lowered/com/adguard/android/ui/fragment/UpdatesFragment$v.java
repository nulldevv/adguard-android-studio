package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$v) */
public final class UpdatesFragment$v {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment$v.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/UpdatesFragment;Landroid/view/ViewGroup;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA0 = 0, iA1 = 0;
        arg5 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
        arg5 = "$rootView";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
        arg5 = "$it";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
        arg5 = "$summary";
        api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
        api.com.adguard.android.ui.fragment.UpdatesFragment.D(arg1, arg2);
        iA1 = api.com.adguard.android.ui.fragment.UpdatesFragment.Q(arg1);
        iA1 = iA1 ^ 1;
        api.com.adguard.android.ui.fragment.UpdatesFragment.b0(arg1, iA1);
        iA0 = api.com.adguard.android.ui.fragment.UpdatesFragment.Q(arg1);
        arg1 = api.java.lang.Boolean.valueOf(iA0);
        arg1 = ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.CharSequence.class);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg3).setMiddleSummary2(arg1);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).e;
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i;
                    api.com.adguard.android.ui.fragment.UpdatesFragment.D(o1, o0);
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i;
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment.U(o1);
                    o1 = ((api.I2.UpdatesViewModel) o1).getDnsFiltersLiveData();
                    o1 = ((api.androidx.lifecycle.LiveData) o1).getValue();
                    i3 = (o1 instanceof api.I2.UpdatesViewModel$d$b ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.I2.UpdatesViewModel$d$b.class);
                    block = 8; continue;
                case 7:
                    o1 = o2;
                case 8:
                    if (o1 == null) { block = 12; continue; }
                case 9:
                    o1 = ((api.I2.UpdatesViewModel$d$b) o1).a();
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o3 = api.com.adguard.android.ui.fragment.UpdatesFragment$v$b.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i;
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$v$b) o3).$init(o4, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i;
                    i1 = api.com.adguard.android.ui.fragment.UpdatesFragment.Q(o1);
                    o1 = api.java.lang.Boolean.valueOf(i1);
                    o1 = ((api.kotlin.jvm.functions.Function1) o3).invoke(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.CharSequence.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleSummary2(o1);
                    i1 = api.e.e.c1;
                    i4 = 0;
                    o4 = null;
                    i5 = 2;
                    api.p5.StartImage$a.a(arg1, i1, i4, i5, o2);
                    i1 = api.e.e.b3;
                    api.p5.EndImage$a.a(arg1, i1, i4, i5, o2);
                    o1 = api.com.adguard.android.ui.fragment.UpdatesFragment$v$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i;
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$v$a) o1).$init(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEndIconClickListener(o1);
                    o1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).i;
                    o2 = api.P1.O0.$allocate();
                    ((api.P1.O0) o2).$init(o1, o0, arg1, o3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg1).setOnClickListener(o2);
                case 12:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$v) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
