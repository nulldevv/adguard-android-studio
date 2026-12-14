package lowered.com.adguard.mobile.multikit.common.ui.view.tv;

/** com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView */
public final class TvNavigationTabView {
    /** [I */
    public int[] A;
    /** [I */
    public int[] B;
    /** Lcom/adguard/mobile/multikit/common/ui/view/tv/TvFocusDistributingLayout; */
    public Object e;
    /** Lr4/a; */
    public Object i;
    /** Ls4/j; */
    public Object j;
    public float k;
    /** Landroid/content/res/ColorStateList; */
    public Object l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    /** Landroid/content/res/ColorStateList; */
    public Object y;
    /** Ljava/util/HashMap; */
    public Object z;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        i6 = 12;
        i7 = 0;
        o7 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o1 = self;
        o2 = arg1;
        o3 = arg2;
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o1).$init(o2, o3, i4, i5, i6, o7);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null, oA4 = null;
        int i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.android.widget.HorizontalScrollView) self).$init(arg1, arg2, arg3, arg4);
                    o0 = api.r4.a.$allocate();
                    ((api.r4.a) o0).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).i = o0;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).z = o1;
                    i1 = 0x101009c;
                    o1 = api.java.lang.Integer.valueOf(i1);
                    i2 = 0x101009e;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o2 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    o2 = api.n6.q.p(o2);
                    o2 = api.n6.q.Y0(o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).A = o2;
                    i2 = -16842910;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    o1 = new api.java.lang.Integer[] {(api.java.lang.Integer) o1, (api.java.lang.Integer) o2};
                    o1 = api.n6.q.p(o1);
                    o1 = api.n6.q.Y0(o1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).B = o1;
                    o1 = api.android.view.LayoutInflater.from(arg1);
                    o2 = api.android.view.MenuInflater.$allocate();
                    ((api.android.view.MenuInflater) o2).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).w(arg2, arg3, arg4);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).x;
                    ((api.android.view.MenuInflater) o2).inflate(iA1, o0);
                    iA1 = api.l2.f.q;
                    ((api.android.view.LayoutInflater) o1).inflate(iA1, self);
                    iA1 = api.l2.e.Y;
                    arg1 = ((api.android.view.View) self).findViewById(iA1);
                    arg2 = "findViewById(...)";
                    api.kotlin.jvm.internal.p.e(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.tv.TvFocusDistributingLayout.class);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).e = arg1;
                    arg2 = api.s4.j.$allocate();
                    ((api.s4.j) arg2).$init(arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j = arg2;
                    arg1 = ((api.r4.a) o0).a();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.r4.b.class);
                    oA3 = ((api.r4.b) arg2).getTitle();
                    oA4 = ((api.r4.b) arg2).getIcon();
                    iA2 = ((api.r4.b) arg2).getItemId();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).t(oA3, oA4, iA2);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j;
                    ((api.s4.j) arg1).f();
                    return;
            }
        }
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;IIILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 2;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    iA6 = arg5 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = i0;
                case 4:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 6; continue; }
                case 5:
                    arg4 = i0;
                case 6:
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/ImageView;ZZI)V */
    public static void a(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).u(arg2, arg3, arg4, arg5);
        return;
    }

    /** b(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/widget/TextView;ZZ)V */
    public static void b(Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).v(arg2, arg3, arg4);
        return;
    }

    /** c(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;)F */
    public static float c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).k);
        return Float.intBitsToFloat(iA0);
    }

    /** d(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void d(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).u = arg2;
        return;
    }

    /** e(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void e(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).w = arg2;
        return;
    }

    /** f(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void f(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).v = arg2;
        return;
    }

    /** g(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void g(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).t = arg2;
        return;
    }

    /** getIconImageDrawables$annotations()V */
    public static void getIconImageDrawables$annotations() throws Throwable {
        return;
    }

    /** h(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void h(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).x = arg2;
        return;
    }

    /** i(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void i(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).m = arg2;
        return;
    }

    /** j(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void j(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).o = arg2;
        return;
    }

    /** k(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/content/res/ColorStateList;)V */
    public static void k(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).l = arg2;
        return;
    }

    /** l(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;F)V */
    public static void l(Object arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).k = Float.intBitsToFloat(bits1);
        return;
    }

    /** m(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void m(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).n = arg2;
        return;
    }

    /** n(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;Landroid/content/res/ColorStateList;)V */
    public static void n(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).y = arg2;
        return;
    }

    /** o(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void o(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).q = arg2;
        return;
    }

    /** p(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void p(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).s = arg2;
        return;
    }

    /** q(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void q(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).r = arg2;
        return;
    }

    /** r(Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationTabView;I)V */
    public static void r(Object arg1, int arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) arg1).p = arg2;
        return;
    }

    /** A(I)V */
    public static void A(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j;
        ((api.s4.j) o0).j(arg1);
        return;
    }

    /** B(Landroid/widget/ImageView;[I)V */
    public static void B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.n2.a.a;
                    i0 = ((api.n2.a) o0).e();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.android.widget.ImageView) arg1).getDrawable();
                    i1 = (o0 instanceof api.android.graphics.drawable.StateListDrawable ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.graphics.drawable.StateListDrawable.class);
                    block = 5; continue;
                case 4:
                    o0 = o2;
                case 5:
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    return;
                case 7:
                    iA2 = api.p4.a.a(o0, arg2);
                    arg2 = api.java.lang.Integer.valueOf(iA2);
                    i1 = ((api.java.lang.Number) arg2).intValue();
                    i3 = -1;
                    if (i1 == i3) { block = 9; continue; }
                case 8:
                    o2 = arg2;
                case 9:
                    if (o2 == null) { block = 13; continue; }
                case 10:
                    iA2 = ((api.java.lang.Integer) o2).intValue();
                    arg2 = api.p4.b.a(o0, iA2);
                    if (arg2 != null) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    ((api.android.widget.ImageView) arg1).setImageDrawable(arg2);
                case 13:
                    return;
            }
        }
    }

    /** onRequestFocusInDescendants(ILandroid/graphics/Rect;)Z */
    public static int onRequestFocusInDescendants(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        arg1 = 0;
        oA1 = null;
        return arg1;
    }

    /** requestFocus(ILandroid/graphics/Rect;)Z */
    public static int requestFocus(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).e;
        arg1 = ((api.android.view.View) oA1).requestFocus();
        return arg1;
    }

    /** s(Lkotlin/jvm/functions/Function1;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "listener";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j;
        ((api.s4.j) o0).b(arg1);
        return;
    }

    /** t(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;I)V */
    public static void t(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o11 = null, o12 = null, o13 = null, o14 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    i2 = arg3;
                    o3 = ((api.android.view.View) self).getContext();
                    i4 = api.l2.f.p;
                    i5 = 0;
                    o5 = null;
                    o3 = api.android.view.View.inflate(o3, i4, o5);
                    i4 = (o3 instanceof api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView.class);
                case 2:
                    if (o5 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    ((api.android.view.View) o5).setId(i2);
                    i3 = 1;
                    ((api.android.view.View) o5).setFocusableInTouchMode(i3);
                    ((api.android.view.View) o5).setClickable(i3);
                    o3 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).j;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) o5).setTabFocusHandler(o3);
                    i3 = api.l2.e.a0;
                    o3 = ((api.android.view.View) o5).findViewById(i3);
                    o3 = bridge.Runtime.cast(o3, api.android.widget.TextView.class);
                    o4 = arg1;
                    ((api.android.widget.TextView) o3).setText(o4);
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).p;
                    i10 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).q;
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).r;
                    i9 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).s;
                    api.kotlin.jvm.internal.p.c(o3);
                    i15 = 240;
                    i16 = 0;
                    o16 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o6 = o3;
                    api.T3.a.e(o6, i7, i8, i9, i10, i11, i12, i13, i14, i15, o16);
                    i4 = api.l2.e.v;
                    o4 = ((api.android.view.View) o5).findViewById(i4);
                    o4 = bridge.Runtime.cast(o4, api.android.widget.ImageView.class);
                    if (o1 == null) { block = 6; continue; }
                case 5:
                    ((api.android.widget.ImageView) o4).setImageDrawable(o1);
                    i8 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).t;
                    i10 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).u;
                    i7 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).v;
                    i9 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).w;
                    api.kotlin.jvm.internal.p.c(o4);
                    i15 = 240;
                    i16 = 0;
                    o16 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o6 = o4;
                    api.T3.a.e(o6, i7, i8, i9, i10, i11, i12, i13, i14, i15, o16);
                    o6 = api.java.lang.Integer.valueOf(arg3);
                    o7 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).z;
                    ((api.java.util.Map) o7).put(o6, o1);
                    block = 7; continue;
                case 6:
                    i1 = 8;
                    ((api.android.widget.ImageView) o4).setVisibility(i1);
                case 7:
                    i1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).m;
                    ((api.android.view.View) o5).setBackgroundResource(i1);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).e;
                    ((api.android.view.ViewGroup) o1).addView(o5);
                    o1 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).e;
                    ((api.android.view.View) o1).invalidate();
                    i9 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).o;
                    i10 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) o0).n;
                    i15 = 240;
                    i16 = 0;
                    o16 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o6 = o5;
                    i7 = i9;
                    i8 = i10;
                    api.T3.a.e(o6, i7, i8, i9, i10, i11, i12, i13, i14, i15, o16);
                    o1 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$a.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$a) o1).$init(o0, o3, o4, i2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TransparentFocusRequestView) o5).a(o1);
                    return;
            }
        }
    }

    /** u(Landroid/widget/ImageView;ZZI)V */
    public static void u(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null, oA4 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).z;
                    oA4 = api.java.lang.Integer.valueOf(arg4);
                    oA4 = ((api.java.util.HashMap) o0).get(oA4);
                    oA4 = bridge.Runtime.cast(oA4, api.android.graphics.drawable.Drawable.class);
                    if (oA4 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).A;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).B(arg1, oA2);
                    block = 9; continue;
                case 5:
                    if (arg2 == 0) { block = 8; continue; }
                case 6:
                    if (arg3 != 0) { block = 8; continue; }
                case 7:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).B;
                    ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).B(arg1, oA2);
                    block = 9; continue;
                case 8:
                    ((api.android.widget.ImageView) arg1).setImageDrawable(oA4);
                case 9:
                    return;
            }
        }
    }

    /** v(Landroid/widget/TextView;ZZ)V */
    public static void v(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).y;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    if (arg2 == 0) { block = 5; continue; }
                case 3:
                    if (arg3 == 0) { block = 5; continue; }
                case 4:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).A;
                    api.T3.o.a(arg1, o0, oA2);
                    block = 9; continue;
                case 5:
                    if (arg2 == 0) { block = 8; continue; }
                case 6:
                    if (arg3 != 0) { block = 8; continue; }
                case 7:
                    oA2 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).B;
                    api.T3.o.a(arg1, o0, oA2);
                    block = 9; continue;
                case 8:
                    ((api.android.widget.TextView) arg1).setTextColor(o0);
                case 9:
                    return;
            }
        }
    }

    /** w(Landroid/util/AttributeSet;II)V */
    public static void w(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i3 = 0, i4 = 0;
        o0 = ((api.android.view.View) self).getContext();
        o1 = "getContext(...)";
        api.kotlin.jvm.internal.p.e(o0, o1);
        o2 = api.l2.i.z6;
        o1 = "TvNavigationTabView";
        api.kotlin.jvm.internal.p.e(o2, o1);
        o5 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$b.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$b) o5).$init(self);
        o1 = arg1;
        i3 = arg2;
        i4 = arg3;
        api.B2.j.c(o0, o1, o2, i3, i4, o5);
        return;
    }

    /** x(Landroidx/navigation/NavController;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "navController";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j;
        o1 = api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView$c) o1).$init(arg1);
        ((api.s4.j) o0).b(o1);
        return;
    }

    /** y()Z */
    public static int y(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j;
        i0 = ((api.s4.j) o0).h();
        return i0;
    }

    /** z(I)V */
    public static void z(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.view.tv.TvNavigationTabView) self).j;
        ((api.s4.j) o0).i(arg1);
        return;
    }
}
