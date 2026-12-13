package p156P5;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import p206U5.BaseLayer;
import p226W5.DropShadowEffect;
import p256Z5.LottieFrameInfo;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.c, reason: use source file name */
/* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class DropShadowKeyframeAnimation implements BaseKeyframeAnimation.b {

    /* JADX INFO: renamed from: a */
    public final BaseKeyframeAnimation.b f8345a;

    /* JADX INFO: renamed from: b */
    public final BaseKeyframeAnimation<Integer, Integer> f8346b;

    /* JADX INFO: renamed from: c */
    public final BaseKeyframeAnimation<Float, Float> f8347c;

    /* JADX INFO: renamed from: d */
    public final BaseKeyframeAnimation<Float, Float> f8348d;

    /* JADX INFO: renamed from: e */
    public final BaseKeyframeAnimation<Float, Float> f8349e;

    /* JADX INFO: renamed from: f */
    public final BaseKeyframeAnimation<Float, Float> f8350f;

    /* JADX INFO: renamed from: g */
    public boolean f8351g = true;

    /* JADX INFO: renamed from: P5.c$a */
    /* JADX INFO: compiled from: DropShadowKeyframeAnimation.java */
    public class a extends LottieValueCallback<Float> {

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ LottieValueCallback f8352d;

        public a(LottieValueCallback lottieValueCallback) {
            this.f8352d = lottieValueCallback;
        }

        @Override // p256Z5.LottieValueCallback
        @Nullable
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public Float mo9642a(LottieFrameInfo<Float> lottieFrameInfo) {
            Float f10 = (Float) this.f8352d.mo9642a(lottieFrameInfo);
            if (f10 == null) {
                return null;
            }
            return Float.valueOf(f10.floatValue() * 2.55f);
        }
    }

    public DropShadowKeyframeAnimation(BaseKeyframeAnimation.b bVar, BaseLayer baseLayer, DropShadowEffect dropShadowEffect) {
        this.f8345a = bVar;
        BaseKeyframeAnimation<Integer, Integer> baseKeyframeAnimationMo10827m = dropShadowEffect.m13079a().mo10827m();
        this.f8346b = baseKeyframeAnimationMo10827m;
        baseKeyframeAnimationMo10827m.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m2 = dropShadowEffect.m13082d().mo10827m();
        this.f8347c = baseKeyframeAnimationMo10827m2;
        baseKeyframeAnimationMo10827m2.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m2);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m3 = dropShadowEffect.m13080b().mo10827m();
        this.f8348d = baseKeyframeAnimationMo10827m3;
        baseKeyframeAnimationMo10827m3.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m3);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m4 = dropShadowEffect.m13081c().mo10827m();
        this.f8349e = baseKeyframeAnimationMo10827m4;
        baseKeyframeAnimationMo10827m4.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m4);
        BaseKeyframeAnimation<Float, Float> baseKeyframeAnimationMo10827m5 = dropShadowEffect.m13083e().mo10827m();
        this.f8350f = baseKeyframeAnimationMo10827m5;
        baseKeyframeAnimationMo10827m5.m9613a(this);
        baseLayer.m11806i(baseKeyframeAnimationMo10827m5);
    }

    @Override // p156P5.BaseKeyframeAnimation.b
    /* JADX INFO: renamed from: a */
    public void mo9237a() {
        this.f8351g = true;
        this.f8345a.mo9237a();
    }

    /* JADX INFO: renamed from: b */
    public void m9636b(Paint paint) {
        if (this.f8351g) {
            this.f8351g = false;
            double dFloatValue = ((double) this.f8348d.mo9620h().floatValue()) * 0.017453292519943295d;
            float fFloatValue = this.f8349e.mo9620h().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f8346b.mo9620h().intValue();
            paint.setShadowLayer(this.f8350f.mo9620h().floatValue(), fSin, fCos, Color.argb(Math.round(this.f8347c.mo9620h().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* JADX INFO: renamed from: c */
    public void m9637c(@Nullable LottieValueCallback<Integer> lottieValueCallback) {
        this.f8346b.m9626n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: d */
    public void m9638d(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        this.f8348d.m9626n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: e */
    public void m9639e(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        this.f8349e.m9626n(lottieValueCallback);
    }

    /* JADX INFO: renamed from: f */
    public void m9640f(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        if (lottieValueCallback == null) {
            this.f8347c.m9626n(null);
        } else {
            this.f8347c.m9626n(new a(lottieValueCallback));
        }
    }

    /* JADX INFO: renamed from: g */
    public void m9641g(@Nullable LottieValueCallback<Float> lottieValueCallback) {
        this.f8350f.m9626n(lottieValueCallback);
    }
}
