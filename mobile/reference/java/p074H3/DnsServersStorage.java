package p074H3;

import java.util.List;
import java.util.Map;
import java.util.Set;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.DnsServerType;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: H3.f, reason: use source file name */
/* JADX INFO: compiled from: DnsServersStorage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R*\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0005\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"LH3/f;", "", "", "LI3/a;", "u3", "()Ljava/util/List;", "providers", "", "", "LI3/c;", "w3", "()Ljava/util/Map;", "A3", "(Ljava/util/Map;)V", "preferredServersByUser", "y3", "()Ljava/lang/Integer;", "v3", "(Ljava/lang/Integer;)V", "selectedServerId", "LI3/b;", "N1", "x3", "(Ljava/util/List;)V", "customServers", "", "z3", "()Ljava/util/Set;", "availableServerTypes", "dns_servers_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DnsServersStorage {
    /* JADX INFO: renamed from: A3 */
    void mo2572A3(Map<Integer, ? extends DnsServerType> map);

    /* JADX INFO: renamed from: N1 */
    List<DnsServer> mo2573N1();

    /* JADX INFO: renamed from: u3 */
    List<DnsProvider> mo2574u3();

    /* JADX INFO: renamed from: v3 */
    void mo2575v3(Integer num);

    /* JADX INFO: renamed from: w3 */
    Map<Integer, DnsServerType> mo2576w3();

    /* JADX INFO: renamed from: x3 */
    void mo2577x3(List<? extends DnsServer> list);

    /* JADX INFO: renamed from: y3 */
    Integer mo2578y3();

    /* JADX INFO: renamed from: z3 */
    Set<DnsServerType> mo2579z3();
}
