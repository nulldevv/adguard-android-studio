package lowered.com.adguard.android.ui.fragment.tv;

/** com.adguard.android.ui.fragment.tv.TvHomeFragment$c */
public final class TvHomeFragment$c {
    /** Landroidx/cardview/widget/CardView; */
    public Object a;
    /** Landroidx/cardview/widget/CardView; */
    public Object b;
    /** Landroidx/cardview/widget/CardView; */
    public Object c;
    /** Landroidx/cardview/widget/CardView; */
    public Object d;
    /** Lcom/adguard/mobile/multikit/common/ui/view/AnimationView; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/tv/TvHomeFragment; */
    public Object f;

    /** <init>(Lcom/adguard/android/ui/fragment/tv/TvHomeFragment;Landroid/view/View;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "view";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).f = arg1;
        ((api.java.lang.Object) self).$init();
        iA1 = api.e.e.H1;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        o0 = "findViewById(...)";
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.cardview.widget.CardView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).a = arg1;
        iA1 = api.e.e.z;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.cardview.widget.CardView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).b = arg1;
        iA1 = api.e.e.I1;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.cardview.widget.CardView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).c = arg1;
        iA1 = api.e.e.h0;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.cardview.widget.CardView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).d = arg1;
        iA1 = api.e.e.e1;
        arg1 = ((api.android.view.View) arg2).findViewById(iA1);
        api.kotlin.jvm.internal.p.e(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.AnimationView.class);
        ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).e = arg1;
        return;
    }

    /** a(Lb2/w$c;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null, o18 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i11 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        long l12 = 0L, l14 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = self;
                    i7 = 0;
                    o7 = null;
                    i8 = 1;
                    o0 = "configuration";
                    o9 = arg1;
                    api.kotlin.jvm.internal.p.f(o9, o0);
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).f;
                    o10 = ((api.androidx.fragment.app.Fragment) o0).getContext();
                    if (o10 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).a;
                    i2 = api.e.j.v3;
                    o11 = api.e2.a.a;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).f;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment.n(o0);
                    o12 = api.e2.a$a.SinceMillions;
                    o13 = ((api.e2.a) o11).a(o0, o12);
                    l14 = ((api.b2.w$c) arg1).c();
                    i17 = 2;
                    i18 = 0;
                    o18 = null;
                    i16 = 0;
                    o16 = null;
                    o0 = api.u4.b.b(o13, l14, i16, i17, o18);
                    o3 = api.g.i.b(o0, o10);
                    i4 = api.e.b.m;
                    i5 = api.e.d.r;
                    o0 = self;
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o0).b(o1, i2, o3, i4, i5);
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).b;
                    i2 = api.e.j.t3;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).f;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment.n(o0);
                    o13 = ((api.e2.a) o11).a(o0, o12);
                    l14 = ((api.b2.w$c) arg1).a();
                    o0 = api.u4.b.b(o13, l14, i16, i17, o18);
                    o3 = api.g.i.b(o0, o10);
                    i4 = api.e.b.l;
                    i5 = api.e.d.n;
                    o0 = self;
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o0).b(o1, i2, o3, i4, i5);
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).c;
                    i2 = api.e.j.w3;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).f;
                    o0 = api.com.adguard.android.ui.fragment.tv.TvHomeFragment.n(o0);
                    o13 = ((api.e2.a) o11).a(o0, o12);
                    l14 = ((api.b2.w$c) arg1).d();
                    o0 = api.u4.b.b(o13, l14, i16, i17, o18);
                    o3 = api.g.i.b(o0, o10);
                    i4 = api.e.b.n;
                    i5 = api.e.d.s;
                    o0 = self;
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o0).b(o1, i2, o3, i4, i5);
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).d;
                    i2 = api.e.j.u3;
                    o11 = api.v4.a.$allocate();
                    ((api.v4.a) o11).$init();
                    l12 = ((api.b2.w$c) arg1).b();
                    i15 = 2;
                    i16 = 0;
                    o16 = null;
                    i14 = 0;
                    o14 = null;
                    o0 = api.u4.b.b(o11, l12, i14, i15, o16);
                    o3 = api.g.i.d(o0, o10);
                    i4 = api.e.b.j;
                    i5 = api.e.d.j;
                    o0 = self;
                    ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o0).b(o1, i2, o3, i4, i5);
                    o9 = api.d4.a.a;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).e;
                    o10 = new api.android.view.View[i8];
                    ((Object[]) o10)[i7] = o0;
                    o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).a;
                    o1 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).b;
                    o2 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).c;
                    o3 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) o6).d;
                    i4 = 4;
                    o12 = new api.android.view.View[i4];
                    ((Object[]) o12)[i7] = o0;
                    ((Object[]) o12)[i8] = o1;
                    i0 = 2;
                    ((Object[]) o12)[i0] = o2;
                    i0 = 3;
                    ((Object[]) o12)[i0] = o3;
                    i15 = 26;
                    i11 = 0;
                    o11 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    api.d4.a.p(o9, o10, i11, o12, i13, o14, i15, o16);
                    return;
            }
        }
    }

    /** b(Landroidx/cardview/widget/CardView;ILjava/lang/String;II)V */
    public static void b(Object self, Object arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA3 = 0;
        i0 = api.e.e.b0;
        o0 = ((api.android.view.View) arg1).findViewById(i0);
        o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
        ((api.android.widget.TextView) o0).setText(arg3);
        arg3 = ((api.android.view.View) arg1).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(arg3, o1);
        iA3 = api.B2.c.a(arg3, arg4);
        ((api.android.widget.TextView) o0).setTextColor(iA3);
        iA3 = api.e.e.w1;
        arg3 = ((api.android.view.View) arg1).findViewById(iA3);
        arg3 = bridge.Runtime.cast(arg3, api.android.widget.TextView.class);
        o0 = ((api.com.adguard.android.ui.fragment.tv.TvHomeFragment$c) self).f;
        arg4 = 0;
        oA4 = null;
        o2 = new api.java.lang.Object[arg4];
        i4 = 4;
        i5 = 0;
        o5 = null;
        i3 = 0;
        o3 = null;
        i1 = arg2;
        oA2 = api.com.adguard.mobile.multikit.common.ui.extension.f.f(o0, i1, o2, o3, i4, o5);
        ((api.android.widget.TextView) arg3).setText(oA2);
        arg2 = api.e.e.D0;
        oA2 = ((api.android.view.View) arg1).findViewById(arg2);
        oA2 = bridge.Runtime.cast(oA2, api.android.widget.ImageView.class);
        arg1 = ((api.android.view.View) arg1).getContext();
        arg1 = api.androidx.core.content.ContextCompat.getDrawable(arg1, arg5);
        ((api.android.widget.ImageView) oA2).setImageDrawable(arg1);
        return;
    }
}
