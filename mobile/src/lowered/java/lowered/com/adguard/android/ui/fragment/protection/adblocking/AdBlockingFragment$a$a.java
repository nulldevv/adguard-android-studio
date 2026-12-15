package lowered.com.adguard.android.ui.fragment.protection.adblocking;

/** AdBlockingFragment.kt (com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) */
public final class AdBlockingFragment$a$a {
    /** LX4/a; */
    public Object e;
    public boolean i;
    /** Lcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment; */
    public Object j;

    /** <init>(LX4/a;ZLcom/adguard/android/ui/fragment/protection/adblocking/AdBlockingFragment;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).j = arg3;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).e;
                    iA3 = api.e.e.d;
                    i0 = api.e.e.e;
                    api.X4.ViewColorStrategyExtensions.i(arg2, arg1, iA3, i0);
                    iA1 = api.e.l.u0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleTitle(iA1);
                    iA1 = api.e.l.p0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleSummary(iA1);
                    iA1 = api.e.l.u0;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setSwitchTalkback(iA1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).i;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.android.view.View) arg2).getContext();
                    iA3 = api.e.l.q0;
                    arg1 = ((api.android.content.Context) arg1).getString(iA3);
                case 3:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).setMiddleNote(arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).i;
                    arg3 = api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a$a.$allocate();
                    o0 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).j;
                    ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a$a) arg3).$init(o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) arg2).w(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).e;
                    api.X4.ViewColorStrategyExtensions.h(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.protection.adblocking.AdBlockingFragment$a$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
