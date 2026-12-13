package p156P5;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.n, reason: use source file name */
/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f8369i;

    /* JADX INFO: renamed from: j */
    public final PointF f8370j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<Float, Float> f8371k;

    /* JADX INFO: renamed from: l */
    public final BaseKeyframeAnimation<Float, Float> f8372l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public LottieValueCallback<Float> f8373m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public LottieValueCallback<Float> f8374n;

    public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation, BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2) {
        super(Collections.emptyList());
        this.f8369i = new PointF();
        this.f8370j = new PointF();
        this.f8371k = baseKeyframeAnimation;
        this.f8372l = baseKeyframeAnimation2;
        mo9625m(m9618f());
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: m */
    public void mo9625m(float f10) {
        this.f8371k.mo9625m(f10);
        this.f8372l.mo9625m(f10);
        this.f8369i.set(this.f8371k.mo9620h().floatValue(), this.f8372l.mo9620h().floatValue());
        for (int i10 = 0; i10 < this.f8331a.size(); i10++) {
            this.f8331a.get(i10).mo9237a();
        }
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo9620h() {
        return mo9621i(null, 0.0f);
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo9621i(Keyframe<PointF> keyframe, float f10) {
        Float fM14079b;
        Keyframe<Float> keyframeM9614b;
        Keyframe<Float> keyframeM9614b2;
        Float fM14079b2 = null;
        if (this.f8373m == null || (keyframeM9614b2 = this.f8371k.m9614b()) == null) {
            fM14079b = null;
        } else {
            float fM9616d = this.f8371k.m9616d();
            Float f11 = keyframeM9614b2.f12714h;
            LottieValueCallback<Float> lottieValueCallback = this.f8373m;
            float f12 = keyframeM9614b2.f12713g;
            fM14079b = lottieValueCallback.m14079b(f12, f11 == null ? f12 : f11.floatValue(), keyframeM9614b2.f12708b, keyframeM9614b2.f12709c, f10, f10, fM9616d);
        }
        if (this.f8374n != null && (keyframeM9614b = this.f8372l.m9614b()) != null) {
            float fM9616d2 = this.f8372l.m9616d();
            Float f13 = keyframeM9614b.f12714h;
            LottieValueCallback<Float> lottieValueCallback2 = this.f8374n;
            float f14 = keyframeM9614b.f12713g;
            fM14079b2 = lottieValueCallback2.m14079b(f14, f13 == null ? f14 : f13.floatValue(), keyframeM9614b.f12708b, keyframeM9614b.f12709c, f10, f10, fM9616d2);
        }
        if (fM14079b == null) {
            this.f8370j.set(this.f8369i.x, 0.0f);
        } else {
            this.f8370j.set(fM14079b.floatValue(), 0.0f);
        }
        if (fM14079b2 == null) {
            PointF pointF = this.f8370j;
            pointF.set(pointF.x, this.f8369i.y);
        } else {
            PointF pointF2 = this.f8370j;
            pointF2.set(pointF2.x, fM14079b2.floatValue());
        }
        return this.f8370j;
    }

    /* JADX INFO: renamed from: r */
    public void m9664r(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        LottieValueCallback<Float> lottieValueCallback2 = this.f8373m;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m14080c(null);
        }
        this.f8373m = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m14080c(this);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m9665s(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        LottieValueCallback<Float> lottieValueCallback2 = this.f8374n;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m14080c(null);
        }
        this.f8374n = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m14080c(this);
        }
    }
}
