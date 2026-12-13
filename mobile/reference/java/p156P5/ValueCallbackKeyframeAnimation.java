package p156P5;

import androidx.annotation.Nullable;
import java.util.Collections;
import p256Z5.Keyframe;
import p256Z5.LottieValueCallback;

/* JADX INFO: renamed from: P5.q, reason: use source file name */
/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: i */
    public final A f8393i;

    public ValueCallbackKeyframeAnimation(LottieValueCallback<A> lottieValueCallback) {
        this(lottieValueCallback, null);
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: c */
    public float mo9615c() {
        return 1.0f;
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: h */
    public A mo9620h() {
        LottieValueCallback<A> lottieValueCallback = this.f8335e;
        A a10 = this.f8393i;
        return lottieValueCallback.m14079b(0.0f, 0.0f, a10, a10, m9618f(), m9618f(), m9618f());
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: i */
    public A mo9621i(Keyframe<K> keyframe, float f10) {
        return mo9620h();
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: k */
    public void mo9623k() {
        if (this.f8335e != null) {
            super.mo9623k();
        }
    }

    @Override // p156P5.BaseKeyframeAnimation
    /* JADX INFO: renamed from: m */
    public void mo9625m(float f10) {
        this.f8334d = f10;
    }

    public ValueCallbackKeyframeAnimation(LottieValueCallback<A> lottieValueCallback, @Nullable A a10) {
        super(Collections.emptyList());
        m9626n(lottieValueCallback);
        this.f8393i = a10;
    }
}
