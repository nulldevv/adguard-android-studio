package p104L4;

import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.Collections;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.n, reason: use source file name */
/* JADX INFO: compiled from: SplitDimensionPathKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class SplitDimensionPathKeyframeAnimation extends BaseKeyframeAnimation<PointF, PointF> {

    /* JADX INFO: renamed from: i */
    public final PointF f2984i;

    /* JADX INFO: renamed from: j */
    public final PointF f2985j;

    /* JADX INFO: renamed from: k */
    public final BaseKeyframeAnimation<Float, Float> f2986k;

    /* JADX INFO: renamed from: l */
    public final BaseKeyframeAnimation<Float, Float> f2987l;

    /* JADX INFO: renamed from: m */
    @Nullable
    public LottieValueCallback<Float> f2988m;

    /* JADX INFO: renamed from: n */
    @Nullable
    public LottieValueCallback<Float> f2989n;

    public SplitDimensionPathKeyframeAnimation(BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation, BaseKeyframeAnimation<Float, Float> baseKeyframeAnimation2) {
        super(Collections.emptyList());
        this.f2984i = new PointF();
        this.f2985j = new PointF();
        this.f2986k = baseKeyframeAnimation;
        this.f2987l = baseKeyframeAnimation2;
        mo3612m(m3605f());
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: m */
    public void mo3612m(float f9) {
        this.f2986k.mo3612m(f9);
        this.f2987l.mo3612m(f9);
        this.f2984i.set(this.f2986k.mo3607h().floatValue(), this.f2987l.mo3607h().floatValue());
        for (int i9 = 0; i9 < this.f2946a.size(); i9++) {
            this.f2946a.get(i9).mo3324a();
        }
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public PointF mo3607h() {
        return mo3608i(null, 0.0f);
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public PointF mo3608i(Keyframe<PointF> keyframe, float f9) {
        Float fM6967b;
        Keyframe<Float> keyframeM3601b;
        Keyframe<Float> keyframeM3601b2;
        Float fM6967b2 = null;
        if (this.f2988m == null || (keyframeM3601b2 = this.f2986k.m3601b()) == null) {
            fM6967b = null;
        } else {
            float fM3603d = this.f2986k.m3603d();
            Float f10 = keyframeM3601b2.f5927h;
            LottieValueCallback<Float> lottieValueCallback = this.f2988m;
            float f11 = keyframeM3601b2.f5926g;
            fM6967b = lottieValueCallback.m6967b(f11, f10 == null ? f11 : f10.floatValue(), keyframeM3601b2.f5921b, keyframeM3601b2.f5922c, f9, f9, fM3603d);
        }
        if (this.f2989n != null && (keyframeM3601b = this.f2987l.m3601b()) != null) {
            float fM3603d2 = this.f2987l.m3603d();
            Float f12 = keyframeM3601b.f5927h;
            LottieValueCallback<Float> lottieValueCallback2 = this.f2989n;
            float f13 = keyframeM3601b.f5926g;
            fM6967b2 = lottieValueCallback2.m6967b(f13, f12 == null ? f13 : f12.floatValue(), keyframeM3601b.f5921b, keyframeM3601b.f5922c, f9, f9, fM3603d2);
        }
        if (fM6967b == null) {
            this.f2985j.set(this.f2984i.x, 0.0f);
        } else {
            this.f2985j.set(fM6967b.floatValue(), 0.0f);
        }
        if (fM6967b2 == null) {
            PointF pointF = this.f2985j;
            pointF.set(pointF.x, this.f2984i.y);
        } else {
            PointF pointF2 = this.f2985j;
            pointF2.set(pointF2.x, fM6967b2.floatValue());
        }
        return this.f2985j;
    }

    /* JADX INFO: renamed from: r */
    public void m3651r(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        LottieValueCallback<Float> lottieValueCallback2 = this.f2988m;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m6968c(null);
        }
        this.f2988m = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m6968c(this);
        }
    }

    /* JADX INFO: renamed from: s */
    public void m3652s(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        LottieValueCallback<Float> lottieValueCallback2 = this.f2989n;
        if (lottieValueCallback2 != null) {
            lottieValueCallback2.m6968c(null);
        }
        this.f2989n = lottieValueCallback;
        if (lottieValueCallback != null) {
            lottieValueCallback.m6968c(this);
        }
    }
}
