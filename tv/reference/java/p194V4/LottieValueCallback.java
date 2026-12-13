package p194V4;

import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import p104L4.BaseKeyframeAnimation;

/* JADX INFO: renamed from: V4.c, reason: use source file name */
/* JADX INFO: compiled from: LottieValueCallback.java */
/* JADX INFO: loaded from: classes2.dex */
public class LottieValueCallback<T> {

    /* JADX INFO: renamed from: a */
    public final LottieFrameInfo<T> f5943a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public BaseKeyframeAnimation<?, ?> f5944b;

    /* JADX INFO: renamed from: c */
    @Nullable
    public T f5945c;

    public LottieValueCallback() {
        this.f5943a = new LottieFrameInfo<>();
        this.f5945c = null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public T mo3629a(LottieFrameInfo<T> lottieFrameInfo) {
        return this.f5945c;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: b */
    public final T m6967b(float f9, float f10, T t9, T t10, float f11, float f12, float f13) {
        return mo3629a(this.f5943a.m6966h(f9, f10, t9, t10, f11, f12, f13));
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    /* JADX INFO: renamed from: c */
    public final void m6968c(@Nullable BaseKeyframeAnimation<?, ?> baseKeyframeAnimation) {
        this.f5944b = baseKeyframeAnimation;
    }

    public LottieValueCallback(@Nullable T t9) {
        this.f5943a = new LottieFrameInfo<>();
        this.f5945c = t9;
    }
}
