package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.airbnb.lottie.J, reason: use source file name */
/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LottieResult<V> {

    /* JADX INFO: renamed from: a */
    @Nullable
    public final V f11353a;

    /* JADX INFO: renamed from: b */
    @Nullable
    public final Throwable f11354b;

    public LottieResult(V v9) {
        this.f11353a = v9;
        this.f11354b = null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Throwable m12589a() {
        return this.f11354b;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public V m12590b() {
        return this.f11353a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LottieResult)) {
            return false;
        }
        LottieResult lottieResult = (LottieResult) obj;
        if (m12590b() != null && m12590b().equals(lottieResult.m12590b())) {
            return true;
        }
        if (m12589a() == null || lottieResult.m12589a() == null) {
            return false;
        }
        return m12589a().toString().equals(m12589a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{m12590b(), m12589a()});
    }

    public LottieResult(Throwable th) {
        this.f11354b = th;
        this.f11353a = null;
    }
}
