package p084I3;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I3.e, reason: use source file name */
/* JADX INFO: compiled from: FeaturedDnsServer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BI\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LI3/e;", "LI3/b;", "", "", "upstreams", Action.NAME_ATTRIBUTE, "", "id", "LI3/c;", "type", "LI3/d;", "features", "<init>", "(Ljava/util/List;Ljava/lang/String;ILI3/c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "l", "Ljava/util/List;", "g", "()Ljava/util/List;", "setFeatures", "(Ljava/util/List;)V", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FeaturedDnsServer extends DnsServer {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<Feature2> features;

    public FeaturedDnsServer() {
        this(null, null, 0, null, null, 31, null);
    }

    /* JADX INFO: renamed from: g */
    public final List<Feature2> m6273g() {
        return this.features;
    }

    @Override // p084I3.DnsServer
    public String toString() {
        String strM6261b = getName();
        int iM6260a = getId();
        DnsServerType dnsServerTypeM6262c = getType();
        List<Feature2> list = this.features;
        int size = list != null ? list.size() : 0;
        List<String> listM6263d = m6263d();
        return "FeaturedDnsServer(name=" + strM6261b + " id=" + iM6260a + " type=" + dnsServerTypeM6262c + " features=" + size + " upstreams=[" + (listM6263d != null ? _Collections.m28223u0(listM6263d, ", ", null, null, 0, null, null, 62, null) : null) + "])";
    }

    public /* synthetic */ FeaturedDnsServer(List list, String str, int i10, DnsServerType dnsServerType, List list2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? -1 : i10, (i11 & 8) != 0 ? DnsServerType.Regular : dnsServerType, (i11 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedDnsServer(List<String> list, String name, int i10, DnsServerType type, List<Feature2> list2) {
        super(list, name, i10, type);
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(type, "type");
        this.features = list2;
    }
}
