package lowered.com.adguard.android.ui.view;

/** ConstructTTS.kt (com.adguard.android.ui.view.ConstructTTS$a) */
public final class ConstructTTS$a {
    /** Lcom/adguard/android/ui/view/ConstructTTS; */
    public Object e;

    /** <init>(Lcom/adguard/android/ui/view/ConstructTTS;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.view.ConstructTTS$a) self).e = arg1;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Landroid/content/res/TypedArray;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o8 = arg1;
                    o1 = "$this$useStyledAttributes";
                    api.kotlin.jvm.internal.Intrinsics.g(o8, o1);
                    o15 = api.com.adguard.android.ui.view.ConstructTTS$a$f.$allocate();
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$f) o15).$init(o1);
                    o14 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    i1 = api.e.n.Y0;
                    o17 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.W0;
                    o10 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.X0;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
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
                    i1 = api.e.n.V0;
                    i11 = 0;
                    o11 = null;
                    i16 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i11);
                    i1 = api.e.n.U0;
                    o18 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.R0;
                    o19 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.T0;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o13);
                    i4 = api.e.b.v;
                    o1 = arg1;
                    i1 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i2 = api.e.n.S0;
                    i2 = ((api.android.content.res.TypedArray) o8).getResourceId(i2, i11);
                    i3 = api.e.n.Q0;
                    i3 = ((api.android.content.res.TypedArray) o8).getBoolean(i3, i11);
                    i4 = api.e.n.a1;
                    o4 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    i5 = api.e.n.Z0;
                    o20 = ((api.android.content.res.TypedArray) o8).getColorStateList(i5);
                    o5 = api.com.adguard.android.ui.view.ConstructTTS$a$a.$allocate();
                    o6 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$a) o5).$init(o6);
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
                    api.com.adguard.android.ui.view.ConstructTTS.w(o1, o6);
                    o15 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    i1 = api.e.n.G0;
                    o17 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.E0;
                    o10 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.F0;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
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
                    i1 = api.e.n.D0;
                    i16 = ((api.android.content.res.TypedArray) o8).getBoolean(i1, i13);
                    i1 = api.e.n.C0;
                    o18 = ((api.android.content.res.TypedArray) o8).getString(i1);
                    i1 = api.e.n.z0;
                    o11 = ((api.android.content.res.TypedArray) o8).getColorStateList(i1);
                    i2 = api.e.n.B0;
                    o1 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    o3 = ((api.android.view.View) o1).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o14);
                    i4 = api.e.b.v;
                    i7 = 0;
                    o7 = null;
                    o1 = arg1;
                    i1 = Float.floatToRawIntBits(api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.c(o1, i2, o3, i4, i5, i6, o7));
                    i2 = api.e.n.y0;
                    i2 = ((api.android.content.res.TypedArray) o8).getBoolean(i2, i13);
                    i3 = api.e.n.A0;
                    i3 = ((api.android.content.res.TypedArray) o8).getResourceId(i3, i13);
                    i4 = api.e.n.I0;
                    o19 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    i4 = api.e.n.H0;
                    o20 = ((api.android.content.res.TypedArray) o8).getColorStateList(i4);
                    o4 = api.com.adguard.android.ui.view.ConstructTTS$a$b.$allocate();
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$b) o4).$init(o5);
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
                    api.com.adguard.android.ui.view.ConstructTTS.u(o3, o5);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    o3 = api.H2.StackedBarChart2Wrapper.$allocate();
                    o4 = ((api.android.view.View) o2).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o1);
                    i5 = api.e.b.e;
                    o4 = api.y3.StyleExtensions.c(o4, i5);
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    o5 = ((api.android.view.View) o5).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o1);
                    i1 = api.e.b.p;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.ContextExtensions.e(o4, o5, i1);
                    i4 = api.e.n.M0;
                    i9 = ((api.android.content.res.TypedArray) o8).getResourceId(i4, i6);
                    i4 = api.e.n.N0;
                    i10 = ((api.android.content.res.TypedArray) o8).getResourceId(i4, i6);
                    i4 = api.e.n.P0;
                    i11 = ((api.android.content.res.TypedArray) o8).getResourceId(i4, i6);
                    i4 = api.e.n.O0;
                    i5 = 1;
                    i12 = ((api.android.content.res.TypedArray) o8).getInt(i4, i5);
                    i4 = api.e.n.K0;
                    i13 = ((api.android.content.res.TypedArray) o8).getColor(i4, i6);
                    i4 = api.e.n.L0;
                    i14 = ((api.android.content.res.TypedArray) o8).getInt(i4, i5);
                    i4 = api.e.n.J0;
                    i15 = ((api.android.content.res.TypedArray) o8).getColor(i4, i6);
                    o4 = api.com.adguard.android.ui.view.ConstructTTS$a$c.$allocate();
                    o5 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$c) o4).$init(o5);
                    o7 = o3;
                    o8 = o1;
                    o16 = o4;
                    ((api.H2.StackedBarChart2Wrapper) o7).$init(o8, i9, i10, i11, i12, i13, i14, i15, o16);
                    api.com.adguard.android.ui.view.ConstructTTS.v(o2, o3);
                    o1 = api.com.adguard.android.ui.view.ConstructTTS$a$g.$allocate();
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$g) o1).$init(o2);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    o2 = api.com.adguard.android.ui.view.ConstructTTS.s(o2);
                    i3 = 0;
                    o3 = null;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    o2 = "startTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o2 = o3;
                case 2:
                    o4 = api.com.adguard.android.ui.view.ConstructTTS$a$d.$allocate();
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$d) o4).$init(o1);
                    ((api.H2.TextBlockWrapper) o2).f(o4);
                    o2 = ((api.com.adguard.android.ui.view.ConstructTTS$a) o0).e;
                    o2 = api.com.adguard.android.ui.view.ConstructTTS.r(o2);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o2 = "endTextBlockWrapper";
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 5; continue;
                case 4:
                    o3 = o2;
                case 5:
                    o2 = api.com.adguard.android.ui.view.ConstructTTS$a$e.$allocate();
                    ((api.com.adguard.android.ui.view.ConstructTTS$a$e) o2).$init(o1);
                    ((api.H2.TextBlockWrapper) o3).f(o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.content.res.TypedArray.class);
        ((api.com.adguard.android.ui.view.ConstructTTS$a) self).a(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
