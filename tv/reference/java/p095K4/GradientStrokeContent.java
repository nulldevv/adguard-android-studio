package p095K4;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import p104L4.BaseKeyframeAnimation;
import p104L4.ValueCallbackKeyframeAnimation;
import p140P4.GradientColor;
import p140P4.GradientStroke;
import p140P4.GradientType;
import p149Q4.BaseLayer;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: K4.i, reason: use source file name */
/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientStrokeContent extends BaseStrokeContent {

    /* JADX INFO: renamed from: A */
    public final BaseKeyframeAnimation<PointF, PointF> f2697A;

    /* JADX INFO: renamed from: B */
    @Nullable
    public ValueCallbackKeyframeAnimation f2698B;

    /* JADX INFO: renamed from: r */
    public final String f2699r;

    /* JADX INFO: renamed from: s */
    public final boolean f2700s;

    /* JADX INFO: renamed from: t */
    public final LongSparseArray<LinearGradient> f2701t;

    /* JADX INFO: renamed from: u */
    public final LongSparseArray<RadialGradient> f2702u;

    /* JADX INFO: renamed from: v */
    public final RectF f2703v;

    /* JADX INFO: renamed from: w */
    public final GradientType f2704w;

    /* JADX INFO: renamed from: x */
    public final int f2705x;

    /* JADX INFO: renamed from: y */
    public final BaseKeyframeAnimation<GradientColor, GradientColor> f2706y;

    /* JADX INFO: renamed from: z */
    public final BaseKeyframeAnimation<PointF, PointF> f2707z;

    public GradientStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        super(lottieDrawable, baseLayer, gradientStroke.m5148b().toPaintCap(), gradientStroke.m5153g().toPaintJoin(), gradientStroke.m5155i(), gradientStroke.m5157k(), gradientStroke.m5159m(), gradientStroke.m5154h(), gradientStroke.m5149c());
        this.f2701t = new LongSparseArray<>();
        this.f2702u = new LongSparseArray<>();
        this.f2703v = new RectF();
        this.f2699r = gradientStroke.m5156j();
        this.f2704w = gradientStroke.m5152f();
        this.f2700s = gradientStroke.m5160n();
        this.f2705x = (int) (lottieDrawable.m12508G().m12643d() / 32.0f);
        BaseKeyframeAnimation<GradientColor, GradientColor> baseKeyframeAnimationMo4731m = gradientStroke.m5151e().mo4731m();
        this.f2706y = baseKeyframeAnimationMo4731m;
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m2 = gradientStroke.m5158l().mo4731m();
        this.f2707z = baseKeyframeAnimationMo4731m2;
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo4731m3 = gradientStroke.m5150d().mo4731m();
        this.f2697A = baseKeyframeAnimationMo4731m3;
        baseKeyframeAnimationMo4731m3.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p095K4.BaseStrokeContent, p122N4.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo3329g(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo3329g(t9, lottieValueCallback);
        if (t9 == LottieProperty.f11323L) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f2698B;
            if (valueCallbackKeyframeAnimation != null) {
                this.f2629f.m5450G(valueCallbackKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f2698B = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f2698B = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m3600a(this);
            this.f2629f.m5458i(this.f2698B);
        }
    }

    @Override // p095K4.Content
    public String getName() {
        return this.f2699r;
    }

    @Override // p095K4.BaseStrokeContent, p095K4.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo3330h(Canvas canvas, Matrix matrix, int i9) {
        if (this.f2700s) {
            return;
        }
        mo3327e(this.f2703v, matrix, false);
        Shader shaderM3348l = this.f2704w == GradientType.LINEAR ? m3348l() : m3349m();
        shaderM3348l.setLocalMatrix(matrix);
        this.f2632i.setShader(shaderM3348l);
        super.mo3330h(canvas, matrix, i9);
    }

    /* JADX INFO: renamed from: j */
    public final int[] m3346j(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f2698B;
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

    /* JADX INFO: renamed from: k */
    public final int m3347k() {
        int iRound = Math.round(this.f2707z.m3605f() * this.f2705x);
        int iRound2 = Math.round(this.f2697A.m3605f() * this.f2705x);
        int iRound3 = Math.round(this.f2706y.m3605f() * this.f2705x);
        int i9 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i9 = i9 * 31 * iRound2;
        }
        return iRound3 != 0 ? i9 * 31 * iRound3 : i9;
    }

    /* JADX INFO: renamed from: l */
    public final LinearGradient m3348l() {
        long jM3347k = m3347k();
        LinearGradient linearGradient = this.f2701t.get(jM3347k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo3607h = this.f2707z.mo3607h();
        PointF pointFMo3607h2 = this.f2697A.mo3607h();
        GradientColor gradientColorMo3607h = this.f2706y.mo3607h();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo3607h.x, pointFMo3607h.y, pointFMo3607h2.x, pointFMo3607h2.y, m3346j(gradientColorMo3607h.m5136a()), gradientColorMo3607h.m5137b(), Shader.TileMode.CLAMP);
        this.f2701t.put(jM3347k, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: m */
    public final RadialGradient m3349m() {
        long jM3347k = m3347k();
        RadialGradient radialGradient = this.f2702u.get(jM3347k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo3607h = this.f2707z.mo3607h();
        PointF pointFMo3607h2 = this.f2697A.mo3607h();
        GradientColor gradientColorMo3607h = this.f2706y.mo3607h();
        int[] iArrM3346j = m3346j(gradientColorMo3607h.m5136a());
        float[] fArrM5137b = gradientColorMo3607h.m5137b();
        float f9 = pointFMo3607h.x;
        float f10 = pointFMo3607h.y;
        RadialGradient radialGradient2 = new RadialGradient(f9, f10, (float) Math.hypot(pointFMo3607h2.x - f9, pointFMo3607h2.y - f10), iArrM3346j, fArrM5137b, Shader.TileMode.CLAMP);
        this.f2702u.put(jM3347k, radialGradient2);
        return radialGradient2;
    }
}
