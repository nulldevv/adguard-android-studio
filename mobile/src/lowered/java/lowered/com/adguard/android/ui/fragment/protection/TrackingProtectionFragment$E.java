package lowered.com.adguard.android.ui.fragment.protection;

/** TrackingProtectionFragment.kt (com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) */
public final class TrackingProtectionFragment$E {
    /** Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment; */
    public Object e;
    /** Landroid/view/View; */
    public Object i;
    /** Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS; */
    public Object j;
    /** Landroid/widget/ImageView; */
    public Object k;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object l;
    /** Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView; */
    public Object m;
    /** Landroid/os/Parcelable; */
    public Object n;

    /** <init>(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Landroid/view/View;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Landroid/widget/ImageView;Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Landroid/os/Parcelable;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).i = arg2;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).j = arg3;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).k = arg4;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).l = arg5;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).m = arg6;
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).n = arg7;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LC5/b;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o1);
                    o1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).e;
                    o2 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).i;
                    o2 = ((api.android.view.View) o2).getContext();
                    o3 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.R(o1, o2, arg1);
                    o1 = ((api.C5.OptionalHolder) arg1).a();
                    o1 = bridge.Runtime.cast(o1, api.I2.TrackingProtectionViewModel$a.class);
                    if (o1 == null) { block = 14; continue; }
                case 1:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).e;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).j;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).k;
                    i6 = ((api.I2.TrackingProtectionViewModel$a) o1).l();
                    if (i6 == 0) { block = 8; continue; }
                case 2:
                    o6 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.L(o2);
                    if (o6 == null) { block = 4; continue; }
                case 3:
                    ((api.A2.TransitiveWarningHandler) o6).b();
                case 4:
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    i6 = ((api.I2.TrackingProtectionViewModel$a) o1).z();
                    o7 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$a.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$a) o7).$init(o2, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o4).w(i6, o7);
                case 6:
                    if (o5 == null) { block = 14; continue; }
                case 7:
                    i1 = ((api.I2.TrackingProtectionViewModel$a) o1).z();
                    api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.P(o2, o5, i1);
                    block = 14; continue;
                case 8:
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.L(o2);
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    ((api.A2.TransitiveWarningHandler) o1).c();
                case 10:
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$b) o1).$init(o4, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITS) o4).w(i0, o1);
                case 12:
                    if (o5 == null) { block = 14; continue; }
                case 13:
                    api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.P(o2, o5, i0);
                case 14:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.F(o1);
                    if (o1 == null) { block = 16; continue; }
                case 15:
                    ((api.N4.RecyclerAssistant) o1).a();
                    return;
                case 16:
                    o1 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).e;
                    o1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.K(o1);
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    o2 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).e;
                    o4 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).l;
                    o5 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).m;
                    o6 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).i;
                    o7 = ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).n;
                    arg1 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.Q(o2, o1, arg1);
                    api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment.O(o2, arg1);
                    arg1 = api.h5.Animation.a;
                    api.kotlin.jvm.internal.Intrinsics.d(o4);
                    i8 = 2;
                    o8 = new api.android.view.View[i8];
                    ((Object[]) o8)[i0] = o1;
                    i0 = 1;
                    ((Object[]) o8)[i0] = o5;
                    o0 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$c.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$c) o0).$init(o4, o7, o2, o5);
                    ((api.h5.Animation) arg1).n(o4, o8, o0);
                    arg1 = api.N4.RVFastScroller.$allocate();
                    o0 = ((api.android.view.View) o6).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o3);
                    i2 = api.e.b.z;
                    i0 = api.y3.ColorExtensions.a(o0, i2);
                    o2 = ((api.android.view.View) o6).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o3);
                    i3 = api.e.b.A;
                    i2 = api.y3.ColorExtensions.a(o2, i3);
                    o3 = api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$d.$allocate();
                    ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$d) o3).$init(o5);
                    ((api.N4.RVFastScroller) arg1).$init(o1, i0, i2, o3);
                case 18:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C5.OptionalHolder.class);
        ((api.com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
