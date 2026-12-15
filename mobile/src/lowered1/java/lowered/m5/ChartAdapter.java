package lowered.m5;

/** ChartAdapter.kt (m5.d) */
public final class ChartAdapter {
    /** Lm5/h; */
    public Object labelHandler;
    /** Landroid/graphics/Paint; */
    public Object legendTextPaint;
    /** Landroid/graphics/Paint; */
    public Object edgesPaint;
    /** Landroid/graphics/Paint; */
    public Object curvePaint;
    /** Landroid/graphics/Bitmap; */
    public Object cachedCurve;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/util/Collection; */
    public Object points;
    public float curveStrokeWidth;
    public int curveColor;
    public boolean roundedEdges;
    public float shadowBlurRadius;
    public float chartTopOffset;
    public float chartBottomOffset;
    public int markerColor;
    public float markerOffset;
    public float labelTextSize;
    public float labelTextPadding;
    /** Landroid/graphics/Typeface; */
    public Object labelTextTypeface;
    public int labelTextColor;
    public int lineColor;
    public float lineStrokeWidth;
    public float markerRoundRectRadius;
    /** Lkotlin/jvm/functions/Function1; */
    public Object labelTextCreator;
    public String legendStartText;
    public String legendEndText;
    public int legendTextColor;
    public float legendTextSize;
    public float legendTextMarginHorizontal;
    public float legendTextMarginVertical;
    /** Landroid/graphics/Typeface; */
    public Object legendTextTypeface;
    /** Ljava/util/ArrayList; */
    public Object mappedPoints;

