package p427o1;

import p438p1.Filter2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o1.b, reason: use source file name */
/* JADX INFO: compiled from: DnsFilterWithMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006\u001a"}, m34209d2 = {"Lo1/b;", "", "Lp1/a;", "filter", "Lo1/a;", "meta", "<init>", "(Lp1/a;Lo1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lp1/a;", "()Lp1/a;", "b", "Lo1/a;", "c", "()Lo1/a;", "filterId", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DnsFilterWithMeta {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Filter2 filter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilterMeta meta;

    public DnsFilterWithMeta(Filter2 filter, DnsFilterMeta meta) {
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
    public final int m35470b() {
        return this.filter.getId();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final DnsFilterMeta getMeta() {
        return this.meta;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsFilterWithMeta)) {
            return false;
        }
        DnsFilterWithMeta dnsFilterWithMeta = (DnsFilterWithMeta) other;
        return Intrinsics3.m34262b(this.filter, dnsFilterWithMeta.filter) && Intrinsics3.m34262b(this.meta, dnsFilterWithMeta.meta);
    }

    public int hashCode() {
        return (this.filter.hashCode() * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "[id=" + this.filter.getId() + " enabled=" + this.meta.getEnabled() + " name='" + this.filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + "' version='" + this.filter.getVersion() + "' group=" + this.filter.getGroup() + " subscriptionUrl='" + this.filter.getSubscriptionUrl() + "']";
    }
}
