package lowered.m5;

/** m5.d */
public final class d {
    /** Lm5/h; */
    public Object A;
    /** Landroid/graphics/Paint; */
    public Object B;
    /** Landroid/graphics/Paint; */
    public Object C;
    /** Landroid/graphics/Paint; */
    public Object D;
    /** Landroid/graphics/Bitmap; */
    public Object E;
    /** Landroid/content/Context; */
    public Object a;
    /** Ljava/util/Collection; */
    public Object b;
    public float c;
    public int d;
    public boolean e;
    public float f;
    public float g;
    public float h;
    public int i;
    public float j;
    public float k;
    public float l;
    /** Landroid/graphics/Typeface; */
    public Object m;
    public int n;
    public int o;
    public float p;
    public float q;
    /** Lkotlin/jvm/functions/Function1; */
    public Object r;
    public String s;
    public String t;
    public int u;
    public float v;
    public float w;
    public float x;
    /** Landroid/graphics/Typeface; */
    public Object y;
    /** Ljava/util/ArrayList; */
    public Object z;

    /** <init>(Landroid/content/Context;Ljava/util/Collection;FIZFFFIFFFLandroid/graphics/Typeface;IIFFLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;IFFFLandroid/graphics/Typeface;)V */
    public static void initialize(Object self, Object arg1, Object arg2, float arg3, int arg4, int arg5, float arg6, float arg7, float arg8, int arg9, float arg10, float arg11, float arg12, Object arg13, int arg14, int arg15, float arg16, float arg17, Object arg18, Object arg19, Object arg20, int arg21, float arg22, float arg23, float arg24, Object arg25) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits6 = Float.floatToRawIntBits(arg6);
        int bits7 = Float.floatToRawIntBits(arg7);
        int bits8 = Float.floatToRawIntBits(arg8);
        int bits10 = Float.floatToRawIntBits(arg10);
        int bits11 = Float.floatToRawIntBits(arg11);
        int bits12 = Float.floatToRawIntBits(arg12);
        int bits16 = Float.floatToRawIntBits(arg16);
        int bits17 = Float.floatToRawIntBits(arg17);
        int bits22 = Float.floatToRawIntBits(arg22);
        int bits23 = Float.floatToRawIntBits(arg23);
        int bits24 = Float.floatToRawIntBits(arg24);
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        i3 = bits3;
        i4 = arg4;
        o5 = arg13;
        o6 = arg19;
        o7 = arg20;
        i8 = arg21;
        i9 = bits22;
        o10 = arg25;
        o11 = "context";
        api.kotlin.jvm.internal.p.g(arg1, o11);
        o11 = "points";
        api.kotlin.jvm.internal.p.g(arg2, o11);
        o11 = "labelTextTypeface";
        api.kotlin.jvm.internal.p.g(o5, o11);
        o11 = "legendStartText";
        api.kotlin.jvm.internal.p.g(o6, o11);
        o11 = "legendEndText";
        api.kotlin.jvm.internal.p.g(o7, o11);
        o11 = "legendTextTypeface";
        api.kotlin.jvm.internal.p.g(o10, o11);
        ((api.java.lang.Object) self).$init();
        ((api.m5.d) o0).a = o1;
        ((api.m5.d) o0).b = o2;
        ((api.m5.d) o0).c = Float.intBitsToFloat(i3);
        ((api.m5.d) o0).d = i4;
        i1 = arg5;
        ((api.m5.d) o0).e = i1;
        i1 = bits6;
        ((api.m5.d) o0).f = Float.intBitsToFloat(i1);
        i1 = bits7;
        ((api.m5.d) o0).g = Float.intBitsToFloat(i1);
        i1 = bits8;
        ((api.m5.d) o0).h = Float.intBitsToFloat(i1);
        i1 = arg9;
        ((api.m5.d) o0).i = i1;
        i1 = bits10;
        ((api.m5.d) o0).j = Float.intBitsToFloat(i1);
        i1 = bits11;
        ((api.m5.d) o0).k = Float.intBitsToFloat(i1);
        i1 = bits12;
        ((api.m5.d) o0).l = Float.intBitsToFloat(i1);
        ((api.m5.d) o0).m = o5;
        i1 = arg14;
        ((api.m5.d) o0).n = i1;
        i1 = arg15;
        ((api.m5.d) o0).o = i1;
        i1 = bits16;
        ((api.m5.d) o0).p = Float.intBitsToFloat(i1);
        i1 = bits17;
        ((api.m5.d) o0).q = Float.intBitsToFloat(i1);
        o1 = arg18;
        ((api.m5.d) o0).r = o1;
        ((api.m5.d) o0).s = o6;
        ((api.m5.d) o0).t = o7;
        ((api.m5.d) o0).u = i8;
        ((api.m5.d) o0).v = Float.intBitsToFloat(i9);
        i1 = bits23;
        ((api.m5.d) o0).w = Float.intBitsToFloat(i1);
        i1 = bits24;
        ((api.m5.d) o0).x = Float.intBitsToFloat(i1);
        ((api.m5.d) o0).y = o10;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.m5.d) o0).z = o1;
        o1 = api.android.graphics.Paint.$allocate();
        i2 = 1;
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.android.graphics.Paint) o1).setTypeface(o10);
        ((api.android.graphics.Paint) o1).setColor(i8);
        ((api.android.graphics.Paint) o1).setTextSize(Float.intBitsToFloat(i9));
        ((api.m5.d) o0).B = o1;
        o1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.android.graphics.Paint) o1).setColor(i4);
        o5 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) o1).setStyle(o5);
        i5 = 0x3f800000;
        ((api.android.graphics.Paint) o1).setStrokeWidth(Float.intBitsToFloat(i5));
        ((api.m5.d) o0).C = o1;
        o1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.android.graphics.Paint) o1).setColor(i4);
        o2 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) o1).setStyle(o2);
        ((api.android.graphics.Paint) o1).setStrokeWidth(Float.intBitsToFloat(bits3));
        ((api.m5.d) o0).D = o1;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.m5.d.m(arg1, arg2, arg3);
        return iA0;
    }

    /** m(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int m(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        return iA0;
    }

    /** b(Landroid/graphics/Path;Landroid/graphics/Rect;Lm5/e;Lm5/e;)Landroid/graphics/drawable/ShapeDrawable; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.m5.d) self).f);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init(arg1);
                    arg1 = ((api.m5.a) arg3).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    i1 = 1000;
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i1));
                    o2 = ((api.m5.a) arg3).b();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2));
                    arg1 = ((api.m5.a) arg3).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i1));
                    iA3 = ((api.android.graphics.Rect) arg2).bottom;
                    iA3 = Float.floatToRawIntBits((float) iA3);
                    i1 = 0x447a0000;
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3));
                    arg1 = ((api.m5.a) arg4).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    iA3 = 0x42c80000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA3));
                    i2 = ((api.android.graphics.Rect) arg2).bottom;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2));
                    arg1 = ((api.m5.a) arg4).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA3));
                    arg3 = ((api.m5.a) arg4).b();
                    iA3 = Float.floatToRawIntBits(((api.java.lang.Number) arg3).floatValue());
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3));
                    arg1 = ((api.m5.a) arg4).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg3 = ((api.m5.a) arg4).b();
                    iA3 = Float.floatToRawIntBits(((api.java.lang.Number) arg3).floatValue());
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3));
                    arg1 = api.android.graphics.drawable.ShapeDrawable.$allocate();
                    arg3 = api.android.graphics.drawable.shapes.PathShape.$allocate();
                    iA4 = ((api.android.graphics.Rect) arg2).width();
                    iA4 = Float.floatToRawIntBits((float) iA4);
                    i1 = ((api.android.graphics.Rect) arg2).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.drawable.shapes.PathShape) arg3).$init(o0, Float.intBitsToFloat(iA4), Float.intBitsToFloat(i1));
                    ((api.android.graphics.drawable.ShapeDrawable) arg1).$init(arg3);
                    iA3 = ((api.android.graphics.Rect) arg2).left;
                    iA4 = ((api.android.graphics.Rect) arg2).top;
                    i0 = ((api.android.graphics.Rect) arg2).right;
                    iA2 = ((api.android.graphics.Rect) arg2).bottom;
                    ((api.android.graphics.drawable.Drawable) arg1).setBounds(iA3, iA4, i0, iA2);
                    arg2 = ((api.android.graphics.drawable.ShapeDrawable) arg1).getPaint();
                    arg3 = ((api.m5.d) self).D;
                    iA3 = ((api.android.graphics.Paint) arg3).getColor();
                    ((api.android.graphics.Paint) arg2).setColor(iA3);
                    iA3 = 1;
                    ((api.android.graphics.Paint) arg2).setAntiAlias(iA3);
                    arg3 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) arg2).setStyle(arg3);
                    iA3 = 0x3f800000;
                    ((api.android.graphics.Paint) arg2).setStrokeWidth(Float.intBitsToFloat(iA3));
                    arg3 = api.android.graphics.Paint$Cap.ROUND;
                    ((api.android.graphics.Paint) arg2).setStrokeCap(arg3);
                    arg3 = api.android.graphics.BlurMaskFilter.$allocate();
                    iA4 = Float.floatToRawIntBits(((api.m5.d) self).f);
                    o0 = api.android.graphics.BlurMaskFilter$Blur.OUTER;
                    ((api.android.graphics.BlurMaskFilter) arg3).$init(Float.intBitsToFloat(iA4), o0);
                    ((api.android.graphics.Paint) arg2).setMaskFilter(arg3);
                    return arg1;
            }
        }
    }

    /** c(Ljava/util/List;Landroid/graphics/Rect;)Landroid/graphics/Matrix; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                    i0 = 0x7f7fffff;
                    i1 = 1;
                    i2 = i0;
                    i3 = i1;
                    i4 = i3;
                case 1:
                    i5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) arg1).next();
                    o5 = bridge.Runtime.cast(o5, api.m5.e.class);
                    o6 = ((api.m5.a) o5).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i0));
                    if (i6 >= 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.m5.a) o5).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                case 4:
                    o6 = ((api.m5.a) o5).b();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i2));
                    if (i6 >= 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.m5.a) o5).b();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                case 6:
                    o6 = ((api.m5.a) o5).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i4));
                    if (i6 <= 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.m5.a) o5).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                case 8:
                    o6 = ((api.m5.a) o5).b();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i3));
                    if (i6 <= 0) { block = 1; continue; }
                case 9:
                    o3 = ((api.m5.a) o5).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    block = 1; continue;
                case 10:
                    iA1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i1));
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    iA1 = 100;
                    iA1 = Float.floatToRawIntBits((float) iA1);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(iA1));
                case 12:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i2));
                    arg1 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) arg1).$init();
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    ((api.android.graphics.Matrix) arg1).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = ((api.m5.d) self).e;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.android.graphics.Rect) arg2).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.m5.d) self).D;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getStrokeWidth());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    i1 = ((api.android.graphics.Rect) arg2).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Matrix) arg1).postScale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = ((api.android.graphics.Rect) arg2).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.m5.d) self).D;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getStrokeWidth());
                    i2 = 2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = ((api.android.graphics.Rect) arg2).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Matrix) arg1).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 15; continue;
                case 14:
                    i0 = ((api.android.graphics.Rect) arg2).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    i1 = ((api.android.graphics.Rect) arg2).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Matrix) arg1).postScale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = ((api.android.graphics.Rect) arg2).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) arg2).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Matrix) arg1).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 15:
                    i0 = ((api.android.graphics.Rect) arg2).centerX();
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA2 = ((api.android.graphics.Rect) arg2).centerY();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i1 = 0x3f800000;
                    i2 = -1082130432;
                    ((api.android.graphics.Matrix) arg1).postScale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    return arg1;
            }
        }
    }

    /** d(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "canvas";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        o0 = "rect";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.m5.d) self).e(arg1, arg2);
        ((api.m5.d) self).g(arg1, arg2);
        iA1 = ((api.m5.d) self).f(arg1, arg2);
        return iA1;
    }

    /** e(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.d) self).E;
                    o1 = "cachedCurve";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.p.x(o1);
                    o0 = o3;
                case 3:
                    ((api.android.graphics.Canvas) arg1).drawBitmap(o0, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    return;
                case 4:
                    o0 = api.android.graphics.Rect.$allocate();
                    i4 = ((api.android.graphics.Rect) arg2).left;
                    i5 = ((api.android.graphics.Rect) arg2).top;
                    i6 = Float.floatToRawIntBits(((api.m5.d) self).g);
                    i6 = (int) Float.intBitsToFloat(i6);
                    i5 = i5 + i6;
                    i6 = ((api.android.graphics.Rect) arg2).right;
                    i7 = ((api.android.graphics.Rect) arg2).bottom;
                    i8 = Float.floatToRawIntBits(((api.m5.d) self).h);
                    i8 = (int) Float.intBitsToFloat(i8);
                    i7 = i7 - i8;
                    ((api.android.graphics.Rect) o0).$init(i4, i5, i6, i7);
                    o4 = ((api.m5.d) self).b;
                    o5 = api.m5.d$b.$allocate();
                    ((api.m5.d$b) o5).$init();
                    o4 = api.f7.q.S0(o4, o5);
                    ((api.m5.d) self).b = o4;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.m5.d) self).z;
                    ((api.m5.d) self).l(o0, o5, o4);
                    i0 = ((api.java.util.ArrayList) o4).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.m5.d) self).i(o0, o4);
                    o5 = api.f7.q.l0(o4);
                    o5 = bridge.Runtime.cast(o5, api.e7.n.class);
                    o5 = ((api.e7.n) o5).c();
                    o5 = bridge.Runtime.cast(o5, api.m5.e.class);
                    o4 = api.f7.q.w0(o4);
                    o4 = bridge.Runtime.cast(o4, api.e7.n.class);
                    o4 = ((api.e7.n) o4).c();
                    o4 = bridge.Runtime.cast(o4, api.m5.e.class);
                    arg2 = ((api.m5.d) self).b(o0, arg2, o4, o5);
                    i6 = ((api.android.graphics.Canvas) arg1).getWidth();
                    i7 = ((api.android.graphics.Canvas) arg1).getHeight();
                    o8 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o6 = api.android.graphics.Bitmap.createBitmap(i6, i7, o8);
                    o7 = "createBitmap(...)";
                    api.kotlin.jvm.internal.p.f(o6, o7);
                    ((api.m5.d) self).E = o6;
                    o6 = api.android.graphics.Canvas.$allocate();
                    o7 = ((api.m5.d) self).E;
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.p.x(o1);
                    o7 = o3;
                case 8:
                    ((api.android.graphics.Canvas) o6).$init(o7);
                    o7 = ((api.m5.d) self).D;
                    ((api.android.graphics.Canvas) o6).drawPath(o0, o7);
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    ((api.android.graphics.drawable.ShapeDrawable) arg2).draw(o6);
                case 10:
                    iA2 = ((api.m5.d) self).e;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    ((api.m5.d) self).h(o5, o4, o6);
                case 12:
                    arg2 = ((api.m5.d) self).E;
                    if (arg2 != null) { block = 14; continue; }
                case 13:
                    api.kotlin.jvm.internal.p.x(o1);
                    arg2 = o3;
                case 14:
                    ((api.android.graphics.Canvas) arg1).drawBitmap(arg2, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    return;
            }
        }
    }

    /** f(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z */
    public static int f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m5.d) self).k();
                    o0 = ((api.m5.d) self).A;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "labelHandler";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    iA1 = ((api.m5.h) o0).a(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** g(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void g(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = ((api.m5.d) self).s;
        i1 = ((api.android.graphics.Rect) arg2).left;
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = Float.floatToRawIntBits(((api.m5.d) self).w);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = ((api.android.graphics.Rect) arg2).top;
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = Float.floatToRawIntBits(((api.m5.d) self).x);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        o3 = ((api.m5.d) self).B;
        i3 = Float.floatToRawIntBits(api.m5.l.a(o0, o3));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        o3 = ((api.m5.d) self).B;
        ((api.android.graphics.Canvas) arg1).drawText(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o3);
        o0 = ((api.m5.d) self).t;
        i1 = ((api.android.graphics.Rect) arg2).right;
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = Float.floatToRawIntBits(((api.m5.d) self).w);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
        o2 = ((api.m5.d) self).B;
        o3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o3).$init();
        i2 = Float.floatToRawIntBits(api.m5.l.b(o0, o2, o3));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
        iA2 = ((api.android.graphics.Rect) arg2).top;
        iA2 = Float.floatToRawIntBits((float) iA2);
        i2 = Float.floatToRawIntBits(((api.m5.d) self).x);
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i2));
        o2 = ((api.m5.d) self).s;
        o3 = ((api.m5.d) self).B;
        i2 = Float.floatToRawIntBits(api.m5.l.a(o2, o3));
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i2));
        o2 = ((api.m5.d) self).B;
        ((api.android.graphics.Canvas) arg1).drawText(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(iA2), o2);
        return;
    }

    /** h(Lm5/e;Lm5/e;Landroid/graphics/Canvas;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        o0 = ((api.m5.a) arg1).a();
        i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
        arg1 = ((api.m5.a) arg1).b();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
        o1 = ((api.m5.d) self).D;
        i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getStrokeWidth());
        i2 = 2;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
        o3 = ((api.m5.d) self).C;
        ((api.android.graphics.Canvas) arg3).drawCircle(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1), o3);
        arg1 = ((api.m5.a) arg2).a();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
        arg2 = ((api.m5.a) arg2).b();
        iA2 = Float.floatToRawIntBits(((api.java.lang.Number) arg2).floatValue());
        o0 = ((api.m5.d) self).D;
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getStrokeWidth());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        o1 = ((api.m5.d) self).C;
        ((api.android.graphics.Canvas) arg3).drawCircle(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0), o1);
        return;
    }

    /** i(Landroid/graphics/Path;Ljava/util/List;)V */
    public static void i(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null, o21 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0, i19 = 0, i20 = 0, i21 = 0, i22 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = arg1;
                    o8 = arg2;
                    i9 = ((api.java.util.List) arg2).size();
                    o0 = api.f7.q.l0(arg2);
                    o0 = bridge.Runtime.cast(o0, api.e7.n.class);
                    o1 = ((api.e7.n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.m5.e.class);
                    o0 = ((api.e7.n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o2 = ((api.m5.a) o1).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    o3 = ((api.m5.a) o1).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i10 = 1;
                    o12 = o1;
                    i6 = i10;
                case 1:
                    if (i6 >= i9) { block = 23; continue; }
                case 2:
                    o1 = ((api.java.util.List) o8).get(i6);
                    o1 = bridge.Runtime.cast(o1, api.e7.n.class);
                    o2 = ((api.e7.n) o1).a();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.m5.e.class);
                    o1 = ((api.e7.n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i20 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i20), Float.intBitsToFloat(i1));
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.m5.a) o5).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o1 = ((api.m5.a) o5).b();
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    ((api.android.graphics.Path) o7).lineTo(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    o11 = o5;
                    i12 = i6;
                    block = 22; continue;
                case 4:
                    i2 = i9 + -1;
                    if (i6 >= i2) { block = 6; continue; }
                case 5:
                    i2 = i6 + 1;
                    o2 = ((api.java.util.List) o8).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    block = 7; continue;
                case 6:
                    o2 = api.e7.n.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.e7.n) o2).$init(o3, o3);
                case 7:
                    o2 = ((api.e7.n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(api.m5.b.c(o12, o5));
                    o4 = ((api.m5.a) o5).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    o11 = ((api.m5.a) o12).a();
                    i11 = Float.floatToRawIntBits(((api.java.lang.Number) o11).floatValue());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i11));
                    o11 = ((api.m5.a) o5).b();
                    i11 = Float.floatToRawIntBits(((api.java.lang.Number) o11).floatValue());
                    o13 = ((api.m5.a) o12).b();
                    i13 = Float.floatToRawIntBits(((api.java.lang.Number) o13).floatValue());
                    i18 = Float.floatToRawIntBits(Float.intBitsToFloat(i11) - Float.intBitsToFloat(i13));
                    i19 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i20)));
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    i1 = Float.floatToRawIntBits(((api.java.lang.Float) o2).floatValue());
                    i1 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i1)));
                case 9:
                    i11 = Float.floatToRawIntBits(api.java.lang.Math.signum(Float.intBitsToFloat(i0)));
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i11), Float.intBitsToFloat(i19));
                    i21 = 0;
                    o21 = null;
                    i22 = 0x3f800000;
                    if (i11 != 0) { block = 14; continue; }
                case 10:
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i19), Float.intBitsToFloat(i22));
                    if (i11 != 0) { block = 12; continue; }
                case 11:
                    i11 = i10;
                    block = 13; continue;
                case 12:
                    i11 = i21;
                case 13:
                    o15 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i0));
                    i13 = i4;
                    i14 = i18;
                    i16 = i20;
                    i17 = i3;
                    o0 = api.m5.b.b(i11, o12, Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15, Float.intBitsToFloat(i16), Float.intBitsToFloat(i17));
                    block = 15; continue;
                case 14:
                    o0 = api.m5.b.a(o12, Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                case 15:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i19), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 20; continue; }
                case 16:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i19), Float.intBitsToFloat(i22));
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    i13 = i10;
                    block = 19; continue;
                case 18:
                    i13 = i21;
                case 19:
                    o14 = o5;
                    i15 = i4;
                    i16 = i18;
                    o17 = o2;
                    i18 = i20;
                    i19 = i3;
                    o1 = api.m5.b.e(i13, o14, Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17, Float.intBitsToFloat(i18), Float.intBitsToFloat(i19));
                    block = 21; continue;
                case 20:
                    o1 = api.m5.b.d(o5, Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                case 21:
                    o2 = ((api.m5.a) o0).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    o0 = ((api.m5.a) o0).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.a) o1).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.a) o1).b();
                    i11 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.a) o5).a();
                    i12 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.a) o5).b();
                    i13 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = arg1;
                    i1 = i2;
                    i2 = i3;
                    i3 = i4;
                    i4 = i11;
                    o11 = o5;
                    i5 = i12;
                    i12 = i6;
                    i6 = i13;
                    ((api.android.graphics.Path) o0).cubicTo(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i3), Float.intBitsToFloat(i4), Float.intBitsToFloat(i5), Float.intBitsToFloat(i6));
                case 22:
                    i6 = i12 + 1;
                    o12 = o11;
                    i0 = i20;
                    block = 1; continue;
                case 23:
                    return;
            }
        }
    }

    /** j(Landroid/view/MotionEvent;F)Z */
    public static int j(Object self, Object arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m5.d) self).k();
                    o0 = ((api.m5.d) self).A;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "labelHandler";
                    api.kotlin.jvm.internal.p.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    iA1 = ((api.m5.h) o0).g(arg1, Float.intBitsToFloat(bits2));
                    return iA1;
            }
        }
    }

    /** k()V */
    public static void k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o9 = null, o13 = null;
        int i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i10 = 0, i11 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.d) self).A;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.m5.h.$allocate();
                    o2 = ((api.m5.d) self).a;
                    o3 = ((api.m5.d) self).z;
                    i4 = ((api.m5.d) self).i;
                    i5 = Float.floatToRawIntBits(((api.m5.d) self).j);
                    i6 = ((api.m5.d) self).n;
                    i7 = Float.floatToRawIntBits(((api.m5.d) self).k);
                    i8 = Float.floatToRawIntBits(((api.m5.d) self).l);
                    o9 = ((api.m5.d) self).m;
                    i10 = ((api.m5.d) self).o;
                    i11 = Float.floatToRawIntBits(((api.m5.d) self).p);
                    i12 = Float.floatToRawIntBits(((api.m5.d) self).q);
                    o13 = ((api.m5.d) self).r;
                    o1 = o0;
                    ((api.m5.h) o1).$init(o2, o3, i4, Float.intBitsToFloat(i5), i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9, i10, Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), o13);
                    ((api.m5.d) self).A = o0;
                    return;
            }
        }
    }

    /** l(Landroid/graphics/Rect;Ljava/util/List;Ljava/util/List;)V */
    public static void l(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.d) self).b;
                    o1 = api.m5.d$c.e;
                    o2 = api.m5.c.$allocate();
                    ((api.m5.c) o2).$init(o1);
                    o0 = api.f7.q.C0(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.m5.a.class);
                    o1 = ((api.m5.d) self).b;
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.f7.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 6; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.m5.a.class);
                    o4 = api.m5.e.$allocate();
                    o5 = ((api.m5.d) self).n(o3, o0);
                    if (o5 == null) { block = 4; continue; }
                case 3:
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    block = 5; continue;
                case 4:
                    o5 = ((api.m5.a) o3).a();
                    block = 3; continue;
                case 5:
                    o3 = ((api.m5.a) o3).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    ((api.m5.e) o4).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i3));
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.m5.d) self).c(o2, arg1);
                    i0 = ((api.java.util.List) o2).size();
                    i0 = i0 * 2;
                    o0 = new float[i0];
                    o1 = ((api.java.lang.Iterable) o2).iterator();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 7:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o1).next();
                    i5 = i3 + 1;
                    if (i3 >= 0) { block = 10; continue; }
                case 9:
                    api.f7.q.w();
                case 10:
                    o4 = bridge.Runtime.cast(o4, api.m5.e.class);
                    i3 = i3 * 2;
                    o6 = ((api.m5.a) o4).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i6);
                    i3 = i3 + 1;
                    o4 = ((api.m5.a) o4).b();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i4);
                    i3 = i5;
                    block = 7; continue;
                case 11:
                    ((api.android.graphics.Matrix) arg1).mapPoints(o0);
                    arg1 = ((api.m5.d) self).b;
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) arg1).next();
                    i3 = i2 + 1;
                    if (i2 >= 0) { block = 15; continue; }
                case 14:
                    api.f7.q.w();
                case 15:
                    o1 = bridge.Runtime.cast(o1, api.m5.a.class);
                    o4 = api.m5.e.$allocate();
                    i2 = i2 * 2;
                    i5 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i2 = i2 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    ((api.m5.e) o4).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    o2 = api.f7.q.y0(arg3);
                    o2 = bridge.Runtime.cast(o2, api.e7.n.class);
                    if (o2 == null) { block = 18; continue; }
                case 16:
                    o2 = ((api.e7.n) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.m5.e.class);
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    o5 = ((api.m5.a) o2).b();
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    o6 = ((api.m5.a) o4).b();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    o6 = ((api.m5.a) o4).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    o2 = ((api.m5.a) o2).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    block = 19; continue;
                case 18:
                    i5 = 0;
                    o5 = null;
                case 19:
                    o2 = api.e7.n.$allocate();
                    o5 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i5));
                    ((api.e7.n) o2).$init(o4, o5);
                    ((api.java.util.List) arg3).add(o2);
                    o2 = api.e7.n.$allocate();
                    ((api.e7.n) o2).$init(o1, o4);
                    ((api.java.util.List) arg2).add(o2);
                    i2 = i3;
                    block = 12; continue;
                case 20:
                    return;
            }
        }
    }

    /** n(Lm5/a;Lm5/a;)Ljava/lang/Number; */
    public static Object n(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.a) arg1).a();
                    i0 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.m5.a) arg2).a();
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    i0 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.m5.a) arg1).a();
                    l0 = ((api.java.lang.Number) arg1).longValue();
                    arg1 = ((api.m5.a) arg2).a();
                    lA1 = ((api.java.lang.Number) arg1).longValue();
                    l0 = l0 - lA1;
                    o1 = api.java.lang.Long.valueOf(l0);
                    block = 36; continue;
                case 6:
                    o0 = ((api.m5.a) arg1).a();
                    i0 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    if (arg2 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.m5.a) arg2).a();
                    block = 10; continue;
                case 9:
                    o0 = o1;
                case 10:
                    i0 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.m5.a) arg1).a();
                    iA1 = ((api.java.lang.Number) arg1).intValue();
                    arg2 = ((api.m5.a) arg2).a();
                    iA2 = ((api.java.lang.Number) arg2).intValue();
                    iA1 = iA1 - iA2;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 36; continue;
                case 12:
                    o0 = ((api.m5.a) arg1).a();
                    i0 = (o0 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 13:
                    if (arg2 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.m5.a) arg2).a();
                    block = 16; continue;
                case 15:
                    o0 = o1;
                case 16:
                    i0 = (o0 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.m5.a) arg1).a();
                    iA1 = ((api.java.lang.Number) arg1).shortValue();
                    arg2 = ((api.m5.a) arg2).a();
                    iA2 = ((api.java.lang.Number) arg2).shortValue();
                    iA1 = iA1 - iA2;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 36; continue;
                case 18:
                    o0 = ((api.m5.a) arg1).a();
                    i0 = (o0 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 19:
                    if (arg2 == null) { block = 21; continue; }
                case 20:
                    o0 = ((api.m5.a) arg2).a();
                    block = 22; continue;
                case 21:
                    o0 = o1;
                case 22:
                    i0 = (o0 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    arg1 = ((api.m5.a) arg1).a();
                    iA1 = ((api.java.lang.Number) arg1).byteValue();
                    arg2 = ((api.m5.a) arg2).a();
                    iA2 = ((api.java.lang.Number) arg2).byteValue();
                    iA1 = iA1 - iA2;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 36; continue;
                case 24:
                    o0 = ((api.m5.a) arg1).a();
                    i0 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 25:
                    if (arg2 == null) { block = 27; continue; }
                case 26:
                    o0 = ((api.m5.a) arg2).a();
                    block = 28; continue;
                case 27:
                    o0 = o1;
                case 28:
                    i0 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    arg1 = ((api.m5.a) arg1).a();
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    arg1 = ((api.m5.a) arg2).a();
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Number) arg1).doubleValue());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(lA1));
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    block = 36; continue;
                case 30:
                    o0 = ((api.m5.a) arg1).a();
                    i0 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 31:
                    if (arg2 == null) { block = 33; continue; }
                case 32:
                    o0 = ((api.m5.a) arg2).a();
                    block = 34; continue;
                case 33:
                    o0 = o1;
                case 34:
                    i0 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    arg1 = ((api.m5.a) arg1).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) arg1).floatValue());
                    arg2 = ((api.m5.a) arg2).a();
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) arg2).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                case 36:
                    return o1;
            }
        }
    }
}
