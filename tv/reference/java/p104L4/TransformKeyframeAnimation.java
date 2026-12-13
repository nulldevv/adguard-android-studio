package p104L4;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieProperty;
import java.util.Collections;
import p131O4.AnimatableTransform;
import p149Q4.BaseLayer;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;
import p194V4.ScaleXY;

/* JADX INFO: renamed from: L4.p, reason: use source file name */
/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class TransformKeyframeAnimation {

    /* JADX INFO: renamed from: a */
    public final Matrix f2994a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Matrix f2995b;

    /* JADX INFO: renamed from: c */
    public final Matrix f2996c;

    /* JADX INFO: renamed from: d */
    public final Matrix f2997d;

    /* JADX INFO: renamed from: e */
    public final float[] f2998e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public BaseKeyframeAnimation<PointF, PointF> f2999f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public BaseKeyframeAnimation<?, PointF> f3000g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public BaseKeyframeAnimation<ScaleXY, ScaleXY> f3001h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f3002i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f3003j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public FloatKeyframeAnimation f3004k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public FloatKeyframeAnimation f3005l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public BaseKeyframeAnimation<?, Float> f3006m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public BaseKeyframeAnimation<?, Float> f3007n;

    public TransformKeyframeAnimation(AnimatableTransform animatableTransform) {
        this.f2999f = animatableTransform.m4737c() == null ? null : animatableTransform.m4737c().mo4731m();
        this.f3000g = animatableTransform.m4740f() == null ? null : animatableTransform.m4740f().mo4731m();
        this.f3001h = animatableTransform.m4742h() == null ? null : animatableTransform.m4742h().mo4731m();
        this.f3002i = animatableTransform.m4741g() == null ? null : animatableTransform.m4741g().mo4731m();
        FloatKeyframeAnimation floatKeyframeAnimation = animatableTransform.m4743i() == null ? null : (FloatKeyframeAnimation) animatableTransform.m4743i().mo4731m();
        this.f3004k = floatKeyframeAnimation;
        if (floatKeyframeAnimation != null) {
            this.f2995b = new Matrix();
            this.f2996c = new Matrix();
            this.f2997d = new Matrix();
            this.f2998e = new float[9];
        } else {
            this.f2995b = null;
            this.f2996c = null;
            this.f2997d = null;
            this.f2998e = null;
        }
        this.f3005l = animatableTransform.m4744j() == null ? null : (FloatKeyframeAnimation) animatableTransform.m4744j().mo4731m();
        if (animatableTransform.m4739e() != null) {
            this.f3003j = animatableTransform.m4739e().mo4731m();
        }
        if (animatableTransform.m4745k() != null) {
            this.f3006m = animatableTransform.m4745k().mo4731m();
        } else {
            this.f3006m = null;
        }
        if (animatableTransform.m4738d() != null) {
            this.f3007n = animatableTransform.m4738d().mo4731m();
        } else {
            this.f3007n = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m3656a(BaseLayer baseLayer) {
        baseLayer.m5458i(this.f3003j);
        baseLayer.m5458i(this.f3006m);
        baseLayer.m5458i(this.f3007n);
        baseLayer.m5458i(this.f2999f);
        baseLayer.m5458i(this.f3000g);
        baseLayer.m5458i(this.f3001h);
        baseLayer.m5458i(this.f3002i);
        baseLayer.m5458i(this.f3004k);
        baseLayer.m5458i(this.f3005l);
    }

    /* JADX INFO: renamed from: b */
    public void m3657b(BaseKeyframeAnimation.b bVar) {
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f3003j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.m3600a(bVar);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f3006m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.m3600a(bVar);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.f3007n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.m3600a(bVar);
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f2999f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.m3600a(bVar);
        }
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation5 = this.f3000g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.m3600a(bVar);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation6 = this.f3001h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.m3600a(bVar);
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation7 = this.f3002i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.m3600a(bVar);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f3004k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.m3600a(bVar);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.f3005l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.m3600a(bVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public <T> boolean m3658c(T t9, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t9 == LottieProperty.f11332f) {
            BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation = this.f2999f;
            if (baseKeyframeAnimation == null) {
                this.f2999f = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11333g) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation2 = this.f3000g;
            if (baseKeyframeAnimation2 == null) {
                this.f3000g = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation2.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11334h) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation3 = this.f3000g;
            if (baseKeyframeAnimation3 instanceof SplitDimensionPathKeyframeAnimation) {
                ((SplitDimensionPathKeyframeAnimation) baseKeyframeAnimation3).m3651r(lottieValueCallback);
                return true;
            }
        }
        if (t9 == LottieProperty.f11335i) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation4 = this.f3000g;
            if (baseKeyframeAnimation4 instanceof SplitDimensionPathKeyframeAnimation) {
                ((SplitDimensionPathKeyframeAnimation) baseKeyframeAnimation4).m3652s(lottieValueCallback);
                return true;
            }
        }
        if (t9 == LottieProperty.f11341o) {
            BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation5 = this.f3001h;
            if (baseKeyframeAnimation5 == null) {
                this.f3001h = new ValueCallbackKeyframeAnimation(lottieValueCallback, new ScaleXY());
                return true;
            }
            baseKeyframeAnimation5.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11342p) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation6 = this.f3002i;
            if (baseKeyframeAnimation6 == null) {
                this.f3002i = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(0.0f));
                return true;
            }
            baseKeyframeAnimation6.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11329c) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation7 = this.f3003j;
            if (baseKeyframeAnimation7 == null) {
                this.f3003j = new ValueCallbackKeyframeAnimation(lottieValueCallback, 100);
                return true;
            }
            baseKeyframeAnimation7.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11314C) {
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation8 = this.f3006m;
            if (baseKeyframeAnimation8 == null) {
                this.f3006m = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(100.0f));
                return true;
            }
            baseKeyframeAnimation8.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11315D) {
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation9 = this.f3007n;
            if (baseKeyframeAnimation9 == null) {
                this.f3007n = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(100.0f));
                return true;
            }
            baseKeyframeAnimation9.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 == LottieProperty.f11343q) {
            if (this.f3004k == null) {
                this.f3004k = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
            }
            this.f3004k.m3613n(lottieValueCallback);
            return true;
        }
        if (t9 != LottieProperty.f11344r) {
            return false;
        }
        if (this.f3005l == null) {
            this.f3005l = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
        }
        this.f3005l.m3613n(lottieValueCallback);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m3659d() {
        for (int i9 = 0; i9 < 9; i9++) {
            this.f2998e[i9] = 0.0f;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public BaseKeyframeAnimation<?, Float> m3660e() {
        return this.f3007n;
    }

    /* JADX INFO: renamed from: f */
    public Matrix m3661f() {
        PointF pointFMo3607h;
        this.f2994a.reset();
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation = this.f3000g;
        if (baseKeyframeAnimation != null && (pointFMo3607h = baseKeyframeAnimation.mo3607h()) != null) {
            float f9 = pointFMo3607h.x;
            if (f9 != 0.0f || pointFMo3607h.y != 0.0f) {
                this.f2994a.preTranslate(f9, pointFMo3607h.y);
            }
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f3002i;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2 instanceof ValueCallbackKeyframeAnimation ? baseKeyframeAnimation2.mo3607h().floatValue() : ((FloatKeyframeAnimation) baseKeyframeAnimation2).m3631p();
            if (fFloatValue != 0.0f) {
                this.f2994a.preRotate(fFloatValue);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f3004k;
        if (floatKeyframeAnimation != null) {
            FloatKeyframeAnimation floatKeyframeAnimation2 = this.f3005l;
            float fCos = floatKeyframeAnimation2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-floatKeyframeAnimation2.m3631p()) + 90.0f));
            FloatKeyframeAnimation floatKeyframeAnimation3 = this.f3005l;
            float fSin = floatKeyframeAnimation3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-floatKeyframeAnimation3.m3631p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(floatKeyframeAnimation.m3631p()));
            m3659d();
            float[] fArr = this.f2998e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f10 = -fSin;
            fArr[3] = f10;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f2995b.setValues(fArr);
            m3659d();
            float[] fArr2 = this.f2998e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f2996c.setValues(fArr2);
            m3659d();
            float[] fArr3 = this.f2998e;
            fArr3[0] = fCos;
            fArr3[1] = f10;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f2997d.setValues(fArr3);
            this.f2996c.preConcat(this.f2995b);
            this.f2997d.preConcat(this.f2996c);
            this.f2994a.preConcat(this.f2997d);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation3 = this.f3001h;
        if (baseKeyframeAnimation3 != null) {
            ScaleXY scaleXYMo3607h = baseKeyframeAnimation3.mo3607h();
            if (scaleXYMo3607h.m6970b() != 1.0f || scaleXYMo3607h.m6971c() != 1.0f) {
                this.f2994a.preScale(scaleXYMo3607h.m6970b(), scaleXYMo3607h.m6971c());
            }
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f2999f;
        if (baseKeyframeAnimation4 != null) {
            PointF pointFMo3607h2 = baseKeyframeAnimation4.mo3607h();
            float f11 = pointFMo3607h2.x;
            if (f11 != 0.0f || pointFMo3607h2.y != 0.0f) {
                this.f2994a.preTranslate(-f11, -pointFMo3607h2.y);
            }
        }
        return this.f2994a;
    }

    /* JADX INFO: renamed from: g */
    public Matrix m3662g(float f9) {
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation = this.f3000g;
        PointF pointFMo3607h = baseKeyframeAnimation == null ? null : baseKeyframeAnimation.mo3607h();
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation2 = this.f3001h;
        ScaleXY scaleXYMo3607h = baseKeyframeAnimation2 == null ? null : baseKeyframeAnimation2.mo3607h();
        this.f2994a.reset();
        if (pointFMo3607h != null) {
            this.f2994a.preTranslate(pointFMo3607h.x * f9, pointFMo3607h.y * f9);
        }
        if (scaleXYMo3607h != null) {
            double d9 = f9;
            this.f2994a.preScale((float) Math.pow(scaleXYMo3607h.m6970b(), d9), (float) Math.pow(scaleXYMo3607h.m6971c(), d9));
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.f3002i;
        if (baseKeyframeAnimation3 != null) {
            float fFloatValue = baseKeyframeAnimation3.mo3607h().floatValue();
            BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f2999f;
            PointF pointFMo3607h2 = baseKeyframeAnimation4 != null ? baseKeyframeAnimation4.mo3607h() : null;
            this.f2994a.preRotate(fFloatValue * f9, pointFMo3607h2 == null ? 0.0f : pointFMo3607h2.x, pointFMo3607h2 != null ? pointFMo3607h2.y : 0.0f);
        }
        return this.f2994a;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public BaseKeyframeAnimation<?, Integer> m3663h() {
        return this.f3003j;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public BaseKeyframeAnimation<?, Float> m3664i() {
        return this.f3006m;
    }

    /* JADX INFO: renamed from: j */
    public void m3665j(float f9) {
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f3003j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.mo3612m(f9);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f3006m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.mo3612m(f9);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.f3007n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.mo3612m(f9);
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f2999f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.mo3612m(f9);
        }
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation5 = this.f3000g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.mo3612m(f9);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation6 = this.f3001h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.mo3612m(f9);
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation7 = this.f3002i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.mo3612m(f9);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f3004k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.mo3612m(f9);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.f3005l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.mo3612m(f9);
        }
    }
}
