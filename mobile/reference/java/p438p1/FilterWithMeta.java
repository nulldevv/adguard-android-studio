package p438p1;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: p1.d, reason: use source file name */
/* JADX INFO: compiled from: FilterWithMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u001a"}, m34209d2 = {"Lp1/d;", "", "Lp1/a;", "filter", "Lp1/b;", "meta", "<init>", "(Lp1/a;Lp1/b;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Lp1/a;", "()Lp1/a;", "b", "Lp1/b;", "c", "()Lp1/b;", "filterId", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class FilterWithMeta {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Filter2 filter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilterMeta meta;

    public FilterWithMeta(Filter2 filter, FilterMeta meta) {
        Intrinsics3.m34267g(filter, "filter");
        Intrinsics3.m34267g(meta, "meta");
        this.filter = filter;
        this.meta = meta;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Filter2 getFilter() {
        return this.filter;
    }

    /* JADX INFO: renamed from: b */
    public final int m37226b() {
        return this.filter.getId();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final FilterMeta getMeta() {
        return this.meta;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics3.m34262b(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics3.m34265e(other, "null cannot be cast to non-null type com.adguard.android.model.filter.FilterWithMeta");
        FilterWithMeta filterWithMeta = (FilterWithMeta) other;
        return m37226b() == filterWithMeta.m37226b() && Intrinsics3.m34262b(this.filter, filterWithMeta.filter) && Intrinsics3.m34262b(this.meta, filterWithMeta.meta);
    }

    public int hashCode() {
        return (((m37226b() * 31) + this.filter.hashCode()) * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "[id=" + this.filter.getId() + " enabled=" + this.meta.getEnabled() + " name='" + this.filter.getName() + "' version='" + this.filter.getVersion() + "' group=" + this.filter.getGroup() + " subscriptionUrl='" + this.filter.getSubscriptionUrl() + "' trusted=" + this.meta.getTrusted() + "]";
    }
}
