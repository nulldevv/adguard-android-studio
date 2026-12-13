package p409m5;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;
import android.view.MotionEvent;
import androidx.annotation.ColorInt;
import androidx.annotation.Px;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.Number;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p323e7.Tuples;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p367i7.Comparisons;
import p409m5.Points;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m5.d, reason: use source file name */
/* JADX INFO: compiled from: ChartAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0006:\u0001ZB\u0085\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\t\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0011\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u0014\u001a\u00020\r\u0012\b\b\u0001\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u000b\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0001\u0010\u001a\u001a\u00020\r\u0012\b\b\u0001\u0010\u001b\u001a\u00020\r\u0012\b\b\u0001\u0010\u001c\u001a\u00020\u000b\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u000b\u0012\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e\u0012\u0006\u0010!\u001a\u00020\u001f\u0012\u0006\u0010\"\u001a\u00020\u001f\u0012\b\b\u0001\u0010#\u001a\u00020\r\u0012\b\b\u0001\u0010$\u001a\u00020\u000b\u0012\b\b\u0001\u0010%\u001a\u00020\u000b\u0012\b\b\u0001\u0010&\u001a\u00020\u000b\u0012\u0006\u0010'\u001a\u00020\u0018¢\u0006\u0004\b(\u0010)J\u001d\u0010.\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,¢\u0006\u0004\b.\u0010/J\u001f\u00103\u001a\u00020\u000f2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u000b¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u0002052\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u000f2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b8\u0010/J\u000f\u00109\u001a\u000205H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u0002052\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\b;\u00107J'\u0010?\u001a\u0002052\u0006\u0010=\u001a\u00020<2\u0006\u0010>\u001a\u00020<2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b?\u0010@JK\u0010E\u001a\u0002052\u0006\u0010-\u001a\u00020,2\u0018\u0010C\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020<0B0A2\u0018\u0010D\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000b0B0AH\u0002¢\u0006\u0004\bE\u0010FJ-\u0010J\u001a\u000205*\u00020G2\u0018\u0010I\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000b0B0HH\u0002¢\u0006\u0004\bJ\u0010KJ1\u0010P\u001a\u0004\u0018\u00010O2\u0006\u0010L\u001a\u00020G2\u0006\u0010-\u001a\u00020,2\u0006\u0010M\u001a\u00020<2\u0006\u0010N\u001a\u00020<H\u0002¢\u0006\u0004\bP\u0010QJ%\u0010T\u001a\u00020S2\f\u0010R\u001a\b\u0012\u0004\u0012\u00020<0H2\u0006\u0010-\u001a\u00020,H\u0002¢\u0006\u0004\bT\u0010UJO\u0010X\u001a\u0004\u0018\u00010\u0001\"\b\b\u0003\u0010\u0002*\u00020\u0001\"\b\b\u0004\u0010\u0003*\u00020\u00012\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u00042\u0014\u0010W\u001a\u0010\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\bX\u0010YR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010\\R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010]R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010^R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010_R\u0014\u0010\u0011\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010]R\u0014\u0010\u0012\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010]R\u0014\u0010\u0013\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010]R\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010^R\u0014\u0010\u0015\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010]R\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010]R\u0014\u0010\u0017\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010]R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010\u001a\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010^R\u0014\u0010\u001b\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010^R\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010]R\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010]R\"\u0010 \u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010fR\u0014\u0010!\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010\"\u001a\u00020\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010hR\u0014\u0010#\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010^R\u0014\u0010$\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bk\u0010]R\u0014\u0010%\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010]R\u0014\u0010&\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010]R\u0014\u0010'\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010aR<\u0010C\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020<0B0oj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020<0B`p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bq\u0010rR(\u0010v\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020s8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bt\u0010uR\u0014\u0010z\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0014\u0010|\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010yR\u0014\u0010~\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b}\u0010yR\u0019\u0010\u0082\u0001\u001a\u00020\u007f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0083\u0001"}, m34209d2 = {"Lm5/d;", "", "X", "Y", "Lm5/a;", "P", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "points", "", "curveStrokeWidth", "", "curveColor", "", "roundedEdges", "shadowBlurRadius", "chartTopOffset", "chartBottomOffset", "markerColor", "markerOffset", "labelTextSize", "labelTextPadding", "Landroid/graphics/Typeface;", "labelTextTypeface", "labelTextColor", "lineColor", "lineStrokeWidth", "markerRoundRectRadius", "Lkotlin/Function1;", "", "labelTextCreator", "legendStartText", "legendEndText", "legendTextColor", "legendTextSize", "legendTextMarginHorizontal", "legendTextMarginVertical", "legendTextTypeface", "<init>", "(Landroid/content/Context;Ljava/util/Collection;FIZFFFIFFFLandroid/graphics/Typeface;IIFFLkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/lang/String;IFFFLandroid/graphics/Typeface;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Rect;", "rect", DateTokenConverter.CONVERTER_KEY, "(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "width", "j", "(Landroid/view/MotionEvent;F)Z", "Le7/E;", "g", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V", "f", "k", "()V", "e", "Lm5/e;", "firstPoint", "lastPoint", "h", "(Lm5/e;Lm5/e;Landroid/graphics/Canvas;)V", "", "Le7/n;", "mappedPoints", "chartPointsWithSlopeRatio", "l", "(Landroid/graphics/Rect;Ljava/util/List;Ljava/util/List;)V", "Landroid/graphics/Path;", "", "pointsWithSlopeRatio", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/graphics/Path;Ljava/util/List;)V", "path", "endPoint", "startPoint", "Landroid/graphics/drawable/ShapeDrawable;", "b", "(Landroid/graphics/Path;Landroid/graphics/Rect;Lm5/e;Lm5/e;)Landroid/graphics/drawable/ShapeDrawable;", "list", "Landroid/graphics/Matrix;", "c", "(Ljava/util/List;Landroid/graphics/Rect;)Landroid/graphics/Matrix;", "p1", "p2", "n", "(Lm5/a;Lm5/a;)Ljava/lang/Number;", "a", "Landroid/content/Context;", "Ljava/util/Collection;", "F", "I", "Z", "m", "Landroid/graphics/Typeface;", "o", "p", "q", "r", "Lkotlin/jvm/functions/Function1;", "s", "Ljava/lang/String;", "t", "u", "v", "w", "x", "y", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "z", "Ljava/util/ArrayList;", "Lm5/h;", "A", "Lm5/h;", "labelHandler", "Landroid/graphics/Paint;", "B", "Landroid/graphics/Paint;", "legendTextPaint", "C", "edgesPaint", "D", "curvePaint", "Landroid/graphics/Bitmap;", "E", "Landroid/graphics/Bitmap;", "cachedCurve", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChartAdapter<X extends Number, Y extends Number, P extends Points<X, Y>> {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public LabelHandler<X, Y, P> labelHandler;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Paint legendTextPaint;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final Paint edgesPaint;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Paint curvePaint;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public Bitmap cachedCurve;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Collection<? extends P> points;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float curveStrokeWidth;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int curveColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean roundedEdges;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final float shadowBlurRadius;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final float chartTopOffset;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final float chartBottomOffset;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int markerColor;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final float markerOffset;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final float labelTextSize;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final float labelTextPadding;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Typeface labelTextTypeface;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final int labelTextColor;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final int lineColor;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final float lineStrokeWidth;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final float markerRoundRectRadius;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Function1<P, String> labelTextCreator;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final String legendStartText;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final String legendEndText;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final int legendTextColor;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final float legendTextSize;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final float legendTextMarginHorizontal;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final float legendTextMarginVertical;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Typeface legendTextTypeface;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final ArrayList<Tuples<P, Points2>> mappedPoints;

    /* JADX INFO: renamed from: m5.d$a */
    /* JADX INFO: compiled from: ChartAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u0000*\b\b\u0003\u0010\u0002*\u00020\u00012\u0012\u0012\u0004\u0012\u00028\u00030\u0003j\b\u0012\u0004\u0012\u00028\u0003`\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00028\u00032\u0006\u0010\b\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lm5/d$a;", "", "T", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "<init>", "()V", "n1", "n2", "", "a", "(Ljava/lang/Number;Ljava/lang/Number;)I", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T extends Number> implements Comparator<T> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(T n10, T n11) {
            Intrinsics3.m34267g(n10, "n1");
            Intrinsics3.m34267g(n11, "n2");
            if ((n10 instanceof Short) && (n11 instanceof Short)) {
                return Intrinsics3.m34269i(n10.intValue(), n11.intValue());
            }
            if ((n10 instanceof Byte) && (n11 instanceof Byte)) {
                return Intrinsics3.m34269i(n10.intValue(), n11.intValue());
            }
            if ((n10 instanceof Float) && (n11 instanceof Float)) {
                return Float.compare(n10.floatValue(), n11.floatValue());
            }
            if ((n10 instanceof Double) && (n11 instanceof Double)) {
                return Double.compare(n10.doubleValue(), n11.doubleValue());
            }
            if ((n10 instanceof Long) && (n11 instanceof Long)) {
                return Intrinsics3.m34270j(n10.longValue(), n11.longValue());
            }
            return ((n10 instanceof Integer) && (n11 instanceof Integer)) ? Intrinsics3.m34269i(n10.intValue(), n11.intValue()) : Intrinsics3.m34270j(n10.longValue(), n11.longValue());
        }
    }

    /* JADX INFO: renamed from: m5.d$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Double.valueOf(((Points) t10).m35075a().doubleValue()), Double.valueOf(((Points) t11).m35075a().doubleValue()));
        }
    }

    /* JADX INFO: renamed from: m5.d$c */
    /* JADX INFO: compiled from: ChartAdapter.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000\"\u0014\b\u0002\u0010\u0004*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00018\u00028\u00022\u000e\u0010\u0007\u001a\n \u0005*\u0004\u0018\u00018\u00028\u0002H\n¢\u0006\u0004\b\t\u0010\n"}, m34209d2 = {"", "X", "Y", "Lm5/a;", "P", "kotlin.jvm.PlatformType", "p1", "p2", "", "a", "(Lm5/a;Lm5/a;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<P, P, Integer> {

        /* JADX INFO: renamed from: e */
        public static final c f37394e = new c();

        public c() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer mo40893invoke(P p10, P p11) {
            return Integer.valueOf(new a().compare(p10.m35075a(), p11.m35075a()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ChartAdapter(Context context, Collection<? extends P> points, @Px float f10, @ColorInt int i10, boolean z9, @Px float f11, @Px float f12, @Px float f13, @ColorInt int i11, @Px float f14, @Px float f15, @Px float f16, Typeface labelTextTypeface, @ColorInt int i12, @ColorInt int i13, @Px float f17, @Px float f18, Function1<? super P, String> function1, String legendStartText, String legendEndText, @ColorInt int i14, @Px float f19, @Px float f20, @Px float f21, Typeface legendTextTypeface) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(points, "points");
        Intrinsics3.m34267g(labelTextTypeface, "labelTextTypeface");
        Intrinsics3.m34267g(legendStartText, "legendStartText");
        Intrinsics3.m34267g(legendEndText, "legendEndText");
        Intrinsics3.m34267g(legendTextTypeface, "legendTextTypeface");
        this.context = context;
        this.points = points;
        this.curveStrokeWidth = f10;
        this.curveColor = i10;
        this.roundedEdges = z9;
        this.shadowBlurRadius = f11;
        this.chartTopOffset = f12;
        this.chartBottomOffset = f13;
        this.markerColor = i11;
        this.markerOffset = f14;
        this.labelTextSize = f15;
        this.labelTextPadding = f16;
        this.labelTextTypeface = labelTextTypeface;
        this.labelTextColor = i12;
        this.lineColor = i13;
        this.lineStrokeWidth = f17;
        this.markerRoundRectRadius = f18;
        this.labelTextCreator = function1;
        this.legendStartText = legendStartText;
        this.legendEndText = legendEndText;
        this.legendTextColor = i14;
        this.legendTextSize = f19;
        this.legendTextMarginHorizontal = f20;
        this.legendTextMarginVertical = f21;
        this.legendTextTypeface = legendTextTypeface;
        this.mappedPoints = new ArrayList<>();
        Paint paint = new Paint(1);
        paint.setTypeface(legendTextTypeface);
        paint.setColor(i14);
        paint.setTextSize(f19);
        this.legendTextPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(i10);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setStrokeWidth(1.0f);
        this.edgesPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setColor(i10);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f10);
        this.curvePaint = paint3;
    }

    /* JADX INFO: renamed from: m */
    public static final int m35085m(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics3.m34267g(tmp0, "$tmp0");
        return ((Number) tmp0.mo40893invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: renamed from: b */
    public final ShapeDrawable m35086b(Path path, Rect rect, Points2 endPoint, Points2 startPoint) {
        if (this.shadowBlurRadius <= 0.0f) {
            return null;
        }
        Path path2 = new Path(path);
        float f10 = 1000;
        path2.lineTo(endPoint.m35075a().floatValue() + f10, endPoint.m35076b().floatValue());
        path2.lineTo(endPoint.m35075a().floatValue() + f10, rect.bottom - 1000.0f);
        path2.lineTo(startPoint.m35075a().floatValue() - 100.0f, rect.bottom - 1000.0f);
        path2.lineTo(startPoint.m35075a().floatValue() - 100.0f, startPoint.m35076b().floatValue());
        path2.lineTo(startPoint.m35075a().floatValue(), startPoint.m35076b().floatValue());
        ShapeDrawable shapeDrawable = new ShapeDrawable(new PathShape(path2, rect.width(), rect.height()));
        shapeDrawable.setBounds(rect.left, rect.top, rect.right, rect.bottom);
        Paint paint = shapeDrawable.getPaint();
        paint.setColor(this.curvePaint.getColor());
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(1.0f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setMaskFilter(new BlurMaskFilter(this.shadowBlurRadius, BlurMaskFilter.Blur.OUTER));
        return shapeDrawable;
    }

    /* JADX INFO: renamed from: c */
    public final Matrix m35087c(List<Points2> list, Rect rect) {
        float fFloatValue = Float.MAX_VALUE;
        float fFloatValue2 = Float.MAX_VALUE;
        float fFloatValue3 = Float.MIN_VALUE;
        float fFloatValue4 = Float.MIN_VALUE;
        for (Points2 points2 : list) {
            if (points2.m35075a().floatValue() < fFloatValue) {
                fFloatValue = points2.m35075a().floatValue();
            }
            if (points2.m35076b().floatValue() < fFloatValue2) {
                fFloatValue2 = points2.m35076b().floatValue();
            }
            if (points2.m35075a().floatValue() > fFloatValue4) {
                fFloatValue4 = points2.m35075a().floatValue();
            }
            if (points2.m35076b().floatValue() > fFloatValue3) {
                fFloatValue3 = points2.m35076b().floatValue();
            }
        }
        if (fFloatValue3 == Float.MIN_VALUE) {
            fFloatValue3 += 100;
        }
        float f10 = fFloatValue4 - fFloatValue;
        float f11 = fFloatValue3 - fFloatValue2;
        Matrix matrix = new Matrix();
        matrix.postTranslate(-fFloatValue, -fFloatValue2);
        if (this.roundedEdges) {
            matrix.postScale((rect.width() - this.curvePaint.getStrokeWidth()) / f10, rect.height() / f11);
            matrix.postTranslate(rect.left + (this.curvePaint.getStrokeWidth() / 2), rect.top);
        } else {
            matrix.postScale(rect.width() / f10, rect.height() / f11);
            matrix.postTranslate(rect.left, rect.top);
        }
        matrix.postScale(1.0f, -1.0f, rect.centerX(), rect.centerY());
        return matrix;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m35088d(Canvas canvas, Rect rect) {
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(rect, "rect");
        m35089e(canvas, rect);
        m35091g(canvas, rect);
        return m35090f(canvas, rect);
    }

    /* JADX INFO: renamed from: e */
    public final void m35089e(Canvas canvas, Rect rect) {
        Bitmap bitmap = this.cachedCurve;
        if (bitmap != null) {
            if (bitmap == null) {
                Intrinsics3.m34284x("cachedCurve");
                bitmap = null;
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return;
        }
        Rect rect2 = new Rect(rect.left, rect.top + ((int) this.chartTopOffset), rect.right, rect.bottom - ((int) this.chartBottomOffset));
        this.points = _Collections.m28185S0(this.points, new b());
        ArrayList arrayList = new ArrayList();
        m35096l(rect2, this.mappedPoints, arrayList);
        if (arrayList.isEmpty()) {
            return;
        }
        Path path = new Path();
        m35093i(path, arrayList);
        Points2 points2 = (Points2) ((Tuples) _Collections.m28214l0(arrayList)).m27666c();
        Points2 points3 = (Points2) ((Tuples) _Collections.m28225w0(arrayList)).m27666c();
        ShapeDrawable shapeDrawableM35086b = m35086b(path, rect, points3, points2);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics3.m34266f(bitmapCreateBitmap, "createBitmap(...)");
        this.cachedCurve = bitmapCreateBitmap;
        Bitmap bitmap2 = this.cachedCurve;
        if (bitmap2 == null) {
            Intrinsics3.m34284x("cachedCurve");
            bitmap2 = null;
        }
        Canvas canvas2 = new Canvas(bitmap2);
        canvas2.drawPath(path, this.curvePaint);
        if (shapeDrawableM35086b != null) {
            shapeDrawableM35086b.draw(canvas2);
        }
        if (this.roundedEdges) {
            m35092h(points2, points3, canvas2);
        }
        Bitmap bitmap3 = this.cachedCurve;
        if (bitmap3 == null) {
            Intrinsics3.m34284x("cachedCurve");
            bitmap3 = null;
        }
        canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m35090f(Canvas canvas, Rect rect) {
        m35095k();
        LabelHandler<X, Y, P> labelHandler = this.labelHandler;
        if (labelHandler == null) {
            Intrinsics3.m34284x("labelHandler");
            labelHandler = null;
        }
        return labelHandler.m35103a(canvas, rect);
    }

    /* JADX INFO: renamed from: g */
    public final void m35091g(Canvas canvas, Rect rect) {
        String str = this.legendStartText;
        canvas.drawText(str, rect.left + this.legendTextMarginHorizontal, rect.top + this.legendTextMarginVertical + StringExtensions2.m35113a(str, this.legendTextPaint), this.legendTextPaint);
        String str2 = this.legendEndText;
        canvas.drawText(str2, (rect.right - this.legendTextMarginHorizontal) - StringExtensions2.m35114b(str2, this.legendTextPaint, new Rect()), rect.top + this.legendTextMarginVertical + StringExtensions2.m35113a(this.legendStartText, this.legendTextPaint), this.legendTextPaint);
    }

    /* JADX INFO: renamed from: h */
    public final void m35092h(Points2 firstPoint, Points2 lastPoint, Canvas canvas) {
        float f10 = 2;
        canvas.drawCircle(firstPoint.m35075a().floatValue(), firstPoint.m35076b().floatValue(), this.curvePaint.getStrokeWidth() / f10, this.edgesPaint);
        canvas.drawCircle(lastPoint.m35075a().floatValue(), lastPoint.m35076b().floatValue(), this.curvePaint.getStrokeWidth() / f10, this.edgesPaint);
    }

    /* JADX INFO: renamed from: i */
    public final void m35093i(Path path, List<Tuples<Points2, Float>> list) {
        Points2 points2M35079a;
        Points2 points2M35082d;
        int size = list.size();
        Tuples tuples = (Tuples) _Collections.m28214l0(list);
        Points2 points2 = (Points2) tuples.m27664a();
        float fFloatValue = ((Number) tuples.m27665b()).floatValue();
        path.moveTo(points2.m35075a().floatValue(), points2.m35076b().floatValue());
        Points2 points3 = points2;
        int i10 = 1;
        while (i10 < size) {
            Tuples<Points2, Float> tuples2 = list.get(i10);
            Points2 points2M27664a = tuples2.m27664a();
            float fFloatValue2 = tuples2.m27665b().floatValue();
            if (fFloatValue2 == 0.0f) {
                path.lineTo(points2M27664a.m35075a().floatValue(), points2M27664a.m35076b().floatValue());
            } else {
                Float fM27665b = (i10 < size + (-1) ? list.get(i10 + 1) : new Tuples<>(null, null)).m27665b();
                float fM35081c = Bezier.m35081c(points3, points2M27664a);
                float fFloatValue3 = points2M27664a.m35075a().floatValue() - points3.m35075a().floatValue();
                float fFloatValue4 = points2M27664a.m35076b().floatValue() - points3.m35076b().floatValue();
                float fSignum = Math.signum(fFloatValue2);
                float fSignum2 = fM27665b != null ? Math.signum(fM27665b.floatValue()) : 0.0f;
                if (Math.signum(fFloatValue) == fSignum) {
                    points2M35079a = Bezier.m35080b(fSignum == 1.0f, points3, fFloatValue3, fFloatValue4, Float.valueOf(fFloatValue), fFloatValue2, fM35081c);
                } else {
                    points2M35079a = Bezier.m35079a(points3, fFloatValue3, fM35081c);
                }
                if (fSignum == fSignum2) {
                    points2M35082d = Bezier.m35083e(fSignum == 1.0f, points2M27664a, fFloatValue3, fFloatValue4, fM27665b, fFloatValue2, fM35081c);
                } else {
                    points2M35082d = Bezier.m35082d(points2M27664a, fFloatValue3, fM35081c);
                }
                path.cubicTo(points2M35079a.m35075a().floatValue(), points2M35079a.m35076b().floatValue(), points2M35082d.m35075a().floatValue(), points2M35082d.m35076b().floatValue(), points2M27664a.m35075a().floatValue(), points2M27664a.m35076b().floatValue());
            }
            i10++;
            points3 = points2M27664a;
            fFloatValue = fFloatValue2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final boolean m35094j(MotionEvent event, float width) {
        m35095k();
        LabelHandler<X, Y, P> labelHandler = this.labelHandler;
        if (labelHandler == null) {
            Intrinsics3.m34284x("labelHandler");
            labelHandler = null;
        }
        return labelHandler.m35109g(event, width);
    }

    /* JADX INFO: renamed from: k */
    public final void m35095k() {
        if (this.labelHandler != null) {
            return;
        }
        this.labelHandler = new LabelHandler<>(this.context, this.mappedPoints, this.markerColor, this.markerOffset, this.labelTextColor, this.labelTextSize, this.labelTextPadding, this.labelTextTypeface, this.lineColor, this.lineStrokeWidth, this.markerRoundRectRadius, this.labelTextCreator);
    }

    /* JADX INFO: renamed from: l */
    public final void m35096l(Rect rect, List<Tuples<P, Points2>> mappedPoints, List<Tuples<Points2, Float>> chartPointsWithSlopeRatio) {
        Points2 points2;
        Collection<? extends P> collection = this.points;
        final c cVar = c.f37394e;
        Points<X, Y> points = (Points) _Collections.m28169C0(collection, new Comparator() { // from class: m5.c
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ChartAdapter.m35085m(cVar, obj, obj2);
            }
        });
        Collection<? extends P> collection2 = this.points;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(collection2, 10));
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            Points<X, Y> points3 = (Points) it.next();
            Number numberM35097n = m35097n(points3, points);
            if (numberM35097n == null) {
                numberM35097n = points3.m35075a();
            }
            arrayList.add(new Points2(numberM35097n.floatValue(), points3.m35076b().floatValue()));
        }
        Matrix matrixM35087c = m35087c(arrayList, rect);
        float[] fArr = new float[arrayList.size() * 2];
        int i10 = 0;
        int i11 = 0;
        for (Object obj : arrayList) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                Collections4.m28634w();
            }
            Points2 points4 = (Points2) obj;
            int i13 = i11 * 2;
            fArr[i13] = points4.m35075a().floatValue();
            fArr[i13 + 1] = points4.m35076b().floatValue();
            i11 = i12;
        }
        matrixM35087c.mapPoints(fArr);
        for (Object obj2 : this.points) {
            int i14 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            Points points5 = (Points) obj2;
            int i15 = i10 * 2;
            Points2 points6 = new Points2(fArr[i15], fArr[i15 + 1]);
            Tuples tuples = (Tuples) _Collections.m28227y0(chartPointsWithSlopeRatio);
            chartPointsWithSlopeRatio.add(new Tuples<>(points6, Float.valueOf((tuples == null || (points2 = (Points2) tuples.m27666c()) == null) ? 0.0f : (points2.m35076b().floatValue() - points6.m35076b().floatValue()) / (points6.m35075a().floatValue() - points2.m35075a().floatValue()))));
            mappedPoints.add(new Tuples<>(points5, points6));
            i10 = i14;
        }
    }

    /* JADX INFO: renamed from: n */
    public final <X extends Number, Y extends Number> Number m35097n(Points<X, Y> p10, Points<X, Y> p11) {
        if (p10.m35075a() instanceof Long) {
            if ((p11 != null ? p11.m35075a() : null) instanceof Long) {
                return Long.valueOf(p10.m35075a().longValue() - p11.m35075a().longValue());
            }
        }
        if (p10.m35075a() instanceof Integer) {
            if ((p11 != null ? p11.m35075a() : null) instanceof Integer) {
                return Integer.valueOf(p10.m35075a().intValue() - p11.m35075a().intValue());
            }
        }
        if (p10.m35075a() instanceof Short) {
            if ((p11 != null ? p11.m35075a() : null) instanceof Short) {
                return Integer.valueOf(p10.m35075a().shortValue() - p11.m35075a().shortValue());
            }
        }
        if (p10.m35075a() instanceof Byte) {
            if ((p11 != null ? p11.m35075a() : null) instanceof Byte) {
                return Integer.valueOf(p10.m35075a().byteValue() - p11.m35075a().byteValue());
            }
        }
        if (p10.m35075a() instanceof Double) {
            if ((p11 != null ? p11.m35075a() : null) instanceof Double) {
                return Double.valueOf(p10.m35075a().doubleValue() - p11.m35075a().doubleValue());
            }
        }
        if (!(p10.m35075a() instanceof Float)) {
            return null;
        }
        if ((p11 != null ? p11.m35075a() : null) instanceof Float) {
            return Float.valueOf(p10.m35075a().floatValue() - p11.m35075a().floatValue());
        }
        return null;
    }
}
