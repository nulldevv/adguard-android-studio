package p409m5;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.Display;
import android.view.MotionEvent;
import android.view.WindowManager;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.Px;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.Number;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import p323e7.Tuples;
import p334f7.Iterables2;
import p334f7.MutableCollectionsJVM;
import p334f7._Collections;
import p367i7.Comparisons;
import p385k3.AndroidVersion;
import p409m5.Points;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m5.h, reason: use source file name */
/* JADX INFO: compiled from: LabelHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ]*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u0001*\u0014\b\u0002\u0010\u0005*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00042\u00020\u0006:\u0001#B\u0097\u0001\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u000b0\n0\t\u0012\b\b\u0001\u0010\u000e\u001a\u00020\r\u0012\b\b\u0001\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0011\u001a\u00020\r\u0012\b\b\u0001\u0010\u0012\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\b\u0001\u0010\u0016\u001a\u00020\r\u0012\b\b\u0001\u0010\u0017\u001a\u00020\u000f\u0012\b\b\u0001\u0010\u0018\u001a\u00020\u000f\u0012\u0014\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010#\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010%2\b\b\u0001\u0010'\u001a\u00020\u000f¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b+\u0010,J1\u0010.\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0001\u0010-\u001a\u00020\u000f2\b\b\u0001\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b.\u0010/J1\u00100\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t2\b\b\u0001\u0010-\u001a\u00020\u000f2\b\b\u0001\u0010'\u001a\u00020\u000fH\u0002¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\u000f2\b\b\u0001\u0010-\u001a\u00020\u000fH\u0002¢\u0006\u0004\b2\u00103J\u001d\u00104\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0002¢\u0006\u0004\b4\u00105J'\u00108\u001a\u00020*2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u00020 H\u0002¢\u0006\u0004\b8\u00109R&\u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u000b0\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010:R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u0010;R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010<R\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010;R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010<R\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010<R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010=R\u0014\u0010\u0016\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010;R\u0014\u0010\u0017\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010<R\u0014\u0010\u0018\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010<R\"\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010D\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bB\u0010;\u0012\u0004\bC\u0010,R\u0016\u0010G\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010K\u001a\u00020H8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010M\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bL\u0010<R\u0016\u0010O\u001a\u00020\u000f8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010<R\u0014\u0010R\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0016\u0010T\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010;R\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010WR\u0014\u0010\\\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010W¨\u0006^"}, m34209d2 = {"Lm5/h;", "", "X", "Y", "Lm5/a;", "P", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "Le7/n;", "Lm5/e;", "points", "", "markerColor", "", "markerOffset", "labelTextColor", "labelTextSize", "labelTextPadding", "Landroid/graphics/Typeface;", "labelTextTypeface", "lineColor", "lineStrokeWidth", "markerRoundRectRadius", "Lkotlin/Function1;", "", "labelTextCreator", "<init>", "(Landroid/content/Context;Ljava/util/List;IFIFFLandroid/graphics/Typeface;IFFLkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Canvas;", "canvas", "Landroid/graphics/Rect;", "fullDrawingRect", "", "a", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;)Z", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "width", "g", "(Landroid/view/MotionEvent;F)Z", "Le7/E;", "h", "()V", "x", "e", "(FF)Le7/n;", "c", "(Ljava/util/List;FF)Lm5/e;", "f", "(F)Ljava/lang/Float;", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/List;)F", "text", "rect", "b", "(Landroid/graphics/Canvas;Ljava/lang/String;Landroid/graphics/Rect;)V", "Ljava/util/List;", "I", "F", "Landroid/graphics/Typeface;", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "Lkotlin/jvm/functions/Function1;", "l", "getAnimationInvalidationCount$annotations", "animationInvalidationCount", "m", "Z", "animatingNow", "Lm5/i;", "n", "Lm5/i;", "labelPoints", "o", "animationStepX", "p", "animationStepY", "q", "Landroid/graphics/Rect;", "textBoundsRect", "r", "animationStepsCounter", "Landroid/graphics/Paint;", "s", "Landroid/graphics/Paint;", "markerPaint", "t", "linePaint", "u", "textPaint", "v", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LabelHandler<X extends Number, Y extends Number, P extends Points<X, Y>> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<Tuples<P, Points2>> points;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int markerColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float markerOffset;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int labelTextColor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final float labelTextSize;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final float labelTextPadding;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Typeface labelTextTypeface;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final int lineColor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final float lineStrokeWidth;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final float markerRoundRectRadius;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Function1<P, String> labelTextCreator;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final int animationInvalidationCount;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public boolean animatingNow;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public LabelHandler2 labelPoints;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @FloatRange(from = 0.0d)
    public float animationStepX;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @FloatRange(from = 0.0d)
    public float animationStepY;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Rect textBoundsRect;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public int animationStepsCounter;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Paint markerPaint;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final Paint linePaint;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final Paint textPaint;

    /* JADX INFO: renamed from: m5.h$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(((Points2) t10).m35075a(), ((Points2) t11).m35075a());
        }
    }

    /* JADX INFO: renamed from: m5.h$c */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(((Points2) t10).m35075a(), ((Points2) t11).m35075a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LabelHandler(Context context, List<? extends Tuples<? extends P, Points2>> points, @ColorInt int i10, @Px float f10, @ColorInt int i11, @Px float f11, @Px float f12, Typeface labelTextTypeface, @ColorInt int i12, @Px float f13, @Px float f14, Function1<? super P, String> function1) {
        Display defaultDisplay;
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(points, "points");
        Intrinsics3.m34267g(labelTextTypeface, "labelTextTypeface");
        this.points = points;
        this.markerColor = i10;
        this.markerOffset = f10;
        this.labelTextColor = i11;
        this.labelTextSize = f11;
        this.labelTextPadding = f12;
        this.labelTextTypeface = labelTextTypeface;
        this.lineColor = i12;
        this.lineStrokeWidth = f13;
        this.markerRoundRectRadius = f14;
        this.labelTextCreator = function1;
        if (AndroidVersion.f36465a.m33750g()) {
            defaultDisplay = context.getDisplay();
        } else {
            Object systemService = context.getSystemService("window");
            WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
            defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
        }
        int refreshRate = defaultDisplay != null ? (int) (defaultDisplay.getRefreshRate() / 2) : 30;
        this.animationInvalidationCount = refreshRate;
        this.textBoundsRect = new Rect();
        this.animationStepsCounter = refreshRate;
        Paint paint = new Paint(1);
        paint.setColor(i10);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(1.0f);
        this.markerPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setColor(i12);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(f13);
        this.linePaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setTypeface(labelTextTypeface);
        paint3.setColor(i11);
        paint3.setTextSize(f11);
        this.textPaint = paint3;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m35103a(Canvas canvas, Rect fullDrawingRect) {
        Object next;
        Points points;
        Object objM27667d;
        LabelHandler2 labelHandler2;
        Intrinsics3.m34267g(canvas, "canvas");
        Intrinsics3.m34267g(fullDrawingRect, "fullDrawingRect");
        LabelHandler2 labelHandler3 = this.labelPoints;
        if (labelHandler3 == null) {
            return false;
        }
        LabelHandler2 labelHandler4 = null;
        if (labelHandler3 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler3 = null;
        }
        float fFloatValue = labelHandler3.getVirtualPoint().m35075a().floatValue();
        float f10 = fullDrawingRect.top;
        LabelHandler2 labelHandler5 = this.labelPoints;
        if (labelHandler5 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler5 = null;
        }
        canvas.drawLine(fFloatValue, f10, labelHandler5.getVirtualPoint().m35075a().floatValue(), fullDrawingRect.bottom, this.linePaint);
        Iterator<T> it = this.points.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            objM27667d = ((Tuples) next).m27667d();
            labelHandler2 = this.labelPoints;
            if (labelHandler2 == null) {
                Intrinsics3.m34284x("labelPoints");
                labelHandler2 = null;
            }
        } while (!Intrinsics3.m34262b(objM27667d, labelHandler2.getRealPoint()));
        Tuples tuples = (Tuples) next;
        if (tuples != null && (points = (Points) tuples.m27666c()) != null) {
            Function1<P, String> function1 = this.labelTextCreator;
            String strInvoke = function1 != null ? function1.invoke((P) points) : null;
            if (strInvoke != null) {
                m35104b(canvas, strInvoke, fullDrawingRect);
            }
        }
        if (!this.animatingNow) {
            return false;
        }
        int i10 = this.animationStepsCounter;
        if (i10 == 0) {
            this.animatingNow = false;
            return false;
        }
        this.animationStepsCounter = i10 - 1;
        LabelHandler2 labelHandler6 = this.labelPoints;
        if (labelHandler6 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler6 = null;
        }
        Points2 virtualPoint = labelHandler6.getVirtualPoint();
        LabelHandler2 labelHandler7 = this.labelPoints;
        if (labelHandler7 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler7 = null;
        }
        virtualPoint.m35077c(Float.valueOf(labelHandler7.getVirtualPoint().m35075a().floatValue() + this.animationStepX));
        LabelHandler2 labelHandler8 = this.labelPoints;
        if (labelHandler8 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler8 = null;
        }
        Points2 virtualPoint2 = labelHandler8.getVirtualPoint();
        LabelHandler2 labelHandler9 = this.labelPoints;
        if (labelHandler9 == null) {
            Intrinsics3.m34284x("labelPoints");
        } else {
            labelHandler4 = labelHandler9;
        }
        virtualPoint2.m35078d(Float.valueOf(labelHandler4.getVirtualPoint().m35076b().floatValue() + this.animationStepY));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a2 A[LOOP:0: B:27:0x00a0->B:28:0x00a2, LOOP_END] */
    /* JADX INFO: renamed from: b */
    public final void m35104b(Canvas canvas, String text, Rect rect) {
        float f10;
        float f11;
        float f12;
        List listM28177K0;
        int size;
        int i10;
        LabelHandler2 labelHandler2 = this.labelPoints;
        if (labelHandler2 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler2 = null;
        }
        float fFloatValue = labelHandler2.getVirtualPoint().m35075a().floatValue();
        LabelHandler2 labelHandler3 = this.labelPoints;
        if (labelHandler3 == null) {
            Intrinsics3.m34284x("labelPoints");
            labelHandler3 = null;
        }
        float fFloatValue2 = labelHandler3.getVirtualPoint().m35076b().floatValue();
        float fM35113a = StringExtensions2.m35113a(text, this.textPaint);
        float fM35114b = StringExtensions2.m35114b(text, this.textPaint, this.textBoundsRect);
        float f13 = 2;
        float f14 = this.labelTextPadding;
        float f15 = fM35114b + (f13 * f14);
        float f16 = fM35113a + (f14 * f13);
        float f17 = f16 / f13;
        float f18 = this.markerOffset;
        float f19 = (fFloatValue + f15) + f18 <= ((float) rect.right) ? fFloatValue + f18 : (fFloatValue - f15) - f18;
        float f20 = fFloatValue2 - f17;
        boolean z9 = f20 < ((float) rect.top);
        float f21 = fFloatValue2 + f17;
        int i11 = rect.bottom;
        boolean z10 = f21 > ((float) i11);
        if (!z9) {
            if (z10) {
                f11 = i11 - f16;
            } else {
                f10 = f20;
            }
            f12 = f16 + f10;
            float f22 = this.markerRoundRectRadius;
            canvas.drawRoundRect(f19, f10, f19 + f15, f12, f22, f22, this.markerPaint);
            listM28177K0 = _Collections.m28177K0(CharSequenceExtensions3.m39811e(text, "\n", false, 2, null));
            size = listM28177K0.size();
            for (i10 = 0; i10 < size; i10++) {
                String str = (String) listM28177K0.get(i10);
                float f23 = this.labelTextPadding;
                canvas.drawText(str, f19 + f23, ((f12 - f23) - (i10 * StringExtensions2.m35113a((String) listM28177K0.get(i10), this.textPaint))) - this.textPaint.getFontMetrics().descent, this.textPaint);
            }
        }
        f11 = 0.0f;
        f10 = f11;
        f12 = f16 + f10;
        float f24 = this.markerRoundRectRadius;
        canvas.drawRoundRect(f19, f10, f19 + f15, f12, f24, f24, this.markerPaint);
        listM28177K0 = _Collections.m28177K0(CharSequenceExtensions3.m39811e(text, "\n", false, 2, null));
        size = listM28177K0.size();
        while (i10 < size) {
            String str2 = (String) listM28177K0.get(i10);
            float f25 = this.labelTextPadding;
            canvas.drawText(str2, f19 + f25, ((f12 - f25) - (i10 * StringExtensions2.m35113a((String) listM28177K0.get(i10), this.textPaint))) - this.textPaint.getFontMetrics().descent, this.textPaint);
        }
    }

    /* JADX INFO: renamed from: c */
    public final Points2 m35105c(List<Points2> points, @Px float x9, @FloatRange(from = 0.0d) float width) {
        float fFloatValue = ((Points2) _Collections.m28214l0(points)).m35075a().floatValue() + (((long) x9) * ((((Points2) _Collections.m28225w0(points)).m35075a().floatValue() - ((Points2) _Collections.m28214l0(points)).m35075a().floatValue()) / width));
        Float fM35108f = m35108f(fFloatValue);
        Intrinsics3.m34264d(fM35108f);
        return new Points2(fFloatValue, fM35108f.floatValue());
    }

    /* JADX INFO: renamed from: d */
    public final float m35106d(List<Points2> points) {
        return ((((Points2) _Collections.m28225w0(points)).m35075a().floatValue() - ((Points2) _Collections.m28214l0(points)).m35075a().floatValue()) / (points.size() - 1)) / 2;
    }

    /* JADX INFO: renamed from: e */
    public final Tuples<Points2, Points2> m35107e(@Px float x9, @FloatRange(from = 0.0d) float width) {
        List<Tuples<P, Points2>> list = this.points;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Points2) ((Tuples) it.next()).m27667d());
        }
        float fM35106d = m35106d(arrayList);
        int size = arrayList.size();
        float f10 = Float.MAX_VALUE;
        Points2 points2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            Points2 points3 = arrayList.get(i10);
            float fFloatValue = points3.m35075a().floatValue() - x9;
            float fAbs = Math.abs(fFloatValue);
            if (fAbs <= fM35106d && fAbs <= f10) {
                points2 = points3;
                f10 = fFloatValue;
            }
        }
        if (points2 == null) {
            return null;
        }
        Points2 points2M35105c = m35105c(arrayList, x9, width);
        if (points2M35105c.m35075a().floatValue() > ((Points2) _Collections.m28225w0(arrayList)).m35075a().floatValue()) {
            points2M35105c = (Points2) _Collections.m28225w0(arrayList);
        }
        if (points2M35105c.m35075a().floatValue() < ((Points2) _Collections.m28214l0(arrayList)).m35075a().floatValue()) {
            points2M35105c = (Points2) _Collections.m28214l0(arrayList);
        }
        return new Tuples<>(points2, points2M35105c);
    }

    /* JADX INFO: renamed from: f */
    public final Float m35108f(@Px float x9) {
        Object next;
        List<Tuples<P, Points2>> list = this.points;
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Points2) ((Tuples) it.next()).m27667d());
        }
        List listM28185S0 = _Collections.m28185S0(arrayList, new c());
        Iterator it2 = listM28185S0.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (((Points2) next).m35075a().floatValue() != x9);
        Points2 points2 = (Points2) next;
        Float fM35076b = points2 != null ? points2.m35076b() : null;
        if (fM35076b != null) {
            return fM35076b;
        }
        Points2 points3 = new Points2(x9, -1);
        ArrayList arrayList2 = new ArrayList(listM28185S0);
        arrayList2.add(points3);
        if (arrayList2.size() > 1) {
            MutableCollectionsJVM.m28639B(arrayList2, new b());
        }
        int iIndexOf = arrayList2.indexOf(points3);
        if (iIndexOf == -1) {
            return null;
        }
        if (iIndexOf == 0) {
            return ((Points2) _Collections.m28214l0(listM28185S0)).m35076b();
        }
        if (iIndexOf == arrayList2.size() - 1) {
            return ((Points2) _Collections.m28225w0(listM28185S0)).m35076b();
        }
        Points2 points4 = (Points2) listM28185S0.get(iIndexOf - 1);
        Points2 points5 = (Points2) listM28185S0.get(iIndexOf);
        return Float.valueOf(points4.m35076b().floatValue() + (((points5.m35076b().floatValue() - points4.m35076b().floatValue()) / (points5.m35075a().floatValue() - points4.m35075a().floatValue())) * (x9 - points4.m35075a().floatValue())));
    }

    /* JADX INFO: renamed from: g */
    public final boolean m35109g(MotionEvent event, @FloatRange(from = 0.0d) float width) {
        if (this.points.isEmpty()) {
            return false;
        }
        if ((event != null && event.getActionMasked() == 2) || (event != null && event.getActionMasked() == 0)) {
            this.animatingNow = false;
            Tuples<Points2, Points2> tuplesM35107e = m35107e(event.getX(), width);
            if (tuplesM35107e != null) {
                this.labelPoints = new LabelHandler2(tuplesM35107e.m27666c(), tuplesM35107e.m27667d());
                return true;
            }
        } else if (event != null && event.getActionMasked() == 1) {
            m35110h();
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final void m35110h() {
        LabelHandler2 labelHandler2 = this.labelPoints;
        if (labelHandler2 != null) {
            this.animatingNow = true;
            this.animationStepsCounter = this.animationInvalidationCount;
            LabelHandler2 labelHandler3 = null;
            if (labelHandler2 == null) {
                Intrinsics3.m34284x("labelPoints");
                labelHandler2 = null;
            }
            float fFloatValue = labelHandler2.getRealPoint().m35075a().floatValue();
            LabelHandler2 labelHandler4 = this.labelPoints;
            if (labelHandler4 == null) {
                Intrinsics3.m34284x("labelPoints");
                labelHandler4 = null;
            }
            this.animationStepX = (fFloatValue - labelHandler4.getVirtualPoint().m35075a().floatValue()) / this.animationInvalidationCount;
            LabelHandler2 labelHandler5 = this.labelPoints;
            if (labelHandler5 == null) {
                Intrinsics3.m34284x("labelPoints");
                labelHandler5 = null;
            }
            float fFloatValue2 = labelHandler5.getRealPoint().m35076b().floatValue();
            LabelHandler2 labelHandler6 = this.labelPoints;
            if (labelHandler6 == null) {
                Intrinsics3.m34284x("labelPoints");
            } else {
                labelHandler3 = labelHandler6;
            }
            this.animationStepY = (fFloatValue2 - labelHandler3.getVirtualPoint().m35076b().floatValue()) / this.animationInvalidationCount;
        }
    }
}
