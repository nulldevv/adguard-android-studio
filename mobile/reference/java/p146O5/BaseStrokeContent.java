package p146O5;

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
import p136N5.LPaint;
import p156P5.BaseKeyframeAnimation;
import p156P5.DropShadowKeyframeAnimation;
import p156P5.FloatKeyframeAnimation;
import p156P5.IntegerKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p176R5.KeyPath;
import p186S5.AnimatableFloatValue;
import p186S5.AnimatableIntegerValue;
import p196T5.ShapeTrimPath;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p246Y5.Utils2;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.a, reason: use source file name */
/* JADX INFO: compiled from: BaseStrokeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseStrokeContent implements BaseKeyframeAnimation.b, KeyPathElementContent, DrawingContent {

    /* JADX INFO: renamed from: e */
    public final LottieDrawable f7802e;

    /* JADX INFO: renamed from: f */
    public final BaseLayer f7803f;

    /* JADX INFO: renamed from: h */
    public final float[] f7805h;

    /* JADX INFO: renamed from: i */
    public final Paint f7806i;

    /* JADX INFO: renamed from: j */
    public final BaseKeyframeAnimation<?, Float> f7807j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<?, Integer> f7808k;

    /* JADX INFO: renamed from: l */
    public final List<BaseKeyframeAnimation<?, Float>> f7809l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public final BaseKeyframeAnimation<?, Float> f7810m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f7811n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f7812o;

    /* JADX INFO: renamed from: p */
    public float f7813p;

    /* JADX INFO: renamed from: q */
    @Nullable
    public DropShadowKeyframeAnimation f7814q;

    /* JADX INFO: renamed from: a */
    public final PathMeasure f7798a = new PathMeasure();

    /* JADX INFO: renamed from: b */
    public final Path f7799b = new Path();

    /* JADX INFO: renamed from: c */
    public final Path f7800c = new Path();

    /* JADX INFO: renamed from: d */
    public final RectF f7801d = new RectF();

    /* JADX INFO: renamed from: g */
    public final List<b> f7804g = new ArrayList();

    /* JADX INFO: renamed from: O5.a$b */
    /* JADX INFO: compiled from: BaseStrokeContent.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final List<PathContent> f7815a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public final TrimPathContent f7816b;

        public b(@Nullable TrimPathContent trimPathContent) {
            this.f7815a = new ArrayList();
            this.f7816b = trimPathContent;
        }
    }

    public BaseStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, Paint.Cap cap, Paint.Join join, float f10, AnimatableIntegerValue animatableIntegerValue, AnimatableFloatValue animatableFloatValue, List<AnimatableFloatValue> list, AnimatableFloatValue animatableFloatValue2) {
        LPaint lPaint = new LPaint(1);
        this.f7806i = lPaint;
        this.f7813p = 0.0f;
        this.f7802e = lottieDrawable;
        this.f7803f = baseLayer;
        lPaint.setStyle(Paint.Style.STROKE);
        lPaint.setStrokeCap(cap);
        lPaint.setStrokeJoin(join);
        lPaint.setStrokeMiter(f10);
        this.f7808k = animatableIntegerValue.mo10827m();
        this.f7807j = animatableFloatValue.mo10827m();
        if (animatableFloatValue2 == null) {
            this.f7810m = null;
        } else {
            this.f7810m = animatableFloatValue2.mo10827m();
        }
        this.f7809l = new ArrayList(list.size());
        this.f7805h = new float[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f7809l.add(list.get(i10).mo10827m());
        }
        baseLayer.m11806i(this.f7808k);
        baseLayer.m11806i(this.f7807j);
        for (int i11 = 0; i11 < this.f7809l.size(); i11++) {
            baseLayer.m11806i(this.f7809l.get(i11));
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f7810m;
        if (baseKeyframeAnimation != null) {
            baseLayer.m11806i(baseKeyframeAnimation);
        }
        this.f7808k.m9613a(this);
        this.f7807j.m9613a(this);
        for (int i12 = 0; i12 < list.size(); i12++) {
            this.f7809l.get(i12).m9613a(this);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f7810m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.m9613a(this);
        }
        if (baseLayer.mo11818v() != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m = baseLayer.mo11818v().m11533a().mo10827m();
            this.f7812o = baseKeyframeAnimationMo10827m;
            baseKeyframeAnimationMo10827m.m9613a(this);
            baseLayer.m11806i(this.f7812o);
        }
        if (baseLayer.mo11820x() != null) {
            this.f7814q = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo11820x());
        }
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f7802e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0055  */
    /* JADX WARN: Code duplicated, block: B:23:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0069 A[SYNTHETIC] */
    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        TrimPathContent trimPathContent = null;
        for (int size = list.size() - 1; size >= 0; size--) {
            Content content = list.get(size);
            if (content instanceof TrimPathContent) {
                TrimPathContent trimPathContent2 = (TrimPathContent) content;
                if (trimPathContent2.m9280j() == ShapeTrimPath.a.INDIVIDUALLY) {
                    trimPathContent = trimPathContent2;
                }
            }
        }
        if (trimPathContent != null) {
            trimPathContent.m9276c(this);
        }
        b bVar = null;
        for (int size2 = list2.size() - 1; size2 >= 0; size2--) {
            Content content2 = list2.get(size2);
            if (content2 instanceof TrimPathContent) {
                TrimPathContent trimPathContent3 = (TrimPathContent) content2;
                if (trimPathContent3.m9280j() == ShapeTrimPath.a.INDIVIDUALLY) {
                    if (bVar != null) {
                        this.f7804g.add(bVar);
                    }
                    bVar = new b(trimPathContent3);
                    trimPathContent3.m9276c(this);
                } else if (!(content2 instanceof PathContent)) {
                    if (bVar == null) {
                        bVar = new b(trimPathContent);
                    }
                    bVar.f7815a.add((PathContent) content2);
                }
            } else if (!(content2 instanceof PathContent)) {
                if (bVar == null) {
                    bVar = new b(trimPathContent);
                }
                bVar.f7815a.add((PathContent) content2);
            }
        }
        if (bVar != null) {
            this.f7804g.add(bVar);
        }
    }

    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: c */
    public void mo9239c(KeyPath keyPath, int i10, List<KeyPath> list, KeyPath keyPath2) {
        MiscUtils.m13860k(keyPath, i10, list, keyPath2, this);
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: e */
    public void mo9240e(RectF rectF, Matrix matrix, boolean z9) {
        L2.m24614a("StrokeContent#getBounds");
        this.f7799b.reset();
        for (int i10 = 0; i10 < this.f7804g.size(); i10++) {
            b bVar = this.f7804g.get(i10);
            for (int i11 = 0; i11 < bVar.f7815a.size(); i11++) {
                this.f7799b.addPath(((PathContent) bVar.f7815a.get(i11)).getPath(), matrix);
            }
        }
        this.f7799b.computeBounds(this.f7801d, false);
        float fM9644p = ((FloatKeyframeAnimation) this.f7807j).m9644p();
        RectF rectF2 = this.f7801d;
        float f10 = fM9644p / 2.0f;
        rectF2.set(rectF2.left - f10, rectF2.top - f10, rectF2.right + f10, rectF2.bottom + f10);
        rectF.set(this.f7801d);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
        L2.m24615b("StrokeContent#getBounds");
    }

    /* JADX INFO: renamed from: f */
    public final void m9241f(Matrix matrix) {
        L2.m24614a("StrokeContent#applyDashPattern");
        if (this.f7809l.isEmpty()) {
            L2.m24615b("StrokeContent#applyDashPattern");
            return;
        }
        float fM13867g = Utils2.m13867g(matrix);
        for (int i10 = 0; i10 < this.f7809l.size(); i10++) {
            this.f7805h[i10] = this.f7809l.get(i10).mo9620h().floatValue();
            if (i10 % 2 == 0) {
                float[] fArr = this.f7805h;
                if (fArr[i10] < 1.0f) {
                    fArr[i10] = 1.0f;
                }
            } else {
                float[] fArr2 = this.f7805h;
                if (fArr2[i10] < 0.1f) {
                    fArr2[i10] = 0.1f;
                }
            }
            float[] fArr3 = this.f7805h;
            fArr3[i10] = fArr3[i10] * fM13867g;
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation = this.f7810m;
        this.f7806i.setPathEffect(new DashPathEffect(this.f7805h, baseKeyframeAnimation == null ? 0.0f : fM13867g * baseKeyframeAnimation.mo9620h().floatValue()));
        L2.m24615b("StrokeContent#applyDashPattern");
    }

    @Override // p176R5.KeyPathElement
    @CallSuper
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (t10 == LottieProperty.f25717d) {
            this.f7808k.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25732s) {
            this.f7807j.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25709K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7811n;
            if (baseKeyframeAnimation != null) {
                this.f7803f.m11798G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f7811n = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7811n = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m9613a(this);
            this.f7803f.m11806i(this.f7811n);
            return;
        }
        if (t10 == LottieProperty.f25723j) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f7812o;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m9626n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7812o = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m9613a(this);
            this.f7803f.m11806i(this.f7812o);
            return;
        }
        if (t10 == LottieProperty.f25718e && (dropShadowKeyframeAnimation5 = this.f7814q) != null) {
            dropShadowKeyframeAnimation5.m9637c(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25705G && (dropShadowKeyframeAnimation4 = this.f7814q) != null) {
            dropShadowKeyframeAnimation4.m9640f(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25706H && (dropShadowKeyframeAnimation3 = this.f7814q) != null) {
            dropShadowKeyframeAnimation3.m9638d(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25707I && (dropShadowKeyframeAnimation2 = this.f7814q) != null) {
            dropShadowKeyframeAnimation2.m9639e(lottieValueCallback);
        } else {
            if (t10 != LottieProperty.f25708J || (dropShadowKeyframeAnimation = this.f7814q) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m9641g(lottieValueCallback);
        }
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        L2.m24614a("StrokeContent#draw");
        if (Utils2.m13868h(matrix)) {
            L2.m24615b("StrokeContent#draw");
            return;
        }
        this.f7806i.setAlpha(MiscUtils.m13852c((int) ((((i10 / 255.0f) * ((IntegerKeyframeAnimation) this.f7808k).m9648p()) / 100.0f) * 255.0f), 0, 255));
        this.f7806i.setStrokeWidth(((FloatKeyframeAnimation) this.f7807j).m9644p() * Utils2.m13867g(matrix));
        if (this.f7806i.getStrokeWidth() <= 0.0f) {
            L2.m24615b("StrokeContent#draw");
            return;
        }
        m9241f(matrix);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7811n;
        if (baseKeyframeAnimation != null) {
            this.f7806i.setColorFilter(baseKeyframeAnimation.mo9620h());
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f7812o;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2.mo9620h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f7806i.setMaskFilter(null);
            } else if (fFloatValue != this.f7813p) {
                this.f7806i.setMaskFilter(this.f7803f.m11819w(fFloatValue));
            }
            this.f7813p = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f7814q;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m9636b(this.f7806i);
        }
        for (int i11 = 0; i11 < this.f7804g.size(); i11++) {
            b bVar = this.f7804g.get(i11);
            if (bVar.f7816b != null) {
                m9244i(canvas, bVar, matrix);
            } else {
                L2.m24614a("StrokeContent#buildPath");
                this.f7799b.reset();
                for (int size = bVar.f7815a.size() - 1; size >= 0; size--) {
                    this.f7799b.addPath(((PathContent) bVar.f7815a.get(size)).getPath(), matrix);
                }
                L2.m24615b("StrokeContent#buildPath");
                L2.m24614a("StrokeContent#drawPath");
                canvas.drawPath(this.f7799b, this.f7806i);
                L2.m24615b("StrokeContent#drawPath");
            }
        }
        L2.m24615b("StrokeContent#draw");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x011c  */
    /* JADX INFO: renamed from: i */
    public final void m9244i(Canvas canvas, b bVar, Matrix matrix) {
        float f10;
        L2.m24614a("StrokeContent#applyTrimPath");
        if (bVar.f7816b == null) {
            L2.m24615b("StrokeContent#applyTrimPath");
            return;
        }
        this.f7799b.reset();
        for (int size = bVar.f7815a.size() - 1; size >= 0; size--) {
            this.f7799b.addPath(((PathContent) bVar.f7815a.get(size)).getPath(), matrix);
        }
        float fFloatValue = bVar.f7816b.m9279i().mo9620h().floatValue() / 100.0f;
        float fFloatValue2 = bVar.f7816b.m9277f().mo9620h().floatValue() / 100.0f;
        float fFloatValue3 = bVar.f7816b.m9278g().mo9620h().floatValue() / 360.0f;
        if (fFloatValue < 0.01f && fFloatValue2 > 0.99f) {
            canvas.drawPath(this.f7799b, this.f7806i);
            L2.m24615b("StrokeContent#applyTrimPath");
            return;
        }
        this.f7798a.setPath(this.f7799b, false);
        float length = this.f7798a.getLength();
        while (this.f7798a.nextContour()) {
            length += this.f7798a.getLength();
        }
        float f11 = fFloatValue3 * length;
        float f12 = (fFloatValue * length) + f11;
        float fMin = Math.min((fFloatValue2 * length) + f11, (f12 + length) - 1.0f);
        float f13 = 0.0f;
        for (int size2 = bVar.f7815a.size() - 1; size2 >= 0; size2--) {
            this.f7800c.set(((PathContent) bVar.f7815a.get(size2)).getPath());
            this.f7800c.transform(matrix);
            this.f7798a.setPath(this.f7800c, false);
            float length2 = this.f7798a.getLength();
            if (fMin > length) {
                float f14 = fMin - length;
                if (f14 >= f13 + length2 || f13 >= f14) {
                    f10 = f13 + length2;
                    if (f10 < f12 && f13 <= fMin) {
                        if (f10 > fMin || f12 >= f13) {
                            Utils2.m13861a(this.f7800c, f12 < f13 ? 0.0f : (f12 - f13) / length2, fMin > f10 ? 1.0f : (fMin - f13) / length2, 0.0f);
                            canvas.drawPath(this.f7800c, this.f7806i);
                        } else {
                            canvas.drawPath(this.f7800c, this.f7806i);
                        }
                    }
                } else {
                    Utils2.m13861a(this.f7800c, f12 > length ? (f12 - length) / length2 : 0.0f, Math.min(f14 / length2, 1.0f), 0.0f);
                    canvas.drawPath(this.f7800c, this.f7806i);
                }
            } else {
                f10 = f13 + length2;
                if (f10 < f12) {
                }
            }
            f13 += length2;
        }
        L2.m24615b("StrokeContent#applyTrimPath");
    }
}
