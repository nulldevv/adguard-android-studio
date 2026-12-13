package p030D;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterRemovalResult.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\t¨\u0006\u0014"}, m34209d2 = {"LD/c;", "", "", "index", "", "filterBody", "<init>", "(ILjava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilterRemovalResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final int index;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String filterBody;

    public FilterRemovalResult(int i10, String filterBody) {
        Intrinsics3.m34267g(filterBody, "filterBody");
        this.index = i10;
        this.filterBody = filterBody;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getFilterBody() {
        return this.filterBody;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterRemovalResult)) {
            return false;
        }
        FilterRemovalResult filterRemovalResult = (FilterRemovalResult) other;
        return this.index == filterRemovalResult.index && Intrinsics3.m34262b(this.filterBody, filterRemovalResult.filterBody);
    }

    public int hashCode() {
        return (Integer.hashCode(this.index) * 31) + this.filterBody.hashCode();
    }

    public String toString() {
        return "FilterRemovalResult(index=" + this.index + ", filterBody=" + this.filterBody + ")";
    }
}
