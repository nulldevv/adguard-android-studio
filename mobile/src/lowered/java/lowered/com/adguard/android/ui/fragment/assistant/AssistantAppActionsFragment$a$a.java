package lowered.com.adguard.android.ui.fragment.assistant;

/** AssistantAppActionsFragment.kt (com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) */
public final class AssistantAppActionsFragment$a$a {
    /** Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment; */
    public Object e;
    /** LI2/m$a; */
    public Object i;

    /** <init>(Lcom/adguard/android/ui/fragment/assistant/AssistantAppActionsFragment;LI2/m$a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i = arg2;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        long l2 = 0L;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).e;
                    arg1 = api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment.y(arg1);
                    arg3 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i;
                    arg3 = ((api.I2.AssistantViewModel$a) arg3).c();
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
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i;
                    arg1 = ((api.I2.AssistantViewModel$a) arg1).a();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i;
                    arg1 = ((api.I2.AssistantViewModel$a) arg1).b();
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$k ? 1 : 0);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    block = 22; continue;
                case 5:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$l ? 1 : 0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    block = 22; continue;
                case 7:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$m ? 1 : 0);
                    if (iA3 == 0) { block = 9; continue; }
                case 8:
                    block = 22; continue;
                case 9:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$p ? 1 : 0);
                    if (iA3 == 0) { block = 11; continue; }
                case 10:
                    block = 22; continue;
                case 11:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$q ? 1 : 0);
                    if (iA3 == 0) { block = 13; continue; }
                case 12:
                    block = 22; continue;
                case 13:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$r ? 1 : 0);
                    if (iA3 == 0) { block = 15; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$n ? 1 : 0);
                    if (iA3 == 0) { block = 17; continue; }
                case 16:
                    block = 22; continue;
                case 17:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$o ? 1 : 0);
                    if (iA3 == 0) { block = 19; continue; }
                case 18:
                    block = 22; continue;
                case 19:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$s ? 1 : 0);
                    if (iA3 == 0) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    iA3 = (arg1 instanceof api.H.FirewallStrategies$t ? 1 : 0);
                    if (iA3 == 0) { block = 23; continue; }
                case 22:
                    o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).e;
                    i1 = api.e.l.Y2;
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i;
                    l2 = ((api.I2.AssistantViewModel$a) arg1).d();
                    arg1 = ((api.Q1.AssistantFragment) o0).x(l2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(arg1);
                    block = 25; continue;
                case 23:
                    if (arg1 != null) { block = 25; continue; }
                case 24:
                    o0 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).e;
                    i1 = api.e.l.Z2;
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i;
                    l2 = ((api.I2.AssistantViewModel$a) arg1).d();
                    arg1 = ((api.Q1.AssistantFragment) o0).x(l2);
                    o2 = new api.java.lang.Object[] {(api.java.lang.Object) arg1};
                    i4 = 4;
                    i5 = 0;
                    o5 = null;
                    i3 = 0;
                    o3 = null;
                    arg1 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o0, i1, o2, o3, i4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummary(arg1);
                case 25:
                    arg1 = ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).i;
                    arg1 = ((api.I2.AssistantViewModel$a) arg1).b();
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    iA1 = api.e.b.G;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg2).setMiddleSummaryColorByAttr(iA1);
                case 27:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.assistant.AssistantAppActionsFragment$a$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
