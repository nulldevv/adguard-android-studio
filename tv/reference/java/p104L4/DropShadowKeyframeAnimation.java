package p104L4;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import p149Q4.BaseLayer;
import p167S4.DropShadowEffect;
import p194V4.LottieFrameInfo;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.c, reason: use source file name */
/* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class DropShadowKeyframeAnimation implements BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: a */
    public final BaseKeyframeAnimation.b f2960a;

    /* JADX INFO: renamed from: b */
    public final BaseKeyframeAnimation<Integer, Integer> f2961b;

    /* JADX INFO: renamed from: c */
    public final BaseKeyframeAnimation<Float, Float> f2962c;

    /* JADX INFO: renamed from: d */
    public final BaseKeyframeAnimation<Float, Float> f2963d;

    /* JADX INFO: renamed from: e */
    public final BaseKeyframeAnimation<Float, Float> f2964e;

    /* JADX INFO: renamed from: f */
    public final BaseKeyframeAnimation<Float, Float> f2965f;

    /* JADX INFO: renamed from: g */
    public boolean f2966g = true;

    /* JADX INFO: renamed from: L4.c$a */
    /* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
    public class a extends LottieValueCallback<Float> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LottieValueCallback f2967d;

        public a(LottieValueCallback lottieValueCallback) {
            this.f2967d = lottieValueCallback;
        }

        @Override // p194V4.LottieValueCallback
        @Nullable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo3629a(LottieFrameInfo<Float> lottieFrameInfo) {
            Float f9 = (Float) this.f2967d.mo3629a(lottieFrameInfo);
            if (f9 == null) {
                return null;
            }
            return Float.valueOf(f9.floatValue() * 2.55f);
        }
    }

    public DropShadowKeyframeAnimation(BaseKeyframeAnimation.b bVar, BaseLayer baseLayer, DropShadowEffect dropShadowEffect) {
        this.f2960a = bVar;
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo4731m = dropShadowEffect.m6087a().mo4731m();
        this.f2961b = baseKeyframeAnimationMo4731m;
        baseKeyframeAnimationMo4731m.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m2 = dropShadowEffect.m6090d().mo4731m();
        this.f2962c = baseKeyframeAnimationMo4731m2;
        baseKeyframeAnimationMo4731m2.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m2);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m3 = dropShadowEffect.m6088b().mo4731m();
        this.f2963d = baseKeyframeAnimationMo4731m3;
        baseKeyframeAnimationMo4731m3.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m3);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m4 = dropShadowEffect.m6089c().mo4731m();
        this.f2964e = baseKeyframeAnimationMo4731m4;
        baseKeyframeAnimationMo4731m4.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m4);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo4731m5 = dropShadowEffect.m6091e().mo4731m();
        this.f2965f = baseKeyframeAnimationMo4731m5;
        baseKeyframeAnimationMo4731m5.m3600a(this);
        baseLayer.m5458i(baseKeyframeAnimationMo4731m5);
    }

    @Override // p104L4.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo3324a() {
        this.f2966g = true;
        this.f2960a.mo3324a();
    }

    /* JADX INFO: renamed from: b */
    public void m3623b(Paint paint) {
        if (this.f2966g) {
            this.f2966g = false;
            double dFloatValue = ((double) this.f2963d.mo3607h().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.f2964e.mo3607h().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f2961b.mo3607h().intValue();
            paint.setShadowLayer(this.f2965f.mo3607h().floatValue(), fSin, fCos, Color.argb(Math.round(this.f2962c.mo3607h().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m3624c(@Nullable LottieValueCallback<Integer> lottieValueCallback) {
        this.f2961b.m3613n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: d */
    public void m3625d(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        this.f2963d.m3613n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: e */
    public void m3626e(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        this.f2964e.m3613n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: f */
    public void m3627f(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        if (lottieValueCallback == null) {
            this.f2962c.m3613n(null);
        } else {
            this.f2962c.m3613n(new a(lottieValueCallback));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m3628g(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        this.f2965f.m3613n(lottieValueCallback);
    }
}
