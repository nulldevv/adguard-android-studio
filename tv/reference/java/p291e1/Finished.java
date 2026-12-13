package p291e1;

import java.util.Map;
import p138P2.UpdateState;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: FiltersUpdater.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"Le1/b;", "LP2/d$a;", "", "failure", "", "", "filters", "<init>", "(ZLjava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class Finished implements UpdateState.a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean failure;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final Map<Integer, Boolean> filters;

    public Finished(boolean z9, Map<Integer, Boolean> filters) {
        Intrinsics.m19859f(filters, "filters");
        this.failure = z9;
        this.filters = filters;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getFailure() {
        return this.failure;
    }

    /* JADX INFO: renamed from: b */
    public final Map<Integer, Boolean> m14474b() {
        return this.filters;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Finished)) {
            return false;
        }
        Finished finished = (Finished) other;
        return this.failure == finished.failure && Intrinsics.m19854a(this.filters, finished.filters);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.failure) * 31) + this.filters.hashCode();
    }

    public String toString() {
        return "Finished(failure=" + this.failure + ", filters=" + this.filters + ")";
    }
}
