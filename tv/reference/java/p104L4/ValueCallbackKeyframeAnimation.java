package p104L4;

import androidx.annotation.Nullable;
import java.util.Collections;
import p194V4.Keyframe;
import p194V4.LottieValueCallback;

/* JADX INFO: renamed from: L4.q, reason: use source file name */
/* JADX INFO: compiled from: ValueCallbackKeyframeAnimation.java */
/* JADX INFO: loaded from: classes2.dex */
public class ValueCallbackKeyframeAnimation<K, A> extends BaseKeyframeAnimation<K, A> {

    /* JADX INFO: renamed from: i */
    public final A f3008i;

    public ValueCallbackKeyframeAnimation(LottieValueCallback<A> lottieValueCallback) {
        this(lottieValueCallback, null);
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: c */
    public float mo3602c() {
        return 1.0f;
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: h */
    public A mo3607h() {
        LottieValueCallback<A> lottieValueCallback = this.f2950e;
        A a9 = this.f3008i;
        return lottieValueCallback.m6967b(0.0f, 0.0f, a9, a9, m3605f(), m3605f(), m3605f());
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: i */
    public A mo3608i(Keyframe<K> keyframe, float f9) {
        return mo3607h();
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: k */
    public void mo3610k() {
        if (this.f2950e != null) {
            super.mo3610k();
        }
    }

    @Override // p104L4.BaseKeyframeAnimation
    /* JADX INFO: renamed from: m */
    public void mo3612m(float f9) {
        this.f2949d = f9;
    }

    public ValueCallbackKeyframeAnimation(LottieValueCallback<A> lottieValueCallback, @Nullable A a9) {
        super(Collections.emptyList());
        m3613n(lottieValueCallback);
        this.f3008i = a9;
    }
}
