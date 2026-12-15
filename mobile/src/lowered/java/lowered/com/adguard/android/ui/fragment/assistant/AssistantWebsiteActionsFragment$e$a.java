package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantWebsiteActionsFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) */
public final class AssistantWebsiteActionsFragment$e$a {
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment; */
    public Object e;
    public String i;
    public String j;
    /** Lcom/adguard/android/ui/activity/MainActivity$b; */
    public Object k;

    /** <init>(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).k = arg4;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a.c(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** c(Lcom/adguard/android/ui/fragment/assistant/AssistantWebsiteActionsFragment;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/ui/activity/MainActivity$b;Landroid/view/View;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        arg5 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
        arg5 = "$domain";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg5);
        arg5 = "$companyName";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
        arg5 = "domain";
        arg2 = api.e7.Tuples$t.a(arg5, arg2);
        arg5 = "company name";
        arg3 = api.e7.Tuples$t.a(arg5, arg3);
        arg2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) arg2, (api.e7.Tuples$n) arg3};
        arg2 = api.f7.L.k(arg2);
        arg3 = "navigate to statistics for domain";
        api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment.A(arg1, arg3, arg2, arg4);
        return;
    }

    /** b(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        o0 = "$this$null";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
        arg1 = "<anonymous parameter 1>";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
        iA1 = api.e.l.k3;
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(iA1);
        iA1 = api.e.e.Y0;
        iA3 = 2;
        i0 = 0;
        o0 = null;
        i1 = 0;
        o1 = null;
        api.p5.StartImage$a.a(arg2, iA1, i1, iA3, o0);
        arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).e;
        arg3 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).i;
        o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).j;
        o1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).k;
        o2 = api.Q1.o.$allocate();
        ((api.Q1.o) o2).$init(arg1, arg3, o0, o1);
        ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructBase) arg2).setOnClickListener(o2);
        return;
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantWebsiteActionsFragment$e$a) self).b(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
