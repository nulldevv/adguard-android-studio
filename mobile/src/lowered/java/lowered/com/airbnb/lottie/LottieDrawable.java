package lowered.com.airbnb.lottie;

/** LottieDrawable.java (com.airbnb.lottie.D) */
public final class LottieDrawable {
    public boolean A;
    /** Lcom/airbnb/lottie/P; */
    public Object B;
    public boolean C;
    /** Landroid/graphics/Matrix; */
    public Object D;
    /** Landroid/graphics/Bitmap; */
    public Object E;
    /** Landroid/graphics/Canvas; */
    public Object F;
    /** Landroid/graphics/Rect; */
    public Object G;
    /** Landroid/graphics/RectF; */
    public Object H;
    /** Landroid/graphics/Paint; */
    public Object I;
    /** Landroid/graphics/Rect; */
    public Object J;
    /** Landroid/graphics/Rect; */
    public Object K;
    /** Landroid/graphics/RectF; */
    public Object L;
    /** Landroid/graphics/RectF; */
    public Object M;
    /** Landroid/graphics/Matrix; */
    public Object N;
    /** Landroid/graphics/Matrix; */
    public Object O;
    public boolean P;
    /** Lcom/airbnb/lottie/h; */
    public Object e;
    /** LY5/e; */
    public Object i;
    public boolean j;
    public boolean k;
    public boolean l;
    /** Lcom/airbnb/lottie/D$c; */
    public Object m;
    /** Ljava/util/ArrayList; */
    public Object n;
    /** Landroid/animation/ValueAnimator$AnimatorUpdateListener; */
    public Object o;
    /** LQ5/b; */
    public Object p;
    public String q;
    /** LQ5/a; */
    public Object r;
    /** Lcom/airbnb/lottie/a; */
    public Object s;
    public boolean t;
    public boolean u;
    public boolean v;
    /** LU5/c; */
    public Object w;
    public int x;
    public boolean y;
    public boolean z;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        ((api.android.graphics.drawable.Drawable) self).$init();
        o0 = api.Y5.LottieValueAnimator.$allocate();
        ((api.Y5.LottieValueAnimator) o0).$init();
        ((api.com.airbnb.lottie.LottieDrawable) self).i = o0;
        i1 = 1;
        ((api.com.airbnb.lottie.LottieDrawable) self).j = i1;
        i2 = 0;
        o2 = null;
        ((api.com.airbnb.lottie.LottieDrawable) self).k = i2;
        ((api.com.airbnb.lottie.LottieDrawable) self).l = i2;
        o3 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
        ((api.com.airbnb.lottie.LottieDrawable) self).m = o3;
        o3 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o3).$init();
        ((api.com.airbnb.lottie.LottieDrawable) self).n = o3;
        o3 = api.com.airbnb.lottie.LottieDrawable$a.$allocate();
        ((api.com.airbnb.lottie.LottieDrawable$a) o3).$init(self);
        ((api.com.airbnb.lottie.LottieDrawable) self).o = o3;
        ((api.com.airbnb.lottie.LottieDrawable) self).u = i2;
        ((api.com.airbnb.lottie.LottieDrawable) self).v = i1;
        i1 = 255;
        ((api.com.airbnb.lottie.LottieDrawable) self).x = i1;
        o1 = api.com.airbnb.lottie.RenderMode.AUTOMATIC;
        ((api.com.airbnb.lottie.LottieDrawable) self).B = o1;
        ((api.com.airbnb.lottie.LottieDrawable) self).C = i2;
        o1 = api.android.graphics.Matrix.$allocate();
        ((api.android.graphics.Matrix) o1).$init();
        ((api.com.airbnb.lottie.LottieDrawable) self).D = o1;
        ((api.com.airbnb.lottie.LottieDrawable) self).P = i2;
        ((api.Y5.BaseLottieAnimator) o0).addUpdateListener(o3);
        return;
    }

    /** a(Lcom/airbnb/lottie/D;Lcom/airbnb/lottie/h;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).d0(arg2);
        return;
    }

    /** b(Lcom/airbnb/lottie/D;ILcom/airbnb/lottie/h;)V */
    public static void b(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).l0(arg2, arg3);
        return;
    }

    /** c(Lcom/airbnb/lottie/D;LR5/e;Ljava/lang/Object;LZ5/c;Lcom/airbnb/lottie/h;)V */
    public static void c(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).c0(arg2, arg3, arg4, arg5);
        return;
    }

    /** d(Lcom/airbnb/lottie/D;Lcom/airbnb/lottie/h;)V */
    public static void d(Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).e0(arg2);
        return;
    }

    /** e(Lcom/airbnb/lottie/D;ILcom/airbnb/lottie/h;)V */
    public static void e(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).g0(arg2, arg3);
        return;
    }

    /** f(Lcom/airbnb/lottie/D;FLcom/airbnb/lottie/h;)V */
    public static void f(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.airbnb.lottie.LottieDrawable) arg1).o0(Float.intBitsToFloat(bits1), arg3);
        return;
    }

    /** g(Lcom/airbnb/lottie/D;FLcom/airbnb/lottie/h;)V */
    public static void g(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.airbnb.lottie.LottieDrawable) arg1).i0(Float.intBitsToFloat(bits1), arg3);
        return;
    }

    /** h(Lcom/airbnb/lottie/D;ILcom/airbnb/lottie/h;)V */
    public static void h(Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).f0(arg2, arg3);
        return;
    }

    /** i(Lcom/airbnb/lottie/D;FLcom/airbnb/lottie/h;)V */
    public static void i(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        ((api.com.airbnb.lottie.LottieDrawable) arg1).n0(Float.intBitsToFloat(bits1), arg3);
        return;
    }

    /** j(Lcom/airbnb/lottie/D;Ljava/lang/String;Lcom/airbnb/lottie/h;)V */
    public static void j(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).h0(arg2, arg3);
        return;
    }

    /** k(Lcom/airbnb/lottie/D;IILcom/airbnb/lottie/h;)V */
    public static void k(Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).j0(arg2, arg3, arg4);
        return;
    }

    /** l(Lcom/airbnb/lottie/D;Ljava/lang/String;Lcom/airbnb/lottie/h;)V */
    public static void l(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).m0(arg2, arg3);
        return;
    }

    /** m(Lcom/airbnb/lottie/D;Ljava/lang/String;Lcom/airbnb/lottie/h;)V */
    public static void m(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) arg1).k0(arg2, arg3);
        return;
    }

    /** n(Lcom/airbnb/lottie/D;)LU5/c; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.com.airbnb.lottie.LottieDrawable) arg1).w;
        return arg1;
    }

    /** o(Lcom/airbnb/lottie/D;)LY5/e; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.com.airbnb.lottie.LottieDrawable) arg1).i;
        return arg1;
    }

    /** A()Z */
    public static int A(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) self).t;
        return i0;
    }

    /** A0(I)V */
    public static void A0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.A.$allocate();
                    ((api.com.airbnb.lottie.A) o1).$init(self, arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.Y5.LottieValueAnimator) o0).w(Float.intBitsToFloat(arg1));
                    return;
            }
        }
    }

    /** B()V */
    public static void B(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).g();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 2:
                    return;
            }
        }
    }

    /** B0(Z)V */
    public static void B0(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).k = arg1;
        return;
    }

    /** C(II)V */
    public static void C(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    i1 = 1;
                    if (o0 == null) { block = 7; continue; }
                case 1:
                    i0 = ((api.android.graphics.Bitmap) o0).getWidth();
                    if (i0 < arg1) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    i0 = ((api.android.graphics.Bitmap) o0).getHeight();
                    if (i0 >= arg2) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    i0 = ((api.android.graphics.Bitmap) o0).getWidth();
                    if (i0 > arg1) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    i0 = ((api.android.graphics.Bitmap) o0).getHeight();
                    if (i0 <= arg2) { block = 8; continue; }
                case 6:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    i2 = 0;
                    o2 = null;
                    oA1 = api.android.graphics.Bitmap.createBitmap(o0, i2, i2, arg1, arg2);
                    ((api.com.airbnb.lottie.LottieDrawable) self).E = oA1;
                    oA2 = ((api.com.airbnb.lottie.LottieDrawable) self).F;
                    ((api.android.graphics.Canvas) oA2).setBitmap(oA1);
                    ((api.com.airbnb.lottie.LottieDrawable) self).P = i1;
                    block = 8; continue;
                case 7:
                    o0 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    oA1 = api.android.graphics.Bitmap.createBitmap(arg1, arg2, o0);
                    ((api.com.airbnb.lottie.LottieDrawable) self).E = oA1;
                    oA2 = ((api.com.airbnb.lottie.LottieDrawable) self).F;
                    ((api.android.graphics.Canvas) oA2).setBitmap(oA1);
                    ((api.com.airbnb.lottie.LottieDrawable) self).P = i1;
                case 8:
                    return;
            }
        }
    }

    /** C0(Lcom/airbnb/lottie/b;)V */
    public static void C0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).p;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.Q5.ImageAssetManager) o0).d(arg1);
                case 2:
                    return;
            }
        }
    }

    /** D()V */
    public static void D(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).F;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).F = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).M = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).N = o0;
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).O = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).G = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).H = o0;
                    o0 = api.N5.LPaint.$allocate();
                    ((api.N5.LPaint) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).I = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).J = o0;
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).K = o0;
                    o0 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) o0).$init();
                    ((api.com.airbnb.lottie.LottieDrawable) self).L = o0;
                    return;
            }
        }
    }

    /** D0(Ljava/lang/String;)V */
    public static void D0(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).q = arg1;
        return;
    }

    /** E(Ljava/lang/String;)Landroid/graphics/Bitmap; */
    public static Object E(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).K();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.Q5.ImageAssetManager) o0).a(arg1);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** E0(Z)V */
    public static void E0(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).u = arg1;
        return;
    }

    /** F()Z */
    public static int F(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) self).v;
        return i0;
    }

    /** F0(I)V */
    public static void F0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.C.$allocate();
                    ((api.com.airbnb.lottie.C) o1).$init(self, arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = 0x3f7d70a4;
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i1));
                    ((api.Y5.LottieValueAnimator) o0).x(Float.intBitsToFloat(arg1));
                    return;
            }
        }
    }

    /** G()Lcom/airbnb/lottie/h; */
    public static Object G(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
        return o0;
    }

    /** G0(Ljava/lang/String;)V */
    public static void G0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.v.$allocate();
                    ((api.com.airbnb.lottie.v) o1).$init(self, arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).l(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.R5.Marker) o0).b);
                    i0 = Float.floatToRawIntBits(((api.R5.Marker) o0).c);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.com.airbnb.lottie.LottieDrawable) self).F0(iA1);
                    return;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot find marker with name ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** H()Landroid/content/Context; */
    public static Object H(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    i2 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o0 = ((api.android.view.View) o0).getContext();
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** H0(F)V */
    public static void H0(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.s.$allocate();
                    ((api.com.airbnb.lottie.s) o1).$init(self, Float.intBitsToFloat(bits1));
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o0).p());
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    i2 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o2).f());
                    bits1 = Float.floatToRawIntBits(api.Y5.MiscUtils.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits1)));
                    ((api.Y5.LottieValueAnimator) o1).x(Float.intBitsToFloat(bits1));
                    return;
            }
        }
    }

    /** I()LQ5/a; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).r;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.Q5.FontAssetManager.$allocate();
                    o1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).s;
                    ((api.Q5.FontAssetManager) o0).$init(o1, o2);
                    ((api.com.airbnb.lottie.LottieDrawable) self).r = o0;
                case 4:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).r;
                    return o0;
            }
        }
    }

    /** I0(II)V */
    public static void I0(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.B.$allocate();
                    ((api.com.airbnb.lottie.B) o1).$init(self, arg1, arg2);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    i1 = 0x3f7d70a4;
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) + Float.intBitsToFloat(i1));
                    ((api.Y5.LottieValueAnimator) o0).y(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2));
                    return;
            }
        }
    }

    /** J()I */
    public static int J(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = Float.floatToRawIntBits(((api.Y5.LottieValueAnimator) o0).i());
        i0 = (int) Float.intBitsToFloat(i0);
        return i0;
    }

    /** J0(Ljava/lang/String;)V */
    public static void J0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.q.$allocate();
                    ((api.com.airbnb.lottie.q) o1).$init(self, arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).l(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.R5.Marker) o0).b);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    i0 = Float.floatToRawIntBits(((api.R5.Marker) o0).c);
                    i0 = (int) Float.intBitsToFloat(i0);
                    i0 = i0 + iA1;
                    ((api.com.airbnb.lottie.LottieDrawable) self).I0(iA1, i0);
                    return;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot find marker with name ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** K()LQ5/b; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).p;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).H();
                    i0 = ((api.Q5.ImageAssetManager) o0).b(o2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    ((api.com.airbnb.lottie.LottieDrawable) self).p = o1;
                case 5:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).p;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = api.Q5.ImageAssetManager.$allocate();
                    o2 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    o3 = ((api.com.airbnb.lottie.LottieDrawable) self).q;
                    o4 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    o4 = ((api.com.airbnb.lottie.LottieComposition) o4).j();
                    ((api.Q5.ImageAssetManager) o0).$init(o2, o3, o1, o4);
                    ((api.com.airbnb.lottie.LottieDrawable) self).p = o0;
                case 7:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).p;
                    return o0;
            }
        }
    }

    /** K0(I)V */
    public static void K0(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.r.$allocate();
                    ((api.com.airbnb.lottie.r) o1).$init(self, arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).z(arg1);
                    return;
            }
        }
    }

    /** L()Ljava/lang/String; */
    public static Object L(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).q;
        return o0;
    }

    /** L0(Ljava/lang/String;)V */
    public static void L0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.w.$allocate();
                    ((api.com.airbnb.lottie.w) o1).$init(self, arg1);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).l(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = Float.floatToRawIntBits(((api.R5.Marker) o0).b);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.com.airbnb.lottie.LottieDrawable) self).K0(iA1);
                    return;
                case 4:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Cannot find marker with name ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ".";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
            }
        }
    }

    /** M(Ljava/lang/String;)Lcom/airbnb/lottie/E; */
    public static Object M(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).j();
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.airbnb.lottie.LottieImageAsset.class);
                    return arg1;
            }
        }
    }

    /** M0(F)V */
    public static void M0(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.y.$allocate();
                    ((api.com.airbnb.lottie.y) o1).$init(self, Float.intBitsToFloat(bits1));
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o0).p());
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    i1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o1).f());
                    bits1 = Float.floatToRawIntBits(api.Y5.MiscUtils.i(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(bits1)));
                    bits1 = (int) Float.intBitsToFloat(bits1);
                    ((api.com.airbnb.lottie.LottieDrawable) self).K0(bits1);
                    return;
            }
        }
    }

    /** N()Z */
    public static int N(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) self).u;
        return i0;
    }

    /** N0(Z)V */
    public static void N0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).z;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.airbnb.lottie.LottieDrawable) self).z = arg1;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.U5.CompositionLayer) o0).J(arg1);
                case 4:
                    return;
            }
        }
    }

    /** O()F */
    public static float O(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = Float.floatToRawIntBits(((api.Y5.LottieValueAnimator) o0).k());
        return Float.intBitsToFloat(i0);
    }

    /** O0(Z)V */
    public static void O0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.airbnb.lottie.LottieDrawable) self).y = arg1;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.airbnb.lottie.LottieComposition) o0).v(arg1);
                case 2:
                    return;
            }
        }
    }

    /** P()F */
    public static float P(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = Float.floatToRawIntBits(((api.Y5.LottieValueAnimator) o0).l());
        return Float.intBitsToFloat(i0);
    }

    /** P0(F)V */
    public static void P0(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.z.$allocate();
                    ((api.com.airbnb.lottie.z) o1).$init(self, Float.intBitsToFloat(bits1));
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o0 = "Drawable#setProgress";
                    api.com.airbnb.lottie.c.a(o0);
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    bits1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieComposition) o2).h(Float.intBitsToFloat(bits1)));
                    ((api.Y5.LottieValueAnimator) o1).w(Float.intBitsToFloat(bits1));
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }

    /** Q()Lcom/airbnb/lottie/M; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).n();
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** Q0(Lcom/airbnb/lottie/P;)V */
    public static void Q0(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).B = arg1;
        ((api.com.airbnb.lottie.LottieDrawable) self).v();
        return;
    }

    /** R()F */
    public static float R(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = Float.floatToRawIntBits(((api.Y5.LottieValueAnimator) o0).h());
        return Float.intBitsToFloat(i0);
    }

    /** R0(I)V */
    public static void R0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        ((api.android.animation.ValueAnimator) o0).setRepeatCount(arg1);
        return;
    }

    /** S()Lcom/airbnb/lottie/P; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).C;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.RenderMode.SOFTWARE;
                    block = 3; continue;
                case 2:
                    o0 = api.com.airbnb.lottie.RenderMode.HARDWARE;
                case 3:
                    return o0;
            }
        }
    }

    /** S0(I)V */
    public static void S0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        ((api.Y5.LottieValueAnimator) o0).setRepeatMode(arg1);
        return;
    }

    /** T()I */
    public static int T(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = ((api.android.animation.ValueAnimator) o0).getRepeatCount();
        return i0;
    }

    /** T0(Z)V */
    public static void T0(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).l = arg1;
        return;
    }

    /** U()I */
    public static int U(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = ((api.android.animation.ValueAnimator) o0).getRepeatMode();
        return i0;
    }

    /** U0(F)V */
    public static void U0(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        ((api.Y5.LottieValueAnimator) o0).A(Float.intBitsToFloat(bits1));
        return;
    }

    /** V()F */
    public static float V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        i0 = Float.floatToRawIntBits(((api.Y5.LottieValueAnimator) o0).m());
        return Float.intBitsToFloat(i0);
    }

    /** V0(Ljava/lang/Boolean;)V */
    public static void V0(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
        ((api.com.airbnb.lottie.LottieDrawable) self).j = iA1;
        return;
    }

    /** W()Lcom/airbnb/lottie/S; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** W0(Lcom/airbnb/lottie/S;)V */
    public static void W0(Object self, Object arg1) throws Throwable {
        return;
    }

    /** X(Ljava/lang/String;Ljava/lang/String;)Landroid/graphics/Typeface; */
    public static Object X(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).I();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.Q5.FontAssetManager) o0).b(arg1, arg2);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** X0()Z */
    public static int X0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).c();
                    i0 = ((api.androidx.collection.SparseArrayCompat) o0).size();
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** Y()Z */
    public static int Y(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    o0 = ((api.android.view.View) o0).getParent();
                    i1 = (o0 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                    i0 = ((api.android.view.ViewGroup) o0).getClipChildren();
                    i0 = i0 ^ 1;
                    return i0;
                case 4:
                    return i2;
            }
        }
    }

    /** Z()Z */
    public static int Z(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.Y5.LottieValueAnimator) o0).isRunning();
                    return i0;
            }
        }
    }

    /** a0()Z */
    public static int a0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    i0 = ((api.Y5.LottieValueAnimator) o0).isRunning();
                    return i0;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).m;
                    o1 = api.com.airbnb.lottie.LottieDrawable$c.PLAY;
                    if (o0 == o1) { block = 6; continue; }
                case 3:
                    o1 = api.com.airbnb.lottie.LottieDrawable$c.RESUME;
                    if (o0 != o1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    i0 = 1;
                case 7:
                    return i0;
            }
        }
    }

    /** b0()Z */
    public static int b0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) self).A;
        return i0;
    }

    /** c0(LR5/e;Ljava/lang/Object;LZ5/c;Lcom/airbnb/lottie/h;)V */
    public static void c0(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).q(arg1, arg2, arg3);
        return;
    }

    /** d0(Lcom/airbnb/lottie/h;)V */
    public static void d0(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).q0();
        return;
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "Drawable#draw";
                    api.com.airbnb.lottie.c.a(o0);
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) self).l;
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    try {
                        i1 = ((api.com.airbnb.lottie.LottieDrawable) self).C;
                        if (i1 == 0) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        o1 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                        ((api.com.airbnb.lottie.LottieDrawable) self).s0(arg1, o1);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        ((api.com.airbnb.lottie.LottieDrawable) self).y(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    block = 10; continue;
                case 6:
                    o1 = "Lottie crashed in draw!";
                    api.Y5.Logger.b(o1, arg1);
                    block = 10; continue;
                case 7:
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) self).C;
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    ((api.com.airbnb.lottie.LottieDrawable) self).s0(arg1, o1);
                    block = 10; continue;
                case 9:
                    ((api.com.airbnb.lottie.LottieDrawable) self).y(arg1);
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.airbnb.lottie.LottieDrawable) self).P = iA1;
                    api.com.airbnb.lottie.c.b(o0);
                    return;
            }
        }
    }

    /** e0(Lcom/airbnb/lottie/h;)V */
    public static void e0(Object self, Object arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).u0();
        return;
    }

    /** f0(ILcom/airbnb/lottie/h;)V */
    public static void f0(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).A0(arg1);
        return;
    }

    /** g0(ILcom/airbnb/lottie/h;)V */
    public static void g0(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).F0(arg1);
        return;
    }

    /** getAlpha()I */
    public static int getAlpha(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) self).x;
        return i0;
    }

    /** getIntrinsicHeight()I */
    public static int getIntrinsicHeight(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).b();
                    i0 = ((api.android.graphics.Rect) o0).height();
                case 3:
                    return i0;
            }
        }
    }

    /** getIntrinsicWidth()I */
    public static int getIntrinsicWidth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = -1;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.airbnb.lottie.LottieComposition) o0).b();
                    i0 = ((api.android.graphics.Rect) o0).width();
                case 3:
                    return i0;
            }
        }
    }

    /** getOpacity()I */
    public static int getOpacity(Object self) throws Throwable {
        int i0 = 0;
        i0 = -3;
        return i0;
    }

    /** h0(Ljava/lang/String;Lcom/airbnb/lottie/h;)V */
    public static void h0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).G0(arg1);
        return;
    }

    /** i0(FLcom/airbnb/lottie/h;)V */
    public static void i0(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.airbnb.lottie.LottieDrawable) self).H0(Float.intBitsToFloat(bits1));
        return;
    }

    /** invalidateDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void invalidateDrawable(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).invalidateDrawable(self);
                    return;
            }
        }
    }

    /** invalidateSelf()V */
    public static void invalidateSelf(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).P;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    ((api.com.airbnb.lottie.LottieDrawable) self).P = i0;
                    o0 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable$Callback) o0).invalidateDrawable(self);
                case 4:
                    return;
            }
        }
    }

    /** isRunning()Z */
    public static int isRunning(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.airbnb.lottie.LottieDrawable) self).Z();
        return i0;
    }

    /** j0(IILcom/airbnb/lottie/h;)V */
    public static void j0(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).I0(arg1, arg2);
        return;
    }

    /** k0(Ljava/lang/String;Lcom/airbnb/lottie/h;)V */
    public static void k0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).J0(arg1);
        return;
    }

    /** l0(ILcom/airbnb/lottie/h;)V */
    public static void l0(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).K0(arg1);
        return;
    }

    /** m0(Ljava/lang/String;Lcom/airbnb/lottie/h;)V */
    public static void m0(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).L0(arg1);
        return;
    }

    /** n0(FLcom/airbnb/lottie/h;)V */
    public static void n0(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.airbnb.lottie.LottieDrawable) self).M0(Float.intBitsToFloat(bits1));
        return;
    }

    /** o0(FLcom/airbnb/lottie/h;)V */
    public static void o0(Object self, float arg1, Object arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.com.airbnb.lottie.LottieDrawable) self).P0(Float.intBitsToFloat(bits1));
        return;
    }

    /** p(Landroid/animation/Animator$AnimatorListener;)V */
    public static void p(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        ((api.Y5.BaseLottieAnimator) o0).addListener(arg1);
        return;
    }

    /** p0()V */
    public static void p0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).o();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 2:
                    return;
            }
        }
    }

    /** q(LR5/e;Ljava/lang/Object;LZ5/c;)V */
    public static void q(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.t.$allocate();
                    ((api.com.airbnb.lottie.t) o1).$init(self, arg1, arg2, arg3);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    o1 = api.R5.KeyPath.c;
                    if (arg1 != o1) { block = 4; continue; }
                case 3:
                    ((api.U5.CompositionLayer) o0).g(arg2, arg3);
                    block = 10; continue;
                case 4:
                    o0 = ((api.R5.KeyPath) arg1).d();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.R5.KeyPath) arg1).d();
                    ((api.R5.KeyPathElement) arg1).g(arg2, arg3);
                    block = 10; continue;
                case 6:
                    arg1 = ((api.com.airbnb.lottie.LottieDrawable) self).t0(arg1);
                    i0 = 0;
                    o0 = null;
                case 7:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 9; continue; }
                case 8:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.R5.KeyPath.class);
                    o1 = ((api.R5.KeyPath) o1).d();
                    ((api.R5.KeyPathElement) o1).g(arg2, arg3);
                    i0 = i0 + 1;
                    block = 7; continue;
                case 9:
                    iA1 = ((api.java.util.List) arg1).isEmpty();
                    iA1 = iA1 ^ 1;
                    if (iA1 == 0) { block = 12; continue; }
                case 10:
                    ((api.com.airbnb.lottie.LottieDrawable) self).invalidateSelf();
                    arg1 = api.com.airbnb.lottie.LottieProperty.E;
                    if (arg2 != arg1) { block = 12; continue; }
                case 11:
                    iA1 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).R());
                    ((api.com.airbnb.lottie.LottieDrawable) self).P0(Float.intBitsToFloat(iA1));
                case 12:
                    return;
            }
        }
    }

    /** q0()V */
    public static void q0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.x.$allocate();
                    ((api.com.airbnb.lottie.x) o1).$init(self);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    ((api.com.airbnb.lottie.LottieDrawable) self).v();
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).r();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).T();
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).p();
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                    block = 7; continue;
                case 6:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.PLAY;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 7:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).r();
                    if (i0 != 0) { block = 13; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).V());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 10; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).P());
                    block = 11; continue;
                case 10:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).O());
                case 11:
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.com.airbnb.lottie.LottieDrawable) self).A0(i0);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).g();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 13:
                    return;
            }
        }
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).j;
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).k;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }

    /** r0(Landroid/animation/Animator$AnimatorListener;)V */
    public static void r0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
        ((api.Y5.BaseLottieAnimator) o0).removeListener(arg1);
        return;
    }

    /** s()V */
    public static void s(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = api.U5.CompositionLayer.$allocate();
                    o2 = api.W5.LayerParser.b(o0);
                    o3 = ((api.com.airbnb.lottie.LottieComposition) o0).k();
                    ((api.U5.CompositionLayer) o1).$init(self, o2, o3, o0);
                    ((api.com.airbnb.lottie.LottieDrawable) self).w = o1;
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).z;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.U5.CompositionLayer) o1).J(i0);
                case 4:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) self).v;
                    ((api.U5.CompositionLayer) o0).O(i1);
                    return;
            }
        }
    }

    /** s0(Landroid/graphics/Canvas;LU5/c;)V */
    public static void s0(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l3 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 == null) { block = 14; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    block = 14; continue;
                case 3:
                    ((api.com.airbnb.lottie.LottieDrawable) self).D();
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).N;
                    ((api.android.graphics.Canvas) arg1).getMatrix(o0);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).G;
                    ((api.android.graphics.Canvas) arg1).getClipBounds(o0);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).G;
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).H;
                    ((api.com.airbnb.lottie.LottieDrawable) self).w(o0, o1);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).N;
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).H;
                    ((api.android.graphics.Matrix) o0).mapRect(o1);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).H;
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).G;
                    ((api.com.airbnb.lottie.LottieDrawable) self).x(o0, o1);
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).v;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    i2 = ((api.com.airbnb.lottie.LottieDrawable) self).getIntrinsicWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.com.airbnb.lottie.LottieDrawable) self).getIntrinsicHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.RectF) o0).set(Float.intBitsToFloat(i4), Float.intBitsToFloat(i4), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    block = 6; continue;
                case 5:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    i2 = 0;
                    o2 = null;
                    ((api.U5.CompositionLayer) arg2).e(o0, o2, i1);
                case 6:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).N;
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    ((api.android.graphics.Matrix) o0).mapRect(o2);
                    o0 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i2 = ((api.android.graphics.Rect) o0).width();
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = ((api.com.airbnb.lottie.LottieDrawable) self).getIntrinsicWidth();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i3));
                    i0 = ((api.android.graphics.Rect) o0).height();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i3 = ((api.com.airbnb.lottie.LottieDrawable) self).getIntrinsicHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    o3 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    ((api.com.airbnb.lottie.LottieDrawable) self).v0(o3, Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    i3 = ((api.com.airbnb.lottie.LottieDrawable) self).Y();
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    o3 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    o4 = ((api.com.airbnb.lottie.LottieDrawable) self).G;
                    i5 = ((api.android.graphics.Rect) o4).left;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = ((api.android.graphics.Rect) o4).top;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = ((api.android.graphics.Rect) o4).right;
                    i7 = Float.floatToRawIntBits((float) i7);
                    i4 = ((api.android.graphics.Rect) o4).bottom;
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.graphics.RectF) o3).intersect(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i4));
                case 8:
                    o3 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    i3 = Float.floatToRawIntBits(((api.android.graphics.RectF) o3).width());
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l3)));
                    i3 = (int) Double.longBitsToDouble(l3);
                    o4 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o4).height());
                    l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l4 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l4)));
                    i4 = (int) Double.longBitsToDouble(l4);
                    if (i3 == 0) { block = 14; continue; }
                case 9:
                    if (i4 != 0) { block = 11; continue; }
                case 10:
                    block = 14; continue;
                case 11:
                    ((api.com.airbnb.lottie.LottieDrawable) self).C(i3, i4);
                    i5 = ((api.com.airbnb.lottie.LottieDrawable) self).P;
                    if (i5 == 0) { block = 13; continue; }
                case 12:
                    o5 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    o6 = ((api.com.airbnb.lottie.LottieDrawable) self).N;
                    ((api.android.graphics.Matrix) o5).set(o6);
                    o5 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    ((api.android.graphics.Matrix) o5).preScale(Float.intBitsToFloat(i2), Float.intBitsToFloat(i0));
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    i5 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).left);
                    i5 = Float.floatToRawIntBits(-Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).top);
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    ((api.android.graphics.Matrix) o0).postTranslate(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    ((api.android.graphics.Bitmap) o0).eraseColor(i1);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).F;
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    i5 = ((api.com.airbnb.lottie.LottieDrawable) self).x;
                    ((api.U5.BaseLayer) arg2).h(o0, o2, i5);
                    arg2 = ((api.com.airbnb.lottie.LottieDrawable) self).N;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).O;
                    ((api.android.graphics.Matrix) arg2).invert(o0);
                    arg2 = ((api.com.airbnb.lottie.LottieDrawable) self).O;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).L;
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).M;
                    ((api.android.graphics.Matrix) arg2).mapRect(o0, o2);
                    arg2 = ((api.com.airbnb.lottie.LottieDrawable) self).L;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).K;
                    ((api.com.airbnb.lottie.LottieDrawable) self).x(arg2, o0);
                case 13:
                    arg2 = ((api.com.airbnb.lottie.LottieDrawable) self).J;
                    ((api.android.graphics.Rect) arg2).set(i1, i1, i3, i4);
                    arg2 = ((api.com.airbnb.lottie.LottieDrawable) self).E;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).J;
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).K;
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).I;
                    ((api.android.graphics.Canvas) arg1).drawBitmap(arg2, o0, o1, o2);
                case 14:
                    return;
            }
        }
    }

    /** scheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V */
    public static void scheduleDrawable(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).scheduleDrawable(self, arg2, arg3);
                    return;
            }
        }
    }

    /** setAlpha(I)V */
    public static void setAlpha(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).x = arg1;
        ((api.com.airbnb.lottie.LottieDrawable) self).invalidateSelf();
        return;
    }

    /** setColorFilter(Landroid/graphics/ColorFilter;)V */
    public static void setColorFilter(Object self, Object arg1) throws Throwable {
        arg1 = "Use addColorFilter instead.";
        api.Y5.Logger.c(arg1);
        return;
    }

    /** setVisible(ZZ)Z */
    public static int setVisible(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    i0 = i0 ^ 1;
                    arg2 = ((api.android.graphics.drawable.Drawable) self).$parent$setVisible(arg1, arg2);
                    if (arg1 == 0) { block = 5; continue; }
                case 1:
                    oA1 = ((api.com.airbnb.lottie.LottieDrawable) self).m;
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.PLAY;
                    if (oA1 != o0) { block = 3; continue; }
                case 2:
                    ((api.com.airbnb.lottie.LottieDrawable) self).q0();
                    block = 9; continue;
                case 3:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.RESUME;
                    if (oA1 != o0) { block = 9; continue; }
                case 4:
                    ((api.com.airbnb.lottie.LottieDrawable) self).u0();
                    block = 9; continue;
                case 5:
                    oA1 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    arg1 = ((api.Y5.LottieValueAnimator) oA1).isRunning();
                    if (arg1 == 0) { block = 7; continue; }
                case 6:
                    ((api.com.airbnb.lottie.LottieDrawable) self).p0();
                    oA1 = api.com.airbnb.lottie.LottieDrawable$c.RESUME;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = oA1;
                    block = 9; continue;
                case 7:
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    oA1 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = oA1;
                case 9:
                    return arg2;
            }
        }
    }

    /** start()V */
    public static void start(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    i1 = (o0 instanceof api.android.view.View ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.android.view.View.class);
                    i0 = ((api.android.view.View) o0).isInEditMode();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.com.airbnb.lottie.LottieDrawable) self).q0();
                    return;
            }
        }
    }

    /** stop()V */
    public static void stop(Object self) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).B();
        return;
    }

    /** t()V */
    public static void t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).cancel();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 2:
                    return;
            }
        }
    }

    /** t0(LR5/e;)Ljava/util/List; */
    public static Object t0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = "Cannot resolve KeyPath. Composition is not set yet.";
                    api.Y5.Logger.c(arg1);
                    arg1 = api.java.util.Collections.emptyList();
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    o2 = api.R5.KeyPath.$allocate();
                    i3 = 0;
                    o3 = null;
                    o4 = new api.java.lang.String[i3];
                    ((api.R5.KeyPath) o2).$init(o4);
                    ((api.U5.BaseLayer) o1).c(arg1, i3, o0, o2);
                    return o0;
            }
        }
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    i0 = ((api.Y5.LottieValueAnimator) o0).isRunning();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).cancel();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    ((api.com.airbnb.lottie.LottieDrawable) self).e = o0;
                    ((api.com.airbnb.lottie.LottieDrawable) self).w = o0;
                    ((api.com.airbnb.lottie.LottieDrawable) self).p = o0;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).f();
                    ((api.com.airbnb.lottie.LottieDrawable) self).invalidateSelf();
                    return;
            }
        }
    }

    /** u0()V */
    public static void u0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    o1 = api.com.airbnb.lottie.u.$allocate();
                    ((api.com.airbnb.lottie.u) o1).$init(self);
                    ((api.java.util.ArrayList) o0).add(o1);
                    return;
                case 2:
                    ((api.com.airbnb.lottie.LottieDrawable) self).v();
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).r();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).T();
                    if (i0 != 0) { block = 7; continue; }
                case 4:
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).t();
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                    block = 7; continue;
                case 6:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.RESUME;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 7:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).r();
                    if (i0 != 0) { block = 13; continue; }
                case 8:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).V());
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 >= 0) { block = 10; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).P());
                    block = 11; continue;
                case 10:
                    i0 = Float.floatToRawIntBits(((api.com.airbnb.lottie.LottieDrawable) self).O());
                case 11:
                    i0 = (int) Float.intBitsToFloat(i0);
                    ((api.com.airbnb.lottie.LottieDrawable) self).A0(i0);
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o0).g();
                    i0 = ((api.android.graphics.drawable.Drawable) self).isVisible();
                    if (i0 != 0) { block = 13; continue; }
                case 12:
                    o0 = api.com.airbnb.lottie.LottieDrawable$c.NONE;
                    ((api.com.airbnb.lottie.LottieDrawable) self).m = o0;
                case 13:
                    return;
            }
        }
    }

    /** unscheduleDrawable(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V */
    public static void unscheduleDrawable(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.android.graphics.drawable.Drawable$Callback) arg1).unscheduleDrawable(self, arg2);
                    return;
            }
        }
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).B;
                    i2 = api.android.os.Build$VERSION.SDK_INT;
                    i3 = ((api.com.airbnb.lottie.LottieComposition) o0).q();
                    i0 = ((api.com.airbnb.lottie.LottieComposition) o0).m();
                    i0 = ((api.com.airbnb.lottie.RenderMode) o1).useSoftwareRendering(i2, i3, i0);
                    ((api.com.airbnb.lottie.LottieDrawable) self).C = i0;
                    return;
            }
        }
    }

    /** v0(Landroid/graphics/RectF;FF)V */
    public static void v0(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(bits2));
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).top);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits3));
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).right);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(bits2));
        bits2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).bottom);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits3));
        ((api.android.graphics.RectF) arg1).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(bits2));
        return;
    }

    /** w(Landroid/graphics/Rect;Landroid/graphics/RectF;)V */
    public static void w(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        i0 = ((api.android.graphics.Rect) arg1).left;
        i0 = Float.floatToRawIntBits((float) i0);
        i1 = ((api.android.graphics.Rect) arg1).top;
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = ((api.android.graphics.Rect) arg1).right;
        i2 = Float.floatToRawIntBits((float) i2);
        iA1 = ((api.android.graphics.Rect) arg1).bottom;
        iA1 = Float.floatToRawIntBits((float) iA1);
        ((api.android.graphics.RectF) arg2).set(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(iA1));
        return;
    }

    /** w0(Z)V */
    public static void w0(Object self, int arg1) throws Throwable {
        ((api.com.airbnb.lottie.LottieDrawable) self).A = arg1;
        return;
    }

    /** x(Landroid/graphics/RectF;Landroid/graphics/Rect;)V */
    public static void x(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L, l2 = 0L, l3 = 0L;
        i0 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).left);
        l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
        l0 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l0)));
        i0 = (int) Double.longBitsToDouble(l0);
        i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).top);
        l1 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i1));
        l1 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l1)));
        i1 = (int) Double.longBitsToDouble(l1);
        i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).right);
        l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i2));
        l2 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l2)));
        i2 = (int) Double.longBitsToDouble(l2);
        iA1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg1).bottom);
        l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
        l3 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l3)));
        iA1 = (int) Double.longBitsToDouble(l3);
        ((api.android.graphics.Rect) arg2).set(i0, i1, i2, iA1);
        return;
    }

    /** x0(Z)V */
    public static void x0(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).v;
                    if (arg1 == i0) { block = 4; continue; }
                case 1:
                    ((api.com.airbnb.lottie.LottieDrawable) self).v = arg1;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.U5.CompositionLayer) o0).O(arg1);
                case 3:
                    ((api.com.airbnb.lottie.LottieDrawable) self).invalidateSelf();
                case 4:
                    return;
            }
        }
    }

    /** y(Landroid/graphics/Canvas;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).w;
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    ((api.android.graphics.Matrix) o2).reset();
                    o2 = ((api.android.graphics.drawable.Drawable) self).getBounds();
                    i3 = ((api.android.graphics.Rect) o2).isEmpty();
                    if (i3 != 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.graphics.Rect) o2).width();
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = ((api.com.airbnb.lottie.LottieComposition) o1).b();
                    i4 = ((api.android.graphics.Rect) o4).width();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i4));
                    i2 = ((api.android.graphics.Rect) o2).height();
                    i2 = Float.floatToRawIntBits((float) i2);
                    o1 = ((api.com.airbnb.lottie.LottieComposition) o1).b();
                    i1 = ((api.android.graphics.Rect) o1).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i1));
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    ((api.android.graphics.Matrix) o1).preScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                case 5:
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).D;
                    i2 = ((api.com.airbnb.lottie.LottieDrawable) self).x;
                    ((api.U5.BaseLayer) o0).h(arg1, o1, i2);
                case 6:
                    return;
            }
        }
    }

    /** y0(Lcom/airbnb/lottie/h;)Z */
    public static int y0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    i0 = 1;
                    ((api.com.airbnb.lottie.LottieDrawable) self).P = i0;
                    ((api.com.airbnb.lottie.LottieDrawable) self).u();
                    ((api.com.airbnb.lottie.LottieDrawable) self).e = arg1;
                    ((api.com.airbnb.lottie.LottieDrawable) self).s();
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    ((api.Y5.LottieValueAnimator) o1).v(arg1);
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).i;
                    i1 = Float.floatToRawIntBits(((api.Y5.LottieValueAnimator) o1).getAnimatedFraction());
                    ((api.com.airbnb.lottie.LottieDrawable) self).P0(Float.intBitsToFloat(i1));
                    o1 = api.java.util.ArrayList.$allocate();
                    o2 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    ((api.java.util.ArrayList) o1).$init(o2);
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 7; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.airbnb.lottie.LottieDrawable$b.class);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    ((api.com.airbnb.lottie.LottieDrawable$b) o2).a(arg1);
                case 6:
                    ((api.java.util.Iterator) o1).remove();
                    block = 3; continue;
                case 7:
                    o1 = ((api.com.airbnb.lottie.LottieDrawable) self).n;
                    ((api.java.util.ArrayList) o1).clear();
                    i1 = ((api.com.airbnb.lottie.LottieDrawable) self).y;
                    ((api.com.airbnb.lottie.LottieComposition) arg1).v(i1);
                    ((api.com.airbnb.lottie.LottieDrawable) self).v();
                    arg1 = ((api.android.graphics.drawable.Drawable) self).getCallback();
                    i1 = (arg1 instanceof api.android.widget.ImageView ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.ImageView.class);
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.ImageView) arg1).setImageDrawable(o1);
                    ((api.android.widget.ImageView) arg1).setImageDrawable(self);
                case 9:
                    return i0;
            }
        }
    }

    /** z(Z)V */
    public static void z(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.airbnb.lottie.LottieDrawable) self).t;
                    if (i0 != arg1) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    ((api.com.airbnb.lottie.LottieDrawable) self).t = arg1;
                    oA1 = ((api.com.airbnb.lottie.LottieDrawable) self).e;
                    if (oA1 == null) { block = 4; continue; }
                case 3:
                    ((api.com.airbnb.lottie.LottieDrawable) self).s();
                case 4:
                    return;
            }
        }
    }

    /** z0(Lcom/airbnb/lottie/a;)V */
    public static void z0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.airbnb.lottie.LottieDrawable) self).s = arg1;
                    o0 = ((api.com.airbnb.lottie.LottieDrawable) self).r;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.Q5.FontAssetManager) o0).c(arg1);
                case 2:
                    return;
            }
        }
    }
}
