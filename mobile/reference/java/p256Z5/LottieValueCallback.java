package p256Z5;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import p156P5.BaseKeyframeAnimation;

/* JADX INFO: renamed from: Z5.c, reason: use source file name */
/* JADX INFO: compiled from: LottieValueCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieValueCallback<T> {

    /* JADX INFO: renamed from: a */
    public final LottieFrameInfo<T> f12730a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public BaseKeyframeAnimation<?, ?> f12731b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public T f12732c;

    public LottieValueCallback() {
        this.f12730a = new LottieFrameInfo<>();
        this.f12732c = null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public T mo9642a(LottieFrameInfo<T> lottieFrameInfo) {
        return this.f12732c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: b */
    public final T m14079b(float f10, float f11, T t10, T t11, float f12, float f13, float f14) {
        return mo9642a(this.f12730a.m14078h(f10, f11, t10, t11, f12, f13, f14));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: c */
    public final void m14080c(@Nullable BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        this.f12731b = baseKeyframeAnimation;
    }

    public LottieValueCallback(@Nullable T t10) {
        this.f12730a = new LottieFrameInfo<>();
        this.f12732c = t10;
    }
}
