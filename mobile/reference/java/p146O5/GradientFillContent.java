package p146O5;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.L2;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import java.util.ArrayList;
import java.util.List;
import p136N5.LPaint;
import p156P5.BaseKeyframeAnimation;
import p156P5.DropShadowKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p176R5.KeyPath;
import p196T5.GradientColor;
import p196T5.GradientFill;
import p196T5.GradientType;
import p206U5.BaseLayer;
import p246Y5.MiscUtils;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.h, reason: use source file name */
/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientFillContent implements DrawingContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f7850a;

    /* JADX INFO: renamed from: b */
    public final boolean f7851b;

    /* JADX INFO: renamed from: c */
    public final BaseLayer f7852c;

    /* JADX INFO: renamed from: d */
    public final LongSparseArray<LinearGradient> f7853d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e */
    public final LongSparseArray<RadialGradient> f7854e = new LongSparseArray<>();

    /* JADX INFO: renamed from: f */
    public final Path f7855f;

    /* JADX INFO: renamed from: g */
    public final Paint f7856g;

    /* JADX INFO: renamed from: h */
    public final RectF f7857h;

    /* JADX INFO: renamed from: i */
    public final List<PathContent> f7858i;

    /* JADX INFO: renamed from: j */
    public final GradientType f7859j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<GradientColor, GradientColor> f7860k;

    /* JADX INFO: renamed from: l */
    public final BaseKeyframeAnimation<Integer, Integer> f7861l;

    /* JADX INFO: renamed from: m */
    public final BaseKeyframeAnimation<PointF, PointF> f7862m;

    /* JADX INFO: renamed from: n */
    public final BaseKeyframeAnimation<PointF, PointF> f7863n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f7864o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public ValueCallbackKeyframeAnimation f7865p;

    /* JADX INFO: renamed from: q */
    public final LottieDrawable f7866q;

    /* JADX INFO: renamed from: r */
    public final int f7867r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f7868s;

    /* JADX INFO: renamed from: t */
    public float f7869t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public DropShadowKeyframeAnimation f7870u;

    public GradientFillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientFill gradientFill) {
        Path path = new Path();
        this.f7855f = path;
        this.f7856g = new LPaint(1);
        this.f7857h = new RectF();
        this.f7858i = new ArrayList();
        this.f7869t = 0.0f;
        this.f7852c = baseLayer;
        this.f7850a = gradientFill.m11547f();
        this.f7851b = gradientFill.m11550i();
        this.f7866q = lottieDrawable;
        this.f7859j = gradientFill.m11546e();
        path.setFillType(gradientFill.m11544c());
        this.f7867r = (int) (lottieDrawable.m24484G().m24621d() / 32.0f);
        BaseKeyframeAnimation<GradientColor, GradientColor> baseKeyframeAnimationMo10827m = gradientFill.m11545d().mo10827m();
        this.f7860k = baseKeyframeAnimationMo10827m;
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m2 = gradientFill.m11548g().mo10827m();
        this.f7861l = baseKeyframeAnimationMo10827m2;
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m3 = gradientFill.m11549h().mo10827m();
        this.f7862m = baseKeyframeAnimationMo10827m3;
        baseKeyframeAnimationMo10827m3.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m4 = gradientFill.m11543b().mo10827m();
        this.f7863n = baseKeyframeAnimationMo10827m4;
        baseKeyframeAnimationMo10827m4.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m4);
        if (baseLayer.mo11818v() != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m5 = baseLayer.mo11818v().m11533a().mo10827m();
            this.f7868s = baseKeyframeAnimationMo10827m5;
            baseKeyframeAnimationMo10827m5.m9613a(this);
            baseLayer.m11806i(this.f7868s);
        }
        if (baseLayer.mo11820x() != null) {
            this.f7870u = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo11820x());
        }
    }

    /* JADX INFO: renamed from: f */
    private int[] m9255f(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f7865p;
        if (valueCallbackKeyframeAnimation != null) {
            Integer[] numArr = (Integer[]) valueCallbackKeyframeAnimation.mo9620h();
            int i10 = 0;
            if (iArr.length == numArr.length) {
                while (i10 < iArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i10 < numArr.length) {
                    iArr[i10] = numArr[i10].intValue();
                    i10++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    private int m9256i() {
        int iRound = Math.round(this.f7862m.m9618f() * this.f7867r);
        int iRound2 = Math.round(this.f7863n.m9618f() * this.f7867r);
        int iRound3 = Math.round(this.f7860k.m9618f() * this.f7867r);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: j */
    private LinearGradient m9257j() {
        long jM9256i = m9256i();
        LinearGradient linearGradient = this.f7853d.get(jM9256i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo9620h = this.f7862m.mo9620h();
        PointF pointFMo9620h2 = this.f7863n.mo9620h();
        GradientColor gradientColorMo9620h = this.f7860k.mo9620h();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo9620h.x, pointFMo9620h.y, pointFMo9620h2.x, pointFMo9620h2.y, m9255f(gradientColorMo9620h.m11539a()), gradientColorMo9620h.m11540b(), Shader.TileMode.CLAMP);
        this.f7853d.put(jM9256i, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: k */
    private RadialGradient m9258k() {
        long jM9256i = m9256i();
        RadialGradient radialGradient = this.f7854e.get(jM9256i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo9620h = this.f7862m.mo9620h();
        PointF pointFMo9620h2 = this.f7863n.mo9620h();
        GradientColor gradientColorMo9620h = this.f7860k.mo9620h();
        int[] iArrM9255f = m9255f(gradientColorMo9620h.m11539a());
        float[] fArrM11540b = gradientColorMo9620h.m11540b();
        float f10 = pointFMo9620h.x;
        float f11 = pointFMo9620h.y;
        float fHypot = (float) Math.hypot(pointFMo9620h2.x - f10, pointFMo9620h2.y - f11);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, fHypot, iArrM9255f, fArrM11540b, Shader.TileMode.CLAMP);
        this.f7854e.put(jM9256i, radialGradient2);
        return radialGradient2;
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f7866q.invalidateSelf();
    }

    @Override // p146O5.Content
    /* JADX INFO: renamed from: b */
    public void mo9238b(List<Content> list, List<Content> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            Content content = list2.get(i10);
            if (content instanceof PathContent) {
                this.f7858i.add((PathContent) content);
            }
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
        this.f7855f.reset();
        for (int i10 = 0; i10 < this.f7858i.size(); i10++) {
            this.f7855f.addPath(this.f7858i.get(i10).getPath(), matrix);
        }
        this.f7855f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (t10 == LottieProperty.f25717d) {
            this.f7861l.m9626n(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25709K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7864o;
            if (baseKeyframeAnimation != null) {
                this.f7852c.m11798G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f7864o = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7864o = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m9613a(this);
            this.f7852c.m11806i(this.f7864o);
            return;
        }
        if (t10 == LottieProperty.f25710L) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = this.f7865p;
            if (valueCallbackKeyframeAnimation2 != null) {
                this.f7852c.m11798G(valueCallbackKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.f7865p = null;
                return;
            }
            this.f7853d.clear();
            this.f7854e.clear();
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7865p = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.m9613a(this);
            this.f7852c.m11806i(this.f7865p);
            return;
        }
        if (t10 == LottieProperty.f25723j) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f7868s;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m9626n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7868s = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.m9613a(this);
            this.f7852c.m11806i(this.f7868s);
            return;
        }
        if (t10 == LottieProperty.f25718e && (dropShadowKeyframeAnimation5 = this.f7870u) != null) {
            dropShadowKeyframeAnimation5.m9637c(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25705G && (dropShadowKeyframeAnimation4 = this.f7870u) != null) {
            dropShadowKeyframeAnimation4.m9640f(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25706H && (dropShadowKeyframeAnimation3 = this.f7870u) != null) {
            dropShadowKeyframeAnimation3.m9638d(lottieValueCallback);
            return;
        }
        if (t10 == LottieProperty.f25707I && (dropShadowKeyframeAnimation2 = this.f7870u) != null) {
            dropShadowKeyframeAnimation2.m9639e(lottieValueCallback);
        } else {
            if (t10 != LottieProperty.f25708J || (dropShadowKeyframeAnimation = this.f7870u) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m9641g(lottieValueCallback);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7850a;
    }

    @Override // p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f7851b) {
            return;
        }
        L2.m24614a("GradientFillContent#draw");
        this.f7855f.reset();
        for (int i11 = 0; i11 < this.f7858i.size(); i11++) {
            this.f7855f.addPath(this.f7858i.get(i11).getPath(), matrix);
        }
        this.f7855f.computeBounds(this.f7857h, false);
        Shader shaderM9257j = this.f7859j == GradientType.LINEAR ? m9257j() : m9258k();
        shaderM9257j.setLocalMatrix(matrix);
        this.f7856g.setShader(shaderM9257j);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f7864o;
        if (baseKeyframeAnimation != null) {
            this.f7856g.setColorFilter(baseKeyframeAnimation.mo9620h());
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f7868s;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2.mo9620h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f7856g.setMaskFilter(null);
            } else if (fFloatValue != this.f7869t) {
                this.f7856g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f7869t = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f7870u;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m9636b(this.f7856g);
        }
        this.f7856g.setAlpha(MiscUtils.m13852c((int) ((((i10 / 255.0f) * this.f7861l.mo9620h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f7855f, this.f7856g);
        L2.m24615b("GradientFillContent#draw");
    }
}
