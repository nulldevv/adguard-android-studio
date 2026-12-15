package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantAppActionsFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) */
public final class AssistantAppActionsFragment$d$a {
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment; */
    public Object e;
    public int i;
    /** Lcom/adguard/android/ui/activity/MainActivity$b; */
    public Object j;

    /** <init>(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;ILcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;ILcom/adguard/android/ui/activity/MainActivity$b;Landroid/view/View;)V */
    public static void a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a.c(arg1, arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;ILcom/adguard/android/ui/activity/MainActivity$b;Landroid/view/View;)V */
    public static void c(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        arg4 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg4);
        arg4 = "uid";
        o0 = "navigate to custom firewall rules for app";
        api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment.z(arg1, arg2, arg4, o0, arg3);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.l.V2;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        iA1 = api.e.e.n1;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).e;
        iA3 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).j;
        o1 = api.Q1.d.$allocate();
        ((api.Q1.d) o1).$init(arg1, iA3, o0);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o1);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$d$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
