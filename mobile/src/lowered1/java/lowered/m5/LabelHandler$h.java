package lowered.m5;

/** LabelHandler.kt (m5.h) */
public final class LabelHandler$h {
    /** Lm5/h$a; */
    public static Object v;
    /** Ljava/util/List; */
    public Object points;
    public int markerColor;
    public float markerOffset;
    public int labelTextColor;
    public float labelTextSize;
    public float labelTextPadding;
    /** Landroid/graphics/Typeface; */
    public Object labelTextTypeface;
    public int lineColor;
    public float lineStrokeWidth;
    public float markerRoundRectRadius;
    /** Lkotlin/jvm/functions/Function1; */
    public Object labelTextCreator;
    public int animationInvalidationCount;
    public boolean animatingNow;
    /** Lm5/i; */
    public Object labelPoints;
    public float animationStepX;
    public float animationStepY;
    /** Landroid/graphics/Rect; */
    public Object textBoundsRect;
    public int animationStepsCounter;
    /** Landroid/graphics/Paint; */
    public Object markerPaint;
    /** Landroid/graphics/Paint; */
    public Object linePaint;
    /** Landroid/graphics/Paint; */
    public Object textPaint;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m5.LabelHandler$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m5.LabelHandler$a) o0).$init(o1);
        api.m5.LabelHandler$h.v = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/util/List;IFIFFLandroid/graphics/Typeface;IFFLkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object context, Object points, int markerColor, float markerOffset, int labelTextColor, float labelTextSize, float labelTextPadding, Object labelTextTypeface, int lineColor, float lineStrokeWidth, float markerRoundRectRadius, Object labelTextCreator) throws Throwable {
        int bits4 = Float.floatToRawIntBits(markerOffset);
        int bits6 = Float.floatToRawIntBits(labelTextSize);
        int bits7 = Float.floatToRawIntBits(labelTextPadding);
        int bits10 = Float.floatToRawIntBits(lineStrokeWidth);
        int bits11 = Float.floatToRawIntBits(markerRoundRectRadius);
        Object o0 = null, oA3 = null, oA4 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o0);
                    o0 = "points";
                    api.kotlin.jvm.internal.Intrinsics.g(points, o0);
                    o0 = "labelTextTypeface";
                    api.kotlin.jvm.internal.Intrinsics.g(labelTextTypeface, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.m5.LabelHandler$h) self).points = points;
                    ((api.m5.LabelHandler$h) self).markerColor = markerColor;
                    ((api.m5.LabelHandler$h) self).markerOffset = Float.intBitsToFloat(bits4);
                    ((api.m5.LabelHandler$h) self).labelTextColor = labelTextColor;
                    ((api.m5.LabelHandler$h) self).labelTextSize = Float.intBitsToFloat(bits6);
                    ((api.m5.LabelHandler$h) self).labelTextPadding = Float.intBitsToFloat(bits7);
                    ((api.m5.LabelHandler$h) self).labelTextTypeface = labelTextTypeface;
                    ((api.m5.LabelHandler$h) self).lineColor = lineColor;
                    ((api.m5.LabelHandler$h) self).lineStrokeWidth = Float.intBitsToFloat(bits10);
                    ((api.m5.LabelHandler$h) self).markerRoundRectRadius = Float.intBitsToFloat(bits11);
                    ((api.m5.LabelHandler$h) self).labelTextCreator = labelTextCreator;
                    points = api.k3.AndroidVersion.a;
                    iA2 = ((api.k3.AndroidVersion) points).isAndroidROrNewer();
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    context = api.m5.g.a(context);
                    block = 8; continue;
                case 2:
                    points = "window";
                    context = ((api.android.content.Context) context).getSystemService(points);
                    iA2 = (context instanceof api.android.view.WindowManager ? 1 : 0);
                    bits4 = 0;
                    oA4 = null;
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    context = bridge.Runtime.cast(context, api.android.view.WindowManager.class);
                    block = 5; continue;
                case 4:
                    context = oA4;
                case 5:
                    if (context == null) { block = 7; continue; }
                case 6:
                    context = ((api.android.view.WindowManager) context).getDefaultDisplay();
                    block = 8; continue;
                case 7:
                    context = oA4;
                case 8:
                    if (context == null) { block = 10; continue; }
                case 9:
                    iA1 = Float.floatToRawIntBits(((api.android.view.Display) context).getRefreshRate());
                    iA2 = 2;
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    block = 11; continue;
                case 10:
                    iA1 = 30;
                case 11:
                    ((api.m5.LabelHandler$h) self).animationInvalidationCount = iA1;
                    points = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) points).$init();
                    ((api.m5.LabelHandler$h) self).textBoundsRect = points;
                    ((api.m5.LabelHandler$h) self).animationStepsCounter = iA1;
                    context = api.android.graphics.Paint.$allocate();
                    iA2 = 1;
                    ((api.android.graphics.Paint) context).$init(iA2);
                    ((api.android.graphics.Paint) context).setColor(markerColor);
                    oA3 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) context).setStyle(oA3);
                    markerColor = 0x3f800000;
                    ((api.android.graphics.Paint) context).setStrokeWidth(Float.intBitsToFloat(markerColor));
                    ((api.m5.LabelHandler$h) self).markerPaint = context;
                    context = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) context).$init(iA2);
                    ((api.android.graphics.Paint) context).setColor(lineColor);
                    oA3 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) context).setStyle(oA3);
                    ((api.android.graphics.Paint) context).setStrokeWidth(Float.intBitsToFloat(bits10));
                    ((api.m5.LabelHandler$h) self).linePaint = context;
                    context = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) context).$init(iA2);
                    ((api.android.graphics.Paint) context).setTypeface(labelTextTypeface);
                    ((api.android.graphics.Paint) context).setColor(labelTextColor);
                    ((api.android.graphics.Paint) context).setTextSize(Float.intBitsToFloat(bits6));
                    ((api.m5.LabelHandler$h) self).textPaint = context;
                    return;
            }
        }
    }

    /** a(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z */
    public static int a(Object self, Object canvas, Object fullDrawingRect) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "canvas";
                    api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
                    o0 = "fullDrawingRect";
                    api.kotlin.jvm.internal.Intrinsics.g(fullDrawingRect, o0);
                    o0 = ((api.m5.LabelHandler$h) self).labelPoints;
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
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o0 = o3;
                case 4:
                    o0 = ((api.m5.LabelHandler$i) o0).b();
                    o0 = ((api.m5.Points$a) o0).a();
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    i0 = ((api.android.graphics.Rect) fullDrawingRect).top;
                    i6 = Float.floatToRawIntBits((float) i0);
                    o0 = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o0 = o3;
                case 6:
                    o0 = ((api.m5.LabelHandler$i) o0).b();
                    o0 = ((api.m5.Points$a) o0).a();
                    i7 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    i0 = ((api.android.graphics.Rect) fullDrawingRect).bottom;
                    i8 = Float.floatToRawIntBits((float) i0);
                    o9 = ((api.m5.LabelHandler$h) self).linePaint;
                    o4 = canvas;
                    ((api.android.graphics.Canvas) o4).drawLine(Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9);
                    o0 = ((api.m5.LabelHandler$h) self).points;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 7:
                    i4 = ((api.java.util.Iterator) o0).hasNext();
                    if (i4 == 0) { block = 12; continue; }
                case 8:
                    o4 = ((api.java.util.Iterator) o0).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o5).d();
                    o6 = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (o6 != null) { block = 10; continue; }
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o6 = o3;
                case 10:
                    o6 = ((api.m5.LabelHandler$i) o6).a();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o6);
                    if (i5 == 0) { block = 7; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    o4 = o3;
                case 13:
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    if (o4 == null) { block = 20; continue; }
                case 14:
                    o0 = ((api.e7.Tuples$n) o4).c();
                    o0 = bridge.Runtime.cast(o0, api.m5.Points$a.class);
                    if (o0 == null) { block = 20; continue; }
                case 15:
                    o4 = ((api.m5.LabelHandler$h) self).labelTextCreator;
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
                    ((api.m5.LabelHandler$h) self).b(canvas, o0, fullDrawingRect);
                case 20:
                    iA1 = ((api.m5.LabelHandler$h) self).animatingNow;
                    if (iA1 == 0) { block = 33; continue; }
                case 21:
                    iA1 = ((api.m5.LabelHandler$h) self).animationStepsCounter;
                    if (iA1 != 0) { block = 23; continue; }
                case 22:
                    ((api.m5.LabelHandler$h) self).animatingNow = i1;
                    return i1;
                case 23:
                    iA1 = iA1 + -1;
                    ((api.m5.LabelHandler$h) self).animationStepsCounter = iA1;
                    canvas = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (canvas != null) { block = 25; continue; }
                case 24:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    canvas = o3;
                case 25:
                    canvas = ((api.m5.LabelHandler$i) canvas).b();
                    fullDrawingRect = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (fullDrawingRect != null) { block = 27; continue; }
                case 26:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    fullDrawingRect = o3;
                case 27:
                    fullDrawingRect = ((api.m5.LabelHandler$i) fullDrawingRect).b();
                    fullDrawingRect = ((api.m5.Points$a) fullDrawingRect).a();
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) fullDrawingRect).floatValue());
                    i0 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) self).animationStepX);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i0));
                    fullDrawingRect = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA2));
                    ((api.m5.Points$a) canvas).c(fullDrawingRect);
                    canvas = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (canvas != null) { block = 29; continue; }
                case 28:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    canvas = o3;
                case 29:
                    canvas = ((api.m5.LabelHandler$i) canvas).b();
                    fullDrawingRect = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (fullDrawingRect != null) { block = 31; continue; }
                case 30:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 32; continue;
                case 31:
                    o3 = fullDrawingRect;
                case 32:
                    fullDrawingRect = ((api.m5.LabelHandler$i) o3).b();
                    fullDrawingRect = ((api.m5.Points$a) fullDrawingRect).b();
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) fullDrawingRect).floatValue());
                    i0 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) self).animationStepY);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i0));
                    fullDrawingRect = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA2));
                    ((api.m5.Points$a) canvas).d(fullDrawingRect);
                    iA1 = 1;
                    return iA1;
                case 33:
                    return i1;
            }
        }
    }

    /** b(Landroid/graphics/Canvas;Ljava/lang/String;Landroid/graphics/Rect;)V */
    public static void b(Object self, Object canvas, Object text, Object rect) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = text;
                    o2 = rect;
                    o3 = ((api.m5.LabelHandler$h) o0).labelPoints;
                    o4 = "labelPoints";
                    i5 = 0;
                    o5 = null;
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    api.kotlin.jvm.internal.Intrinsics.x(o4);
                    o3 = o5;
                case 2:
                    o3 = ((api.m5.LabelHandler$i) o3).b();
                    o3 = ((api.m5.Points$a) o3).a();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    o6 = ((api.m5.LabelHandler$h) o0).labelPoints;
                    if (o6 != null) { block = 4; continue; }
                case 3:
                    api.kotlin.jvm.internal.Intrinsics.x(o4);
                    o6 = o5;
                case 4:
                    o4 = ((api.m5.LabelHandler$i) o6).b();
                    o4 = ((api.m5.Points$a) o4).b();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    o6 = ((api.m5.LabelHandler$h) o0).textPaint;
                    i6 = Float.floatToRawIntBits(api.m5.StringExtensions.a(o1, o6));
                    o7 = ((api.m5.LabelHandler$h) o0).textPaint;
                    o8 = ((api.m5.LabelHandler$h) o0).textBoundsRect;
                    i7 = Float.floatToRawIntBits(api.m5.StringExtensions.b(o1, o7, o8));
                    i8 = 2;
                    i9 = Float.floatToRawIntBits((float) i8);
                    i10 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) o0).labelTextPadding);
                    i11 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i10));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) + Float.intBitsToFloat(i11));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i9));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) + Float.intBitsToFloat(i10));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i9));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i7));
                    i11 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) o0).markerOffset);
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
                    i2 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) o0).markerRoundRectRadius);
                    o4 = ((api.m5.LabelHandler$h) o0).markerPaint;
                    o10 = canvas;
                    i11 = i3;
                    i14 = i6;
                    i7 = i15;
                    i15 = i2;
                    i16 = i2;
                    o17 = o4;
                    ((api.android.graphics.Canvas) o10).drawRoundRect(Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17);
                    o2 = "\n";
                    o1 = api.x3.CharSequenceExtensions.e(o1, o2, i7, i8, o5);
                    o1 = api.f7.q.K0(o1);
                    i2 = ((api.java.util.List) o1).size();
                    i15 = i7;
                case 20:
                    if (i15 >= i2) { block = 22; continue; }
                case 21:
                    o4 = ((api.java.util.List) o1).get(i15);
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i5 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) o0).labelTextPadding);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i5));
                    i8 = Float.floatToRawIntBits((float) i15);
                    o9 = ((api.java.util.List) o1).get(i15);
                    o9 = bridge.Runtime.cast(o9, api.java.lang.String.class);
                    o10 = ((api.m5.LabelHandler$h) o0).textPaint;
                    i9 = Float.floatToRawIntBits(api.m5.StringExtensions.a(o9, o10));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i9));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    o8 = ((api.m5.LabelHandler$h) o0).textPaint;
                    o8 = ((api.android.graphics.Paint) o8).getFontMetrics();
                    i8 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o8).descent);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i8));
                    o8 = ((api.m5.LabelHandler$h) o0).textPaint;
                    o9 = canvas;
                    ((api.android.graphics.Canvas) o9).drawText(o4, Float.intBitsToFloat(i7), Float.intBitsToFloat(i5), o8);
                    i15 = i15 + 1;
                    block = 20; continue;
                case 22:
                    return;
            }
        }
    }

    /** c(Ljava/util/List;FF)Lm5/e; */
    public static Object c(Object self, Object points, float arg2, float width) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(width);
        Object o0 = null, o1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long lA2 = 0L;
        o0 = api.f7.q.w0(points);
        o0 = bridge.Runtime.cast(o0, api.m5.Points$e.class);
        o0 = ((api.m5.Points$a) o0).a();
        i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
        o1 = api.f7.q.l0(points);
        o1 = bridge.Runtime.cast(o1, api.m5.Points$e.class);
        o1 = ((api.m5.Points$a) o1).a();
        i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(bits3));
        points = api.f7.q.l0(points);
        points = bridge.Runtime.cast(points, api.m5.Points$e.class);
        points = ((api.m5.Points$a) points).a();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) points).floatValue());
        lA2 = (long) Float.intBitsToFloat(bits2);
        bits2 = Float.floatToRawIntBits((float) lA2);
        bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i0));
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(bits2));
        oA2 = api.m5.Points$e.$allocate();
        oA3 = ((api.m5.LabelHandler$h) self).f(Float.intBitsToFloat(iA1));
        api.kotlin.jvm.internal.Intrinsics.d(oA3);
        bits3 = Float.floatToRawIntBits(((api.java.lang.Float) oA3).floatValue());
        ((api.m5.Points$e) oA2).$init(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits3));
        return oA2;
    }

    /** d(Ljava/util/List;)F */
    public static float d(Object self, Object points) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = ((api.java.util.List) points).size();
        o1 = api.f7.q.w0(points);
        o1 = bridge.Runtime.cast(o1, api.m5.Points$e.class);
        o1 = ((api.m5.Points$a) o1).a();
        i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
        points = api.f7.q.l0(points);
        points = bridge.Runtime.cast(points, api.m5.Points$e.class);
        points = ((api.m5.Points$a) points).a();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) points).floatValue());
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
    public static Object e(Object self, float arg1, float width) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(width);
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA1 = null, oA2 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.LabelHandler$h) self).points;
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
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.m5.Points$e.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.m5.LabelHandler$h) self).d(o1));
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
                    o7 = bridge.Runtime.cast(o7, api.m5.Points$e.class);
                    o8 = ((api.m5.Points$a) o7).a();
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
                    oA1 = ((api.m5.LabelHandler$h) self).c(o1, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    oA2 = ((api.m5.Points$a) oA1).a();
                    bits2 = Float.floatToRawIntBits(((api.java.lang.Number) oA2).floatValue());
                    o0 = api.f7.q.w0(o1);
                    o0 = bridge.Runtime.cast(o0, api.m5.Points$e.class);
                    o0 = ((api.m5.Points$a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    bits2 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 <= 0) { block = 14; continue; }
                case 13:
                    oA1 = api.f7.q.w0(o1);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.Points$e.class);
                case 14:
                    oA2 = ((api.m5.Points$a) oA1).a();
                    bits2 = Float.floatToRawIntBits(((api.java.lang.Number) oA2).floatValue());
                    o0 = api.f7.q.l0(o1);
                    o0 = bridge.Runtime.cast(o0, api.m5.Points$e.class);
                    o0 = ((api.m5.Points$a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    bits2 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(i0));
                    if (bits2 >= 0) { block = 16; continue; }
                case 15:
                    oA1 = api.f7.q.l0(o1);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.Points$e.class);
                case 16:
                    oA2 = api.e7.Tuples$n.$allocate();
                    ((api.e7.Tuples$n) oA2).$init(o6, oA1);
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
                    o0 = ((api.m5.LabelHandler$h) self).points;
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
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o2).d();
                    o2 = bridge.Runtime.cast(o2, api.m5.Points$e.class);
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 3:
                    o0 = api.m5.Comparisons$c.$allocate();
                    ((api.m5.Comparisons$c) o0).$init();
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
                    o4 = bridge.Runtime.cast(o4, api.m5.Points$e.class);
                    o4 = ((api.m5.Points$a) o4).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    i4 = bridge.Runtime.cmpg(Float.intBitsToFloat(i4), Float.intBitsToFloat(bits1));
                    if (i4 != 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o2 = o3;
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.m5.Points$e.class);
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o1 = ((api.m5.Points$a) o2).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Float.class);
                    block = 11; continue;
                case 10:
                    o1 = o3;
                case 11:
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    return o1;
                case 13:
                    o1 = api.m5.Points$e.$allocate();
                    i2 = -1;
                    ((api.m5.Points$e) o1).$init(Float.intBitsToFloat(bits1), i2);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init(o0);
                    ((api.java.util.ArrayList) o4).add(o1);
                    i5 = ((api.java.util.List) o4).size();
                    i6 = 1;
                    if (i5 <= i6) { block = 15; continue; }
                case 14:
                    o5 = api.m5.Comparisons$b$h$b.$allocate();
                    ((api.m5.Comparisons$b$h$b) o5).$init();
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
                    oA1 = bridge.Runtime.cast(oA1, api.m5.Points$e.class);
                    oA1 = ((api.m5.Points$a) oA1).b();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    return oA1;
                case 19:
                    i2 = ((api.java.util.ArrayList) o4).size();
                    i2 = i2 - i6;
                    if (i1 != i2) { block = 21; continue; }
                case 20:
                    oA1 = api.f7.q.w0(o0);
                    oA1 = bridge.Runtime.cast(oA1, api.m5.Points$e.class);
                    oA1 = ((api.m5.Points$a) oA1).b();
                    oA1 = bridge.Runtime.cast(oA1, api.java.lang.Float.class);
                    return oA1;
                case 21:
                    i2 = i1 + -1;
                    o2 = ((api.java.util.List) o0).get(i2);
                    o2 = bridge.Runtime.cast(o2, api.m5.Points$e.class);
                    o0 = ((api.java.util.List) o0).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.m5.Points$e.class);
                    o1 = ((api.m5.Points$a) o0).b();
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    o3 = ((api.m5.Points$a) o2).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i3));
                    o0 = ((api.m5.Points$a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o3 = ((api.m5.Points$a) o2).a();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i0));
                    o0 = ((api.m5.Points$a) o2).b();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o2 = ((api.m5.Points$a) o2).a();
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
    public static int g(Object self, Object event, float width) throws Throwable {
        int bits2 = Float.floatToRawIntBits(width);
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.LabelHandler$h) self).points;
                    i0 = ((api.java.util.List) o0).isEmpty();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = 1;
                    if (event == null) { block = 5; continue; }
                case 3:
                    i2 = ((api.android.view.MotionEvent) event).getActionMasked();
                    i3 = 2;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    if (event == null) { block = 9; continue; }
                case 6:
                    i2 = ((api.android.view.MotionEvent) event).getActionMasked();
                    if (i2 != 0) { block = 9; continue; }
                case 7:
                    ((api.m5.LabelHandler$h) self).animatingNow = i1;
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) event).getX());
                    event = ((api.m5.LabelHandler$h) self).e(Float.intBitsToFloat(iA1), Float.intBitsToFloat(bits2));
                    if (event == null) { block = 12; continue; }
                case 8:
                    oA2 = api.m5.LabelHandler$i.$allocate();
                    o1 = ((api.e7.Tuples$n) event).c();
                    o1 = bridge.Runtime.cast(o1, api.m5.Points$e.class);
                    event = ((api.e7.Tuples$n) event).d();
                    event = bridge.Runtime.cast(event, api.m5.Points$e.class);
                    ((api.m5.LabelHandler$i) oA2).$init(o1, event);
                    ((api.m5.LabelHandler$h) self).labelPoints = oA2;
                    return i0;
                case 9:
                    if (event == null) { block = 12; continue; }
                case 10:
                    iA1 = ((api.android.view.MotionEvent) event).getActionMasked();
                    if (iA1 != i0) { block = 12; continue; }
                case 11:
                    ((api.m5.LabelHandler$h) self).h();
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
                    o0 = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    i1 = 1;
                    ((api.m5.LabelHandler$h) self).animatingNow = i1;
                    i1 = ((api.m5.LabelHandler$h) self).animationInvalidationCount;
                    ((api.m5.LabelHandler$h) self).animationStepsCounter = i1;
                    i1 = 0;
                    o1 = null;
                    o2 = "labelPoints";
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o0 = o1;
                case 3:
                    o0 = ((api.m5.LabelHandler$i) o0).a();
                    o0 = ((api.m5.Points$a) o0).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o3 = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o3 = o1;
                case 5:
                    o3 = ((api.m5.LabelHandler$i) o3).b();
                    o3 = ((api.m5.Points$a) o3).a();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = ((api.m5.LabelHandler$h) self).animationInvalidationCount;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    ((api.m5.LabelHandler$h) self).animationStepX = Float.intBitsToFloat(i0);
                    o0 = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    o0 = o1;
                case 7:
                    o0 = ((api.m5.LabelHandler$i) o0).a();
                    o0 = ((api.m5.Points$a) o0).b();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o3 = ((api.m5.LabelHandler$h) self).labelPoints;
                    if (o3 != null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 10; continue;
                case 9:
                    o1 = o3;
                case 10:
                    o1 = ((api.m5.LabelHandler$i) o1).b();
                    o1 = ((api.m5.Points$a) o1).b();
                    i1 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i1 = ((api.m5.LabelHandler$h) self).animationInvalidationCount;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i1));
                    ((api.m5.LabelHandler$h) self).animationStepY = Float.intBitsToFloat(i0);
                case 11:
                    return;
            }
        }
    }
}
