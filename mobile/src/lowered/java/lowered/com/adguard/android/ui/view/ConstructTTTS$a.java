package lowered.com.adguard.android.ui.view;

/** ConstructTTTS.kt (com.adguard.android.ui.view.ConstructTTTS$a) */
public final class ConstructTTTS$a {
    /** Lcom/adguard/android/ui/view/ConstructTTTS; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/view/ConstructTTTS;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.view.ConstructTTTS$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/res/TypedArray;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o8 = arg1;
                    o1 = "$this$useStyledAttributes";
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o1);
                    o15 = api.com.adguard.android.ui.view.ConstructTTTS$a$h.$allocate();
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$h) o15).$init(o1);
                    o14 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    i1 = api.e.n.R1;
                    o17 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.P1;
                    o10 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.Q1;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    o13 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o13);
                    i4 = api.e.b.q;
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    i12 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i1 = api.e.n.O1;
                    i11 = 0;
                    o11 = null;
                    i16 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i11);
                    i1 = api.e.n.N1;
                    o18 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.K1;
                    o19 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.M1;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o13);
                    i4 = api.e.b.v;
                    o1 = arg1;
                    i1 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i2 = api.e.n.L1;
                    i2 = ((api.android.content.res.TypedArray) o8).getResourceId(i2, i11);
                    i3 = api.e.n.J1;
                    i3 = ((api.android.content.res.TypedArray) o8).getBoolean(i3, i11);
                    i4 = api.e.n.T1;
                    o4 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    i5 = api.e.n.S1;
                    o20 = ((api.android.content.res.TypedArray) o8).getColorStateList(i5);
                    o5 = api.com.adguard.android.ui.view.ConstructTTTS$a$a.$allocate();
                    o6 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$a) o5).$init(o6);
                    o6 = api.H2.StartTextBlockWrapper.$allocate();
                    o9 = o6;
                    i7 = i11;
                    o11 = o19;
                    o7 = o13;
                    i13 = i1;
                    o1 = o14;
                    i14 = i2;
                    o23 = o15;
                    i15 = i16;
                    i16 = i3;
                    o19 = o4;
                    o21 = o5;
                    o22 = o23;
                    ((api.H2.StartTextBlockWrapper) o9).$init(o10, o11, Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), i14, i15, i16, o17, o18, o19, o20, o21, o22);
                    api.com.adguard.android.ui.view.ConstructTTTS.y(o1, o6);
                    o15 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    i1 = api.e.n.x1;
                    o17 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.v1;
                    o10 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.w1;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o7);
                    i4 = api.e.b.q;
                    i6 = 8;
                    i9 = 0;
                    o9 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o14 = o7;
                    i13 = 0;
                    o13 = null;
                    o7 = o9;
                    i12 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i1 = api.e.n.u1;
                    i16 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i13);
                    i1 = api.e.n.t1;
                    o18 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.q1;
                    o11 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.s1;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o14);
                    i4 = api.e.b.v;
                    i7 = 0;
                    o7 = null;
                    o1 = arg1;
                    i1 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i2 = api.e.n.p1;
                    i2 = ((api.android.content.res.TypedArray) o8).getBoolean(i2, i13);
                    i3 = api.e.n.r1;
                    i3 = ((api.android.content.res.TypedArray) o8).getResourceId(i3, i13);
                    i4 = api.e.n.z1;
                    o19 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    i4 = api.e.n.y1;
                    o20 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    o4 = api.com.adguard.android.ui.view.ConstructTTTS$a$b.$allocate();
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$b) o4).$init(o5);
                    o5 = api.H2.MiddleTextBlockWrapper.$allocate();
                    o9 = o5;
                    i7 = i13;
                    i13 = i1;
                    o6 = o14;
                    i14 = i3;
                    o1 = o15;
                    i15 = i16;
                    i16 = i2;
                    o21 = o4;
                    ((api.H2.MiddleTextBlockWrapper) o9).$init(o10, o11, Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), i14, i15, i16, o17, o18, o19, o20, o21, o22);
                    api.com.adguard.android.ui.view.ConstructTTTS.w(o1, o5);
                    o15 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    i1 = api.e.n.m1;
                    o17 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.k1;
                    o10 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.l1;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o6);
                    i4 = api.e.b.q;
                    i9 = 8;
                    i11 = 0;
                    o11 = null;
                    i5 = 0;
                    o5 = null;
                    o1 = arg1;
                    o14 = o6;
                    i6 = i9;
                    i13 = i7;
                    o7 = o11;
                    i12 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i1 = api.e.n.j1;
                    i16 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i13);
                    i1 = api.e.n.i1;
                    o18 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.f1;
                    o11 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.h1;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o14);
                    i4 = api.e.b.v;
                    i6 = 8;
                    i7 = 0;
                    o7 = null;
                    o1 = arg1;
                    i1 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i2 = api.e.n.e1;
                    i2 = ((api.android.content.res.TypedArray) o8).getBoolean(i2, i13);
                    i3 = api.e.n.g1;
                    i3 = ((api.android.content.res.TypedArray) o8).getResourceId(i3, i13);
                    i4 = api.e.n.o1;
                    o19 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    i4 = api.e.n.n1;
                    o20 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    o4 = api.com.adguard.android.ui.view.ConstructTTTS$a$c.$allocate();
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$c) o4).$init(o5);
                    o5 = api.H2.EndTextBlockWrapper.$allocate();
                    o9 = o5;
                    i6 = i13;
                    i13 = i1;
                    o1 = o14;
                    i14 = i3;
                    o3 = o15;
                    i15 = i16;
                    i16 = i2;
                    o21 = o4;
                    ((api.H2.EndTextBlockWrapper) o9).$init(o10, o11, Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), i14, i15, i16, o17, o18, o19, o20, o21, o22);
                    api.com.adguard.android.ui.view.ConstructTTTS.v(o3, o5);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o3 = api.H2.StackedBarChart3Wrapper.$allocate();
                    o4 = ((api.android.view.View) o2).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    i5 = api.e.b.f;
                    o4 = api.y3.StyleExtensions.c(o4, i5);
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o5 = ((api.android.view.View) o5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                    i1 = api.e.b.p;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(o4, o5, i1);
                    i4 = api.e.n.E1;
                    i9 = ((api.android.content.res.TypedArray) o8).getResourceId(i4, i6);
                    i4 = api.e.n.G1;
                    i10 = ((api.android.content.res.TypedArray) o8).getResourceId(i4, i6);
                    i4 = api.e.n.I1;
                    i11 = ((api.android.content.res.TypedArray) o8).getResourceId(i4, i6);
                    i4 = api.e.n.H1;
                    i5 = 1;
                    i12 = ((api.android.content.res.TypedArray) o8).getInt(i4, i5);
                    i4 = api.e.n.C1;
                    i13 = ((api.android.content.res.TypedArray) o8).getColor(i4, i6);
                    i4 = api.e.n.F1;
                    i14 = ((api.android.content.res.TypedArray) o8).getInt(i4, i5);
                    i4 = api.e.n.B1;
                    i15 = ((api.android.content.res.TypedArray) o8).getColor(i4, i6);
                    i4 = api.e.n.D1;
                    i16 = ((api.android.content.res.TypedArray) o8).getInt(i4, i5);
                    i4 = api.e.n.A1;
                    i17 = ((api.android.content.res.TypedArray) o8).getColor(i4, i6);
                    o4 = api.com.adguard.android.ui.view.ConstructTTTS$a$d.$allocate();
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$d) o4).$init(o5);
                    o7 = o3;
                    o8 = o1;
                    o18 = o4;
                    ((api.H2.StackedBarChart3Wrapper) o7).$init(o8, i9, i10, i11, i12, i13, i14, i15, i16, i17, o18);
                    api.com.adguard.android.ui.view.ConstructTTTS.x(o2, o3);
                    o1 = api.com.adguard.android.ui.view.ConstructTTTS$a$i.$allocate();
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$i) o1).$init(o2);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o2 = api.com.adguard.android.ui.view.ConstructTTTS.t(o2);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o2 = o3;
                case 2:
                    o4 = api.com.adguard.android.ui.view.ConstructTTTS$a$e.$allocate();
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$e) o4).$init(o1);
                    ((api.H2.TextBlockWrapper) o2).f(o4);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o2 = api.com.adguard.android.ui.view.ConstructTTTS.s(o2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = "middleTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o2 = o3;
                case 4:
                    o4 = api.com.adguard.android.ui.view.ConstructTTTS$a$f.$allocate();
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$f) o4).$init(o1);
                    ((api.H2.TextBlockWrapper) o2).f(o4);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTTS$a) o0).e;
                    o2 = api.com.adguard.android.ui.view.ConstructTTTS.r(o2);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 7; continue;
                case 6:
                    o3 = o2;
                case 7:
                    o2 = api.com.adguard.android.ui.view.ConstructTTTS$a$g.$allocate();
                    ((api.com.adguard.android.ui.view.ConstructTTTS$a$g) o2).$init(o1);
                    ((api.H2.TextBlockWrapper) o3).f(o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.res.TypedArray.class);
        ((api.com.adguard.android.ui.view.ConstructTTTS$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
