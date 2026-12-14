package com.skydoves.balloon;

/** Balloon.kt */
public final class Balloon$b {
    public int A;
    public int A0;
    public int B;
    public t7.a B0;
    public int C;
    public boolean C0;
    public int D;
    public int D0;
    public float E;
    public boolean E0;
    public float F;
    public boolean F0;
    public int G;
    public final android.content.Context G0;
    public android.graphics.drawable.Drawable H;
    public float I;
    public CharSequence J;
    public int K;
    public boolean L;
    public android.text.method.MovementMethod M;
    public float N;
    public int O;
    public android.graphics.Typeface P;
    public int Q;
    public z6.u R;
    public android.graphics.drawable.Drawable S;
    public z6.k T;
    public int U;
    public int V;
    public int W;
    public int X;
    public z6.j Y;
    public float Z;
    public int a;
    public float a0;
    public int b;
    public android.view.View b0;
    public int c;
    public Integer c0;
    public float d;
    public boolean d0;
    public float e;
    public int e0;
    public float f;
    public float f0;
    public int g;
    public android.graphics.Point g0;
    public int h;
    public C6.e h0;
    public int i;
    public android.view.View.OnTouchListener i0;
    public int j;
    public android.view.View.OnTouchListener j0;
    public int k;
    public boolean k0;
    public int l;
    public boolean l0;
    public int m;
    public boolean m0;
    public int n;
    public boolean n0;
    public int o;
    public boolean o0;
    public boolean p;
    public long p0;
    public int q;
    public androidx.lifecycle.LifecycleOwner q0;
    public boolean r;
    public int r0;
    public int s;
    public int s0;
    public int t;
    public z6.f t0;
    public float u;
    public C6.a u0;
    public z6.c v;
    public long v0;
    public z6.b w;
    public z6.g w0;
    public z6.a x;
    public int x0;
    public android.graphics.drawable.Drawable y;
    public long y0;
    public int z;
    public String z0;

    public Balloon$b(android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.G0 = context;
        this.a = -2147483648;
        android.graphics.Point point = B6.a.b(context);
        int value = point.x;
        this.c = value;
        this.g = -2147483648;
        this.p = true;
        this.q = -2147483648;
        float value2 = (float) 12;
        android.content.res.Resources resources = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        float value3 = android.util.TypedValue.applyDimension(1, value2, displayMetrics);
        int value4 = v7.a.d(value3);
        this.s = value4;
        android.content.res.Resources resources2 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources2, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics2 = resources2.getDisplayMetrics();
        float value5 = android.util.TypedValue.applyDimension(1, value2, displayMetrics2);
        int value6 = v7.a.d(value5);
        this.t = value6;
        this.u = 0.5f;
        z6.c item = z6.c.ALIGN_BALLOON;
        this.v = item;
        z6.b item2 = z6.b.ALIGN_FIXED;
        this.w = item2;
        z6.a item3 = z6.a.BOTTOM;
        this.x = item3;
        this.E = 2.5f;
        this.G = -16777216;
        android.content.res.Resources resources3 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources3, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics3 = resources3.getDisplayMetrics();
        float value7 = android.util.TypedValue.applyDimension(1, 5.0f, displayMetrics3);
        this.I = value7;
        this.J = "";
        this.K = -1;
        this.N = 12.0f;
        this.Q = 17;
        z6.k item4 = z6.k.START;
        this.T = item4;
        float value8 = (float) 28;
        android.content.res.Resources resources4 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources4, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics4 = resources4.getDisplayMetrics();
        float value9 = android.util.TypedValue.applyDimension(1, value8, displayMetrics4);
        int value10 = v7.a.d(value9);
        this.U = value10;
        android.content.res.Resources resources5 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources5, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics5 = resources5.getDisplayMetrics();
        float value11 = android.util.TypedValue.applyDimension(1, value8, displayMetrics5);
        int value12 = v7.a.d(value11);
        this.V = value12;
        float value13 = (float) 8;
        android.content.res.Resources resources6 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources6, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics6 = resources6.getDisplayMetrics();
        float value14 = android.util.TypedValue.applyDimension(1, value13, displayMetrics6);
        int value15 = v7.a.d(value14);
        this.W = value15;
        this.X = -2147483648;
        this.Z = 1.0f;
        android.content.res.Resources resources7 = android.content.res.Resources.getSystem();
        kotlin.jvm.internal.p.f((Object) resources7, "Resources.getSystem()");
        android.util.DisplayMetrics displayMetrics7 = resources7.getDisplayMetrics();
        float value16 = android.util.TypedValue.applyDimension(1, 2.0f, displayMetrics7);
        this.a0 = value16;
        C6.c item5 = C6.c.a;
        this.h0 = item5;
        this.k0 = true;
        this.n0 = true;
        this.p0 = -1L;
        this.r0 = -2147483648;
        this.s0 = -2147483648;
        z6.f item6 = z6.f.FADE;
        this.t0 = item6;
        C6.a item7 = C6.a.FADE;
        this.u0 = item7;
        this.v0 = 500L;
        z6.g item8 = z6.g.NONE;
        this.w0 = item8;
        this.x0 = -2147483648;
        this.A0 = 1;
        android.content.res.Resources resources8 = context.getResources();
        kotlin.jvm.internal.p.f((Object) resources8, "context.resources");
        android.content.res.Configuration configuration = resources8.getConfiguration();
        kotlin.jvm.internal.p.f((Object) configuration, "context.resources.configuration");
        int value17 = configuration.getLayoutDirection();
        if (value17 != 1) {
            this.C0 = false;
            int value18 = z6.i.b(1, false);
            this.D0 = value18;
            this.E0 = true;
            this.F0 = true;
            return;
        }
        this.C0 = true;
        int value19 = z6.i.b(1, true);
        this.D0 = value19;
        this.E0 = true;
        this.F0 = true;
    }

    public final com.skydoves.balloon.Balloon a() {
        android.content.Context context = this.G0;
        return new com.skydoves.balloon.Balloon(context, this);
    }

    public final com.skydoves.balloon.Balloon$b b(z6.a value) {
        kotlin.jvm.internal.p.g((Object) value, "value");
        this.x = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b c(int value) {
        this.G = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b d(boolean flag) {
        this.k0 = flag;
        if (flag) {
            return this;
        }
        this.f(flag);
        return this;
    }

    public final com.skydoves.balloon.Balloon$b e(int value) {
        float value2 = (float) value;
        this.a0 = value2;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b f(boolean flag) {
        this.E0 = flag;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b g(androidx.lifecycle.LifecycleOwner lifecycleOwner) {
        this.q0 = lifecycleOwner;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b h(int value) {
        this.k = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b i(int value) {
        this.j(value);
        this.k(value);
        return this;
    }

    public final com.skydoves.balloon.Balloon$b j(int value) {
        this.h = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b k(int value) {
        this.j = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b l(int value) {
        this.i = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b m(int value) {
        this.l(value);
        this.h(value);
        return this;
    }

    public final com.skydoves.balloon.Balloon$b n(int value) {
        this.K = value;
        return this;
    }

    public final com.skydoves.balloon.Balloon$b o(float value) {
        android.content.Context context = this.G0;
        float value2 = B6.a.d(context, value);
        this.N = value2;
        return this;
    }
}
