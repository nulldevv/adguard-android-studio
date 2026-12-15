package lowered.com.adguard.android.ui.fragment.preferences;

/** FeedbackFragment.kt (com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) */
public final class FeedbackFragment$e {
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment; */
    public Object i;
    /** Landroid/widget/Button; */
    public Object j;

    /** <init>(Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;Landroid/widget/Button;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).j = arg3;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i3 = 0, i8 = 0, i9 = 0, i10 = 0;
        long l4 = 0L, l6 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).e;
                    ((api.com.adguard.mobile.multikit.common.ui.view.AnimationView) arg1).d();
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment.C(arg1);
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = "emailInput";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    arg1 = o0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setEnabled(i1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment.D(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = "messageInput";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    arg1 = o0;
                case 4:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) arg1).setEnabled(i1);
                    arg1 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.preferences.FeedbackFragment.E(arg1);
                    if (arg1 != null) { block = 6; continue; }
                case 5:
                    arg1 = "sendLogs";
                    api.kotlin.jvm.internal.Intrinsics.x(arg1);
                    block = 7; continue;
                case 6:
                    o0 = arg1;
                case 7:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) o0).setEnabled(i1);
                    o2 = ((api.com.adguard.android.ui.fragment.preferences.FeedbackFragment$e) self).j;
                    arg1 = "$button";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, arg1);
                    i9 = 28;
                    i10 = 0;
                    o10 = null;
                    i3 = 1;
                    l4 = 0L;
                    l6 = 0L;
                    i8 = 0;
                    o8 = null;
                    api.h5.Animation.k(o2, i3, l4, l6, o8, i9, o10);
                    return;
            }
        }
    }
}
