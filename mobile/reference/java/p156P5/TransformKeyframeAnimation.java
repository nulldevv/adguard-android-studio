package p156P5;

import android.graphics.Matrix;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieProperty;
import java.util.Collections;
import p186S5.AnimatableTransform;
import p206U5.BaseLayer;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;
import p256Z5.ScaleXY;

/* JADX INFO: renamed from: P5.p, reason: use source file name */
/* JADX INFO: compiled from: TransformKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class TransformKeyframeAnimation {

    /* JADX INFO: renamed from: a */
    public final Matrix f8379a = new Matrix();

    /* JADX INFO: renamed from: b */
    public final Matrix f8380b;

    /* JADX INFO: renamed from: c */
    public final Matrix f8381c;

    /* JADX INFO: renamed from: d */
    public final Matrix f8382d;

    /* JADX INFO: renamed from: e */
    public final float[] f8383e;

    /* JADX INFO: renamed from: f */
    @Nullable
    public BaseKeyframeAnimation<PointF, PointF> f8384f;

    /* JADX INFO: renamed from: g */
    @Nullable
    public BaseKeyframeAnimation<?, PointF> f8385g;

    /* JADX INFO: renamed from: h */
    @Nullable
    public BaseKeyframeAnimation<ScaleXY, ScaleXY> f8386h;

    /* JADX INFO: renamed from: i */
    @Nullable
    public BaseKeyframeAnimation<Float, Float> f8387i;

    /* JADX INFO: renamed from: j */
    @Nullable
    public BaseKeyframeAnimation<Integer, Integer> f8388j;

    /* JADX INFO: renamed from: k */
    @Nullable
    public FloatKeyframeAnimation f8389k;

    /* JADX INFO: renamed from: l */
    @Nullable
    public FloatKeyframeAnimation f8390l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public BaseKeyframeAnimation<?, Float> f8391m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public BaseKeyframeAnimation<?, Float> f8392n;

    public TransformKeyframeAnimation(AnimatableTransform animatableTransform) {
        this.f8384f = animatableTransform.m10833c() == null ? null : animatableTransform.m10833c().mo10827m();
        this.f8385g = animatableTransform.m10836f() == null ? null : animatableTransform.m10836f().mo10827m();
        this.f8386h = animatableTransform.m10838h() == null ? null : animatableTransform.m10838h().mo10827m();
        this.f8387i = animatableTransform.m10837g() == null ? null : animatableTransform.m10837g().mo10827m();
        FloatKeyframeAnimation floatKeyframeAnimation = animatableTransform.m10839i() == null ? null : (FloatKeyframeAnimation) animatableTransform.m10839i().mo10827m();
        this.f8389k = floatKeyframeAnimation;
        if (floatKeyframeAnimation != null) {
            this.f8380b = new Matrix();
            this.f8381c = new Matrix();
            this.f8382d = new Matrix();
            this.f8383e = new float[9];
        } else {
            this.f8380b = null;
            this.f8381c = null;
            this.f8382d = null;
            this.f8383e = null;
        }
        this.f8390l = animatableTransform.m10840j() == null ? null : (FloatKeyframeAnimation) animatableTransform.m10840j().mo10827m();
        if (animatableTransform.m10835e() != null) {
            this.f8388j = animatableTransform.m10835e().mo10827m();
        }
        if (animatableTransform.m10841k() != null) {
            this.f8391m = animatableTransform.m10841k().mo10827m();
        } else {
            this.f8391m = null;
        }
        if (animatableTransform.m10834d() != null) {
            this.f8392n = animatableTransform.m10834d().mo10827m();
        } else {
            this.f8392n = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m9669a(BaseLayer baseLayer) {
        baseLayer.m11806i(this.f8388j);
        baseLayer.m11806i(this.f8391m);
        baseLayer.m11806i(this.f8392n);
        baseLayer.m11806i(this.f8384f);
        baseLayer.m11806i(this.f8385g);
        baseLayer.m11806i(this.f8386h);
        baseLayer.m11806i(this.f8387i);
        baseLayer.m11806i(this.f8389k);
        baseLayer.m11806i(this.f8390l);
    }

    /* JADX INFO: renamed from: b */
    public void m9670b(BaseKeyframeAnimation.b bVar) {
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f8388j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.m9613a(bVar);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f8391m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.m9613a(bVar);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.f8392n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.m9613a(bVar);
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f8384f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.m9613a(bVar);
        }
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation5 = this.f8385g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.m9613a(bVar);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation6 = this.f8386h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.m9613a(bVar);
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation7 = this.f8387i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.m9613a(bVar);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f8389k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.m9613a(bVar);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.f8390l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.m9613a(bVar);
        }
    }

    /* JADX INFO: renamed from: c */
    public <T> boolean m9671c(T t10, @Nullable LottieValueCallback<T> lottieValueCallback) {
        if (t10 == LottieProperty.f25719f) {
            BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation = this.f8384f;
            if (baseKeyframeAnimation == null) {
                this.f8384f = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25720g) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation2 = this.f8385g;
            if (baseKeyframeAnimation2 == null) {
                this.f8385g = new ValueCallbackKeyframeAnimation(lottieValueCallback, new PointF());
                return true;
            }
            baseKeyframeAnimation2.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25721h) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation3 = this.f8385g;
            if (baseKeyframeAnimation3 instanceof SplitDimensionPathKeyframeAnimation) {
                ((SplitDimensionPathKeyframeAnimation) baseKeyframeAnimation3).m9664r(lottieValueCallback);
                return true;
            }
        }
        if (t10 == LottieProperty.f25722i) {
            BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation4 = this.f8385g;
            if (baseKeyframeAnimation4 instanceof SplitDimensionPathKeyframeAnimation) {
                ((SplitDimensionPathKeyframeAnimation) baseKeyframeAnimation4).m9665s(lottieValueCallback);
                return true;
            }
        }
        if (t10 == LottieProperty.f25728o) {
            BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation5 = this.f8386h;
            if (baseKeyframeAnimation5 == null) {
                this.f8386h = new ValueCallbackKeyframeAnimation(lottieValueCallback, new ScaleXY());
                return true;
            }
            baseKeyframeAnimation5.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25729p) {
            BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation6 = this.f8387i;
            if (baseKeyframeAnimation6 == null) {
                this.f8387i = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(0.0f));
                return true;
            }
            baseKeyframeAnimation6.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25716c) {
            BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation7 = this.f8388j;
            if (baseKeyframeAnimation7 == null) {
                this.f8388j = new ValueCallbackKeyframeAnimation(lottieValueCallback, 100);
                return true;
            }
            baseKeyframeAnimation7.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25701C) {
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation8 = this.f8391m;
            if (baseKeyframeAnimation8 == null) {
                this.f8391m = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(100.0f));
                return true;
            }
            baseKeyframeAnimation8.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25702D) {
            BaseKeyframeAnimation<?, Float> baseKeyframeAnimation9 = this.f8392n;
            if (baseKeyframeAnimation9 == null) {
                this.f8392n = new ValueCallbackKeyframeAnimation(lottieValueCallback, Float.valueOf(100.0f));
                return true;
            }
            baseKeyframeAnimation9.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 == LottieProperty.f25730q) {
            if (this.f8389k == null) {
                this.f8389k = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
            }
            this.f8389k.m9626n(lottieValueCallback);
            return true;
        }
        if (t10 != LottieProperty.f25731r) {
            return false;
        }
        if (this.f8390l == null) {
            this.f8390l = new FloatKeyframeAnimation(Collections.singletonList(new Keyframe(Float.valueOf(0.0f))));
        }
        this.f8390l.m9626n(lottieValueCallback);
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final void m9672d() {
        for (int i10 = 0; i10 < 9; i10++) {
            this.f8383e[i10] = 0.0f;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public BaseKeyframeAnimation<?, Float> m9673e() {
        return this.f8392n;
    }

    /* JADX INFO: renamed from: f */
    public Matrix m9674f() {
        PointF pointFMo9620h;
        this.f8379a.reset();
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation = this.f8385g;
        if (baseKeyframeAnimation != null && (pointFMo9620h = baseKeyframeAnimation.mo9620h()) != null) {
            float f10 = pointFMo9620h.x;
            if (f10 != 0.0f || pointFMo9620h.y != 0.0f) {
                this.f8379a.preTranslate(f10, pointFMo9620h.y);
            }
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2 = this.f8387i;
        if (baseKeyframeAnimation2 != null) {
            float fFloatValue = baseKeyframeAnimation2 instanceof ValueCallbackKeyframeAnimation ? baseKeyframeAnimation2.mo9620h().floatValue() : ((FloatKeyframeAnimation) baseKeyframeAnimation2).m9644p();
            if (fFloatValue != 0.0f) {
                this.f8379a.preRotate(fFloatValue);
            }
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f8389k;
        if (floatKeyframeAnimation != null) {
            FloatKeyframeAnimation floatKeyframeAnimation2 = this.f8390l;
            float fCos = floatKeyframeAnimation2 == null ? 0.0f : (float) Math.cos(Math.toRadians((-floatKeyframeAnimation2.m9644p()) + 90.0f));
            FloatKeyframeAnimation floatKeyframeAnimation3 = this.f8390l;
            float fSin = floatKeyframeAnimation3 == null ? 1.0f : (float) Math.sin(Math.toRadians((-floatKeyframeAnimation3.m9644p()) + 90.0f));
            float fTan = (float) Math.tan(Math.toRadians(floatKeyframeAnimation.m9644p()));
            m9672d();
            float[] fArr = this.f8383e;
            fArr[0] = fCos;
            fArr[1] = fSin;
            float f11 = -fSin;
            fArr[3] = f11;
            fArr[4] = fCos;
            fArr[8] = 1.0f;
            this.f8380b.setValues(fArr);
            m9672d();
            float[] fArr2 = this.f8383e;
            fArr2[0] = 1.0f;
            fArr2[3] = fTan;
            fArr2[4] = 1.0f;
            fArr2[8] = 1.0f;
            this.f8381c.setValues(fArr2);
            m9672d();
            float[] fArr3 = this.f8383e;
            fArr3[0] = fCos;
            fArr3[1] = f11;
            fArr3[3] = fSin;
            fArr3[4] = fCos;
            fArr3[8] = 1.0f;
            this.f8382d.setValues(fArr3);
            this.f8381c.preConcat(this.f8380b);
            this.f8382d.preConcat(this.f8381c);
            this.f8379a.preConcat(this.f8382d);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation3 = this.f8386h;
        if (baseKeyframeAnimation3 != null) {
            ScaleXY scaleXYMo9620h = baseKeyframeAnimation3.mo9620h();
            if (scaleXYMo9620h.m14082b() != 1.0f || scaleXYMo9620h.m14083c() != 1.0f) {
                this.f8379a.preScale(scaleXYMo9620h.m14082b(), scaleXYMo9620h.m14083c());
            }
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f8384f;
        if (baseKeyframeAnimation4 != null) {
            PointF pointFMo9620h2 = baseKeyframeAnimation4.mo9620h();
            float f12 = pointFMo9620h2.x;
            if (f12 != 0.0f || pointFMo9620h2.y != 0.0f) {
                this.f8379a.preTranslate(-f12, -pointFMo9620h2.y);
            }
        }
        return this.f8379a;
    }

    /* JADX INFO: renamed from: g */
    public Matrix m9675g(float f10) {
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation = this.f8385g;
        PointF pointFMo9620h = baseKeyframeAnimation == null ? null : baseKeyframeAnimation.mo9620h();
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation2 = this.f8386h;
        ScaleXY scaleXYMo9620h = baseKeyframeAnimation2 == null ? null : baseKeyframeAnimation2.mo9620h();
        this.f8379a.reset();
        if (pointFMo9620h != null) {
            this.f8379a.preTranslate(pointFMo9620h.x * f10, pointFMo9620h.y * f10);
        }
        if (scaleXYMo9620h != null) {
            double d10 = f10;
            this.f8379a.preScale((float) Math.pow(scaleXYMo9620h.m14082b(), d10), (float) Math.pow(scaleXYMo9620h.m14083c(), d10));
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation3 = this.f8387i;
        if (baseKeyframeAnimation3 != null) {
            float fFloatValue = baseKeyframeAnimation3.mo9620h().floatValue();
            BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f8384f;
            PointF pointFMo9620h2 = baseKeyframeAnimation4 != null ? baseKeyframeAnimation4.mo9620h() : null;
            this.f8379a.preRotate(fFloatValue * f10, pointFMo9620h2 == null ? 0.0f : pointFMo9620h2.x, pointFMo9620h2 != null ? pointFMo9620h2.y : 0.0f);
        }
        return this.f8379a;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    public BaseKeyframeAnimation<?, Integer> m9676h() {
        return this.f8388j;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    public BaseKeyframeAnimation<?, Float> m9677i() {
        return this.f8391m;
    }

    /* JADX INFO: renamed from: j */
    public void m9678j(float f10) {
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimation = this.f8388j;
        if (baseKeyframeAnimation != null) {
            baseKeyframeAnimation.mo9625m(f10);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation2 = this.f8391m;
        if (baseKeyframeAnimation2 != null) {
            baseKeyframeAnimation2.mo9625m(f10);
        }
        BaseKeyframeAnimation<?, Float> baseKeyframeAnimation3 = this.f8392n;
        if (baseKeyframeAnimation3 != null) {
            baseKeyframeAnimation3.mo9625m(f10);
        }
        BaseKeyframeAnimation<PointF, PointF> baseKeyframeAnimation4 = this.f8384f;
        if (baseKeyframeAnimation4 != null) {
            baseKeyframeAnimation4.mo9625m(f10);
        }
        BaseKeyframeAnimation<?, PointF> baseKeyframeAnimation5 = this.f8385g;
        if (baseKeyframeAnimation5 != null) {
            baseKeyframeAnimation5.mo9625m(f10);
        }
        BaseKeyframeAnimation<ScaleXY, ScaleXY> baseKeyframeAnimation6 = this.f8386h;
        if (baseKeyframeAnimation6 != null) {
            baseKeyframeAnimation6.mo9625m(f10);
        }
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation7 = this.f8387i;
        if (baseKeyframeAnimation7 != null) {
            baseKeyframeAnimation7.mo9625m(f10);
        }
        FloatKeyframeAnimation floatKeyframeAnimation = this.f8389k;
        if (floatKeyframeAnimation != null) {
            floatKeyframeAnimation.mo9625m(f10);
        }
        FloatKeyframeAnimation floatKeyframeAnimation2 = this.f8390l;
        if (floatKeyframeAnimation2 != null) {
            floatKeyframeAnimation2.mo9625m(f10);
        }
    }
}
