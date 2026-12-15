package lowered.com.adguard.android.ui.fragment.low_level;

/** LowLevelPreferencesBlockingModeDetailsFragment.kt (com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) */
public final class LowLevelPreferencesBlockingModeDetailsFragment$a$a {
    /** Ljava/lang/CharSequence; */
    public Object e;
    /** Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode; */
    public Object i;
    public boolean j;
    /** Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment; */
    public Object k;
    /** LX4/a; */
    public Object l;
    /** Lcom/adguard/android/ui/preferences/catalog/BlockingModeType; */
    public Object m;

    /** <init>(Ljava/lang/CharSequence;Lcom/adguard/dnslibs/proxy/DnsProxySettings$BlockingMode;ZLcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesBlockingModeDetailsFragment;LX4/a;Lcom/adguard/android/ui/preferences/catalog/BlockingModeType;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0, iA3 = 0;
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
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleTitle(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).i;
                    arg3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg3)[iA1];
                    iA3 = 1;
                    i0 = 0;
                    o0 = null;
                    i1 = 2;
                    if (iA1 == iA3) { block = 4; continue; }
                case 1:
                    if (iA1 == i1) { block = 3; continue; }
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleSummary(o0);
                    block = 5; continue;
                case 3:
                    iA1 = api.e.l.Nm;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleSummary(iA1);
                    block = 5; continue;
                case 4:
                    iA1 = api.e.l.zn;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setMiddleSummary(iA1);
                case 5:
                    iA1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).j;
                    arg3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a$a.$allocate();
                    o2 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).k;
                    o3 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).m;
                    o4 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).i;
                    ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a$a) arg3).$init(o2, o3, o4);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).v(iA1, arg3);
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).e;
                    arg1 = ((api.java.lang.Object) arg1).$toString();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) arg2).setCompoundButtonTalkback(arg1);
                    iA1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).j;
                    if (iA1 == 0) { block = 12; continue; }
                case 6:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).k;
                    arg1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.D(arg1);
                    iA3 = 0;
                    arg3 = null;
                    if (arg1 == null) { block = 9; continue; }
                case 7:
                    o2 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).k;
                    o3 = api.G5.Networker.n;
                    i3 = api.G5.NetworkerCommonPart.f(o3, arg1, iA3, i1, o0);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o2 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.I(o2);
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel) o2).n(arg1);
                case 9:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).k;
                    arg1 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.E(arg1);
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    o2 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).k;
                    o3 = api.G5.Networker.n;
                    iA3 = api.G5.NetworkerCommonPart.l(o3, arg1, iA3, i1, o0);
                    if (iA3 == 0) { block = 12; continue; }
                case 11:
                    arg3 = api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment.I(o2);
                    ((api.P2.LowLevelPreferencesBlockingModeViewModel) arg3).o(arg1);
                case 12:
                    arg1 = ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).l;
                    api.X4.ViewColorStrategyExtensions.e(arg2, arg1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.com.adguard.android.ui.fragment.low_level.LowLevelPreferencesBlockingModeDetailsFragment$a$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
