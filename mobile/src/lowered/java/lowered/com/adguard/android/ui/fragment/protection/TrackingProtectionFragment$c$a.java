package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) */
public final class TrackingProtectionFragment$c$a {
    public int e;
    public int i;
    /** Ljava/lang/Integer; */
    public Object j;
    public boolean k;
    /** Lkotlin/jvm/functions/Function1; */
    public Object l;
    /** LX4/a; */
    public Object m;
    /** [Ljava/lang/Object; */
    public Object[] n;
    /** Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment; */
    public Object o;
    public int p;

    /** <init>(IILjava/lang/Integer;ZLkotlin/jvm/functions/Function1;LX4/a;[Ljava/lang/Object;Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;I)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9) throws Throwable {
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).n = arg7;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).o = arg8;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).p = arg9;
        arg1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(arg1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILandroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;ILandroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    iA2 = 2;
                    i0 = 0;
                    o0 = null;
                    api.Z4.NavigationFragment.p(arg1, arg2, o0, iA2, o0);
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.c(arg1);
                    if (oA1 == null) { block = 7; continue; }
                case 1:
                    oA1 = ((api.androidx.navigation.NavController) oA1).getPreviousBackStackEntry();
                    if (oA1 == null) { block = 7; continue; }
                case 2:
                    oA1 = ((api.androidx.navigation.NavBackStackEntry) oA1).getSavedStateHandle();
                    if (oA1 == null) { block = 7; continue; }
                case 3:
                    arg1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.K(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    arg1 = ((api.androidx.recyclerview.widget.RecyclerView) arg1).getLayoutManager();
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$LayoutManager) arg1).onSaveInstanceState();
                case 6:
                    arg1 = "recent_list_state";
                    ((api.androidx.lifecycle.SavedStateHandle) oA1).set(arg1, o0);
                case 7:
                    return;
            }
        }
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA3 = 0;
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
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).e;
                    iA3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).s(iA1, iA3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).j;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).n;
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    o0 = ((api.android.view.View) arg2).getContext();
                    i1 = java.lang.reflect.Array.getLength(arg3);
                    arg3 = api.java.util.Arrays.copyOf(arg3, i1);
                    arg1 = ((api.android.content.Context) o0).getString(iA1, arg3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleNote(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleNote(arg1);
                case 3:
                    iA1 = api.e.b.t;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).setMiddleNoteColorByAttr(iA1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).k;
                    arg3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).l;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS) arg2).u(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).o;
                    iA3 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).p;
                    o0 = api.d2.g.$allocate();
                    ((api.d2.g) o0).$init(arg1, iA3);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).m;
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITDS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
