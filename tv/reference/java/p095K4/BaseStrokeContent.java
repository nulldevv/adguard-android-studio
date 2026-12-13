package p095K4;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.ArrayList;
import java.util.List;
import p086J4.LPaint;
import p104L4.BaseKeyframeAnimation;
import p104L4.DropShadowKeyframeAnimation;
import p104L4.FloatKeyframeAnimation;
import p104L4.IntegerKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p122N4.KeyPath;
import p131O4.AnimatableFloatValue;
import p131O4.AnimatableIntegerValue;
import p140P4.ShapeTrimPath;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p185U4.Utils2;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.a, reason: use source file name */
/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseStrokeContent implements BaseKeyframeAnimation.b, KeyPathElementContent, DrawingContent {

    /* JADX INFO: renamed from: e */
    public final LottieDrawable f2628e;

    /* JADX INFO: renamed from: f */
    public final BaseLayer f2629f;

    /* JADX INFO: renamed from: h */
    public final float[] f2631h;

    /* JADX INFO: renamed from: i */
    public final Paint f2632i;

    /* JADX INFO: renamed from: j */
    public final BaseKeyframeAnimation<?, Float> f2633j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<?, Integer> f2634k;

    /* JADX INFO: renamed from: l */
    public final List<BaseKeyframeAnimation<?, Float>> f2635l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final BaseKeyframeAnimation<?, Float> f2636m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f2637n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f2638o;

    /* JADX INFO: renamed from: p */
    public float f2639p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public DropShadowKeyframeAnimation f2640q;

    /* JADX INFO: renamed from: a */
    public final PathMeasure f2624a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    public final Path f2625b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f2626c = new Path();

    /* JADX INFO: renamed from: d */
    public final RectF f2627d = new RectF();

    /* JADX INFO: renamed from: g */
    public final List<b> f2630g = new ArrayList();

    /* JADX INFO: renamed from: K4.a$b */
    /* JADX INFO: compiled from: BaseStrokeContent.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<PathContent> f2641a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final TrimPathContent f2642b;

        public b(@Nullable TrimPathContent trimPathContent) {
            this.f2641a = new ArrayList();
            this.f2642b = trimPathContent;
        }
    }

    public BaseStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f9, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableFloatValue animatableFloatValue2) {
        LPaint lPaint = new LPaint(1);
        this.f2632i = lPaint;
        this.f2639p = 0.0f;
        this.f2628e = lottieDrawable;
        this.f2629f = baseLayer;
        lPaint.setStyle(Paint.Style.STROKE);
        lPaint.setStrokeCap(cap);
        lPaint.setStrokeJoin(join);
        lPaint.setStrokeMiter(f9);
        this.f2634k = animatableIntegerValue.mo4731m();
        this.f2633j = animatableFloatValue.mo4731m();
        if (animatableFloatValue2 == null) {
            this.f2636m = null;
        } else {
            this.f2636m = animatableFloatValue2.mo4731m();
        }
        this.f2635l = new ArrayList(list.size());
        this.f2631h = new float[list.size()];
        for (int i9 = 0; i9 < list.size(); i9++) {
            this.f2635l.add(list.get(i9).mo4731m());
        }
        baseLayer.m5458i(this.f2634k);
        baseLayer.m5458i(this.f2633j);
        for (int i10 = 0; i10 < this.f2635l.size(); i10++) {
            baseLayer.m5458i(this.f2635l.get(i10));
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f2636m;
        if (baseKeyframeAnimation != null) {
            baseLayer.m5458i(baseKeyframeAnimation);
        }
        this.f2634k.m3600a(this);
        this.f2633j.m3600a(this);
        for (int i11 = 0; i11 < list.size(); i11++) {
            this.f2635l.get(i11).m3600a(this);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f2636m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.m3600a(this);
        }
        if (baseLayer.mo5470v() != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m = baseLayer.mo5470v().m5130a().mo4731m();
            this.f2638o = baseKeyframeAnimationMo4731m;
            baseKeyframeAnimationMo4731m.m3600a(this);
            baseLayer.m5458i(this.f2638o);
        }
        if (baseLayer.mo5472x() != null) {
            this.f2640q = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo5472x());
        }
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2628e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        TrimPathContent trimPathContent = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = list.get(size);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent2 = (TrimPathContent) content;
                if (trimPathContent2.m3367j() == ShapeTrimPath.a.INDIVIDUALLY) {
                    trimPathContent = trimPathContent2;
                }
            }
        }
        if (trimPathContent != null) {
            trimPathContent.m3363c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            Content content2 = list2.get(size2);
            if (content2 instanceof TrimPathContent) {
                TrimPathContent trimPathContent3 = (TrimPathContent) content2;
                if (trimPathContent3.m3367j() == ShapeTrimPath.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f2630g.add(bVar);
                    }
                    bVar = new b(trimPathContent3);
                    trimPathContent3.m3363c(this);
                } else if (!(content2 instanceof PathContent)) {
                    if (bVar == null) {
                        bVar = new b(trimPathContent);
                    }
                    bVar.f2641a.add((PathContent) content2);
                }
            } else if (!(content2 instanceof PathContent)) {
                if (bVar == null) {
                    bVar = new b(trimPathContent);
                }
                bVar.f2641a.add((PathContent) content2);
            }
        }
        if (bVar != null) {
            this.f2630g.add(bVar);
        }
    }

    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo3326c(KeyPath keyPath, int i9, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m6569k(keyPath, i9, list, keyPath2, this);
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo3327e(RectF rectF, Matrix matrix, boolean z9) {
        L2.m12636a("StrokeContent#getBounds");
        this.f2625b.reset();
        for (int i9 = 0; i9 < this.f2630g.size(); i9++) {
            b bVar = this.f2630g.get(i9);
            for (int i10 = 0; i10 < bVar.f2641a.size(); i10++) {
                this.f2625b.addPath(((PathContent) bVar.f2641a.get(i10)).getPath(), matrix);
            }
        }
        this.f2625b.computeBounds(this.f2627d, false);
        float fM3631p = ((FloatKeyframeAnimation) this.f2633j).m3631p();
        RectF rectF2 = this.f2627d;
        float f9 = fM3631p / 2.0f;
        rectF2.set(rectF2.left - f9, rectF2.top - f9, rectF2.right + f9, rectF2.bottom + f9);
        rectF.set(this.f2627d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L2.m12637b("StrokeContent#getBounds");
    }

    /* JADX INFO: renamed from: f */
    public final void m3328f(Matrix matrix) {
        L2.m12636a("StrokeContent#applyDashPattern");
        if (this.f2635l.isEmpty()) {
            L2.m12637b("StrokeContent#applyDashPattern");
            return;
        }
        float fM6576g = Utils2.m6576g(matrix);
        for (int i9 = 0; i9 < this.f2635l.size(); i9++) {
            this.f2631h[i9] = this.f2635l.get(i9).mo3607h().floatValue();
            if (i9 % 2 == 0) {
                float[] fArr = this.f2631h;
                if (fArr[i9] < 1.0f) {
                    fArr[i9] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f2631h;
                if (fArr2[i9] < 0.1f) {
                    fArr2[i9] = 0.1f;
                }
            }
            float[] fArr3 = this.f2631h;
            fArr3[i9] = fArr3[i9] * fM6576g;
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f2636m;
        this.f2632i.setPathEffect(new DashPathEffect(this.f2631h, baseKeyframeAnimation == null ? 0.0f : fM6576g * baseKeyframeAnimation.mo3607h().floatValue()));
        L2.m12637b("StrokeContent#applyDashPattern");
    }

    @Override // p122N4.KeyPathElement
    @CallSuper
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (t9 == LottieProperty.f11330d) {
            this.f2634k.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11345s) {
            this.f2633j.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11322K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2637n;
            if (baseKeyframeAnimation != null) {
                this.f2629f.m5450G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f2637n = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2637n = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m3600a(this);
            this.f2629f.m5458i(this.f2637n);
            return;
        }
        if (t9 == LottieProperty.f11336j) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f2638o;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m3613n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2638o = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m3600a(this);
            this.f2629f.m5458i(this.f2638o);
            return;
        }
        if (t9 == LottieProperty.f11331e && (dropShadowKeyframeAnimation5 = this.f2640q) != null) {
            dropShadowKeyframeAnimation5.m3624c(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11318G && (dropShadowKeyframeAnimation4 = this.f2640q) != null) {
            dropShadowKeyframeAnimation4.m3627f(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11319H && (dropShadowKeyframeAnimation3 = this.f2640q) != null) {
            dropShadowKeyframeAnimation3.m3625d(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11320I && (dropShadowKeyframeAnimation2 = this.f2640q) != null) {
            dropShadowKeyframeAnimation2.m3626e(lottieValueCallback);
        } else {
            if (t9 != LottieProperty.f11321J || (dropShadowKeyframeAnimation = this.f2640q) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m3628g(lottieValueCallback);
        }
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        L2.m12636a("StrokeContent#draw");
        if (Utils2.m6577h(matrix)) {
            L2.m12637b("StrokeContent#draw");
            return;
        }
        this.f2632i.setAlpha(MiscUtils.m6561c((int) ((((i9 / 255.0f) * ((IntegerKeyframeAnimation) this.f2634k).m3635p()) / 100.0f) * 255.0f), 0, 255));
        this.f2632i.setStrokeWidth(((FloatKeyframeAnimation) this.f2633j).m3631p() * Utils2.m6576g(matrix));
        if (this.f2632i.getStrokeWidth() <= 0.0f) {
            L2.m12637b("StrokeContent#draw");
            return;
        }
        m3328f(matrix);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2637n;
        if (baseKeyframeAnimation != null) {
            this.f2632i.setColorFilter(baseKeyframeAnimation.mo3607h());
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f2638o;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2.mo3607h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f2632i.setMaskFilter(null);
            } else if (fFloatValue != this.f2639p) {
                this.f2632i.setMaskFilter(this.f2629f.m5471w(fFloatValue));
            }
            this.f2639p = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f2640q;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m3623b(this.f2632i);
        }
        for (int i10 = 0; i10 < this.f2630g.size(); i10++) {
            b bVar = this.f2630g.get(i10);
            if (bVar.f2642b != null) {
                m3331i(canvas, bVar, matrix);
            } else {
                L2.m12636a("StrokeContent#buildPath");
                this.f2625b.reset();
                for (int size = bVar.f2641a.size() - 1; size >= 0; size--) {
                    this.f2625b.addPath(((PathContent) bVar.f2641a.get(size)).getPath(), matrix);
                }
                L2.m12637b("StrokeContent#buildPath");
                L2.m12636a("StrokeContent#drawPath");
                canvas.drawPath(this.f2625b, this.f2632i);
                L2.m12637b("StrokeContent#drawPath");
            }
        }
        L2.m12637b("StrokeContent#draw");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX INFO: renamed from: i */
    public final void m3331i(Canvas canvas, b bVar, Matrix matrix) {
        float f9;
        L2.m12636a("StrokeContent#applyTrimPath");
        if (bVar.f2642b == null) {
            L2.m12637b("StrokeContent#applyTrimPath");
            return;
        }
        this.f2625b.reset();
        for (int size = bVar.f2641a.size() - 1; size >= 0; size--) {
            this.f2625b.addPath(((PathContent) bVar.f2641a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.f2642b.m3366i().mo3607h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f2642b.m3364f().mo3607h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f2642b.m3365g().mo3607h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f2625b, this.f2632i);
            L2.m12637b("StrokeContent#applyTrimPath");
            return;
        }
        this.f2624a.setPath(this.f2625b, false);
        float length = this.f2624a.getLength();
        while (this.f2624a.nextContour()) {
            length += this.f2624a.getLength();
        }
        float f10 = fFloatValue3 * length;
        float f11 = (fFloatValue * length) + f10;
        float fMin = Math.min((fFloatValue2 * length) + f10, (f11 + length) - 1.0f);
        float f12 = 0.0f;
        for (int size2 = bVar.f2641a.size() - 1; size2 >= 0; size2--) {
            this.f2626c.set(((PathContent) bVar.f2641a.get(size2)).getPath());
            this.f2626c.transform(matrix);
            this.f2624a.setPath(this.f2626c, false);
            float length2 = this.f2624a.getLength();
            if (fMin > length) {
                float f13 = fMin - length;
                if (f13 >= f12 + length2 || f12 >= f13) {
                    f9 = f12 + length2;
                    if (f9 < f11 && f12 <= fMin) {
                        if (f9 > fMin || f11 >= f12) {
                            Utils2.m6570a(this.f2626c, f11 < f12 ? 0.0f : (f11 - f12) / length2, fMin > f9 ? 1.0f : (fMin - f12) / length2, 0.0f);
                            canvas.drawPath(this.f2626c, this.f2632i);
                        } else {
                            canvas.drawPath(this.f2626c, this.f2632i);
                        }
                    }
                } else {
                    Utils2.m6570a(this.f2626c, f11 > length ? (f11 - length) / length2 : 0.0f, Math.min(f13 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f2626c, this.f2632i);
                }
            } else {
                f9 = f12 + length2;
                if (f9 < f11) {
                }
            }
            f12 += length2;
        }
        L2.m12637b("StrokeContent#applyTrimPath");
    }
}
