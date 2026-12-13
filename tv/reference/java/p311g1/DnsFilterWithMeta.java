package p311g1;

import p321h1.Filter2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g1.b, reason: use source file name */
/* JADX INFO: compiled from: DnsFilterWithMeta.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0019\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\r¨\u0006\u001a"}, m19802d2 = {"Lg1/b;", "", "Lh1/a;", "filter", "Lg1/a;", "meta", "<init>", "(Lh1/a;Lg1/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lh1/a;", "()Lh1/a;", "b", "Lg1/a;", "c", "()Lg1/a;", "filterId", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class DnsFilterWithMeta {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Filter2 filter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DnsFilterMeta meta;

    public DnsFilterWithMeta(Filter2 filter, DnsFilterMeta meta) {
        Intrinsics.m19859f(filter, "filter");
        Intrinsics.m19859f(meta, "meta");
        this.filter = filter;
        this.meta = meta;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Filter2 getFilter() {
        return this.filter;
    }

    /* JADX INFO: renamed from: b */
    public final int m15034b() {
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
        return Intrinsics.m19854a(this.filter, dnsFilterWithMeta.filter) && Intrinsics.m19854a(this.meta, dnsFilterWithMeta.meta);
    }

    public int hashCode() {
        return (this.filter.hashCode() * 31) + this.meta.hashCode();
    }

    public String toString() {
        return "[id=" + this.filter.getId() + " enabled=" + this.meta.getEnabled() + " name='" + this.filter.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String() + "' version='" + this.filter.getVersion() + "' group=" + this.filter.getGroup() + " subscriptionUrl='" + this.filter.getSubscriptionUrl() + "']";
    }
}
