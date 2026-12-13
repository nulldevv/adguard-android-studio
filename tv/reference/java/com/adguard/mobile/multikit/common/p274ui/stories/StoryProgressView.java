package com.adguard.mobile.multikit.common.p274ui.stories;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.ColorUtils;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p034D6.MathJVM;
import p070H6._Ranges;
import p362l2.C6502b;
import p362l2.C6503c;
import p362l2.C6508h;
import p362l2.C6509i;
import p376m6.Unit;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: StoryProgressView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001I\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\f¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0010J\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$R\u0016\u0010&\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010%R\u0016\u0010(\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010%R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00102\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010%R\u0016\u00107\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u00106R\u0016\u00109\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010=\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010?\u001a\u00020:8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010<R\u0016\u0010B\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010H\u001a\u00020C8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006M"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;", "Landroid/view/View;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Lm6/E;", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "n", "setSegmentsCount", "(I)V", "index", "setCurrent", "", "fraction", "setProgress", "(F)V", "c", "g", DateTokenConverter.CONVERTER_KEY, "attribute", "fallback", "f", "(II)I", "Landroid/content/res/TypedArray;", "attributes", "e", "(Landroid/content/res/TypedArray;II)I", "I", "segmentsCount", IntegerTokenConverter.CONVERTER_KEY, "current", "", "j", "[F", "progresses", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "backgroundPaint", "l", "fillPaint", "m", "gapPx", "", "Z", "isPlaying", "o", "isPaused", "", "p", "J", "startedAtMs", "q", "durationMs", "r", "F", "startFraction", "Landroid/content/res/ColorStateList;", "s", "Landroid/content/res/ColorStateList;", "getCloseIconTint$common_release", "()Landroid/content/res/ColorStateList;", "closeIconTint", "com/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a", "t", "Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;", "progressFrame", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StoryProgressView extends View {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int segmentsCount;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public int current;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public float[] progresses;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Paint backgroundPaint;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Paint fillPaint;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public int gapPx;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean isPlaying;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public boolean isPaused;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public long startedAtMs;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public long durationMs;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public float startFraction;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final ColorStateList closeIconTint;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final RunnableC4306a progressFrame;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryProgressView$a */
    /* JADX INFO: compiled from: StoryProgressView.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a", "Ljava/lang/Runnable;", "Lm6/E;", "run", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class RunnableC4306a implements Runnable {
        public RunnableC4306a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StoryProgressView.this.isPlaying) {
                StoryProgressView.this.m12127g();
                StoryProgressView.this.invalidate();
                if (StoryProgressView.this.isPlaying) {
                    StoryProgressView.this.postOnAnimation(this);
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public StoryProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.m19859f(context, "context");
    }

    /* JADX INFO: renamed from: c */
    public final void m12123c() {
        if (this.isPlaying) {
            m12127g();
        }
        m12124d();
        this.isPaused = false;
        invalidate();
    }

    /* JADX INFO: renamed from: d */
    public final void m12124d() {
        this.isPlaying = false;
        removeCallbacks(this.progressFrame);
    }

    /* JADX INFO: renamed from: e */
    public final int m12125e(TypedArray attributes, int index, int fallback) {
        TypedValue typedValuePeekValue = attributes.peekValue(index);
        return (typedValuePeekValue == null || typedValuePeekValue.type == 2) ? fallback : attributes.getColor(index, fallback);
    }

    /* JADX INFO: renamed from: f */
    public final int m12126f(int attribute, int fallback) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(attribute, typedValue, true)) {
            return fallback;
        }
        int i9 = typedValue.type;
        if (28 > i9 || i9 >= 32) {
            return typedValue.resourceId != 0 ? ContextCompat.getColor(getContext(), typedValue.resourceId) : fallback;
        }
        return typedValue.data;
    }

    /* JADX INFO: renamed from: g */
    public final void m12127g() {
        float fM2283g;
        long jM2280d = _Ranges.m2280d(SystemClock.elapsedRealtime() - this.startedAtMs, 0L);
        long j9 = this.durationMs;
        if (j9 == 0) {
            fM2283g = 1.0f;
        } else {
            float f9 = this.startFraction;
            fM2283g = (float) (((double) f9) + (((double) (1.0f - f9)) * _Ranges.m2283g(jM2280d / j9, 0.0d, 1.0d)));
        }
        int i9 = this.segmentsCount;
        int i10 = this.current;
        if (i10 >= 0 && i10 < i9) {
            this.progresses[i10] = _Ranges.m2284h(fM2283g, 0.0f, 1.0f);
        }
        if (jM2280d >= this.durationMs) {
            m12124d();
        }
    }

    /* JADX INFO: renamed from: getCloseIconTint$common_release, reason: from getter */
    public final ColorStateList getCloseIconTint() {
        return this.closeIconTint;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        m12123c();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.m19859f(canvas, "canvas");
        super.onDraw(canvas);
        if (this.segmentsCount <= 0) {
            return;
        }
        if (this.isPlaying) {
            m12127g();
        }
        float width = (getWidth() - (this.gapPx * (this.segmentsCount - 1))) / this.segmentsCount;
        float height = getHeight();
        int i9 = this.segmentsCount;
        float f9 = 0.0f;
        for (int i10 = 0; i10 < i9; i10++) {
            float f10 = f9 + width;
            float f11 = f9;
            canvas.drawRect(f11, 0.0f, f10, height, this.backgroundPaint);
            canvas.drawRect(f11, 0.0f, f9 + (this.progresses[i10] * width), height, this.fillPaint);
            f9 = f10 + this.gapPx;
        }
    }

    public final void setCurrent(int index) {
        float f9;
        int i9 = this.segmentsCount;
        int i10 = 0;
        int iM2285i = i9 <= 0 ? 0 : _Ranges.m2285i(index, 0, i9 - 1);
        if (iM2285i != this.current) {
            m12123c();
        }
        this.current = iM2285i;
        int i11 = this.segmentsCount;
        while (i10 < i11) {
            float[] fArr = this.progresses;
            int i12 = this.current;
            if (i10 < i12) {
                f9 = 1.0f;
            } else {
                f9 = (i10 != i12 || i10 < 0 || i10 > _Arrays.m22178K(fArr)) ? 0.0f : fArr[i10];
            }
            fArr[i10] = f9;
            i10++;
        }
        invalidate();
    }

    public final void setProgress(float fraction) {
        int i9 = this.segmentsCount;
        int i10 = this.current;
        if (i10 < 0 || i10 >= i9) {
            return;
        }
        this.progresses[i10] = _Ranges.m2284h(fraction, 0.0f, 1.0f);
        invalidate();
    }

    public final void setSegmentsCount(int n9) {
        m12123c();
        this.segmentsCount = n9;
        int i9 = 0;
        this.current = _Ranges.m2285i(this.current, 0, _Ranges.m2279c(n9 - 1, 0));
        float[] fArr = new float[n9];
        while (i9 < n9) {
            fArr[i9] = i9 < this.current ? 1.0f : 0.0f;
            i9++;
        }
        this.progresses = fArr;
        invalidate();
    }

    public /* synthetic */ StoryProgressView(Context context, AttributeSet attributeSet, int i9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? 0 : i9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryProgressView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        Intrinsics.m19859f(context, "context");
        this.progresses = new float[0];
        Paint paint = new Paint(1);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        this.fillPaint = paint2;
        this.gapPx = context.getResources().getDimensionPixelSize(C6503c.f16997a);
        this.progressFrame = new RunnableC4306a();
        int iM12126f = m12126f(R.attr.colorForeground, 0);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        Intrinsics.m19858e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float fM2284h = _Ranges.m2284h(typedArrayObtainStyledAttributes.getFloat(0, 1.0f), 0.0f, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(m12126f(C6502b.f16937S, ColorUtils.setAlphaComponent(iM12126f, MathJVM.m812d(Color.alpha(iM12126f) * fM2284h))));
        paint2.setColor(m12126f(C6502b.f16936R, iM12126f));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(m12126f(C6502b.f16935Q, iM12126f));
        Intrinsics.m19858e(colorStateListValueOf, "valueOf(...)");
        this.closeIconTint = colorStateListValueOf;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C6509i.f17385i5, i9, C6508h.f17107f);
        Intrinsics.m19858e(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        paint.setColor(m12125e(typedArrayObtainStyledAttributes2, C6509i.f17409l5, paint.getColor()));
        paint2.setColor(m12125e(typedArrayObtainStyledAttributes2, C6509i.f17401k5, paint2.getColor()));
        this.gapPx = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C6509i.f17393j5, this.gapPx);
        Unit unit = Unit.f18551a;
        typedArrayObtainStyledAttributes2.recycle();
    }
}