    /** <init>(Landroid/content/Context;Ljava/util/Collection;FIZFFFIFFFLandroid/graphics/Typeface;IIFFLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;IFFFLandroid/graphics/Typeface;)V */
    public static void initialize(Object self, Object context, Object points, float curveStrokeWidth, int curveColor, int roundedEdges, float shadowBlurRadius, float chartTopOffset, float chartBottomOffset, int markerColor, float markerOffset, float labelTextSize, float labelTextPadding, Object labelTextTypeface, int labelTextColor, int lineColor, float lineStrokeWidth, float markerRoundRectRadius, Object labelTextCreator, Object legendStartText, Object legendEndText, int legendTextColor, float legendTextSize, float legendTextMarginHorizontal, float legendTextMarginVertical, Object legendTextTypeface) throws Throwable {
        int bits3 = Float.floatToRawIntBits(curveStrokeWidth);
        int bits6 = Float.floatToRawIntBits(shadowBlurRadius);
        int bits7 = Float.floatToRawIntBits(chartTopOffset);
        int bits8 = Float.floatToRawIntBits(chartBottomOffset);
        int bits10 = Float.floatToRawIntBits(markerOffset);
        int bits11 = Float.floatToRawIntBits(labelTextSize);
        int bits12 = Float.floatToRawIntBits(labelTextPadding);
        int bits16 = Float.floatToRawIntBits(lineStrokeWidth);
        int bits17 = Float.floatToRawIntBits(markerRoundRectRadius);
        int bits22 = Float.floatToRawIntBits(legendTextSize);
        int bits23 = Float.floatToRawIntBits(legendTextMarginHorizontal);
        int bits24 = Float.floatToRawIntBits(legendTextMarginVertical);
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o10 = null, o11 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0;
        o0 = self;
        o1 = context;
        o2 = points;
        i3 = bits3;
        i4 = curveColor;
        o5 = labelTextTypeface;
        o6 = legendStartText;
        o7 = legendEndText;
        i8 = legendTextColor;
        i9 = bits22;
        o10 = legendTextTypeface;
        o11 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o11);
        o11 = "points";
        api.kotlin.jvm.internal.Intrinsics.g(points, o11);
        o11 = "labelTextTypeface";
        api.kotlin.jvm.internal.Intrinsics.g(o5, o11);
        o11 = "legendStartText";
        api.kotlin.jvm.internal.Intrinsics.g(o6, o11);
        o11 = "legendEndText";
        api.kotlin.jvm.internal.Intrinsics.g(o7, o11);
        o11 = "legendTextTypeface";
        api.kotlin.jvm.internal.Intrinsics.g(o10, o11);
        ((api.java.lang.Object) self).$init();
        ((api.m5.ChartAdapter) o0).context = o1;
        ((api.m5.ChartAdapter) o0).points = o2;
        ((api.m5.ChartAdapter) o0).curveStrokeWidth = Float.intBitsToFloat(i3);
        ((api.m5.ChartAdapter) o0).curveColor = i4;
        i1 = roundedEdges;
        ((api.m5.ChartAdapter) o0).roundedEdges = i1;
        i1 = bits6;
        ((api.m5.ChartAdapter) o0).shadowBlurRadius = Float.intBitsToFloat(i1);
        i1 = bits7;
        ((api.m5.ChartAdapter) o0).chartTopOffset = Float.intBitsToFloat(i1);
        i1 = bits8;
        ((api.m5.ChartAdapter) o0).chartBottomOffset = Float.intBitsToFloat(i1);
        i1 = markerColor;
        ((api.m5.ChartAdapter) o0).markerColor = i1;
        i1 = bits10;
        ((api.m5.ChartAdapter) o0).markerOffset = Float.intBitsToFloat(i1);
        i1 = bits11;
        ((api.m5.ChartAdapter) o0).labelTextSize = Float.intBitsToFloat(i1);
        i1 = bits12;
        ((api.m5.ChartAdapter) o0).labelTextPadding = Float.intBitsToFloat(i1);
        ((api.m5.ChartAdapter) o0).labelTextTypeface = o5;
        i1 = labelTextColor;
        ((api.m5.ChartAdapter) o0).labelTextColor = i1;
        i1 = lineColor;
        ((api.m5.ChartAdapter) o0).lineColor = i1;
        i1 = bits16;
        ((api.m5.ChartAdapter) o0).lineStrokeWidth = Float.intBitsToFloat(i1);
        i1 = bits17;
        ((api.m5.ChartAdapter) o0).markerRoundRectRadius = Float.intBitsToFloat(i1);
        o1 = labelTextCreator;
        ((api.m5.ChartAdapter) o0).labelTextCreator = o1;
        ((api.m5.ChartAdapter) o0).legendStartText = o6;
        ((api.m5.ChartAdapter) o0).legendEndText = o7;
        ((api.m5.ChartAdapter) o0).legendTextColor = i8;
        ((api.m5.ChartAdapter) o0).legendTextSize = Float.intBitsToFloat(i9);
        i1 = bits23;
        ((api.m5.ChartAdapter) o0).legendTextMarginHorizontal = Float.intBitsToFloat(i1);
        i1 = bits24;
        ((api.m5.ChartAdapter) o0).legendTextMarginVertical = Float.intBitsToFloat(i1);
        ((api.m5.ChartAdapter) o0).legendTextTypeface = o10;
        o1 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o1).$init();
        ((api.m5.ChartAdapter) o0).mappedPoints = o1;
        o1 = api.android.graphics.Paint.$allocate();
        i2 = 1;
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.android.graphics.Paint) o1).setTypeface(o10);
        ((api.android.graphics.Paint) o1).setColor(i8);
        ((api.android.graphics.Paint) o1).setTextSize(Float.intBitsToFloat(i9));
        ((api.m5.ChartAdapter) o0).legendTextPaint = o1;
        o1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.android.graphics.Paint) o1).setColor(i4);
        o5 = api.android.graphics.Paint$Style.FILL;
        ((api.android.graphics.Paint) o1).setStyle(o5);
        i5 = 0x3f800000;
        ((api.android.graphics.Paint) o1).setStrokeWidth(Float.intBitsToFloat(i5));
        ((api.m5.ChartAdapter) o0).edgesPaint = o1;
        o1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o1).$init(i2);
        ((api.android.graphics.Paint) o1).setColor(i4);
        o2 = api.android.graphics.Paint$Style.STROKE;
        ((api.android.graphics.Paint) o1).setStyle(o2);
        ((api.android.graphics.Paint) o1).setStrokeWidth(Float.intBitsToFloat(bits3));
        ((api.m5.ChartAdapter) o0).curvePaint = o1;
        return;
    }

    /** a(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.m5.ChartAdapter.m(arg1, arg2, arg3);
        return iA0;
    }

    /** m(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)I */
    public static int m(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$tmp0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg3);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Number.class);
        iA0 = ((api.java.lang.Number) arg1).intValue();
        return iA0;
    }

    /** b(Landroid/graphics/Path;Landroid/graphics/Rect;Lm5/e;Lm5/e;)Landroid/graphics/drawable/ShapeDrawable; */
    public static Object b(Object self, Object path, Object rect, Object endPoint, Object startPoint) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).shadowBlurRadius);
                    i1 = 0;
                    o1 = null;
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 > 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    path = null;
                    return path;
                case 2:
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init(path);
                    path = ((api.m5.Points$a) endPoint).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) path).floatValue());
                    i1 = 1000;
                    i1 = Float.floatToRawIntBits((float) i1);
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i1));
                    o2 = ((api.m5.Points$a) endPoint).b();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2));
                    path = ((api.m5.Points$a) endPoint).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) path).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i1));
                    iA3 = ((api.android.graphics.Rect) rect).bottom;
                    iA3 = Float.floatToRawIntBits((float) iA3);
                    i1 = 0x447a0000;
                    iA3 = Float.floatToRawIntBits(Float.intBitsToFloat(iA3) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3));
                    path = ((api.m5.Points$a) startPoint).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) path).floatValue());
                    iA3 = 0x42c80000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA3));
                    i2 = ((api.android.graphics.Rect) rect).bottom;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i1));
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(i2));
                    path = ((api.m5.Points$a) startPoint).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) path).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA3));
                    endPoint = ((api.m5.Points$a) startPoint).b();
                    iA3 = Float.floatToRawIntBits(((api.java.lang.Number) endPoint).floatValue());
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3));
                    path = ((api.m5.Points$a) startPoint).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) path).floatValue());
                    endPoint = ((api.m5.Points$a) startPoint).b();
                    iA3 = Float.floatToRawIntBits(((api.java.lang.Number) endPoint).floatValue());
                    ((api.android.graphics.Path) o0).lineTo(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA3));
                    path = api.android.graphics.drawable.ShapeDrawable.$allocate();
                    endPoint = api.android.graphics.drawable.shapes.PathShape.$allocate();
                    iA4 = ((api.android.graphics.Rect) rect).width();
                    iA4 = Float.floatToRawIntBits((float) iA4);
                    i1 = ((api.android.graphics.Rect) rect).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.drawable.shapes.PathShape) endPoint).$init(o0, Float.intBitsToFloat(iA4), Float.intBitsToFloat(i1));
                    ((api.android.graphics.drawable.ShapeDrawable) path).$init(endPoint);
                    iA3 = ((api.android.graphics.Rect) rect).left;
                    iA4 = ((api.android.graphics.Rect) rect).top;
                    i0 = ((api.android.graphics.Rect) rect).right;
                    iA2 = ((api.android.graphics.Rect) rect).bottom;
                    ((api.android.graphics.drawable.Drawable) path).setBounds(iA3, iA4, i0, iA2);
                    rect = ((api.android.graphics.drawable.ShapeDrawable) path).getPaint();
                    endPoint = ((api.m5.ChartAdapter) self).curvePaint;
                    iA3 = ((api.android.graphics.Paint) endPoint).getColor();
                    ((api.android.graphics.Paint) rect).setColor(iA3);
                    iA3 = 1;
                    ((api.android.graphics.Paint) rect).setAntiAlias(iA3);
                    endPoint = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) rect).setStyle(endPoint);
                    iA3 = 0x3f800000;
                    ((api.android.graphics.Paint) rect).setStrokeWidth(Float.intBitsToFloat(iA3));
                    endPoint = api.android.graphics.Paint$Cap.ROUND;
                    ((api.android.graphics.Paint) rect).setStrokeCap(endPoint);
                    endPoint = api.android.graphics.BlurMaskFilter.$allocate();
                    iA4 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).shadowBlurRadius);
                    o0 = api.android.graphics.BlurMaskFilter$Blur.OUTER;
                    ((api.android.graphics.BlurMaskFilter) endPoint).$init(Float.intBitsToFloat(iA4), o0);
                    ((api.android.graphics.Paint) rect).setMaskFilter(endPoint);
                    return path;
            }
        }
    }

    /** c(Ljava/util/List;Landroid/graphics/Rect;)Landroid/graphics/Matrix; */
    public static Object c(Object self, Object list, Object rect) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    list = ((api.java.lang.Iterable) list).iterator();
                    i0 = 0x7f7fffff;
                    i1 = 1;
                    i2 = i0;
                    i3 = i1;
                    i4 = i3;
                case 1:
                    i5 = ((api.java.util.Iterator) list).hasNext();
                    if (i5 == 0) { block = 10; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) list).next();
                    o5 = bridge.Runtime.cast(o5, api.m5.Points$e.class);
                    o6 = ((api.m5.Points$a) o5).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i0));
                    if (i6 >= 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.m5.Points$a) o5).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                case 4:
                    o6 = ((api.m5.Points$a) o5).b();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i6), Float.intBitsToFloat(i2));
                    if (i6 >= 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.m5.Points$a) o5).b();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                case 6:
                    o6 = ((api.m5.Points$a) o5).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i4));
                    if (i6 <= 0) { block = 8; continue; }
                case 7:
                    o4 = ((api.m5.Points$a) o5).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                case 8:
                    o6 = ((api.m5.Points$a) o5).b();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i3));
                    if (i6 <= 0) { block = 1; continue; }
                case 9:
                    o3 = ((api.m5.Points$a) o5).b();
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
                    list = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) list).$init();
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    ((api.android.graphics.Matrix) list).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = ((api.m5.ChartAdapter) self).roundedEdges;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = ((api.android.graphics.Rect) rect).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.m5.ChartAdapter) self).curvePaint;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getStrokeWidth());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    i1 = ((api.android.graphics.Rect) rect).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Matrix) list).postScale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = ((api.android.graphics.Rect) rect).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    o1 = ((api.m5.ChartAdapter) self).curvePaint;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getStrokeWidth());
                    i2 = 2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = ((api.android.graphics.Rect) rect).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Matrix) list).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    block = 15; continue;
                case 14:
                    i0 = ((api.android.graphics.Rect) rect).width();
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i4));
                    i1 = ((api.android.graphics.Rect) rect).height();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Matrix) list).postScale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    i0 = ((api.android.graphics.Rect) rect).left;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = ((api.android.graphics.Rect) rect).top;
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.Matrix) list).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                case 15:
                    i0 = ((api.android.graphics.Rect) rect).centerX();
                    i0 = Float.floatToRawIntBits((float) i0);
                    iA2 = ((api.android.graphics.Rect) rect).centerY();
                    iA2 = Float.floatToRawIntBits((float) iA2);
                    i1 = 0x3f800000;
                    i2 = -1082130432;
                    ((api.android.graphics.Matrix) list).postScale(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), Float.intBitsToFloat(i0), Float.intBitsToFloat(iA2));
                    return list;
            }
        }
    }

    /** d(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z */
    public static int d(Object self, Object canvas, Object rect) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "canvas";
        api.kotlin.jvm.internal.Intrinsics.g(canvas, o0);
        o0 = "rect";
        api.kotlin.jvm.internal.Intrinsics.g(rect, o0);
        ((api.m5.ChartAdapter) self).e(canvas, rect);
        ((api.m5.ChartAdapter) self).g(canvas, rect);
        iA1 = ((api.m5.ChartAdapter) self).f(canvas, rect);
        return iA1;
    }

    /** e(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void e(Object self, Object canvas, Object rect) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.ChartAdapter) self).cachedCurve;
                    o1 = "cachedCurve";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    o0 = o3;
                case 3:
                    ((api.android.graphics.Canvas) canvas).drawBitmap(o0, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    return;
                case 4:
                    o0 = api.android.graphics.Rect.$allocate();
                    i4 = ((api.android.graphics.Rect) rect).left;
                    i5 = ((api.android.graphics.Rect) rect).top;
                    i6 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).chartTopOffset);
                    i6 = (int) Float.intBitsToFloat(i6);
                    i5 = i5 + i6;
                    i6 = ((api.android.graphics.Rect) rect).right;
                    i7 = ((api.android.graphics.Rect) rect).bottom;
                    i8 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).chartBottomOffset);
                    i8 = (int) Float.intBitsToFloat(i8);
                    i7 = i7 - i8;
                    ((api.android.graphics.Rect) o0).$init(i4, i5, i6, i7);
                    o4 = ((api.m5.ChartAdapter) self).points;
                    o5 = api.m5.Comparisons$b$d$b.$allocate();
                    ((api.m5.Comparisons$b$d$b) o5).$init();
                    o4 = api.f7.q.S0(o4, o5);
                    ((api.m5.ChartAdapter) self).points = o4;
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o5 = ((api.m5.ChartAdapter) self).mappedPoints;
                    ((api.m5.ChartAdapter) self).l(o0, o5, o4);
                    i0 = ((api.java.util.ArrayList) o4).isEmpty();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o0 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) o0).$init();
                    ((api.m5.ChartAdapter) self).i(o0, o4);
                    o5 = api.f7.q.l0(o4);
                    o5 = bridge.Runtime.cast(o5, api.e7.Tuples$n.class);
                    o5 = ((api.e7.Tuples$n) o5).c();
                    o5 = bridge.Runtime.cast(o5, api.m5.Points$e.class);
                    o4 = api.f7.q.w0(o4);
                    o4 = bridge.Runtime.cast(o4, api.e7.Tuples$n.class);
                    o4 = ((api.e7.Tuples$n) o4).c();
                    o4 = bridge.Runtime.cast(o4, api.m5.Points$e.class);
                    rect = ((api.m5.ChartAdapter) self).b(o0, rect, o4, o5);
                    i6 = ((api.android.graphics.Canvas) canvas).getWidth();
                    i7 = ((api.android.graphics.Canvas) canvas).getHeight();
                    o8 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o6 = api.android.graphics.Bitmap.createBitmap(i6, i7, o8);
                    o7 = "createBitmap(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o6, o7);
                    ((api.m5.ChartAdapter) self).cachedCurve = o6;
                    o6 = api.android.graphics.Canvas.$allocate();
                    o7 = ((api.m5.ChartAdapter) self).cachedCurve;
                    if (o7 != null) { block = 8; continue; }
                case 7:
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    o7 = o3;
                case 8:
                    ((api.android.graphics.Canvas) o6).$init(o7);
                    o7 = ((api.m5.ChartAdapter) self).curvePaint;
                    ((api.android.graphics.Canvas) o6).drawPath(o0, o7);
                    if (rect == null) { block = 10; continue; }
                case 9:
                    ((api.android.graphics.drawable.ShapeDrawable) rect).draw(o6);
                case 10:
                    iA2 = ((api.m5.ChartAdapter) self).roundedEdges;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    ((api.m5.ChartAdapter) self).h(o5, o4, o6);
                case 12:
                    rect = ((api.m5.ChartAdapter) self).cachedCurve;
                    if (rect != null) { block = 14; continue; }
                case 13:
                    api.kotlin.jvm.internal.Intrinsics.x(o1);
                    rect = o3;
                case 14:
                    ((api.android.graphics.Canvas) canvas).drawBitmap(rect, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    return;
            }
        }
    }

    /** f(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z */
    public static int f(Object self, Object canvas, Object rect) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m5.ChartAdapter) self).k();
                    o0 = ((api.m5.ChartAdapter) self).labelHandler;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "labelHandler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    iA1 = ((api.m5.LabelHandler$h) o0).a(canvas, rect);
                    return iA1;
            }
        }
    }

    /** g(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V */
    public static void g(Object self, Object canvas, Object rect) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA2 = 0;
        o0 = ((api.m5.ChartAdapter) self).legendStartText;
        i1 = ((api.android.graphics.Rect) rect).left;
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).legendTextMarginHorizontal);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
        i2 = ((api.android.graphics.Rect) rect).top;
        i2 = Float.floatToRawIntBits((float) i2);
        i3 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).legendTextMarginVertical);
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        o3 = ((api.m5.ChartAdapter) self).legendTextPaint;
        i3 = Float.floatToRawIntBits(api.m5.StringExtensions.a(o0, o3));
        i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
        o3 = ((api.m5.ChartAdapter) self).legendTextPaint;
        ((api.android.graphics.Canvas) canvas).drawText(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(i2), o3);
        o0 = ((api.m5.ChartAdapter) self).legendEndText;
        i1 = ((api.android.graphics.Rect) rect).right;
        i1 = Float.floatToRawIntBits((float) i1);
        i2 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).legendTextMarginHorizontal);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
        o2 = ((api.m5.ChartAdapter) self).legendTextPaint;
        o3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o3).$init();
        i2 = Float.floatToRawIntBits(api.m5.StringExtensions.b(o0, o2, o3));
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
        iA2 = ((api.android.graphics.Rect) rect).top;
        iA2 = Float.floatToRawIntBits((float) iA2);
        i2 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).legendTextMarginVertical);
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i2));
        o2 = ((api.m5.ChartAdapter) self).legendStartText;
        o3 = ((api.m5.ChartAdapter) self).legendTextPaint;
        i2 = Float.floatToRawIntBits(api.m5.StringExtensions.a(o2, o3));
        iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(i2));
        o2 = ((api.m5.ChartAdapter) self).legendTextPaint;
        ((api.android.graphics.Canvas) canvas).drawText(o0, Float.intBitsToFloat(i1), Float.intBitsToFloat(iA2), o2);
        return;
    }

    /** h(Lm5/e;Lm5/e;Landroid/graphics/Canvas;)V */
    public static void h(Object self, Object firstPoint, Object lastPoint, Object canvas) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        o0 = ((api.m5.Points$a) firstPoint).a();
        i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
        firstPoint = ((api.m5.Points$a) firstPoint).b();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) firstPoint).floatValue());
        o1 = ((api.m5.ChartAdapter) self).curvePaint;
        i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getStrokeWidth());
        i2 = 2;
        i2 = Float.floatToRawIntBits((float) i2);
        i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
        o3 = ((api.m5.ChartAdapter) self).edgesPaint;
        ((api.android.graphics.Canvas) canvas).drawCircle(Float.intBitsToFloat(i0), Float.intBitsToFloat(iA1), Float.intBitsToFloat(i1), o3);
        firstPoint = ((api.m5.Points$a) lastPoint).a();
        iA1 = Float.floatToRawIntBits(((api.java.lang.Number) firstPoint).floatValue());
        lastPoint = ((api.m5.Points$a) lastPoint).b();
        iA2 = Float.floatToRawIntBits(((api.java.lang.Number) lastPoint).floatValue());
        o0 = ((api.m5.ChartAdapter) self).curvePaint;
        i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getStrokeWidth());
        i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
        o1 = ((api.m5.ChartAdapter) self).edgesPaint;
        ((api.android.graphics.Canvas) canvas).drawCircle(Float.intBitsToFloat(iA1), Float.intBitsToFloat(iA2), Float.intBitsToFloat(i0), o1);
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
                    o0 = bridge.Runtime.cast(o0, api.e7.Tuples$n.class);
                    o1 = ((api.e7.Tuples$n) o0).a();
                    o1 = bridge.Runtime.cast(o1, api.m5.Points$e.class);
                    o0 = ((api.e7.Tuples$n) o0).b();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Number.class);
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o2 = ((api.m5.Points$a) o1).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    o3 = ((api.m5.Points$a) o1).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    ((api.android.graphics.Path) o7).moveTo(Float.intBitsToFloat(i2), Float.intBitsToFloat(i3));
                    i10 = 1;
                    o12 = o1;
                    i6 = i10;
                case 1:
                    if (i6 >= i9) { block = 23; continue; }
                case 2:
                    o1 = ((api.java.util.List) o8).get(i6);
                    o1 = bridge.Runtime.cast(o1, api.e7.Tuples$n.class);
                    o2 = ((api.e7.Tuples$n) o1).a();
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.m5.Points$e.class);
                    o1 = ((api.e7.Tuples$n) o1).b();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Number.class);
                    i20 = Float.floatToRawIntBits(((api.java.lang.Number) o1).floatValue());
                    i1 = 0;
                    o1 = null;
                    i2 = bridge.Runtime.cmpg(Float.intBitsToFloat(i20), Float.intBitsToFloat(i1));
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.m5.Points$a) o5).a();
                    i0 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o1 = ((api.m5.Points$a) o5).b();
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
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    block = 7; continue;
                case 6:
                    o2 = api.e7.Tuples$n.$allocate();
                    i3 = 0;
                    o3 = null;
                    ((api.e7.Tuples$n) o2).$init(o3, o3);
                case 7:
                    o2 = ((api.e7.Tuples$n) o2).b();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Float.class);
                    i3 = Float.floatToRawIntBits(api.m5.Bezier.c(o12, o5));
                    o4 = ((api.m5.Points$a) o5).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    o11 = ((api.m5.Points$a) o12).a();
                    i11 = Float.floatToRawIntBits(((api.java.lang.Number) o11).floatValue());
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i11));
                    o11 = ((api.m5.Points$a) o5).b();
                    i11 = Float.floatToRawIntBits(((api.java.lang.Number) o11).floatValue());
                    o13 = ((api.m5.Points$a) o12).b();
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
                    o0 = api.m5.Bezier.b(i11, o12, Float.intBitsToFloat(i13), Float.intBitsToFloat(i14), o15, Float.intBitsToFloat(i16), Float.intBitsToFloat(i17));
                    block = 15; continue;
                case 14:
                    o0 = api.m5.Bezier.a(o12, Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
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
                    o1 = api.m5.Bezier.e(i13, o14, Float.intBitsToFloat(i15), Float.intBitsToFloat(i16), o17, Float.intBitsToFloat(i18), Float.intBitsToFloat(i19));
                    block = 21; continue;
                case 20:
                    o1 = api.m5.Bezier.d(o5, Float.intBitsToFloat(i4), Float.intBitsToFloat(i3));
                case 21:
                    o2 = ((api.m5.Points$a) o0).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    o0 = ((api.m5.Points$a) o0).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.Points$a) o1).a();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.Points$a) o1).b();
                    i11 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.Points$a) o5).a();
                    i12 = Float.floatToRawIntBits(((api.java.lang.Number) o0).floatValue());
                    o0 = ((api.m5.Points$a) o5).b();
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
    public static int j(Object self, Object event, float width) throws Throwable {
        int bits2 = Float.floatToRawIntBits(width);
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m5.ChartAdapter) self).k();
                    o0 = ((api.m5.ChartAdapter) self).labelHandler;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "labelHandler";
                    api.kotlin.jvm.internal.Intrinsics.x(o0);
                    i0 = 0;
                    o0 = null;
                case 2:
                    iA1 = ((api.m5.LabelHandler$h) o0).g(event, Float.intBitsToFloat(bits2));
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
                    o0 = ((api.m5.ChartAdapter) self).labelHandler;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.m5.LabelHandler$h.$allocate();
                    o2 = ((api.m5.ChartAdapter) self).context;
                    o3 = ((api.m5.ChartAdapter) self).mappedPoints;
                    i4 = ((api.m5.ChartAdapter) self).markerColor;
                    i5 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).markerOffset);
                    i6 = ((api.m5.ChartAdapter) self).labelTextColor;
                    i7 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).labelTextSize);
                    i8 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).labelTextPadding);
                    o9 = ((api.m5.ChartAdapter) self).labelTextTypeface;
                    i10 = ((api.m5.ChartAdapter) self).lineColor;
                    i11 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).lineStrokeWidth);
                    i12 = Float.floatToRawIntBits(((api.m5.ChartAdapter) self).markerRoundRectRadius);
                    o13 = ((api.m5.ChartAdapter) self).labelTextCreator;
                    o1 = o0;
                    ((api.m5.LabelHandler$h) o1).$init(o2, o3, i4, Float.intBitsToFloat(i5), i6, Float.intBitsToFloat(i7), Float.intBitsToFloat(i8), o9, i10, Float.intBitsToFloat(i11), Float.intBitsToFloat(i12), o13);
                    ((api.m5.ChartAdapter) self).labelHandler = o0;
                    return;
            }
        }
    }

    /** l(Landroid/graphics/Rect;Ljava/util/List;Ljava/util/List;)V */
    public static void l(Object self, Object rect, Object mappedPoints, Object chartPointsWithSlopeRatio) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.ChartAdapter) self).points;
                    o1 = api.m5.ChartAdapter$c.e;
                    o2 = api.m5.c.$allocate();
                    ((api.m5.c) o2).$init(o1);
                    o0 = api.f7.q.C0(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.m5.Points$a.class);
                    o1 = ((api.m5.ChartAdapter) self).points;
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
                    o3 = bridge.Runtime.cast(o3, api.m5.Points$a.class);
                    o4 = api.m5.Points$e.$allocate();
                    o5 = ((api.m5.ChartAdapter) self).n(o3, o0);
                    if (o5 == null) { block = 4; continue; }
                case 3:
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    block = 5; continue;
                case 4:
                    o5 = ((api.m5.Points$a) o3).a();
                    block = 3; continue;
                case 5:
                    o3 = ((api.m5.Points$a) o3).b();
                    i3 = Float.floatToRawIntBits(((api.java.lang.Number) o3).floatValue());
                    ((api.m5.Points$e) o4).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i3));
                    ((api.java.util.Collection) o2).add(o4);
                    block = 1; continue;
                case 6:
                    rect = ((api.m5.ChartAdapter) self).c(o2, rect);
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
                    o4 = bridge.Runtime.cast(o4, api.m5.Points$e.class);
                    i3 = i3 * 2;
                    o6 = ((api.m5.Points$a) o4).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i6);
                    i3 = i3 + 1;
                    o4 = ((api.m5.Points$a) o4).b();
                    i4 = Float.floatToRawIntBits(((api.java.lang.Number) o4).floatValue());
                    ((float[]) o0)[i3] = Float.intBitsToFloat(i4);
                    i3 = i5;
                    block = 7; continue;
                case 11:
                    ((api.android.graphics.Matrix) rect).mapPoints(o0);
                    rect = ((api.m5.ChartAdapter) self).points;
                    rect = ((api.java.lang.Iterable) rect).iterator();
                case 12:
                    i1 = ((api.java.util.Iterator) rect).hasNext();
                    if (i1 == 0) { block = 20; continue; }
                case 13:
                    o1 = ((api.java.util.Iterator) rect).next();
                    i3 = i2 + 1;
                    if (i2 >= 0) { block = 15; continue; }
                case 14:
                    api.f7.q.w();
                case 15:
                    o1 = bridge.Runtime.cast(o1, api.m5.Points$a.class);
                    o4 = api.m5.Points$e.$allocate();
                    i2 = i2 * 2;
                    i5 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    i2 = i2 + 1;
                    i2 = Float.floatToRawIntBits(((float[]) o0)[i2]);
                    ((api.m5.Points$e) o4).$init(Float.intBitsToFloat(i5), Float.intBitsToFloat(i2));
                    o2 = api.f7.q.y0(chartPointsWithSlopeRatio);
                    o2 = bridge.Runtime.cast(o2, api.e7.Tuples$n.class);
                    if (o2 == null) { block = 18; continue; }
                case 16:
                    o2 = ((api.e7.Tuples$n) o2).c();
                    o2 = bridge.Runtime.cast(o2, api.m5.Points$e.class);
                    if (o2 == null) { block = 18; continue; }
                case 17:
                    o5 = ((api.m5.Points$a) o2).b();
                    i5 = Float.floatToRawIntBits(((api.java.lang.Number) o5).floatValue());
                    o6 = ((api.m5.Points$a) o4).b();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    o6 = ((api.m5.Points$a) o4).a();
                    i6 = Float.floatToRawIntBits(((api.java.lang.Number) o6).floatValue());
                    o2 = ((api.m5.Points$a) o2).a();
                    i2 = Float.floatToRawIntBits(((api.java.lang.Number) o2).floatValue());
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i2));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i6));
                    block = 19; continue;
                case 18:
                    i5 = 0;
                    o5 = null;
                case 19:
                    o2 = api.e7.Tuples$n.$allocate();
                    o5 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i5));
                    ((api.e7.Tuples$n) o2).$init(o4, o5);
                    ((api.java.util.List) chartPointsWithSlopeRatio).add(o2);
                    o2 = api.e7.Tuples$n.$allocate();
                    ((api.e7.Tuples$n) o2).$init(o1, o4);
                    ((api.java.util.List) mappedPoints).add(o2);
                    i2 = i3;
                    block = 12; continue;
                case 20:
                    return;
            }
        }
    }

    /** n(Lm5/a;Lm5/a;)Ljava/lang/Number; */
    public static Object n(Object self, Object p1, Object p2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        long l0 = 0L, lA1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m5.Points$a) p1).a();
                    i0 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 1:
                    if (p2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.m5.Points$a) p2).a();
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    i0 = (o0 instanceof api.java.lang.Long ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    p1 = ((api.m5.Points$a) p1).a();
                    l0 = ((api.java.lang.Number) p1).longValue();
                    p1 = ((api.m5.Points$a) p2).a();
                    lA1 = ((api.java.lang.Number) p1).longValue();
                    l0 = l0 - lA1;
                    o1 = api.java.lang.Long.valueOf(l0);
                    block = 36; continue;
                case 6:
                    o0 = ((api.m5.Points$a) p1).a();
                    i0 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 7:
                    if (p2 == null) { block = 9; continue; }
                case 8:
                    o0 = ((api.m5.Points$a) p2).a();
                    block = 10; continue;
                case 9:
                    o0 = o1;
                case 10:
                    i0 = (o0 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    p1 = ((api.m5.Points$a) p1).a();
                    iA1 = ((api.java.lang.Number) p1).intValue();
                    p2 = ((api.m5.Points$a) p2).a();
                    iA2 = ((api.java.lang.Number) p2).intValue();
                    iA1 = iA1 - iA2;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 36; continue;
                case 12:
                    o0 = ((api.m5.Points$a) p1).a();
                    i0 = (o0 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 13:
                    if (p2 == null) { block = 15; continue; }
                case 14:
                    o0 = ((api.m5.Points$a) p2).a();
                    block = 16; continue;
                case 15:
                    o0 = o1;
                case 16:
                    i0 = (o0 instanceof api.java.lang.Short ? 1 : 0);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    p1 = ((api.m5.Points$a) p1).a();
                    iA1 = ((api.java.lang.Number) p1).shortValue();
                    p2 = ((api.m5.Points$a) p2).a();
                    iA2 = ((api.java.lang.Number) p2).shortValue();
                    iA1 = iA1 - iA2;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 36; continue;
                case 18:
                    o0 = ((api.m5.Points$a) p1).a();
                    i0 = (o0 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 19:
                    if (p2 == null) { block = 21; continue; }
                case 20:
                    o0 = ((api.m5.Points$a) p2).a();
                    block = 22; continue;
                case 21:
                    o0 = o1;
                case 22:
                    i0 = (o0 instanceof api.java.lang.Byte ? 1 : 0);
                    if (i0 == 0) { block = 24; continue; }
                case 23:
                    p1 = ((api.m5.Points$a) p1).a();
                    iA1 = ((api.java.lang.Number) p1).byteValue();
                    p2 = ((api.m5.Points$a) p2).a();
                    iA2 = ((api.java.lang.Number) p2).byteValue();
                    iA1 = iA1 - iA2;
                    o1 = api.java.lang.Integer.valueOf(iA1);
                    block = 36; continue;
                case 24:
                    o0 = ((api.m5.Points$a) p1).a();
                    i0 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 25:
                    if (p2 == null) { block = 27; continue; }
                case 26:
                    o0 = ((api.m5.Points$a) p2).a();
                    block = 28; continue;
                case 27:
                    o0 = o1;
                case 28:
                    i0 = (o0 instanceof api.java.lang.Double ? 1 : 0);
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    p1 = ((api.m5.Points$a) p1).a();
                    l0 = Double.doubleToRawLongBits(((api.java.lang.Number) p1).doubleValue());
                    p1 = ((api.m5.Points$a) p2).a();
                    lA1 = Double.doubleToRawLongBits(((api.java.lang.Number) p1).doubleValue());
                    l0 = Double.doubleToRawLongBits(Double.longBitsToDouble(l0) - Double.longBitsToDouble(lA1));
                    o1 = api.java.lang.Double.valueOf(Double.longBitsToDouble(l0));
                    block = 36; continue;
                case 30:
                    o0 = ((api.m5.Points$a) p1).a();
                    i0 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 31:
                    if (p2 == null) { block = 33; continue; }
                case 32:
                    o0 = ((api.m5.Points$a) p2).a();
                    block = 34; continue;
                case 33:
                    o0 = o1;
                case 34:
                    i0 = (o0 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 36; continue; }
                case 35:
                    p1 = ((api.m5.Points$a) p1).a();
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Number) p1).floatValue());
                    p2 = ((api.m5.Points$a) p2).a();
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Number) p2).floatValue());
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(iA2));
                    o1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
                case 36:
                    return o1;
            }
        }
    }
}
