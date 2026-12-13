package p069G8;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: G8.a, reason: use source file name */
/* JADX INFO: compiled from: CapturedTypeApproximation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class CapturedTypeApproximation<T> {

    /* JADX INFO: renamed from: a */
    public final T f2852a;

    /* JADX INFO: renamed from: b */
    public final T f2853b;

    public CapturedTypeApproximation(T t10, T t11) {
        this.f2852a = t10;
        this.f2853b = t11;
    }

    /* JADX INFO: renamed from: a */
    public final T m4034a() {
        return this.f2852a;
    }

    /* JADX INFO: renamed from: b */
    public final T m4035b() {
        return this.f2853b;
    }

    /* JADX INFO: renamed from: c */
    public final T m4036c() {
        return this.f2852a;
    }

    /* JADX INFO: renamed from: d */
    public final T m4037d() {
        return this.f2853b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CapturedTypeApproximation)) {
            return false;
        }
        CapturedTypeApproximation capturedTypeApproximation = (CapturedTypeApproximation) obj;
        return Intrinsics3.m34262b(this.f2852a, capturedTypeApproximation.f2852a) && Intrinsics3.m34262b(this.f2853b, capturedTypeApproximation.f2853b);
    }

    public int hashCode() {
        T t10 = this.f2852a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.f2853b;
        return iHashCode + (t11 != null ? t11.hashCode() : 0);
    }

    public String toString() {
        return "ApproximationBounds(lower=" + this.f2852a + ", upper=" + this.f2853b + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
