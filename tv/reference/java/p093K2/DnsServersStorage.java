package p093K2;

import java.util.List;
import java.util.Map;
import java.util.Set;
import p102L2.DnsProvider;
import p102L2.DnsServer;
import p102L2.DnsServerType;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: K2.f, reason: use source file name */
/* JADX INFO: compiled from: DnsServersStorage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R*\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078&@&X¦\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0005\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"LK2/f;", "", "", "LL2/a;", "p0", "()Ljava/util/List;", "providers", "", "", "LL2/c;", "r0", "()Ljava/util/Map;", "setPreferredServersByUser", "(Ljava/util/Map;)V", "preferredServersByUser", "t0", "()Ljava/lang/Integer;", "q0", "(Ljava/lang/Integer;)V", "selectedServerId", "LL2/b;", "L", "s0", "(Ljava/util/List;)V", "customServers", "", "u0", "()Ljava/util/Set;", "availableServerTypes", "dns_servers_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DnsServersStorage {
    /* JADX INFO: renamed from: L */
    List<DnsServer> mo3303L();

    /* JADX INFO: renamed from: p0 */
    List<DnsProvider> mo3304p0();

    /* JADX INFO: renamed from: q0 */
    void mo3305q0(Integer num);

    /* JADX INFO: renamed from: r0 */
    Map<Integer, DnsServerType> mo3306r0();

    /* JADX INFO: renamed from: s0 */
    void mo3307s0(List<? extends DnsServer> list);

    /* JADX INFO: renamed from: t0 */
    Integer mo3308t0();

    /* JADX INFO: renamed from: u0 */
    Set<DnsServerType> mo3309u0();
}
