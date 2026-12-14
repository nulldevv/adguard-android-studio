package lowered.com.adguard.android.ui.activity.tv;

/** com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity */
public final class TvLicenseOrTrialExpiredActivity {
    /** Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$a; */
    public static Object s;
    /** Lm6/g; */
    public Object q;
    /** Lm6/g; */
    public Object r;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity.s = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0;
        ((api.Q3.d) self).$init();
        o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$h.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$h) o0).$init(o1);
        o2 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o3 = api.X1.b.class;
        o3 = api.kotlin.jvm.internal.G.b(o3);
        o4 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$i.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$i) o4).$init(self);
        o5 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$j.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$j) o5).$init(o1, self);
        ((api.androidx.lifecycle.ViewModelLazy) o2).$init(o3, o4, o0, o5);
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).q = o2;
        o0 = api.y2.d.a;
        o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$g.$allocate();
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$g) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).r = o0;
        return;
    }

    /** A(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity.D(arg1, arg2);
        return;
    }

    /** B(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V */
    public static void B(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity.C(arg1, arg2, arg3);
        return;
    }

    /** C(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V */
    public static void C(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$expiredType";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = "this$0";
                    api.kotlin.jvm.internal.p.f(arg2, o0);
                    o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$c.a;
                    iA0 = ((api.java.lang.Enum) arg1).ordinal();
                    iA0 = ((int[]) o0)[iA0];
                    i0 = 1;
                    o1 = "<get-lifecycle>(...)";
                    if (iA0 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA0 == i0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.androidx.activity.ComponentActivity) arg2).getLifecycle();
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    api.kotlin.jvm.internal.p.c(arg3);
                    api.G1.b.d(arg2, arg2, arg1, arg3);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.androidx.activity.ComponentActivity) arg2).getLifecycle();
                    api.kotlin.jvm.internal.p.e(arg1, o1);
                    api.kotlin.jvm.internal.p.c(arg3);
                    api.G1.b.e(arg2, arg2, arg1, arg3);
                case 5:
                    return;
            }
        }
    }

    /** D(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;Landroid/view/View;)V */
    public static void D(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        arg2 = "this$0";
        api.kotlin.jvm.internal.p.f(arg1, arg2);
        arg2 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) arg1).G();
        ((api.X1.b) arg2).i();
        o0 = api.c4.f.a;
        i7 = 60;
        i8 = 0;
        o8 = null;
        o2 = api.com.adguard.android.ui.activity.tv.TvAuthActivity.class;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        o1 = arg1;
        api.c4.f.i(o0, o1, o2, o3, o4, o5, i6, i7, o8);
        ((api.android.app.Activity) arg1).finish();
        return;
    }

    /** E(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;LX1/b$b;)V */
    public static void E(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) arg1).H(arg2);
        return;
    }

    /** F()LB4/f; */
    public static Object F(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).r;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.B4.f.class);
        return o0;
    }

    /** G()LX1/b; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).q;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.X1.b.class);
        return o0;
    }

    /** H(LX1/b$b;)V */
    public static void H(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o23 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i18 = 0, i20 = 0, i21 = 0, i22 = 0, i23 = 0;
        long l8 = 0L, l9 = 0L, l10 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i2 = 0;
                    o2 = null;
                    i3 = api.e.e.e1;
                    o3 = ((api.androidx.appcompat.app.AppCompatActivity) o0).findViewById(i3);
                    o4 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(o3, o4);
                    o3 = bridge.Runtime.cast(o3, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
                    i4 = api.e.e.z1;
                    o4 = ((api.androidx.appcompat.app.AppCompatActivity) o0).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.android.widget.TextView.class);
                    if (o4 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o5 = api.e2.a.a;
                    o6 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).F();
                    o7 = api.e2.a$a.SinceMillions;
                    o8 = ((api.e2.a) o5).a(o6, o7);
                    l9 = ((api.X1.b$b) arg1).a();
                    i12 = 2;
                    i13 = 0;
                    o13 = null;
                    i11 = 0;
                    o11 = null;
                    o6 = api.u4.b.b(o8, l9, i11, i12, o13);
                    o6 = api.g.i.b(o6, o0);
                    o8 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).F();
                    o9 = ((api.e2.a) o5).a(o8, o7);
                    l10 = ((api.X1.b$b) arg1).b();
                    i13 = 2;
                    i14 = 0;
                    o14 = null;
                    i12 = 0;
                    o12 = null;
                    o5 = api.u4.b.b(o9, l10, i12, i13, o14);
                    o5 = api.g.i.b(o5, o0);
                    o7 = api.v4.a.$allocate();
                    ((api.v4.a) o7).$init();
                    l8 = ((api.X1.b$b) arg1).c();
                    i11 = 2;
                    i12 = 0;
                    o12 = null;
                    i10 = 0;
                    o10 = null;
                    o7 = api.u4.b.b(o7, l8, i10, i11, o12);
                    o7 = api.g.i.d(o7, o0);
                    i8 = api.e.j.B3;
                    o8 = ((api.android.content.Context) o0).getString(i8);
                    o9 = "getString(...)";
                    api.kotlin.jvm.internal.p.e(o8, o9);
                    i10 = api.e.j.y3;
                    o11 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                    o10 = ((api.android.content.Context) o0).getString(i10, o11);
                    api.kotlin.jvm.internal.p.e(o10, o9);
                    i11 = api.e.j.E3;
                    o12 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                    o11 = ((api.android.content.Context) o0).getString(i11, o12);
                    api.kotlin.jvm.internal.p.e(o11, o9);
                    i12 = api.e.j.A3;
                    o13 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                    o12 = ((api.android.content.Context) o0).getString(i12, o13);
                    api.kotlin.jvm.internal.p.e(o12, o9);
                    i6 = ((api.java.lang.String) o6).length();
                    i5 = ((api.java.lang.String) o5).length();
                    i7 = ((api.java.lang.String) o7).length();
                    o9 = api.e2.b.a;
                    i13 = 0x42000000;
                    i9 = ((api.e2.b) o9).a(o0, Float.intBitsToFloat(i13));
                    o13 = api.android.text.SpannableStringBuilder.$allocate();
                    ((api.android.text.SpannableStringBuilder) o13).$init();
                    ((api.android.text.SpannableStringBuilder) o13).append(o8);
                    o14 = "\n\n";
                    ((api.android.text.SpannableStringBuilder) o13).append(o14);
                    ((api.android.text.SpannableStringBuilder) o13).append(o10);
                    ((api.android.text.SpannableStringBuilder) o13).append(o14);
                    i8 = ((api.java.lang.String) o8).length();
                    i8 = i8 + 2;
                    o15 = api.android.text.style.AbsoluteSizeSpan.$allocate();
                    ((api.android.text.style.AbsoluteSizeSpan) o15).$init(i9, i2);
                    i6 = i6 + i8;
                    i1 = 33;
                    ((api.android.text.SpannableStringBuilder) o13).setSpan(o15, i8, i6, i1);
                    ((api.android.text.SpannableStringBuilder) o13).append(o11);
                    ((api.android.text.SpannableStringBuilder) o13).append(o14);
                    i6 = ((api.java.lang.String) o10).length();
                    i6 = i6 + 2;
                    i8 = i8 + i6;
                    o6 = api.android.text.style.AbsoluteSizeSpan.$allocate();
                    ((api.android.text.style.AbsoluteSizeSpan) o6).$init(i9, i2);
                    i5 = i5 + i8;
                    ((api.android.text.SpannableStringBuilder) o13).setSpan(o6, i8, i5, i1);
                    ((api.android.text.SpannableStringBuilder) o13).append(o12);
                    i5 = ((api.java.lang.String) o11).length();
                    i5 = i5 + 2;
                    i8 = i8 + i5;
                    o5 = api.android.text.style.AbsoluteSizeSpan.$allocate();
                    ((api.android.text.style.AbsoluteSizeSpan) o5).$init(i9, i2);
                    i7 = i7 + i8;
                    ((api.android.text.SpannableStringBuilder) o13).setSpan(o5, i8, i7, i1);
                    ((api.android.widget.TextView) o4).setText(o13);
                    o16 = api.d4.a.a;
                    i1 = 1;
                    o5 = new api.android.view.View[i1];
                    ((Object[]) o5)[i2] = o3;
                    o1 = new api.android.view.View[i1];
                    ((Object[]) o1)[i2] = o4;
                    i22 = 26;
                    i23 = 0;
                    o23 = null;
                    i18 = 0;
                    o18 = null;
                    i20 = 0;
                    o20 = null;
                    i21 = 0;
                    o21 = null;
                    o17 = o5;
                    o19 = o1;
                    api.d4.a.p(o16, o17, i18, o19, i20, o21, i22, o23);
                    return;
            }
        }
    }

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$k(arg1);
                    iA1 = api.e.f.b;
                    ((api.Q3.d) self).setContentView(iA1);
                    arg1 = ((api.android.app.Activity) self).getIntent();
                    o0 = "expired_type_key";
                    arg1 = ((api.android.content.Intent) arg1).getSerializableExtra(o0);
                    i0 = (arg1 instanceof api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b.class);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$c.a;
                    i1 = ((api.java.lang.Enum) arg1).ordinal();
                    i1 = ((int[]) o0)[i1];
                    i2 = 2;
                    i3 = 1;
                    if (i1 == i3) { block = 9; continue; }
                case 6:
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    i1 = api.e.j.F3;
                    block = 10; continue;
                case 8:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 9:
                    i1 = api.e.j.C3;
                case 10:
                    i4 = ((api.java.lang.Enum) arg1).ordinal();
                    i0 = ((int[]) o0)[i4];
                    if (i0 == i3) { block = 14; continue; }
                case 11:
                    if (i0 != i2) { block = 13; continue; }
                case 12:
                    i0 = api.e.j.z3;
                    block = 15; continue;
                case 13:
                    arg1 = api.m6.l.$allocate();
                    ((api.m6.l) arg1).$init();
                    throw (Throwable) arg1;
                case 14:
                    i0 = api.e.j.D3;
                case 15:
                    i2 = api.e.e.P;
                    o2 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i2);
                    o2 = bridge.Runtime.cast(o2, api.android.widget.Button.class);
                    i3 = api.e.e.F1;
                    o3 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    o1 = ((api.android.content.Context) self).getString(i1);
                    ((api.android.widget.TextView) o3).setText(o1);
                    o0 = ((api.android.content.Context) self).getString(i0);
                    ((api.android.widget.TextView) o2).setText(o0);
                    o0 = api.E1.b.$allocate();
                    ((api.E1.b) o0).$init(arg1, self);
                    ((api.android.view.View) o2).setOnClickListener(o0);
                    iA1 = api.e.e.S0;
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Button.class);
                    o0 = api.E1.c.$allocate();
                    ((api.E1.c) o0).$init(self);
                    ((api.android.view.View) arg1).setOnClickListener(o0);
                    arg1 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).G();
                    ((api.X1.b) arg1).k();
                    arg1 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).G();
                    arg1 = ((api.X1.b) arg1).h();
                    o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$d.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$d) o0).$init(self);
                    o1 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$f) o1).$init(o0);
                    ((api.c4.h) arg1).observe(self, o1);
                    arg1 = ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity) self).G();
                    arg1 = ((api.X1.b) arg1).g();
                    o0 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$e.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$e) o0).$init(self);
                    o1 = api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$f.$allocate();
                    ((api.com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$f) o1).$init(o0);
                    ((api.c4.h) arg1).observe(self, o1);
                    return;
            }
        }
    }
}
