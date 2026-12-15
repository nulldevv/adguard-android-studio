package lowered.com.adguard.android.ui.activity;

/** LicenseOrTrialExpiredActivity.kt (com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) */
public final class LicenseOrTrialExpiredActivity {
    /** Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$a; */
    public static Object v;
    /** Le7/g; */
    public Object bus;
    /** Le7/g; */
    public Object localization;
    /** Le7/g; */
    public Object s;
    /** Lx2/b; */
    public Object promotionBanner;
    public boolean shouldConfigureEdgeToEdge;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.v = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.T4.SymbioticActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$k.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$k) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).bus = o0;
        o0 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$l.$allocate();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$l) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).localization = o0;
        o0 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$m.$allocate();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$m) o0).$init(o1);
        o2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o3 = api.I2.LicenseOrTrialExpiredViewModel.class;
        o3 = api.kotlin.jvm.internal.Reflection.b(o3);
        o4 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$n.$allocate();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$n) o4).$init(self);
        o5 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$o.$allocate();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$o) o5).$init(o1, self);
        ((api.androidx.lifecycle.ViewModelLazy) o2).$init(o3, o4, o0, o5);
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).s = o2;
        return;
    }

    /** B()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** I(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Landroid/widget/Button;LI2/M$a$a;Landroid/view/View;)V */
    public static void I(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.a0(arg1, arg2, arg3, arg4);
        return;
    }

    /** J(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Landroid/view/View;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.N(arg1, arg2);
        return;
    }

    /** K(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;LI2/M$a$a;Landroid/view/View;)V */
    public static void K(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.Z(arg1, arg2, arg3);
        return;
    }

    /** L(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object L(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity.M(arg1, arg2);
        return arg1;
    }

    /** M(Landroid/view/View;Landroidx/core/view/WindowInsetsCompat;)Landroidx/core/view/WindowInsetsCompat; */
    public static Object M(Object arg1, Object arg2) throws Throwable {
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

    /** N(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Landroid/view/View;)V */
    public static void N(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).getVm();
        o0 = api.z.EventName.CloseTrialExpiredScreen;
        o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).T();
        ((api.M5.TelemetryViewModel) arg2).a(o0, o1);
        arg1 = ((api.androidx.activity.ComponentActivity) arg1).getOnBackPressedDispatcher();
        ((api.androidx.activity.OnBackPressedDispatcher) arg1).onBackPressed();
        return;
    }

    /** O(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Landroid/widget/Button;LI2/M$b;)V */
    public static void O(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).S(arg2, arg3);
        return;
    }

    /** P(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;)LI2/M; */
    public static Object P(Object arg1) throws Throwable {
        arg1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).getVm();
        return arg1;
    }

    /** Q(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;LI2/M$b;)V */
    public static void Q(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).X(arg2);
        return;
    }

    /** R(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;LI2/M$a$a;Landroid/widget/Button;Landroid/widget/Button;)V */
    public static void R(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).Y(arg2, arg3, arg4);
        return;
    }

    /** V()LF5/f; */
    public static Object getLocalization(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).localization;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.F5.Localization.class);
        return o0;
    }

    /** Z(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;LI2/M$a$a;Landroid/view/View;)V */
    public static void Z(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        o0 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "$configuration";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).getVm();
        o1 = api.z.EventName.AlreadyPurchasedClick;
        o2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).T();
        ((api.M5.TelemetryViewModel) o0).a(o1, o2);
        o5 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) arg2).d();
        o7 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) arg2).a();
        o6 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) arg2).b();
        o8 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).getVm();
        o9 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).T();
        api.kotlin.jvm.internal.Intrinsics.d(arg3);
        o11 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$i.$allocate();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$i) o11).$init(arg1);
        o12 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$j.$allocate();
        ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$j) o12).$init(arg1);
        o3 = arg1;
        o4 = arg1;
        o10 = arg3;
        api.w2.RelatedToLicenseExtensions.a(o3, o4, o5, o6, o7, o8, o9, o10, o11, o12);
        return;
    }

    /** a0(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Landroid/widget/Button;LI2/M$a$a;Landroid/view/View;)V */
    public static void a0(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i4 = 0, i5 = 0, i6 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "$positiveButton";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = "$configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).getVm();
                    o1 = api.z.EventName.PurchaseClick;
                    o2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).T();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    arg1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) arg1).getVm();
                    ((api.I2.LicenseOrTrialExpiredViewModel) arg1).t();
                    arg1 = ((api.android.view.View) arg2).getTag();
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) arg3).c();
                case 5:
                    o2 = arg1;
                    o0 = api.g5.Navigation.a;
                    o1 = ((api.android.view.View) arg4).getContext();
                    arg1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, arg1);
                    i5 = 8;
                    i6 = 0;
                    o6 = null;
                    i4 = 0;
                    o4 = null;
                    o3 = arg2;
                    api.g5.Navigation.F(o0, o1, o2, o3, i4, i5, o6);
                    return;
            }
        }
    }

    /** D()Z */
    public static int getShouldConfigureEdgeToEdge(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).shouldConfigureEdgeToEdge;
        return i0;
    }

    /** S(Landroid/widget/Button;LI2/M$b;)V */
    public static void S(Object self, Object positiveButton, Object promotion) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (promotion == null) { block = 9; continue; }
                case 1:
                    promotion = ((api.I2.LicenseOrTrialExpiredViewModel$b) promotion).d();
                    if (promotion == null) { block = 9; continue; }
                case 2:
                    o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).promotionBanner;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA2 = 0;
                    promotion = null;
                case 5:
                    if (promotion != null) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    o0 = ((api.R0.PromotionCampaign) promotion).a();
                    if (o0 == null) { block = 9; continue; }
                case 8:
                    ((api.android.widget.TextView) positiveButton).setText(o0);
                    promotion = ((api.R0.PromotionCampaign) promotion).b();
                    ((api.android.view.View) positiveButton).setTag(promotion);
                case 9:
                    return;
            }
        }
    }

    /** T()Lz/e; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).U();
        return o0;
    }

    /** U()Lz/e; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.app.Activity) self).getIntent();
                    o1 = "expired_type_key";
                    o0 = ((api.android.content.Intent) o0).getSerializableExtra(o1);
                    i1 = (o0 instanceof api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = -1;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    i0 = i1;
                    block = 6; continue;
                case 5:
                    o2 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$d.a;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                case 6:
                    if (i0 == i1) { block = 12; continue; }
                case 7:
                    i1 = 1;
                    if (i0 == i1) { block = 11; continue; }
                case 8:
                    i1 = 2;
                    if (i0 != i1) { block = 10; continue; }
                case 9:
                    o0 = api.z.EventRefererPage.TrialExpiredScreen;
                    block = 13; continue;
                case 10:
                    o0 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) o0).$init();
                    throw (Throwable) o0;
                case 11:
                    o0 = api.z.EventRefererPage.LicenseExpiredScreen;
                    block = 13; continue;
                case 12:
                    o0 = api.z.EventRefererPage.OtherActivityScreen;
                case 13:
                    return o0;
            }
        }
    }

    /** W()LI2/M; */
    public static Object getVm(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).s;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.I2.LicenseOrTrialExpiredViewModel.class);
        return o0;
    }

    /** X(LI2/M$b;)V */
    public static void X(Object self, Object promotion) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).promotionBanner;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    if (promotion == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.I2.LicenseOrTrialExpiredViewModel$b) promotion).d();
                    if (o2 == null) { block = 5; continue; }
                case 3:
                    iA1 = ((api.I2.LicenseOrTrialExpiredViewModel$b) promotion).c();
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

    /** Y(LI2/M$a$a;Landroid/widget/Button;Landroid/widget/Button;)V */
    public static void Y(Object self, Object configuration, Object positiveButton, Object alreadyPurchasedButton) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i5 = 0, i6 = 0, i11 = 0, i12 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l18 = 0L, l19 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o8 = configuration;
                    o9 = positiveButton;
                    o10 = alreadyPurchasedButton;
                    i11 = 1;
                    i12 = 0;
                    o12 = null;
                    i0 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) configuration).e();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).finish();
                    i0 = 0x10a0001;
                    ((api.android.app.Activity) o7).overridePendingTransition(i12, i0);
                    return;
                case 2:
                    i0 = api.e.f.H2;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) o7).findViewById(i0);
                    o1 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o13 = o0;
                    o13 = bridge.Runtime.cast(o13, api.com.google.android.material.card.MaterialCardView.class);
                    i0 = api.e.f.O0;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) o7).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o14 = o0;
                    o14 = bridge.Runtime.cast(o14, api.com.google.android.material.card.MaterialCardView.class);
                    i0 = api.e.f.x7;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) o7).findViewById(i0);
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o15 = o0;
                    o15 = bridge.Runtime.cast(o15, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    o16 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c.$allocate();
                    i3 = api.e.l.cc;
                    o17 = api.z5.InformationQuantityConverter.$allocate();
                    ((api.z5.InformationQuantityConverter) o17).$init();
                    l18 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) configuration).f();
                    i21 = 2;
                    i22 = 0;
                    o22 = null;
                    i20 = 0;
                    o20 = null;
                    o0 = api.y5.DataConverter.b(o17, l18, i20, i21, o22);
                    o4 = api.g.TupleDoubleDataUnitExtensions.d(o0, o7);
                    i5 = api.e.b.I;
                    i6 = api.e.e.A2;
                    o0 = o16;
                    o1 = self;
                    o2 = o13;
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) o0).$init(o1, o2, i3, o4, i5, i6);
                    o17 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c.$allocate();
                    i3 = api.e.l.dc;
                    o0 = api.Z2.DataConverters.a;
                    o1 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getLocalization();
                    o2 = api.Z2.DataConverters$a.SinceMillions;
                    o18 = ((api.Z2.DataConverters) o0).a(o1, o2);
                    l19 = ((api.I2.LicenseOrTrialExpiredViewModel$a$a) configuration).g();
                    i22 = 2;
                    i23 = 0;
                    o23 = null;
                    i21 = 0;
                    o21 = null;
                    o0 = api.y5.DataConverter.b(o18, l19, i21, i22, o23);
                    o4 = api.g.TupleDoubleDataUnitExtensions.b(o0, o7);
                    i5 = api.e.b.G;
                    i6 = api.e.e.X2;
                    o0 = o17;
                    o1 = self;
                    o2 = o14;
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) o0).$init(o1, o2, i3, o4, i5, i6);
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) o16).a();
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c) o17).a();
                    o0 = api.N1.i.$allocate();
                    ((api.N1.i) o0).$init(o7, o8);
                    ((api.android.view.View) o10).setOnClickListener(o0);
                    o0 = api.N1.j.$allocate();
                    ((api.N1.j) o0).$init(o7, o9, o8);
                    ((api.android.view.View) o9).setOnClickListener(o0);
                    o16 = api.h5.Animation.a;
                    o0 = new api.android.view.View[i11];
                    ((Object[]) o0)[i12] = o15;
                    i1 = 4;
                    o1 = new api.android.view.View[i1];
                    ((Object[]) o1)[i12] = o13;
                    ((Object[]) o1)[i11] = o14;
                    i2 = 2;
                    ((Object[]) o1)[i2] = o9;
                    i2 = 3;
                    ((Object[]) o1)[i2] = o10;
                    i22 = 26;
                    i18 = 0;
                    o18 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    o17 = o0;
                    o19 = o1;
                    api.h5.Animation.r(o16, o17, i18, o19, i20, o21, i22, o23);
                    return;
            }
        }
    }

    /** b(Landroidx/lifecycle/LifecycleOwner;Lm3/e;LJ3/k;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.d(self, arg1, arg2, arg3);
        return;
    }

    /** c()LJ3/k; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).T();
        return o0;
    }

    /** finish()V */
    public static void finish(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        ((api.android.app.Activity) self).$parent$finish();
        i0 = 0;
        o0 = null;
        i1 = 0x10a0001;
        ((api.android.app.Activity) self).overridePendingTransition(i0, i1);
        return;
    }

    /** i(LM5/a;LJ3/k;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.b(self, arg1, arg2);
        return;
    }

    /** onStart()V */
    public static void onStart(Object self) throws Throwable {
        Object o0 = null;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onStart();
        o0 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getVm();
        ((api.I2.LicenseOrTrialExpiredViewModel) o0).r();
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    api.g.ActivityExtensions.a(self);
                    iA1 = api.e.g.c;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    o0 = "expired_type_key";
                    savedInstanceState = ((api.android.content.Intent) savedInstanceState).getSerializableExtra(o0);
                    i0 = (savedInstanceState instanceof api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b.class);
                    block = 3; continue;
                case 2:
                    savedInstanceState = o1;
                case 3:
                    if (savedInstanceState != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o4 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getBus();
                    i6 = 2;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o2 = self;
                    o3 = self;
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.e(o2, o3, o4, o5, i6, o7);
                    o0 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$d.a;
                    i2 = ((api.java.lang.Enum) savedInstanceState).ordinal();
                    i2 = ((int[]) o0)[i2];
                    i3 = 2;
                    i4 = 1;
                    if (i2 == i3) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getVm();
                    api.com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant$DefaultImpls.c(self, o2, o1, i4, o1);
                    o2 = api.x2.PromotionBanner.$allocate();
                    i5 = api.e.f.z7;
                    o5 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i5);
                    o6 = "findViewById(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o6);
                    o6 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$e.$allocate();
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$e) o6).$init(self);
                    ((api.x2.PromotionBanner) o2).$init(o5, o6);
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).promotionBanner = o2;
                    o2 = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getVm();
                    ((api.I2.LicenseOrTrialExpiredViewModel) o2).s();
                case 8:
                    iA1 = ((api.java.lang.Enum) savedInstanceState).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    if (iA1 == i4) { block = 12; continue; }
                case 9:
                    if (iA1 != i3) { block = 11; continue; }
                case 10:
                    iA1 = api.e.l.yD;
                    block = 13; continue;
                case 11:
                    savedInstanceState = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) savedInstanceState).$init();
                    throw (Throwable) savedInstanceState;
                case 12:
                    iA1 = api.e.l.Kf;
                case 13:
                    i0 = api.e.f.t7;
                    o0 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.Button.class);
                    i2 = api.e.f.R0;
                    o2 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.Button.class);
                    i3 = api.e.f.z9;
                    o3 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    i5 = api.e.b.E;
                    i5 = api.y3.ColorExtensions.a(self, i5);
                    i6 = 0;
                    o6 = null;
                    o5 = api.y3.ColorExtensions.c(i5, i6);
                    o5 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    o1 = api.java.util.Arrays.copyOf(o5, i4);
                    savedInstanceState = ((api.android.content.Context) self).getString(iA1, o1);
                    i1 = 63;
                    o1 = api.androidx.core.text.HtmlCompat.fromHtml(savedInstanceState, i1);
                case 16:
                    ((api.android.widget.TextView) o3).setText(o1);
                    iA1 = 0x1020002;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    o1 = api.N1.g.$allocate();
                    ((api.N1.g) o1).$init();
                    api.androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener(savedInstanceState, o1);
                    iA1 = api.e.f.i2;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.widget.ImageView.class);
                    o1 = api.N1.h.$allocate();
                    ((api.N1.h) o1).$init(self);
                    ((api.android.view.View) savedInstanceState).setOnClickListener(o1);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getVm();
                    savedInstanceState = ((api.I2.LicenseOrTrialExpiredViewModel) savedInstanceState).n();
                    o1 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$f) o1).$init(self, o0, o2);
                    o2 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$h.$allocate();
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$h) o2).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(self, o2);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getVm();
                    savedInstanceState = ((api.I2.LicenseOrTrialExpiredViewModel) savedInstanceState).o();
                    o1 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$g.$allocate();
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$g) o1).$init(self, o0);
                    o0 = api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$h.$allocate();
                    ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$h) o0).$init(o1);
                    ((api.g5.RealTimeLiveData) savedInstanceState).observe(self, o0);
                    savedInstanceState = ((api.com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity) self).getVm();
                    ((api.I2.LicenseOrTrialExpiredViewModel) savedInstanceState).p();
                    return;
            }
        }
    }
}
