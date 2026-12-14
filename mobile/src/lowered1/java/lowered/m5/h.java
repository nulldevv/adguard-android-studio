package lowered.m5;

/** m5.h */
public final class h {
    /** Lm5/h$a; */
    public static Object v;
    /** Ljava/util/List; */
    public Object a;
    public int b;
    public float c;
    public int d;
    public float e;
    public float f;
    /** Landroid/graphics/Typeface; */
    public Object g;
    public int h;
    public float i;
    public float j;
    /** Lkotlin/jvm/functions/Function1; */
    public Object k;
    public int l;
    public boolean m;
    /** Lm5/i; */
    public Object n;
    public float o;
    public float p;
    /** Landroid/graphics/Rect; */
    public Object q;
    public int r;
    /** Landroid/graphics/Paint; */
    public Object s;
    /** Landroid/graphics/Paint; */
    public Object t;
    /** Landroid/graphics/Paint; */
    public Object u;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m5.h$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m5.h$a) o0).$init(o1);
        api.m5.h.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/util/List;IFIFFLandroid/graphics/Typeface;IFFLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, float arg4, int arg5, float arg6, float arg7, Object arg8, int arg9, float arg10, float arg11, Object arg12) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits10 = Float.floatToRawIntBits(arg10);
        int bits11 = Float.floatToRawIntBits(arg11);
        Object o0 = null, oA3 = null, oA4 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "points";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "labelTextTypeface";
                    api.kotlin.jvm.internal.p.g(arg8, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.m5.h) self).a = arg2;
                    ((api.m5.h) self).b = arg3;
                    ((api.m5.h) self).c = Float.intBitsToFloat(bits4);
                    ((api.m5.h) self).d = arg5;
                    ((api.m5.h) self).e = Float.intBitsToFloat(bits6);
                    ((api.m5.h) self).f = Float.intBitsToFloat(bits7);
                    ((api.m5.h) self).g = arg8;
                    ((api.m5.h) self).h = arg9;
                    ((api.m5.h) self).i = Float.intBitsToFloat(bits10);
                    ((api.m5.h) self).j = Float.intBitsToFloat(bits11);
                    ((api.m5.h) self).k = arg12;
                    arg2 = api.k3.a.a;
                    iA2 = ((api.k3.a) arg2).g();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.m5.g.a(arg1);
                    block = 8; continue;
                case 2:
                    arg2 = "window";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(arg2);
                    iA2 = (arg1 instanceof api.android.view.WindowManager ? 1 : 0);
                    bits4 = 0;
                    oA4 = null;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.WindowManager.class);
                    block = 5; continue;
                case 4:
                    arg1 = oA4;
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg1 = ((api.android.view.WindowManager) arg1).getDefaultDisplay();
                    block = 8; continue;
                case 7:
                    arg1 = oA4;
                case 8:
                    if (arg1 == null) { block = 10; continue; }
                case 9:
                    iA1 = Float.floatToRawIntBits(((api.android.view.Display) arg1).getRefreshRate());
                    iA2 = 2;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    block = 11; continue;
                case 10:
                    iA1 = 30;
                case 11:
                    ((api.m5.h) self).l = iA1;
                    arg2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) arg2).$init();
                    ((api.m5.h) self).q = arg2;
                    ((api.m5.h) self).r = iA1;
                    arg1 = api.android.graphics.Paint.$allocate();
                    iA2 = 1;
                    ((api.android.graphics.Paint) arg1).$init(iA2);
                    ((api.android.graphics.Paint) arg1).setColor(arg3);
                    oA3 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) arg1).setStyle(oA3);
                    arg3 = 0x3f800000;
                    ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(arg3));
                    ((api.m5.h) self).s = arg1;
                    arg1 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) arg1).$init(iA2);
                    ((api.android.graphics.Paint) arg1).setColor(arg9);
                    oA3 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) arg1).setStyle(oA3);
                    ((api.android.graphics.Paint) arg1).setStrokeWidth(Float.intBitsToFloat(bits10));
                    ((api.m5.h) self).t = arg1;
                    arg1 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) arg1).$init(iA2);
                    ((api.android.graphics.Paint) arg1).setTypeface(arg8);
                    ((api.android.graphics.Paint) arg1).setColor(arg5);
                    ((api.android.graphics.Paint) arg1).setTextSize(Float.intBitsToFloat(bits6));
                    ((api.m5.h) self).u = arg1;
                    return;
            }
        }
    }

    /** a(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z */
    public static int a(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "fullDrawingRect";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.m5.h) self).n;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = "labelPoints";
                    i3 = 0;
                    o3 = null;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.x(o2);
                    o0 = o3;
                case 4:
                    o0 = ((api.m5.i) o0).b();
                    o0 = ((api.m5.a) o0).a();
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    i0 = ((api.android.graphics.Rect) arg2).top;
                    i6 = Float.floatToRawIntBits((float) i0);
                    o0 = ((api.m5.h) self).n;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.p.x(o2);
                    o0 = o3;
                case 6:
                    o0 = ((api.m5.i) o0).b();
                    o0 = ((api.m5.a) o0).a();
                    i7 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    i0 = ((api.android.graphics.Rect) arg2).bottom;
                    i8 = Float.floatToRawIntBits((float) i0);
                    o9 = ((api.m5.h) self).t;
                    o4 = arg1;
                    ((api.android.graphics.Canvas) o4).drawLine(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9);
                    o0 = ((api.m5.h) self).a;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.e7.n.class);
                    o5 = ((api.e7.n) o5).d();
                    o6 = ((api.m5.h) self).n;
                    if (o6 != null) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.p.x(o2);
                    o6 = o3;
                case 10:
                    o6 = ((api.m5.i) o6).a();
                    i5 = api.kotlin.jvm.internal.p.b(o5, o6);
                    if (i5 == 0) { block = 7; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o4 = o3;
                case 13:
                    o4 = bridge.Runtime.cast(o4, api.e7.n.class);
                    if (o4 == null) { block = 20; continue; }
                case 14:
                    o0 = ((api.e7.n) o4).c();
                    o0 = bridge.Runtime.cast(o0, api.m5.a.class);
                    if (o0 == null) { block = 20; continue; }
                case 15:
                    o4 = ((api.m5.h) self).k;
                    if (o4 == null) { block = 17; continue; }
                case 16:
                    o0 = ((api.kotlin.jvm.functions.Function1) o4).invoke(o0);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    block = 18; continue;
                case 17:
                    o0 = o3;
                case 18:
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    ((api.m5.h) self).b(arg1, o0, arg2);
                case 20:
                    iA1 = ((api.m5.h) self).m;
                    if (iA1 == 0) { block = 33; continue; }
                case 21:
                    iA1 = ((api.m5.h) self).r;
                    if (iA1 != 0) { block = 23; continue; }
                case 22:
                    ((api.m5.h) self).m = i1;
                    return i1;
                case 23:
                    iA1 = iA1 + -1;
                    ((api.m5.h) self).r = iA1;
                    arg1 = ((api.m5.h) self).n;
                    if (arg1 != null) { block = 25; continue; }
                case 24:
                    api.kotlin.jvm.internal.p.x(o2);
                    arg1 = o3;
                case 25:
                    arg1 = ((api.m5.i) arg1).b();
                    arg2 = ((api.m5.h) self).n;
                    if (arg2 != null) { block = 27; continue; }
                case 26:
                    api.kotlin.jvm.internal.p.x(o2);
                    arg2 = o3;
                case 27:
                    arg2 = ((api.m5.i) arg2).b();
                    arg2 = ((api.m5.a) arg2).a();
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) arg2).floatValue());
                    i0 = Float.floatToRawIntBits(((api.m5.h) self).o);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i0));
                    arg2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA2));
                    ((api.m5.a) arg1).c(arg2);
                    arg1 = ((api.m5.h) self).n;
                    if (arg1 != null) { block = 29; continue; }
                case 28:
                    api.kotlin.jvm.internal.p.x(o2);
                    arg1 = o3;
                case 29:
                    arg1 = ((api.m5.i) arg1).b();
                    arg2 = ((api.m5.h) self).n;
                    if (arg2 != null) { block = 31; continue; }
                case 30:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 32; continue;
                case 31:
                    o3 = arg2;
                case 32:
                    arg2 = ((api.m5.i) o3).b();
                    arg2 = ((api.m5.a) arg2).b();
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) arg2).floatValue());
                    i0 = Float.floatToRawIntBits(((api.m5.h) self).p);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i0));
                    arg2 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA2));
                    ((api.m5.a) arg1).d(arg2);
                    iA1 = 1;
                    return iA1;
                case 33:
                    return i1;
            }
        }
    }

    /** b(Landroid/graphics/Canvas;Ljava/lang/String;Landroid/graphics/Rect;)V */
    public static void b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg2;
                    o2 = arg3;
                    o3 = ((api.m5.h) o0).n;
                    o4 = "labelPoints";
                    i5 = 0;
                    o5 = null;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.p.x(o4);
                    o3 = o5;
                case 2:
                    o3 = ((api.m5.i) o3).b();
                    o3 = ((api.m5.a) o3).a();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    o6 = ((api.m5.h) o0).n;
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.p.x(o4);
                    o6 = o5;
                case 4:
                    o4 = ((api.m5.i) o6).b();
                    o4 = ((api.m5.a) o4).b();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    o6 = ((api.m5.h) o0).u;
                    i6 = Float.floatToRawIntBits(api.m5.l.a(o1, o6));
                    o7 = ((api.m5.h) o0).u;
                    o8 = ((api.m5.h) o0).q;
                    i7 = Float.floatToRawIntBits(api.m5.l.b(o1, o7, o8));
                    i8 = 2;
                    i9 = Float.floatToRawIntBits((float) i8);
                    i10 = Float.floatToRawIntBits(((api.m5.h) o0).f);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i10));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i11));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i10));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i9));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i7));
                    i11 = Float.floatToRawIntBits(((api.m5.h) o0).c);
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) + Float.intBitsToFloat(i11));
                    i12 = ((api.android.graphics.Rect) o2).right;
                    i12 = Float.floatToRawIntBits((float) i12);
                    i10 = bridge.Runtime.cmpg(Float.intBitsToFloat(i10), Float.intBitsToFloat(i12));
                    if (i10 > 0) { block = 6; continue; }
                case 5:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i11));
                    block = 7; continue;
                case 6:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i7));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i11));
                case 7:
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i9));
                    i11 = ((api.android.graphics.Rect) o2).top;
                    i11 = Float.floatToRawIntBits((float) i11);
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    i12 = 1;
                    i15 = 0;
                    o15 = null;
                    if (i11 >= 0) { block = 9; continue; }
                case 8:
                    i11 = i12;
                    block = 10; continue;
                case 9:
                    i11 = i15;
                case 10:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i9));
                    i2 = ((api.android.graphics.Rect) o2).bottom;
                    i9 = Float.floatToRawIntBits((float) i2);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i9));
                    if (i4 <= 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    i12 = i15;
                case 13:
                    if (i11 == 0) { block = 16; continue; }
                case 14:
                    i2 = 0;
                    o2 = null;
                case 15:
                    i12 = i2;
                    block = 19; continue;
                case 16:
                    if (i12 == 0) { block = 18; continue; }
                case 17:
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i6));
                    block = 15; continue;
                case 18:
                    i12 = i10;
                case 19:
                    i13 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i7));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i12));
                    i2 = Float.floatToRawIntBits(((api.m5.h) o0).j);
                    o4 = ((api.m5.h) o0).s;
                    o10 = arg1;
                    i11 = i3;
                    i14 = i6;
                    i7 = i15;
                    i15 = i2;
                    i16 = i2;
                    o17 = o4;
                    ((api.android.graphics.Canvas) o10).drawRoundRect(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17);
                    o2 = "\n";
                    o1 = api.x3.e.e(o1, o2, i7, i8, o5);
                    o1 = api.f7.q.K0(o1);
                    i2 = ((api.java.util.List) o1).size();
                    i15 = i7;
                case 20:
                    if (i15 >= i2) { block = 22; continue; }
                case 21:
                    o4 = ((api.java.util.List) o1).get(i15);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i5 = Float.floatToRawIntBits(((api.m5.h) o0).f);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i8 = Float.floatToRawIntBits((float) i15);
                    o9 = ((api.java.util.List) o1).get(i15);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o10 = ((api.m5.h) o0).u;
                    i9 = Float.floatToRawIntBits(api.m5.l.a(o9, o10));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i9));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    o8 = ((api.m5.h) o0).u;
                    o8 = ((api.android.graphics.Paint) o8).getFontMetrics();
                    i8 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o8).descent);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    o8 = ((api.m5.h) o0).u;
                    o9 = arg1;
                    ((api.android.graphics.Canvas) o9).drawText(o4, Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), o8);
                    i15 = i15 + 1;
                    block = 20; continue;
                case 22:
                    return;
            }
        }
    }

    /** c(Ljava/util/List;FF)Lm5/e; */
    public static Object c(Object self, Object arg1, float arg2, float arg3) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long lA2 = 0L;
        o0 = api.f7.q.w0(arg1);
        o0 = bridge.Runtime.cast(o0, api.m5.e.class);
        o0 = ((api.m5.a) o0).a();
        i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
        o1 = api.f7.q.l0(arg1);
        o1 = bridge.Runtime.cast(o1, api.m5.e.class);
        o1 = ((api.m5.a) o1).a();
        i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits3));
        arg1 = api.f7.q.l0(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m5.e.class);
        arg1 = ((api.m5.a) arg1).a();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
        lA2 = (long) Float.intBitsToFloat(bits2);
        bits2 = Float.floatToRawIntBits((float) lA2);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(bits2));
        oA2 = api.m5.e.$allocate();
        oA3 = ((api.m5.h) self).f(Float.intBitsToFloat(iA1));
        api.kotlin.jvm.internal.p.d(oA3);
        bits3 = Float.floatToRawIntBits(((api.java.lang.Float) oA3).floatValue());
        ((api.m5.e) oA2).$init(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits3));
        return oA2;
    }

    /** d(Ljava/util/List;)F */
    public static float d(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.java.util.List) arg1).size();
        o1 = api.f7.q.w0(arg1);
        o1 = bridge.Runtime.cast(o1, api.m5.e.class);
        o1 = ((api.m5.a) o1).a();
        i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
        arg1 = api.f7.q.l0(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.m5.e.class);
        arg1 = ((api.m5.a) arg1).a();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(iA1));
        i0 = i0 + -1;
        iA1 = Float.floatToRawIntBits((float) i0);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(iA1));
        iA1 = 2;
        iA1 = Float.floatToRawIntBits((float) iA1);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(iA1));
        return Float.intBitsToFloat(i1);
    }

    /** e(FF)Le7/n; */
    public static Object e(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.h) self).a;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o2 = ((api.e7.n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.m5.e.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.m5.h) self).d(o1));
                    i2 = ((api.java.util.List) o1).size();
                    i3 = 0x7f7fffff;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o6 = o4;
                case 4:
                    if (i5 >= i2) { block = 10; continue; }
                case 5:
                    o7 = ((api.java.util.List) o1).get(i5);
                    o7 = bridge.Runtime.cast(o7, api.m5.e.class);
                    o8 = ((api.m5.a) o7).a();
                    i8 = Float.floatToRawIntBits(((api.java.lang.Number) o8).floatValue());
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(bits1));
                    i9 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i8)));
                    i10 = bridge.Runtime.cmpl(Float.intBitsToFloat(i9), Float.intBitsToFloat(i0));
                    if (i10 > 0) { block = 9; continue; }
                case 6:
                    i9 = bridge.Runtime.cmpl(Float.intBitsToFloat(i9), Float.intBitsToFloat(i3));
                    if (i9 <= 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o6 = o7;
                    i3 = i8;
                case 9:
                    i5 = i5 + 1;
                    block = 4; continue;
                case 10:
                    if (o6 != null) { block = 12; continue; }
                case 11:
                    return o4;
                case 12:
                    oA1 = ((api.m5.h) self).c(o1, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    oA2 = ((api.m5.a) oA1).a();
                    bits2 = Float.floatToRawIntBits(((api.java.lang.Number) oA2).floatValue());
                    o0 = api.f7.q.w0(o1);
                    o0 = bridge.Runtime.cast(o0, api.m5.e.class);
                    o0 = ((api.m5.a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 <= 0) { block = 14; continue; }
                case 13:
                    oA1 = api.f7.q.w0(o1);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.e.class);
                case 14:
                    oA2 = ((api.m5.a) oA1).a();
                    bits2 = Float.floatToRawIntBits(((api.java.lang.Number) oA2).floatValue());
                    o0 = api.f7.q.l0(o1);
                    o0 = bridge.Runtime.cast(o0, api.m5.e.class);
                    o0 = ((api.m5.a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 >= 0) { block = 16; continue; }
                case 15:
                    oA1 = api.f7.q.l0(o1);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.e.class);
                case 16:
                    oA2 = api.e7.n.$allocate();
                    ((api.e7.n) oA2).$init(o6, oA1);
                    return oA2;
            }
        }
    }

    /** f(F)Ljava/lang/Float; */
    public static Object f(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.h) self).a;
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    o2 = ((api.e7.n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.m5.e.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.m5.h$c.$allocate();
                    ((api.m5.h$c) o0).$init();
                    o0 = api.f7.q.S0(o1, o0);
                    o1 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o4 = o2;
                    o4 = bridge.Runtime.cast(o4, api.m5.e.class);
                    o4 = ((api.m5.a) o4).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(bits1));
                    if (i4 != 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = o3;
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.m5.e.class);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.m5.a) o2).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    block = 11; continue;
                case 10:
                    o1 = o3;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    return o1;
                case 13:
                    o1 = api.m5.e.$allocate();
                    i2 = -1;
                    ((api.m5.e) o1).$init(Float.intBitsToFloat(bits1), i2);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init(o0);
                    ((api.java.util.ArrayList) o4).add(o1);
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 1;
                    if (i5 <= i6) { block = 15; continue; }
                case 14:
                    o5 = api.m5.h$b.$allocate();
                    ((api.m5.h$b) o5).$init();
                    api.f7.q.B(o4, o5);
                case 15:
                    i1 = ((api.java.util.ArrayList) o4).indexOf(o1);
                    if (i1 != i2) { block = 17; continue; }
                case 16:
                    return o3;
                case 17:
                    if (i1 != 0) { block = 19; continue; }
                case 18:
                    oA1 = api.f7.q.l0(o0);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.e.class);
                    oA1 = ((api.m5.a) oA1).b();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    return oA1;
                case 19:
                    i2 = ((api.java.util.ArrayList) o4).size();
                    i2 = i2 - i6;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    oA1 = api.f7.q.w0(o0);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.e.class);
                    oA1 = ((api.m5.a) oA1).b();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    return oA1;
                case 21:
                    i2 = i1 + -1;
                    o2 = ((api.java.util.List) o0).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.m5.e.class);
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.m5.e.class);
                    o1 = ((api.m5.a) o0).b();
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    o3 = ((api.m5.a) o2).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    o0 = ((api.m5.a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o3 = ((api.m5.a) o2).a();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    o0 = ((api.m5.a) o2).b();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o2 = ((api.m5.a) o2).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(bits1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    oA1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    return oA1;
            }
        }
    }

    /** g(Landroid/view/MotionEvent;F)Z */
    public static int g(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.h) self).a;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 1;
                    if (arg1 == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i3 = 2;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    i2 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    ((api.m5.h) self).m = i1;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    arg1 = ((api.m5.h) self).e(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                    if (arg1 == null) { block = 12; continue; }
                case 8:
                    oA2 = api.m5.i.$allocate();
                    o1 = ((api.e7.n) arg1).c();
                    o1 = bridge.Runtime.cast(o1, api.m5.e.class);
                    arg1 = ((api.e7.n) arg1).d();
                    arg1 = bridge.Runtime.cast(arg1, api.m5.e.class);
                    ((api.m5.i) oA2).$init(o1, arg1);
                    ((api.m5.h) self).n = oA2;
                    return i0;
                case 9:
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    if (iA1 != i0) { block = 12; continue; }
                case 11:
                    ((api.m5.h) self).h();
                    return i0;
                case 12:
                    return i1;
            }
        }
    }

    /** h()V */
    public static void h(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.h) self).n;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i1 = 1;
                    ((api.m5.h) self).m = i1;
                    i1 = ((api.m5.h) self).l;
                    ((api.m5.h) self).r = i1;
                    i1 = 0;
                    o1 = null;
                    o2 = "labelPoints";
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.p.x(o2);
                    o0 = o1;
                case 3:
                    o0 = ((api.m5.i) o0).a();
                    o0 = ((api.m5.a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o3 = ((api.m5.h) self).n;
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.x(o2);
                    o3 = o1;
                case 5:
                    o3 = ((api.m5.i) o3).b();
                    o3 = ((api.m5.a) o3).a();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = ((api.m5.h) self).l;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    ((api.m5.h) self).o = Float.intBitsToFloat(i0);
                    o0 = ((api.m5.h) self).n;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.p.x(o2);
                    o0 = o1;
                case 7:
                    o0 = ((api.m5.i) o0).a();
                    o0 = ((api.m5.a) o0).b();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o3 = ((api.m5.h) self).n;
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.p.x(o2);
                    block = 10; continue;
                case 9:
                    o1 = o3;
                case 10:
                    o1 = ((api.m5.i) o1).b();
                    o1 = ((api.m5.a) o1).b();
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = ((api.m5.h) self).l;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    ((api.m5.h) self).p = Float.intBitsToFloat(i0);
                case 11:
                    return;
            }
        }
    }
}
