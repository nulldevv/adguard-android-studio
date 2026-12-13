package p516w2;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w2.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: LicenseNavigationEvents.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lw2/c;", "", "Lw2/b;", "strategy", "<init>", "(Lw2/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw2/b;", "getStrategy", "()Lw2/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CheckActivationEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final ActivationStrategy strategy;

    public CheckActivationEvent(ActivationStrategy strategy) {
        Intrinsics3.m34267g(strategy, "strategy");
        this.strategy = strategy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CheckActivationEvent) && this.strategy == ((CheckActivationEvent) other).strategy;
    }

    public int hashCode() {
        return this.strategy.hashCode();
    }

    public String toString() {
        return "CheckActivationEvent(strategy=" + this.strategy + ")";
    }
}
