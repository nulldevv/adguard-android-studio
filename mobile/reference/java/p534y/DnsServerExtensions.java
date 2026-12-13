package p534y;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.FeaturedDnsServer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y.e, reason: use source file name */
/* JADX INFO: compiled from: DnsServerExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LI3/b;", "", "", "adGuardProviderIds", "LI3/a;", "providers", "", "a", "(LI3/b;Ljava/util/List;Ljava/util/List;)Z", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DnsServerExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m40250a(DnsServer dnsServer, List<Integer> adGuardProviderIds, List<DnsProvider> providers) {
        Object next;
        Intrinsics3.m34267g(dnsServer, "<this>");
        Intrinsics3.m34267g(adGuardProviderIds, "adGuardProviderIds");
        Intrinsics3.m34267g(providers, "providers");
        Iterator<T> it = providers.iterator();
        loop0: while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            List<FeaturedDnsServer> listM6259g = ((DnsProvider) next).m6259g();
            if (!(listM6259g instanceof Collection) || !listM6259g.isEmpty()) {
                Iterator<T> it2 = listM6259g.iterator();
                while (it2.hasNext()) {
                    if (((FeaturedDnsServer) it2.next()).getId() == dnsServer.getId()) {
                        break loop0;
                    }
                }
            }
        }
        DnsProvider dnsProvider = (DnsProvider) next;
        if (dnsProvider == null) {
            return false;
        }
        return adGuardProviderIds.contains(Integer.valueOf(dnsProvider.getId()));
    }
}
