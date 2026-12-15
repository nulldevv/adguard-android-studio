package lowered.w2;

/** RelatedToLicenseExtensions.kt (w2.i$a$b$b$a$a) */
public final class RelatedToLicenseExtensions$a$b$b$a$a {
    /** Lkotlin/jvm/internal/G; */
    public Object e;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton; */
    public Object i;
    /** LN0/f; */
    public Object j;
    /** Landroid/app/Activity; */
    public Object k;
    /** Ly4/p; */
    public Object l;
    public String m;
    /** Lz/e; */
    public Object n;

    /** <init>(Lkotlin/jvm/internal/G;Lcom/adguard/mobile/multikit/common/ui/view/ConstructButton;LN0/f;Landroid/app/Activity;Ly4/p;Ljava/lang/String;Lz/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        int iA1 = 0;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e = arg1;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).i = arg2;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).j = arg3;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k = arg4;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).l = arg5;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).m = arg6;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).n = arg7;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).invoke();
        o0 = api.e7.Unit.a;
        return o0;
    }

    /** invoke()V */
    public static void invoke$2(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).setEnabled(i1);
                case 3:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).i;
                    o2 = "$button";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o2);
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 2;
                    api.p5.EndImage$a.b(o0, o2, i3, i4, o2);
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).j;
                    i5 = (o0 instanceof api.N0.LicenseActivationState$e ? 1 : 0);
                    if (i5 == 0) { block = 5; continue; }
                case 4:
                    o6 = api.g5.Navigation.a;
                    o7 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k;
                    o9 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o9).$init();
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).j;
                    o1 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).n;
                    o0 = bridge.Runtime.cast(o0, api.N0.LicenseActivationState$e.class);
                    o0 = ((api.N0.LicenseActivationState$e) o0).a();
                    o2 = "LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY";
                    ((api.android.os.Bundle) o9).putSerializable(o2, o0);
                    api.x3.BundleExtensions.i(o9, o1);
                    o0 = api.e7.Unit.a;
                    i13 = 56;
                    i14 = 0;
                    o14 = null;
                    o8 = api.com.adguard.android.ui.activity.LicenseOrTrialSuccessActivationActivity.class;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    api.g5.Navigation.x(o6, o7, o8, o9, o10, o11, i12, i13, o14);
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).l;
                    ((api.y4.DialogInterface) o0).dismiss();
                    block = 47; continue;
                case 5:
                    i5 = (o0 instanceof api.N0.LicenseActivationState$a ? 1 : 0);
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 47; continue; }
                case 7:
                    i2 = api.e.l.h;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).y(i2, i1);
                    block = 47; continue;
                case 8:
                    i5 = (o0 instanceof api.N0.LicenseActivationState$b ? 1 : 0);
                    if (i5 == 0) { block = 11; continue; }
                case 9:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 47; continue; }
                case 10:
                    i2 = api.e.l.i;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).y(i2, i1);
                    block = 47; continue;
                case 11:
                    i5 = (o0 instanceof api.N0.LicenseActivationState$d ? 1 : 0);
                    if (i5 == 0) { block = 14; continue; }
                case 12:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 47; continue; }
                case 13:
                    i2 = api.e.l.k;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o0).y(i2, i1);
                    block = 47; continue;
                case 14:
                    i5 = (o0 instanceof api.N0.LicenseActivationState$f ? 1 : 0);
                    o6 = "";
                    i7 = 63;
                    if (i5 == 0) { block = 29; continue; }
                case 15:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k;
                    i5 = api.e.b.G;
                    i0 = api.y3.ColorExtensions.a(o0, i5);
                    o0 = api.y3.ColorExtensions.c(i0, i3);
                    o3 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o3 = ((api.kotlin.jvm.internal.Ref$G) o3).e;
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    o5 = "support";
                    if (o3 == null) { block = 23; continue; }
                case 16:
                    o8 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k;
                    i9 = api.e.l.l;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o5};
                    if (i9 != 0) { block = 18; continue; }
                case 17:
                    block = 19; continue;
                case 18:
                    o0 = api.java.util.Arrays.copyOf(o0, i4);
                    o0 = ((api.android.content.Context) o8).getString(i9, o0);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i7);
                case 19:
                    if (o2 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o6 = o2;
                case 22:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o3).z(o6, i1);
                case 23:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o0 = ((api.kotlin.jvm.internal.Ref$G) o0).e;
                    o0 = bridge.Runtime.cast(o0, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o0 == null) { block = 26; continue; }
                case 24:
                    i2 = api.i3.f.a;
                    o0 = ((api.android.view.View) o0).findViewById(i2);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    if (o0 == null) { block = 26; continue; }
                case 25:
                    o2 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k;
                    o3 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).l;
                    o4 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o6 = api.w2.RelatedToLicenseExtensions$a$b$b$a$a$a.$allocate();
                    ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a$a) o6).$init(o2, o3);
                    o2 = api.e7.Tuples$t.a(o5, o6);
                    o2 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o2};
                    ((api.j5.CustomizableLinkMovementMethod) o4).$init(o0, o2);
                    ((api.android.widget.TextView) o0).setMovementMethod(o4);
                case 26:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).i;
                    if (o0 != null) { block = 28; continue; }
                case 27:
                    block = 47; continue;
                case 28:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructButton) o0).setEnabled(i1);
                    block = 47; continue;
                case 29:
                    i0 = (o0 instanceof api.N0.LicenseActivationState$c ? 1 : 0);
                    if (i0 == 0) { block = 47; continue; }
                case 30:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k;
                    i5 = api.e.b.G;
                    i0 = api.y3.ColorExtensions.a(o0, i5);
                    o0 = api.y3.ColorExtensions.c(i0, i3);
                    o5 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o5 = ((api.kotlin.jvm.internal.Ref$G) o5).e;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o5 == null) { block = 32; continue; }
                case 31:
                    i8 = api.i3.f.a;
                    o5 = ((api.android.view.View) o5).findViewById(i8);
                    o5 = bridge.Runtime.cast(o5, api.android.widget.TextView.class);
                    block = 33; continue;
                case 32:
                    o5 = o2;
                case 33:
                    if (o5 != null) { block = 35; continue; }
                case 34:
                    block = 36; continue;
                case 35:
                    o8 = api.android.text.method.LinkMovementMethod.getInstance();
                    ((api.android.widget.TextView) o5).setMovementMethod(o8);
                case 36:
                    o5 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).e;
                    o5 = ((api.kotlin.jvm.internal.Ref$G) o5).e;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT.class);
                    if (o5 == null) { block = 44; continue; }
                case 37:
                    o8 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).k;
                    i9 = api.e.l.j;
                    o10 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).m;
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o10};
                    if (i9 != 0) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    o0 = api.java.util.Arrays.copyOf(o0, i4);
                    o0 = ((api.android.content.Context) o8).getString(i9, o0);
                    o2 = api.androidx.core.text.HtmlCompat.fromHtml(o0, i7);
                case 40:
                    if (o2 != null) { block = 42; continue; }
                case 41:
                    block = 43; continue;
                case 42:
                    o6 = o2;
                case 43:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT) o5).z(o6, i1);
                case 44:
                    o0 = ((api.w2.RelatedToLicenseExtensions$a$b$b$a$a) self).i;
                    if (o0 != null) { block = 46; continue; }
                case 45:
                    block = 47; continue;
                case 46:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructButton) o0).setEnabled(i3);
                case 47:
                    return;
            }
        }
    }
}
