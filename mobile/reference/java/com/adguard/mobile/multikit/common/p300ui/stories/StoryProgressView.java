package com.adguard.mobile.multikit.common.p300ui.stories;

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
import p323e7.Unit;
import p334f7._Arrays;
import p363i3.C8495b;
import p363i3.C8497d;
import p363i3.C8502i;
import p363i3.C8503j;
import p510v7.MathJVM;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: compiled from: StoryProgressView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000i\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0005*\u0001M\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0013J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\f¢\u0006\u0004\b\u001f\u0010\u0010J\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001aH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b#\u0010\u0010J\u000f\u0010$\u001a\u00020\fH\u0002¢\u0006\u0004\b$\u0010\u0010J\u001f\u0010'\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J'\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010,R\u0016\u0010.\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010-R\u0016\u0010/\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010-R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u00109\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00106R\u0016\u0010;\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010-R\u0016\u0010>\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010=R\u0016\u0010@\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010=R\u0016\u0010C\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u0016\u0010\u001b\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010BR\u0016\u0010\u001c\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010L\u001a\u00020G8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006Q"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView;", "Landroid/view/View;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "Le7/E;", "onDraw", "(Landroid/graphics/Canvas;)V", "onDetachedFromWindow", "()V", "n", "setSegmentsCount", "(I)V", "index", "setCurrent", "", "fraction", "setProgress", "(F)V", "", "durationMs", "startFraction", DateTokenConverter.CONVERTER_KEY, "(JF)V", "c", "remainingMs", "e", "(FJ)V", IntegerTokenConverter.CONVERTER_KEY, "f", "attribute", "fallback", "h", "(II)I", "Landroid/content/res/TypedArray;", "attributes", "g", "(Landroid/content/res/TypedArray;II)I", "I", "segmentsCount", "current", "", "j", "[F", "progresses", "Landroid/graphics/Paint;", "k", "Landroid/graphics/Paint;", "backgroundPaint", "l", "fillPaint", "m", "gapPx", "", "Z", "isPlaying", "o", "isPaused", "p", "J", "startedAtMs", "q", "r", "F", "Landroid/content/res/ColorStateList;", "s", "Landroid/content/res/ColorStateList;", "getCloseIconTint$common_release", "()Landroid/content/res/ColorStateList;", "closeIconTint", "com/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a", "t", "Lcom/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a;", "progressFrame", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    public final RunnableC6896a progressFrame;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.stories.StoryProgressView$a */
    /* JADX INFO: compiled from: StoryProgressView.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"com/adguard/mobile/multikit/common/ui/stories/StoryProgressView$a", "Ljava/lang/Runnable;", "Le7/E;", "run", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class RunnableC6896a implements Runnable {
        public RunnableC6896a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (StoryProgressView.this.isPlaying) {
                StoryProgressView.this.m24074i();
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
        Intrinsics3.m34267g(context, "context");
    }

    /* JADX INFO: renamed from: c */
    public final void m24068c() {
        if (this.isPlaying) {
            m24074i();
        }
        m24071f();
        this.isPaused = false;
        invalidate();
    }

    /* JADX INFO: renamed from: d */
    public final void m24069d(long durationMs, float startFraction) {
        m24068c();
        float fM40825i = _Ranges.m40825i(startFraction, 0.0f, 1.0f);
        m24070e(fM40825i, MathJVM.m39428e((1.0d - ((double) fM40825i)) * _Ranges.m40820d(durationMs, 0L)));
    }

    /* JADX INFO: renamed from: e */
    public final void m24070e(float fraction, long remainingMs) {
        this.isPaused = false;
        setProgress(fraction);
        int i10 = this.segmentsCount;
        int i11 = this.current;
        if (i11 < 0 || i11 >= i10) {
            return;
        }
        this.startFraction = fraction;
        this.durationMs = _Ranges.m40820d(remainingMs, 0L);
        this.startedAtMs = SystemClock.elapsedRealtime();
        this.isPlaying = true;
        m24074i();
        if (this.isPlaying) {
            postOnAnimation(this.progressFrame);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m24071f() {
        this.isPlaying = false;
        removeCallbacks(this.progressFrame);
    }

    /* JADX INFO: renamed from: g */
    public final int m24072g(TypedArray attributes, int index, int fallback) {
        TypedValue typedValuePeekValue = attributes.peekValue(index);
        return (typedValuePeekValue == null || typedValuePeekValue.type == 2) ? fallback : attributes.getColor(index, fallback);
    }

    /* JADX INFO: renamed from: getCloseIconTint$common_release, reason: from getter */
    public final ColorStateList getCloseIconTint() {
        return this.closeIconTint;
    }

    /* JADX INFO: renamed from: h */
    public final int m24073h(int attribute, int fallback) {
        TypedValue typedValue = new TypedValue();
        if (!getContext().getTheme().resolveAttribute(attribute, typedValue, true)) {
            return fallback;
        }
        int i10 = typedValue.type;
        if (28 > i10 || i10 >= 32) {
            return typedValue.resourceId != 0 ? ContextCompat.getColor(getContext(), typedValue.resourceId) : fallback;
        }
        return typedValue.data;
    }

    /* JADX INFO: renamed from: i */
    public final void m24074i() {
        float fM40824h;
        long jM40820d = _Ranges.m40820d(SystemClock.elapsedRealtime() - this.startedAtMs, 0L);
        long j10 = this.durationMs;
        if (j10 == 0) {
            fM40824h = 1.0f;
        } else {
            float f10 = this.startFraction;
            fM40824h = (float) (((double) f10) + (((double) (1.0f - f10)) * _Ranges.m40824h(jM40820d / j10, 0.0d, 1.0d)));
        }
        int i10 = this.segmentsCount;
        int i11 = this.current;
        if (i11 >= 0 && i11 < i10) {
            this.progresses[i11] = _Ranges.m40825i(fM40824h, 0.0f, 1.0f);
        }
        if (jM40820d >= this.durationMs) {
            m24071f();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        m24068c();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics3.m34267g(canvas, "canvas");
        super.onDraw(canvas);
        if (this.segmentsCount <= 0) {
            return;
        }
        if (this.isPlaying) {
            m24074i();
        }
        float width = (getWidth() - (this.gapPx * (this.segmentsCount - 1))) / this.segmentsCount;
        float height = getHeight();
        int i10 = this.segmentsCount;
        float f10 = 0.0f;
        for (int i11 = 0; i11 < i10; i11++) {
            float f11 = f10 + width;
            float f12 = f10;
            canvas.drawRect(f12, 0.0f, f11, height, this.backgroundPaint);
            canvas.drawRect(f12, 0.0f, f10 + (this.progresses[i11] * width), height, this.fillPaint);
            f10 = f11 + this.gapPx;
        }
    }

    public final void setCurrent(int index) {
        float f10;
        int i10 = this.segmentsCount;
        int i11 = 0;
        int iM40826j = i10 <= 0 ? 0 : _Ranges.m40826j(index, 0, i10 - 1);
        if (iM40826j != this.current) {
            m24068c();
        }
        this.current = iM40826j;
        int i12 = this.segmentsCount;
        while (i11 < i12) {
            float[] fArr = this.progresses;
            int i13 = this.current;
            if (i11 < i13) {
                f10 = 1.0f;
            } else {
                f10 = (i11 != i13 || i11 < 0 || i11 > _Arrays.m28472K(fArr)) ? 0.0f : fArr[i11];
            }
            fArr[i11] = f10;
            i11++;
        }
        invalidate();
    }

    public final void setProgress(float fraction) {
        int i10 = this.segmentsCount;
        int i11 = this.current;
        if (i11 < 0 || i11 >= i10) {
            return;
        }
        this.progresses[i11] = _Ranges.m40825i(fraction, 0.0f, 1.0f);
        invalidate();
    }

    public final void setSegmentsCount(int n10) {
        m24068c();
        this.segmentsCount = n10;
        int i10 = 0;
        this.current = _Ranges.m40826j(this.current, 0, _Ranges.m40819c(n10 - 1, 0));
        float[] fArr = new float[n10];
        while (i10 < n10) {
            fArr[i10] = i10 < this.current ? 1.0f : 0.0f;
            i10++;
        }
        this.progresses = fArr;
        invalidate();
    }

    public /* synthetic */ StoryProgressView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryProgressView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics3.m34267g(context, "context");
        this.progresses = new float[0];
        Paint paint = new Paint(1);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        this.fillPaint = paint2;
        this.gapPx = context.getResources().getDimensionPixelSize(C8497d.f33181a);
        this.progressFrame = new RunnableC6896a();
        int iM24073h = m24073h(R.attr.colorForeground, 0);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        float fM40825i = _Ranges.m40825i(typedArrayObtainStyledAttributes.getFloat(0, 1.0f), 0.0f, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        paint.setColor(m24073h(C8495b.f33104Y, ColorUtils.setAlphaComponent(iM24073h, MathJVM.m39427d(Color.alpha(iM24073h) * fM40825i))));
        paint2.setColor(m24073h(C8495b.f33102X, iM24073h));
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(m24073h(C8495b.f33100W, iM24073h));
        Intrinsics3.m34266f(colorStateListValueOf, "valueOf(...)");
        this.closeIconTint = colorStateListValueOf;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C8503j.f33671v5, i10, C8502i.f33318l);
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        paint.setColor(m24072g(typedArrayObtainStyledAttributes2, C8503j.f33692y5, paint.getColor()));
        paint2.setColor(m24072g(typedArrayObtainStyledAttributes2, C8503j.f33685x5, paint2.getColor()));
        this.gapPx = typedArrayObtainStyledAttributes2.getDimensionPixelSize(C8503j.f33678w5, this.gapPx);
        Unit unit = Unit.f31232a;
        typedArrayObtainStyledAttributes2.recycle();
    }
}
