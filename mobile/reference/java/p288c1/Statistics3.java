package p288c1;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: c1.j, reason: use source file name and from toString */
/* JADX INFO: compiled from: Statistics3.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m34209d2 = {"Lc1/j;", "", "", "first", "second", "third", "<init>", "(JJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Statistics3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long first;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long second;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long third;

    public Statistics3(long j10, long j11, long j12) {
        this.first = j10;
        this.second = j11;
        this.third = j12;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getSecond() {
        return this.second;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getThird() {
        return this.third;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Statistics3)) {
            return false;
        }
        Statistics3 statistics3 = (Statistics3) other;
        return this.first == statistics3.first && this.second == statistics3.second && this.third == statistics3.third;
    }

    public int hashCode() {
        return (((Long.hashCode(this.first) * 31) + Long.hashCode(this.second)) * 31) + Long.hashCode(this.third);
    }

    public String toString() {
        return "Statistics3(first=" + this.first + ", second=" + this.second + ", third=" + this.third + ")";
    }
}
