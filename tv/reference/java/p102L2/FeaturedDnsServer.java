package p102L2;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L2.e, reason: use source file name */
/* JADX INFO: compiled from: FeaturedDnsServer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001BI\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR*\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"LL2/e;", "LL2/b;", "", "", "upstreams", Action.NAME_ATTRIBUTE, "", "id", "LL2/c;", "type", "LL2/d;", "features", "<init>", "(Ljava/util/List;Ljava/lang/String;ILL2/c;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "l", "Ljava/util/List;", "getFeatures", "()Ljava/util/List;", "setFeatures", "(Ljava/util/List;)V", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FeaturedDnsServer extends DnsServer {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public List<Feature2> features;

    public FeaturedDnsServer() {
        this(null, null, 0, null, null, 31, null);
    }

    @Override // p102L2.DnsServer
    public String toString() {
        String strM3490b = getName();
        int iM3489a = getId();
        DnsServerType dnsServerTypeM3491c = getType();
        List<Feature2> list = this.features;
        int size = list != null ? list.size() : 0;
        List<String> listM3492d = m3492d();
        return "FeaturedDnsServer(name=" + strM3490b + " id=" + iM3489a + " type=" + dnsServerTypeM3491c + " features=" + size + " upstreams=[" + (listM3492d != null ? _Collections.m21932v0(listM3492d, ", ", null, null, 0, null, null, 62, null) : null) + "])";
    }

    public /* synthetic */ FeaturedDnsServer(List list, String str, int i9, DnsServerType dnsServerType, List list2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? -1 : i9, (i10 & 8) != 0 ? DnsServerType.Regular : dnsServerType, (i10 & 16) != 0 ? null : list2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeaturedDnsServer(List<String> list, String name, int i9, DnsServerType type, List<Feature2> list2) {
        super(list, name, i9, type);
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(type, "type");
        this.features = list2;
    }
}
