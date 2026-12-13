package p134O7;

import ch.qos.logback.core.CoreConstants;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: O7.a, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeApproximation<T> {

    /* JADX INFO: renamed from: a */
    public final T f4186a;

    /* JADX INFO: renamed from: b */
    public final T f4187b;

    public CapturedTypeApproximation(T t9, T t10) {
        this.f4186a = t9;
        this.f4187b = t10;
    }

    /* JADX INFO: renamed from: a */
    public final T m4975a() {
        return this.f4186a;
    }

    /* JADX INFO: renamed from: b */
    public final T m4976b() {
        return this.f4187b;
    }

    /* JADX INFO: renamed from: c */
    public final T m4977c() {
        return this.f4186a;
    }

    /* JADX INFO: renamed from: d */
    public final T m4978d() {
        return this.f4187b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapturedTypeApproximation)) {
            return false;
        }
        CapturedTypeApproximation capturedTypeApproximation = (CapturedTypeApproximation) obj;
        return Intrinsics.m19854a(this.f4186a, capturedTypeApproximation.f4186a) && Intrinsics.m19854a(this.f4187b, capturedTypeApproximation.f4187b);
    }

    public int hashCode() {
        T t9 = this.f4186a;
        int iHashCode = (t9 == null ? 0 : t9.hashCode()) * 31;
        T t10 = this.f4187b;
        return iHashCode + (t10 != null ? t10.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f4186a + ", upper=" + this.f4187b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
