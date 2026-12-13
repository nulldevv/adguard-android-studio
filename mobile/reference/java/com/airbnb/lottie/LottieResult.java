package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.airbnb.lottie.J, reason: use source file name */
/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LottieResult<V> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final V f25740a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final Throwable f25741b;

    public LottieResult(V v10) {
        this.f25740a = v10;
        this.f25741b = null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Throwable m24566a() {
        return this.f25741b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public V m24567b() {
        return this.f25740a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieResult)) {
            return false;
        }
        LottieResult lottieResult = (LottieResult) obj;
        if (m24567b() != null && m24567b().equals(lottieResult.m24567b())) {
            return true;
        }
        if (m24566a() == null || lottieResult.m24566a() == null) {
            return false;
        }
        return m24566a().toString().equals(m24566a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m24567b(), m24566a()});
    }

    public LottieResult(Throwable th) {
        this.f25741b = th;
        this.f25740a = null;
    }
}
