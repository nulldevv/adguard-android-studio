package com.adguard.mobile.multikit.common.p300ui.view.chart;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.Px;
import androidx.annotation.StyleRes;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.TypedArrayExtensions;
import java.util.ArrayList;
import java.util.List;
import p323e7.Unit;
import p363i3.C8495b;
import p363i3.C8503j;
import p409m5.ChartAdapter;
import p409m5.GridLine;
import p409m5.Points2;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: ChartView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0003\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\u00020\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b#\u0010$J%\u0010%\u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010$R0\u0010-\u001a\u0010\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u00100\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010/R\u0016\u00103\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0016\u00107\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b6\u00102R\u0016\u0010;\u001a\u0002088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u0002088\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b<\u0010:R\u0014\u0010A\u001a\u00020>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006E"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/chart/ChartView;", "Landroid/view/View;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "Landroid/graphics/Canvas;", "canvas", "Le7/E;", "onDraw", "(Landroid/graphics/Canvas;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "set", IntegerTokenConverter.CONVERTER_KEY, "(Landroid/util/AttributeSet;II)V", "Landroid/graphics/Rect;", "rect", "h", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V", "", "Lm5/f;", "lines", "g", "(Ljava/util/List;Landroid/graphics/Rect;)V", "f", "Lm5/d;", "e", "Lm5/d;", "getAdapter", "()Lm5/d;", "setAdapter", "(Lm5/d;)V", "adapter", "Landroid/graphics/Bitmap;", "Landroid/graphics/Bitmap;", "cachedGridBitmap", "j", "I", "gridWidthCount", "k", "gridHeightCount", "l", "gridColor", "", "m", "F", "gridStrokeWidth", "n", "gridCenterLinesVerticalOffset", "Landroid/graphics/Paint;", "o", "Landroid/graphics/Paint;", "gridPaint", "p", "Landroid/graphics/Rect;", "fullDrawingRect", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ChartView extends View {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public ChartAdapter<?, ?, ?> adapter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Bitmap cachedGridBitmap;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int gridWidthCount;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int gridHeightCount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @ColorInt
    public int gridColor;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @Px
    public float gridStrokeWidth;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Px
    public float gridCenterLinesVerticalOffset;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Paint gridPaint;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Rect fullDrawingRect;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.view.chart.ChartView$a */
    /* JADX INFO: compiled from: ChartView.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/res/TypedArray;", "Le7/E;", "a", "(Landroid/content/res/TypedArray;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6934a extends Lambda implements Function1<TypedArray, Unit> {
        public C6934a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m24216a(TypedArray useStyledAttributes) {
            Intrinsics3.m34267g(useStyledAttributes, "$this$useStyledAttributes");
            ChartView.this.gridWidthCount = useStyledAttributes.getInt(C8503j.f33333C, 0);
            ChartView.this.gridHeightCount = useStyledAttributes.getInt(C8503j.f33340D, 0);
            ChartView chartView = ChartView.this;
            int i10 = C8503j.f33354F;
            Context context = chartView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            chartView.gridColor = TypedArrayExtensions.m24008a(useStyledAttributes, i10, context, 0);
            ChartView.this.gridStrokeWidth = useStyledAttributes.getDimension(C8503j.f33361G, 0.0f);
            ChartView.this.gridCenterLinesVerticalOffset = useStyledAttributes.getDimension(C8503j.f33347E, 0.0f);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TypedArray typedArray) {
            m24216a(typedArray);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ChartView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: f */
    public final void m24212f(List<GridLine> lines, Rect rect) {
        int i10 = this.gridHeightCount;
        int i11 = 1;
        if (i10 <= 1) {
            return;
        }
        int i12 = i10 - 1;
        int iHeight = rect.height() / this.gridHeightCount;
        if (1 > i12) {
            return;
        }
        while (true) {
            int i13 = iHeight * i11;
            lines.add(new GridLine(new Points2(rect.left, rect.top + i13), new Points2(rect.right, rect.top + i13)));
            if (i11 == i12) {
                return;
            } else {
                i11++;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m24213g(List<GridLine> lines, Rect rect) {
        int i10 = 1;
        if (this.gridWidthCount <= 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = this.gridWidthCount;
        if (i11 % 2 == 0) {
            arrayList.add(Integer.valueOf(i11 / 2));
        } else {
            arrayList.add(Integer.valueOf(i11 / 2));
            arrayList.add(Integer.valueOf((this.gridWidthCount / 2) + 1));
        }
        int iWidth = rect.width();
        int i12 = this.gridWidthCount;
        int i13 = iWidth / i12;
        int i14 = i12 - 1;
        if (1 > i14) {
            return;
        }
        while (true) {
            float f10 = arrayList.contains(Integer.valueOf(i10)) ? 0.0f : this.gridCenterLinesVerticalOffset;
            int i15 = i13 * i10;
            lines.add(new GridLine(new Points2(i15, rect.top + f10), new Points2(i15, rect.bottom - f10)));
            if (i10 == i14) {
                return;
            } else {
                i10++;
            }
        }
    }

    public final ChartAdapter<?, ?, ?> getAdapter() {
        return this.adapter;
    }

    /* JADX INFO: renamed from: h */
    public final void m24214h(Canvas canvas, Rect rect) {
        Bitmap bitmap = this.cachedGridBitmap;
        if (bitmap != null) {
            if (bitmap == null) {
                Intrinsics3.m34284x("cachedGridBitmap");
                bitmap = null;
            }
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
            return;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(canvas.getWidth(), canvas.getHeight(), Bitmap.Config.ARGB_8888);
        Intrinsics3.m34266f(bitmapCreateBitmap, "createBitmap(...)");
        this.cachedGridBitmap = bitmapCreateBitmap;
        Bitmap bitmap2 = this.cachedGridBitmap;
        if (bitmap2 == null) {
            Intrinsics3.m34284x("cachedGridBitmap");
            bitmap2 = null;
        }
        Canvas canvas2 = new Canvas(bitmap2);
        ArrayList<GridLine> arrayList = new ArrayList();
        m24213g(arrayList, rect);
        m24212f(arrayList, rect);
        for (GridLine gridLine : arrayList) {
            canvas2.drawLine(gridLine.getStartPoint().m35075a().floatValue(), gridLine.getStartPoint().m35076b().floatValue(), gridLine.getEndPoint().m35075a().floatValue(), gridLine.getEndPoint().m35076b().floatValue(), this.gridPaint);
        }
        Bitmap bitmap3 = this.cachedGridBitmap;
        if (bitmap3 == null) {
            Intrinsics3.m34284x("cachedGridBitmap");
            bitmap3 = null;
        }
        canvas.drawBitmap(bitmap3, 0.0f, 0.0f, (Paint) null);
    }

    /* JADX INFO: renamed from: i */
    public final void m24215i(AttributeSet set, @AttrRes int defStyleAttr, @StyleRes int defStyleRes) throws Throwable {
        Context context = getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int[] ChartView = C8503j.f33326B;
        Intrinsics3.m34266f(ChartView, "ChartView");
        ResourceExtensions.m40385d(context, set, ChartView, defStyleAttr, defStyleRes, new C6934a());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics3.m34267g(canvas, "canvas");
        super.onDraw(canvas);
        if (getVisibility() != 0 || canvas.getWidth() <= 0 || canvas.getHeight() <= 0) {
            return;
        }
        getDrawingRect(this.fullDrawingRect);
        m24214h(canvas, this.fullDrawingRect);
        ChartAdapter<?, ?, ?> chartAdapter = this.adapter;
        if (chartAdapter == null || !chartAdapter.m35088d(canvas, this.fullDrawingRect)) {
            return;
        }
        postInvalidateOnAnimation();
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int mode = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode != Integer.MIN_VALUE && mode != 0) {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        } else {
            int size = View.MeasureSpec.getSize(widthMeasureSpec);
            setMeasuredDimension(size, (size / this.gridWidthCount) * this.gridHeightCount);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        ChartAdapter<?, ?, ?> chartAdapter = this.adapter;
        if (chartAdapter == null || !chartAdapter.m35094j(event, getWidth())) {
            return super.onTouchEvent(event);
        }
        invalidate();
        return true;
    }

    public final void setAdapter(ChartAdapter<?, ?, ?> chartAdapter) {
        this.adapter = chartAdapter;
    }

    public /* synthetic */ ChartView(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? C8495b.f33117d : i10, (i12 & 8) != 0 ? 0 : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChartView(Context context, AttributeSet attributeSet, @AttrRes int i10, @StyleRes int i11) throws Throwable {
        super(context, attributeSet, i10, i11);
        Intrinsics3.m34267g(context, "context");
        m24215i(attributeSet, i10, i11);
        Paint paint = new Paint();
        paint.setColor(this.gridColor);
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeWidth(this.gridStrokeWidth);
        this.gridPaint = paint;
        this.fullDrawingRect = new Rect();
    }
}
