package p095K4;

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
import p086J4.LPaint;
import p104L4.BaseKeyframeAnimation;
import p104L4.DropShadowKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p122N4.KeyPath;
import p140P4.GradientColor;
import p140P4.GradientFill;
import p140P4.GradientType;
import p149Q4.BaseLayer;
import p185U4.MiscUtils;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.h, reason: use source file name */
/* JADX INFO: compiled from: GradientFillContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientFillContent implements DrawingContent, BaseKeyframeAnimation.b, KeyPathElementContent {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final String f2676a;

    /* JADX INFO: renamed from: b */
    public final boolean f2677b;

    /* JADX INFO: renamed from: c */
    public final BaseLayer f2678c;

    /* JADX INFO: renamed from: d */
    public final LongSparseArray<LinearGradient> f2679d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e */
    public final LongSparseArray<RadialGradient> f2680e = new LongSparseArray<>();

    /* JADX INFO: renamed from: f */
    public final Path f2681f;

    /* JADX INFO: renamed from: g */
    public final Paint f2682g;

    /* JADX INFO: renamed from: h */
    public final RectF f2683h;

    /* JADX INFO: renamed from: i */
    public final List<PathContent> f2684i;

    /* JADX INFO: renamed from: j */
    public final GradientType f2685j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<GradientColor, GradientColor> f2686k;

    /* JADX INFO: renamed from: l */
    public final BaseKeyframeAnimation<Integer, Integer> f2687l;

    /* JADX INFO: renamed from: m */
    public final BaseKeyframeAnimation<PointF, PointF> f2688m;

    /* JADX INFO: renamed from: n */
    public final BaseKeyframeAnimation<PointF, PointF> f2689n;

    /* JADX INFO: renamed from: o */
    @Nullable
    public BaseKeyframeAnimation<ColorFilter, ColorFilter> f2690o;

    /* JADX INFO: renamed from: p */
    @Nullable
    public ValueCallbackKeyframeAnimation f2691p;

    /* JADX INFO: renamed from: q */
    public final LottieDrawable f2692q;

    /* JADX INFO: renamed from: r */
    public final int f2693r;

    /* JADX INFO: renamed from: s */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f2694s;

    /* JADX INFO: renamed from: t */
    public float f2695t;

    /* JADX INFO: renamed from: u */
    @Nullable
    public DropShadowKeyframeAnimation f2696u;

    public GradientFillContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientFill gradientFill) {
        Path path = new Path();
        this.f2681f = path;
        this.f2682g = new LPaint(1);
        this.f2683h = new RectF();
        this.f2684i = new ArrayList();
        this.f2695t = 0.0f;
        this.f2678c = baseLayer;
        this.f2676a = gradientFill.m5144f();
        this.f2677b = gradientFill.m5147i();
        this.f2692q = lottieDrawable;
        this.f2685j = gradientFill.m5143e();
        path.setFillType(gradientFill.m5141c());
        this.f2693r = (int) (lottieDrawable.m12508G().m12643d() / 32.0f);
        BaseKeyframeAnimation<GradientColor, GradientColor> baseKeyframeAnimationMo4731m = gradientFill.m5142d().mo4731m();
        this.f2686k = baseKeyframeAnimationMo4731m;
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m2 = gradientFill.m5145g().mo4731m();
        this.f2687l = baseKeyframeAnimationMo4731m2;
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m3 = gradientFill.m5146h().mo4731m();
        this.f2688m = baseKeyframeAnimationMo4731m3;
        baseKeyframeAnimationMo4731m3.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m4 = gradientFill.m5140b().mo4731m();
        this.f2689n = baseKeyframeAnimationMo4731m4;
        baseKeyframeAnimationMo4731m4.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m4);
        if (baseLayer.mo5470v() != null) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m5 = baseLayer.mo5470v().m5130a().mo4731m();
            this.f2694s = baseKeyframeAnimationMo4731m5;
            baseKeyframeAnimationMo4731m5.m3600a(this);
            baseLayer.m5458i(this.f2694s);
        }
        if (baseLayer.mo5472x() != null) {
            this.f2696u = new DropShadowKeyframeAnimation(this, baseLayer, baseLayer.mo5472x());
        }
    }

    /* JADX INFO: renamed from: f */
    private int[] m3342f(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f2691p;
        if (valueCallbackKeyframeAnimation != null) {
            Integer[] numArr = (Integer[]) valueCallbackKeyframeAnimation.mo3607h();
            int i9 = 0;
            if (iArr.length == numArr.length) {
                while (i9 < iArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            } else {
                iArr = new int[numArr.length];
                while (i9 < numArr.length) {
                    iArr[i9] = numArr[i9].intValue();
                    i9++;
                }
            }
        }
        return iArr;
    }

    /* JADX INFO: renamed from: i */
    private int m3343i() {
        int iRound = Math.round(this.f2688m.m3605f() * this.f2693r);
        int iRound2 = Math.round(this.f2689n.m3605f() * this.f2693r);
        int iRound3 = Math.round(this.f2686k.m3605f() * this.f2693r);
        int i9 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i9 = i9 * 31 * iRound2;
        }
        return iRound3 != 0 ? i9 * 31 * iRound3 : i9;
    }

    /* JADX INFO: renamed from: j */
    private LinearGradient m3344j() {
        long jM3343i = m3343i();
        LinearGradient linearGradient = this.f2679d.get(jM3343i);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo3607h = this.f2688m.mo3607h();
        PointF pointFMo3607h2 = this.f2689n.mo3607h();
        GradientColor gradientColorMo3607h = this.f2686k.mo3607h();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo3607h.x, pointFMo3607h.y, pointFMo3607h2.x, pointFMo3607h2.y, m3342f(gradientColorMo3607h.m5136a()), gradientColorMo3607h.m5137b(), Shader.TileMode.CLAMP);
        this.f2679d.put(jM3343i, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: k */
    private RadialGradient m3345k() {
        long jM3343i = m3343i();
        RadialGradient radialGradient = this.f2680e.get(jM3343i);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo3607h = this.f2688m.mo3607h();
        PointF pointFMo3607h2 = this.f2689n.mo3607h();
        GradientColor gradientColorMo3607h = this.f2686k.mo3607h();
        int[] iArrM3342f = m3342f(gradientColorMo3607h.m5136a());
        float[] fArrM5137b = gradientColorMo3607h.m5137b();
        float f9 = pointFMo3607h.x;
        float f10 = pointFMo3607h.y;
        float fHypot = (float) Math.hypot(pointFMo3607h2.x - f9, pointFMo3607h2.y - f10);
        if (fHypot <= 0.0f) {
            fHypot = 0.001f;
        }
        RadialGradient radialGradient2 = new RadialGradient(f9, f10, fHypot, iArrM3342f, fArrM5137b, Shader.TileMode.CLAMP);
        this.f2680e.put(jM3343i, radialGradient2);
        return radialGradient2;
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2692q.invalidateSelf();
    }

    @Override // p095K4.Content
    /* JADX INFO: renamed from: b */
    public void mo3325b(List<Content> list, List<Content> list2) {
        for (int i9 = 0; i9 < list2.size(); i9++) {
            Content content = list2.get(i9);
            if (content instanceof PathContent) {
                this.f2684i.add((PathContent) content);
            }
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
        this.f2681f.reset();
        for (int i9 = 0; i9 < this.f2684i.size(); i9++) {
            this.f2681f.addPath(this.f2684i.get(i9).getPath(), matrix);
        }
        this.f2681f.computeBounds(rectF, false);
        rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation2;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation3;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation4;
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation5;
        if (t9 == LottieProperty.f11330d) {
            this.f2687l.m3613n(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11322K) {
            BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2690o;
            if (baseKeyframeAnimation != null) {
                this.f2678c.m5450G(baseKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f2690o = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2690o = valueCallbackKeyframeAnimation;
            valueCallbackKeyframeAnimation.m3600a(this);
            this.f2678c.m5458i(this.f2690o);
            return;
        }
        if (t9 == LottieProperty.f11323L) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = this.f2691p;
            if (valueCallbackKeyframeAnimation2 != null) {
                this.f2678c.m5450G(valueCallbackKeyframeAnimation2);
            }
            if (lottieValueCallback == null) {
                this.f2691p = null;
                return;
            }
            this.f2679d.clear();
            this.f2680e.clear();
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation3 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2691p = valueCallbackKeyframeAnimation3;
            valueCallbackKeyframeAnimation3.m3600a(this);
            this.f2678c.m5458i(this.f2691p);
            return;
        }
        if (t9 == LottieProperty.f11336j) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f2694s;
            if (baseKeyframeAnimation2 != null) {
                baseKeyframeAnimation2.m3613n(lottieValueCallback);
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation4 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2694s = valueCallbackKeyframeAnimation4;
            valueCallbackKeyframeAnimation4.m3600a(this);
            this.f2678c.m5458i(this.f2694s);
            return;
        }
        if (t9 == LottieProperty.f11331e && (dropShadowKeyframeAnimation5 = this.f2696u) != null) {
            dropShadowKeyframeAnimation5.m3624c(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11318G && (dropShadowKeyframeAnimation4 = this.f2696u) != null) {
            dropShadowKeyframeAnimation4.m3627f(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11319H && (dropShadowKeyframeAnimation3 = this.f2696u) != null) {
            dropShadowKeyframeAnimation3.m3625d(lottieValueCallback);
            return;
        }
        if (t9 == LottieProperty.f11320I && (dropShadowKeyframeAnimation2 = this.f2696u) != null) {
            dropShadowKeyframeAnimation2.m3626e(lottieValueCallback);
        } else {
            if (t9 != LottieProperty.f11321J || (dropShadowKeyframeAnimation = this.f2696u) == null) {
                return;
            }
            dropShadowKeyframeAnimation.m3628g(lottieValueCallback);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2676a;
    }

    @Override // p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2677b) {
            return;
        }
        L2.m12636a("GradientFillContent#draw");
        this.f2681f.reset();
        for (int i10 = 0; i10 < this.f2684i.size(); i10++) {
            this.f2681f.addPath(this.f2684i.get(i10).getPath(), matrix);
        }
        this.f2681f.computeBounds(this.f2683h, false);
        Shader shaderM3344j = this.f2685j == GradientType.LINEAR ? m3344j() : m3345k();
        shaderM3344j.setLocalMatrix(matrix);
        this.f2682g.setShader(shaderM3344j);
        BaseKeyframeAnimation<ColorFilter, ColorFilter> baseKeyframeAnimation = this.f2690o;
        if (baseKeyframeAnimation != null) {
            this.f2682g.setColorFilter(baseKeyframeAnimation.mo3607h());
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f2694s;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2.mo3607h().floatValue();
            if (fFloatValue == 0.0f) {
                this.f2682g.setMaskFilter(null);
            } else if (fFloatValue != this.f2695t) {
                this.f2682g.setMaskFilter(new BlurMaskFilter(fFloatValue, BlurMaskFilter.Blur.NORMAL));
            }
            this.f2695t = fFloatValue;
        }
        DropShadowKeyframeAnimation dropShadowKeyframeAnimation = this.f2696u;
        if (dropShadowKeyframeAnimation != null) {
            dropShadowKeyframeAnimation.m3623b(this.f2682g);
        }
        this.f2682g.setAlpha(MiscUtils.m6561c((int) ((((i9 / 255.0f) * this.f2687l.mo3607h().intValue()) / 100.0f) * 255.0f), 0, 255));
        canvas.drawPath(this.f2681f, this.f2682g);
        L2.m12637b("GradientFillContent#draw");
    }
}
