package lowered.V1;

/** BasePaywallFragment.kt (V1.e) */
public abstract class BasePaywallFragment {
    /** Le7/g; */
    public Object e;
    /** LI2/T$b$a; */
    public Object currentConfiguration;
    /** LI2/T$c; */
    public Object currentPromotionConfiguration;
    /** LV1/e$a; */
    public Object currentPremiumState;
    /** LJ5/a; */
    public Object stateBox;
    /** Landroid/widget/Button; */
    public Object positiveButton;
    /** Le7/g; */
    public Object bus;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** L(Landroid/view/View;)V */
    public abstract void L(Object view);

    /** M(Landroid/view/View;)V */
    public abstract void M(Object view);

    /** w()I */
    public abstract int w();

    /** <init>(I)V */
    public static void initialize(Object self, int layoutId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0;
        ((api.androidx.fragment.app.Fragment) self).$init(layoutId);
        oA1 = api.V1.FragmentExtensions$o.$allocate();
        i0 = 0;
        o0 = null;
        ((api.V1.FragmentExtensions$o) oA1).$init(o0);
        o1 = api.I2.PromoViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o2 = api.V1.FragmentViewModelLazy$p.$allocate();
        ((api.V1.FragmentViewModelLazy$p) o2).$init(self);
        o3 = api.V1.FragmentViewModelLazy$q.$allocate();
        ((api.V1.FragmentViewModelLazy$q) o3).$init(o0, self);
        oA1 = api.androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(self, o1, o2, o3, oA1);
        ((api.V1.BasePaywallFragment) self).e = oA1;
        oA1 = api.V1.BasePaywallFragment$a.Undefined;
        ((api.V1.BasePaywallFragment) self).currentPremiumState = oA1;
        oA1 = api.v3.d.a;
        oA1 = api.V1.e$r.$allocate();
        ((api.V1.e$r) oA1).$init(o0);
        oA1 = api.e7.h.b(oA1);
        ((api.V1.BasePaywallFragment) self).bus = oA1;
        oA1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) oA1).$init();
        ((api.V1.BasePaywallFragment) self).subscriptions = oA1;
        return;
    }

    /** F(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void F(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o2 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o3 = ((api.I2.PromoViewModel$b$a) arg2).e();
                    o5 = ((api.I2.PromoViewModel$b$a) arg2).a();
                    o4 = ((api.I2.PromoViewModel$b$a) arg2).c();
                    o6 = ((api.V1.BasePaywallFragment) arg1).getVm();
                    o7 = ((api.V1.BasePaywallFragment) arg1).u();
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    o9 = api.V1.BasePaywallFragment$g.$allocate();
                    ((api.V1.BasePaywallFragment$g) o9).$init(arg1);
                    o10 = api.V1.BasePaywallFragment$h.$allocate();
                    ((api.V1.BasePaywallFragment$h) o10).$init(arg1);
                    o1 = arg1;
                    o8 = arg3;
                    api.w2.RelatedToLicenseExtensions.a(o1, o2, o3, o4, o5, o6, o7, o8, o9, o10);
                    return;
            }
        }
    }

    /** I(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
                    arg3 = "$config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
                    arg3 = ((api.V1.BasePaywallFragment) arg1).getVm();
                    o0 = api.z.EventName.GetTrialClick;
                    o1 = ((api.V1.BasePaywallFragment) arg1).u();
                    ((api.M5.TelemetryViewModel) arg3).a(o0, o1);
                    arg3 = ((api.V1.BasePaywallFragment) arg1).getVm();
                    ((api.I2.PromoViewModel) arg3).u();
                    o0 = api.g5.Navigation.a;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o2 = ((api.I2.PromoViewModel$b$a) arg2).b();
                    i5 = 12;
                    i6 = 0;
                    o6 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** K(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg5 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, arg5);
                    arg5 = "$config";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg5);
                    arg5 = "$positiveButton";
                    api.kotlin.jvm.internal.Intrinsics.g(arg4, arg5);
                    arg5 = ((api.V1.BasePaywallFragment) arg1).getVm();
                    o0 = api.z.EventName.PurchaseClick;
                    o1 = ((api.V1.BasePaywallFragment) arg1).u();
                    ((api.M5.TelemetryViewModel) arg5).a(o0, o1);
                    arg5 = ((api.V1.BasePaywallFragment) arg1).getVm();
                    ((api.I2.PromoViewModel) arg5).u();
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.PromoViewModel$b$a) arg3).d();
                case 2:
                    o2 = arg2;
                    o0 = api.g5.Navigation.a;
                    o1 = ((api.androidx.fragment.app.Fragment) arg1).getActivity();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o3 = arg4;
                    api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** O(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object O(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "insets";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = api.androidx.core.view.WindowInsetsCompat$Type.navigationBars();
        o0 = ((api.androidx.core.view.WindowInsetsCompat) arg2).getInsets(i0);
        o1 = "getInsets(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        i0 = ((api.androidx.core.graphics.Insets) o0).bottom;
        i1 = ((api.android.view.View) arg1).getPaddingLeft();
        i2 = ((api.android.view.View) arg1).getPaddingTop();
        i3 = ((api.android.view.View) arg1).getPaddingRight();
        ((api.android.view.View) arg1).setPadding(i1, i2, i3, i0);
        return arg2;
    }

    /** g(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object g(Object arg1, Object arg2) throws Throwable {
        arg1 = api.V1.BasePaywallFragment.O(arg1, arg2);
        return arg1;
    }

    /** h(LV1/e;Ljava/lang/String;LI2/T$b$a;Landroid/widget/Button;Landroid/view/View;)V */
    public static void h(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        api.V1.BasePaywallFragment.K(arg1, arg2, arg3, arg4, arg5);
        return;
    }

    /** j(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.V1.BasePaywallFragment.F(arg1, arg2, arg3);
        return;
    }

    /** k(LV1/e;LI2/T$b$a;Landroid/view/View;)V */
    public static void k(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.V1.BasePaywallFragment.I(arg1, arg2, arg3);
        return;
    }

    /** l(LV1/e;)LV1/e$a; */
    public static Object l(Object arg1) throws Throwable {
        arg1 = ((api.V1.BasePaywallFragment) arg1).currentPremiumState;
        return arg1;
    }

    /** m(LV1/e;Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V1.BasePaywallFragment) arg1).v(arg2);
        return arg1;
    }

    /** n(LV1/e;Lw2/c;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.V1.BasePaywallFragment) arg1).z(arg2);
        return;
    }

    /** o(LV1/e;)V */
    public static void o(Object arg1) throws Throwable {
        ((api.V1.BasePaywallFragment) arg1).C();
        return;
    }

    /** p(LV1/e;LI2/T$b$a;)V */
    public static void p(Object arg1, Object arg2) throws Throwable {
        ((api.V1.BasePaywallFragment) arg1).currentConfiguration = arg2;
        return;
    }

    /** q(LV1/e;LV1/e$a;)V */
    public static void q(Object arg1, Object arg2) throws Throwable {
        ((api.V1.BasePaywallFragment) arg1).currentPremiumState = arg2;
        return;
    }

    /** r(LV1/e;LI2/T$c;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        ((api.V1.BasePaywallFragment) arg1).currentPromotionConfiguration = arg2;
        return;
    }

    /** s(LV1/e;LI2/T$d;)LV1/e$a; */
    public static Object s(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.V1.BasePaywallFragment) arg1).P(arg2);
        return arg1;
    }

    /** t()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V1.BasePaywallFragment) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** A(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V */
    public static void A(Object self, Object positiveButton, Object neutralButton, Object alreadyPurchasedButton, Object preloader) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "positiveButton";
                    api.kotlin.jvm.internal.Intrinsics.g(positiveButton, o0);
                    positiveButton = "neutralButton";
                    api.kotlin.jvm.internal.Intrinsics.g(neutralButton, positiveButton);
                    positiveButton = "alreadyPurchasedButton";
                    api.kotlin.jvm.internal.Intrinsics.g(alreadyPurchasedButton, positiveButton);
                    positiveButton = "preloader";
                    api.kotlin.jvm.internal.Intrinsics.g(preloader, positiveButton);
                    positiveButton = ((api.androidx.fragment.app.Fragment) self).getActivity();
                    if (positiveButton == null) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) positiveButton).finish();
                case 2:
                    return;
            }
        }
    }

    /** B(LI2/T$c;)V */
    public static void B(Object self, Object promotion) throws Throwable {
        return;
    }

    /** C()V */
    public static void C(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V1.BasePaywallFragment) self).currentPremiumState;
                    o1 = api.V1.BasePaywallFragment$a.Undefined;
                    if (o0 == o1) { block = 6; continue; }
                case 1:
                    o1 = api.V1.BasePaywallFragment$a.Premium;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o0 = ((api.V1.BasePaywallFragment) self).positiveButton;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = ((api.V1.BasePaywallFragment) self).w();
                    ((api.V1.BasePaywallFragment) self).J(o0, i1);
                case 6:
                    return;
            }
        }
    }

    /** D(LV1/e$a;)Le7/E; */
    public static Object D(Object self, Object premiumState) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "premiumState";
                    api.kotlin.jvm.internal.Intrinsics.g(premiumState, o0);
                    o0 = ((api.V1.BasePaywallFragment) self).stateBox;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.J5.StateBox) o0).a(premiumState);
                    premiumState = api.e7.Unit.a;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    premiumState = null;
                case 3:
                    return premiumState;
            }
        }
    }

    /** E(Landroid/widget/Button;)V */
    public static void E(Object self, Object alreadyPurchasedButton) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "alreadyPurchasedButton";
                    api.kotlin.jvm.internal.Intrinsics.g(alreadyPurchasedButton, o0);
                    o0 = ((api.V1.BasePaywallFragment) self).currentConfiguration;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.W4.VisibilityExtensions.c(alreadyPurchasedButton);
                    o1 = api.V1.b.$allocate();
                    ((api.V1.b) o1).$init(self, o0);
                    ((api.android.view.View) alreadyPurchasedButton).setOnClickListener(o1);
                    return;
            }
        }
    }

    /** G(Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/Button;Landroid/view/View;)V */
    public static void G(Object self, Object positiveButton, Object neutralButton, Object alreadyPurchasedButton, Object preloader) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = "positiveButton";
        api.kotlin.jvm.internal.Intrinsics.g(positiveButton, o0);
        o0 = "neutralButton";
        api.kotlin.jvm.internal.Intrinsics.g(neutralButton, o0);
        o0 = "alreadyPurchasedButton";
        api.kotlin.jvm.internal.Intrinsics.g(alreadyPurchasedButton, o0);
        o0 = "preloader";
        api.kotlin.jvm.internal.Intrinsics.g(preloader, o0);
        ((api.V1.BasePaywallFragment) self).positiveButton = positiveButton;
        o0 = api.J5.StateBoxBuilder.$allocate();
        o1 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o1).$init();
        ((api.J5.StateBoxBuilder) o0).$init(o1);
        o1 = api.V1.BasePaywallFragment$a.Undefined;
        o2 = api.V1.BasePaywallFragment$i.$allocate();
        ((api.V1.BasePaywallFragment$i) o2).$init(positiveButton, neutralButton, alreadyPurchasedButton, preloader);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o1, o2);
        o2 = api.V1.BasePaywallFragment$a.FreeTrialAvailable;
        o9 = api.V1.BasePaywallFragment$j.$allocate();
        o3 = o9;
        o4 = preloader;
        o5 = positiveButton;
        o6 = neutralButton;
        o7 = alreadyPurchasedButton;
        o8 = self;
        ((api.V1.BasePaywallFragment$j) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o9);
        o2 = api.V1.BasePaywallFragment$a.FreeTrialUnavailable;
        o9 = api.V1.BasePaywallFragment$k.$allocate();
        o3 = o9;
        ((api.V1.BasePaywallFragment$k) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o9);
        o2 = api.V1.BasePaywallFragment$a.Trial;
        o9 = api.V1.BasePaywallFragment$l.$allocate();
        o3 = o9;
        ((api.V1.BasePaywallFragment$l) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o9);
        o2 = api.V1.BasePaywallFragment$a.ExpiredLicenseOrSubscription;
        o9 = api.V1.BasePaywallFragment$m.$allocate();
        o3 = o9;
        ((api.V1.BasePaywallFragment$m) o3).$init(o4, o5, o6, o7, o8);
        o0 = ((api.J5.StateBoxBuilder) o0).a(o2, o9);
        o2 = api.V1.BasePaywallFragment$a.Premium;
        o9 = api.V1.BasePaywallFragment$n.$allocate();
        o3 = o9;
        o4 = self;
        o8 = preloader;
        ((api.V1.BasePaywallFragment$n) o3).$init(o4, o5, o6, o7, o8);
        positiveButton = ((api.J5.StateBoxBuilder) o0).a(o2, o9);
        positiveButton = ((api.J5.StateBoxBuilder) positiveButton).b();
        ((api.J5.StateBox) positiveButton).a(o1);
        ((api.V1.BasePaywallFragment) self).stateBox = positiveButton;
        return;
    }

    /** H(Landroid/widget/Button;Ljava/lang/CharSequence;)V */
    public static void H(Object self, Object neutralButton, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "neutralButton";
                    api.kotlin.jvm.internal.Intrinsics.g(neutralButton, o0);
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.g(text, o0);
                    o0 = ((api.V1.BasePaywallFragment) self).currentConfiguration;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    api.W4.VisibilityExtensions.c(neutralButton);
                    ((api.android.widget.TextView) neutralButton).setText(text);
                    text = api.V1.c.$allocate();
                    ((api.V1.c) text).$init(self, o0);
                    ((api.android.view.View) neutralButton).setOnClickListener(text);
                    return;
            }
        }
    }

    /** J(Landroid/widget/Button;I)V */
    public static void J(Object self, Object positiveButton, int textResId) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "positiveButton";
                    api.kotlin.jvm.internal.Intrinsics.g(positiveButton, o0);
                    o0 = ((api.V1.BasePaywallFragment) self).currentConfiguration;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.V1.BasePaywallFragment) self).currentPromotionConfiguration;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.I2.PromoViewModel$c) o1).d();
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    o3 = ((api.R0.PromotionCampaign) o1).a();
                    block = 8; continue;
                case 7:
                    o3 = o2;
                case 8:
                    if (o1 == null) { block = 10; continue; }
                case 9:
                    o2 = ((api.R0.PromotionCampaign) o1).b();
                case 10:
                    api.W4.VisibilityExtensions.c(positiveButton);
                    if (o3 == null) { block = 13; continue; }
                case 11:
                    if (o2 == null) { block = 13; continue; }
                case 12:
                    ((api.android.widget.TextView) positiveButton).setText(o3);
                    block = 14; continue;
                case 13:
                    ((api.android.widget.TextView) positiveButton).setText(textResId);
                case 14:
                    oA2 = api.V1.a.$allocate();
                    ((api.V1.a) oA2).$init(self, o2, o0, positiveButton);
                    ((api.android.view.View) positiveButton).setOnClickListener(oA2);
                    return;
            }
        }
    }

    /** N(Landroid/view/View;)V */
    public static void N(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = api.e.f.I1;
        o0 = ((api.android.view.View) view).findViewById(i0);
        o1 = api.V1.d.$allocate();
        ((api.V1.d) o1).$init();
        api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(o0, o1);
        ((api.V1.BasePaywallFragment) self).M(view);
        return;
    }

    /** P(LI2/T$d;)LV1/e$a; */
    public static Object P(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.V1.BasePaywallFragment$b.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 10; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 == i0) { block = 9; continue; }
                case 2:
                    i0 = 3;
                    if (iA1 == i0) { block = 8; continue; }
                case 3:
                    i0 = 4;
                    if (iA1 == i0) { block = 7; continue; }
                case 4:
                    i0 = 5;
                    if (iA1 != i0) { block = 6; continue; }
                case 5:
                    arg1 = api.V1.BasePaywallFragment$a.ExpiredLicenseOrSubscription;
                    block = 11; continue;
                case 6:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 7:
                    arg1 = api.V1.BasePaywallFragment$a.Premium;
                    block = 11; continue;
                case 8:
                    arg1 = api.V1.BasePaywallFragment$a.Trial;
                    block = 11; continue;
                case 9:
                    arg1 = api.V1.BasePaywallFragment$a.FreeTrialAvailable;
                    block = 11; continue;
                case 10:
                    arg1 = api.V1.BasePaywallFragment$a.FreeTrialUnavailable;
                case 11:
                    return arg1;
            }
        }
    }

    /** onDestroyView()V */
    public static void onDestroyView(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i3 = 0, i4 = 0;
        i0 = 0;
        o0 = null;
        ((api.V1.BasePaywallFragment) self).stateBox = o0;
        ((api.V1.BasePaywallFragment) self).positiveButton = o0;
        o1 = ((api.V1.BasePaywallFragment) self).getBus();
        o2 = ((api.V1.BasePaywallFragment) self).subscriptions;
        i3 = 0;
        o3 = null;
        i4 = 2;
        api.m3.Bus$a.c(o1, o2, i3, i4, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onDestroyView();
        return;
    }

    /** onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V */
    public static void onViewCreated(Object self, Object view, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        ((api.androidx.fragment.app.Fragment) self).$parent$onViewCreated(view, savedInstanceState);
        ((api.V1.BasePaywallFragment) self).N(view);
        ((api.V1.BasePaywallFragment) self).L(view);
        ((api.V1.BasePaywallFragment) self).y();
        view = ((api.V1.BasePaywallFragment) self).getVm();
        view = ((api.I2.PromoViewModel) view).getPromotionConfigurationLiveData();
        savedInstanceState = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o0 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(savedInstanceState, o0);
        o0 = api.V1.BasePaywallFragment$d.$allocate();
        ((api.V1.BasePaywallFragment$d) o0).$init(self);
        o1 = api.V1.BasePaywallFragment$f.$allocate();
        ((api.V1.BasePaywallFragment$f) o1).$init(o0);
        ((api.g5.RealTimeLiveData) view).observe(savedInstanceState, o1);
        view = ((api.V1.BasePaywallFragment) self).getVm();
        ((api.I2.PromoViewModel) view).t();
        view = ((api.V1.BasePaywallFragment) self).subscriptions;
        o0 = ((api.V1.BasePaywallFragment) self).getBus();
        o5 = api.V1.BasePaywallFragment$e.$allocate();
        ((api.V1.BasePaywallFragment$e) o5).$init(self);
        savedInstanceState = api.w2.LicenseNavigationEvents$c.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(savedInstanceState);
        i2 = 0;
        o2 = null;
        i3 = 1;
        i4 = 1;
        savedInstanceState = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
        ((api.java.util.ArrayList) view).add(savedInstanceState);
        return;
    }

    /** u()Lz/e; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.z.EventRefererPage.SellingScreen;
        return o0;
    }

    /** v(Landroid/content/Context;)Ljava/lang/CharSequence; */
    public static Object v(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.V1.BasePaywallFragment) self).currentConfiguration;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.PromoViewModel$b$a) o0).f();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    i2 = (o0 instanceof api.N0.PlusState$k ? 1 : 0);
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.N0.PlusState$k.class);
                    block = 6; continue;
                case 5:
                    o0 = o1;
                case 6:
                    if (o0 == null) { block = 13; continue; }
                case 7:
                    o0 = ((api.N0.PlusState$k) o0).a();
                    if (o0 == null) { block = 13; continue; }
                case 8:
                    o0 = ((api.L0.ExtTrialInfo) o0).b();
                    if (o0 == null) { block = 13; continue; }
                case 9:
                    i2 = ((api.java.lang.Number) o0).intValue();
                    if (i2 <= 0) { block = 11; continue; }
                case 10:
                    o1 = o0;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    i0 = ((api.java.lang.Integer) o1).intValue();
                    block = 14; continue;
                case 13:
                    i0 = 0;
                    o0 = null;
                case 14:
                    i1 = api.e.j.i;
                    i2 = api.e.l.ft;
                    o3 = api.java.lang.Integer.valueOf(i0);
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    context = api.y3.StringExtensions.c(context, i1, i0, i2, o3);
                    return context;
            }
        }
    }

    /** x()LI2/T; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V1.BasePaywallFragment) self).e;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.PromoViewModel.class);
        return o0;
    }

    /** y()V */
    public static void y(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.V1.BasePaywallFragment) self).getVm();
        o0 = ((api.I2.PromoViewModel) o0).getConfigurationLiveData();
        o1 = ((api.androidx.fragment.app.Fragment) self).getViewLifecycleOwner();
        o2 = "getViewLifecycleOwner(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        o2 = api.V1.BasePaywallFragment$c.$allocate();
        ((api.V1.BasePaywallFragment$c) o2).$init(self);
        o3 = api.V1.BasePaywallFragment$f.$allocate();
        ((api.V1.BasePaywallFragment$f) o3).$init(o2);
        ((api.g5.RealTimeLiveData) o0).observe(o1, o3);
        return;
    }

    /** z(Lw2/c;)V */
    public static void z(Object self, Object event) throws Throwable {
        Object o0 = null;
        o0 = ((api.V1.BasePaywallFragment) self).getBus();
        event = ((api.java.lang.Object) event).$getClass();
        event = api.kotlin.jvm.internal.Reflection.b(event);
        ((api.m3.Bus$e) o0).d(event);
        event = ((api.V1.BasePaywallFragment) self).getVm();
        ((api.I2.PromoViewModel) event).u();
        return;
    }
}
