package lowered.com.adguard.android.ui.fragment.paywall;

/** PaywallAllFeaturesFragment.kt (com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment) */
public final class PaywallAllFeaturesFragment {
    /** Landroid/widget/ScrollView; */
    public Object scrollView;
    /** Lx2/b; */
    public Object promotionBanner;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.g.n1;
        ((api.V1.BasePaywallFragment) self).$init(i0);
        return;
    }

    /** Q(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/view/View;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment.R(arg1, arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/fragment/paywall/PaywallAllFeaturesFragment;Landroid/view/View;)V */
    public static void R(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
                    arg2 = ((api.V1.BasePaywallFragment) arg1).getVm();
                    o0 = api.z.EventName.CloseSellingScreen;
                    o1 = ((api.V1.BasePaywallFragment) arg1).u();
                    ((api.M5.TelemetryViewModel) arg2).a(o0, o1);
                    arg1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) arg1).finish();
                case 2:
                    return;
            }
        }
    }

    /** A(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V */
    public static void A(Object self, Object positiveButton, Object neutralButton, Object alreadyPurchasedButton, Object preloader) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i3 = 0, i5 = 0, iA4 = 0;
        o0 = "positiveButton";
        api.kotlin.jvm.internal.Intrinsics.g(positiveButton, o0);
        o0 = "neutralButton";
        api.kotlin.jvm.internal.Intrinsics.g(neutralButton, o0);
        o0 = "alreadyPurchasedButton";
        api.kotlin.jvm.internal.Intrinsics.g(alreadyPurchasedButton, o0);
        o0 = "preloader";
        api.kotlin.jvm.internal.Intrinsics.g(preloader, o0);
        o1 = api.h5.Animation.a;
        o2 = new api.android.view.View[] {(api.android.view.View) preloader};
        iA4 = 3;
        o4 = new api.android.view.View[iA4];
        iA4 = 0;
        preloader = null;
        ((Object[]) o4)[iA4] = positiveButton;
        iA4 = 1;
        ((Object[]) o4)[iA4] = neutralButton;
        iA4 = 2;
        ((Object[]) o4)[iA4] = alreadyPurchasedButton;
        o6 = api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment$a.$allocate();
        ((api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment$a) o6).$init(self, positiveButton, neutralButton, alreadyPurchasedButton);
        i3 = 1;
        i5 = 1;
        ((api.h5.Animation) o1).o(o2, i3, o4, i5, o6);
        return;
    }

    /** B(LI2/T$c;)V */
    public static void B(Object self, Object promotion) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment) self).promotionBanner;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (promotion == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.I2.PromoViewModel$c) promotion).d();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.I2.PromoViewModel$c) promotion).c();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    o1 = o2;
                case 5:
                    ((api.x2.PromotionBanner) o0).c(o1);
                case 6:
                    return;
            }
        }
    }

    /** L(Landroid/view/View;)V */
    public static void L(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        i0 = api.e.f.t7;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
        i1 = api.e.f.T6;
        o1 = ((api.android.view.View) view).findViewById(i1);
        o1 = bridge.Runtime.cast(o1, api.android.widget.Button.class);
        i2 = api.e.f.R0;
        o2 = ((api.android.view.View) view).findViewById(i2);
        o2 = bridge.Runtime.cast(o2, api.android.widget.Button.class);
        i3 = api.e.f.x7;
        view = ((api.android.view.View) view).findViewById(i3);
        api.kotlin.jvm.internal.Intrinsics.d(o0);
        api.kotlin.jvm.internal.Intrinsics.d(o1);
        api.kotlin.jvm.internal.Intrinsics.d(o2);
        api.kotlin.jvm.internal.Intrinsics.d(view);
        ((api.V1.BasePaywallFragment) self).G(o0, o1, o2, view);
        return;
    }

    /** M(Landroid/view/View;)V */
    public static void M(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    i0 = api.e.f.y8;
                    o0 = ((api.android.view.View) view).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.ScrollView.class);
                    ((api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment) self).scrollView = o0;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    o1 = new api.android.view.View[i1];
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    api.W4.ShadowExtensions$o.f(o0, o1, o3, i2, o3);
                case 2:
                    o0 = api.x2.PromotionBanner.$allocate();
                    i1 = api.e.f.z7;
                    o1 = ((api.android.view.View) view).findViewById(i1);
                    o2 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    o2 = api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment$b) o2).$init(self);
                    ((api.x2.PromotionBanner) o0).$init(o1, o2);
                    ((api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment) self).promotionBanner = o0;
                    i0 = api.e.f.i2;
                    view = ((api.android.view.View) view).findViewById(i0);
                    view = bridge.Runtime.cast(view, api.android.widget.ImageView.class);
                    o0 = api.V1.f.$allocate();
                    ((api.V1.f) o0).$init(self);
                    ((api.android.view.View) view).setOnClickListener(o0);
                    return;
            }
        }
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.adguard.android.ui.fragment.paywall.PaywallAllFeaturesFragment) self).promotionBanner = o0;
        ((api.V1.BasePaywallFragment) self).onDestroyView();
        return;
    }

    /** w()I */
    public static int w(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.e.l.At;
        return i0;
    }
}
