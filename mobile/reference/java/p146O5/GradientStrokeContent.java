package p146O5;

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
import p156P5.BaseKeyframeAnimation;
import p156P5.ValueCallbackKeyframeAnimation;
import p196T5.GradientColor;
import p196T5.GradientStroke;
import p196T5.GradientType;
import p206U5.BaseLayer;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: O5.i, reason: use source file name */
/* JADX INFO: compiled from: GradientStrokeContent.java */
/* JADX INFO: loaded from: classes2.dex */
public class GradientStrokeContent extends BaseStrokeContent {

    /* JADX INFO: renamed from: A */
    public final BaseKeyframeAnimation<PointF, PointF> f7871A;

    /* JADX INFO: renamed from: B */
    @Nullable
    public ValueCallbackKeyframeAnimation f7872B;

    /* JADX INFO: renamed from: r */
    public final String f7873r;

    /* JADX INFO: renamed from: s */
    public final boolean f7874s;

    /* JADX INFO: renamed from: t */
    public final LongSparseArray<LinearGradient> f7875t;

    /* JADX INFO: renamed from: u */
    public final LongSparseArray<RadialGradient> f7876u;

    /* JADX INFO: renamed from: v */
    public final RectF f7877v;

    /* JADX INFO: renamed from: w */
    public final GradientType f7878w;

    /* JADX INFO: renamed from: x */
    public final int f7879x;

    /* JADX INFO: renamed from: y */
    public final BaseKeyframeAnimation<GradientColor, GradientColor> f7880y;

    /* JADX INFO: renamed from: z */
    public final BaseKeyframeAnimation<PointF, PointF> f7881z;

    public GradientStrokeContent(LottieDrawable lottieDrawable, BaseLayer baseLayer, GradientStroke gradientStroke) {
        super(lottieDrawable, baseLayer, gradientStroke.m11551b().toPaintCap(), gradientStroke.m11556g().toPaintJoin(), gradientStroke.m11558i(), gradientStroke.m11560k(), gradientStroke.m11562m(), gradientStroke.m11557h(), gradientStroke.m11552c());
        this.f7875t = new LongSparseArray<>();
        this.f7876u = new LongSparseArray<>();
        this.f7877v = new RectF();
        this.f7873r = gradientStroke.m11559j();
        this.f7878w = gradientStroke.m11555f();
        this.f7874s = gradientStroke.m11563n();
        this.f7879x = (int) (lottieDrawable.m24484G().m24621d() / 32.0f);
        BaseKeyframeAnimation<GradientColor, GradientColor> baseKeyframeAnimationMo10827m = gradientStroke.m11554e().mo10827m();
        this.f7880y = baseKeyframeAnimationMo10827m;
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m2 = gradientStroke.m11561l().mo10827m();
        this.f7881z = baseKeyframeAnimationMo10827m2;
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimationMo10827m3 = gradientStroke.m11553d().mo10827m();
        this.f7871A = baseKeyframeAnimationMo10827m3;
        baseKeyframeAnimationMo10827m3.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p146O5.BaseStrokeContent, p176R5.KeyPathElement
    /* JADX INFO: renamed from: g */
    public <T> void mo9242g(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        super.mo9242g(t10, lottieValueCallback);
        if (t10 == LottieProperty.f25710L) {
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f7872B;
            if (valueCallbackKeyframeAnimation != null) {
                this.f7803f.m11798G(valueCallbackKeyframeAnimation);
            }
            if (lottieValueCallback == null) {
                this.f7872B = null;
                return;
            }
            ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation2 = new ValueCallbackKeyframeAnimation(lottieValueCallback);
            this.f7872B = valueCallbackKeyframeAnimation2;
            valueCallbackKeyframeAnimation2.m9613a(this);
            this.f7803f.m11806i(this.f7872B);
        }
    }

    @Override // p146O5.Content
    public String getName() {
        return this.f7873r;
    }

    @Override // p146O5.BaseStrokeContent, p146O5.DrawingContent
    /* JADX INFO: renamed from: h */
    public void mo9243h(Canvas canvas, Matrix matrix, int i10) {
        if (this.f7874s) {
            return;
        }
        mo9240e(this.f7877v, matrix, false);
        Shader shaderM9261l = this.f7878w == GradientType.LINEAR ? m9261l() : m9262m();
        shaderM9261l.setLocalMatrix(matrix);
        this.f7806i.setShader(shaderM9261l);
        super.mo9243h(canvas, matrix, i10);
    }

    /* JADX INFO: renamed from: j */
    public final int[] m9259j(int[] iArr) {
        ValueCallbackKeyframeAnimation valueCallbackKeyframeAnimation = this.f7872B;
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

    /* JADX INFO: renamed from: k */
    public final int m9260k() {
        int iRound = Math.round(this.f7881z.m9618f() * this.f7879x);
        int iRound2 = Math.round(this.f7871A.m9618f() * this.f7879x);
        int iRound3 = Math.round(this.f7880y.m9618f() * this.f7879x);
        int i10 = iRound != 0 ? 527 * iRound : 17;
        if (iRound2 != 0) {
            i10 = i10 * 31 * iRound2;
        }
        return iRound3 != 0 ? i10 * 31 * iRound3 : i10;
    }

    /* JADX INFO: renamed from: l */
    public final LinearGradient m9261l() {
        long jM9260k = m9260k();
        LinearGradient linearGradient = this.f7875t.get(jM9260k);
        if (linearGradient != null) {
            return linearGradient;
        }
        PointF pointFMo9620h = this.f7881z.mo9620h();
        PointF pointFMo9620h2 = this.f7871A.mo9620h();
        GradientColor gradientColorMo9620h = this.f7880y.mo9620h();
        LinearGradient linearGradient2 = new LinearGradient(pointFMo9620h.x, pointFMo9620h.y, pointFMo9620h2.x, pointFMo9620h2.y, m9259j(gradientColorMo9620h.m11539a()), gradientColorMo9620h.m11540b(), Shader.TileMode.CLAMP);
        this.f7875t.put(jM9260k, linearGradient2);
        return linearGradient2;
    }

    /* JADX INFO: renamed from: m */
    public final RadialGradient m9262m() {
        long jM9260k = m9260k();
        RadialGradient radialGradient = this.f7876u.get(jM9260k);
        if (radialGradient != null) {
            return radialGradient;
        }
        PointF pointFMo9620h = this.f7881z.mo9620h();
        PointF pointFMo9620h2 = this.f7871A.mo9620h();
        GradientColor gradientColorMo9620h = this.f7880y.mo9620h();
        int[] iArrM9259j = m9259j(gradientColorMo9620h.m11539a());
        float[] fArrM11540b = gradientColorMo9620h.m11540b();
        float f10 = pointFMo9620h.x;
        float f11 = pointFMo9620h.y;
        RadialGradient radialGradient2 = new RadialGradient(f10, f11, (float) Math.hypot(pointFMo9620h2.x - f10, pointFMo9620h2.y - f11), iArrM9259j, fArrM11540b, Shader.TileMode.CLAMP);
        this.f7876u.put(jM9260k, radialGradient2);
        return radialGradient2;
    }
}
