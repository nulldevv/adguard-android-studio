package p042E1;

import java.util.List;
import p081I0.OutboundProxy;
import p546z1.PersistentOutboundProxyPermissionBundle;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: E1.J, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxySettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R$\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010¨\u0006\u001c"}, m34209d2 = {"LE1/J;", "", "", "f0", "()Ljava/lang/Boolean;", "u2", "(Ljava/lang/Boolean;)V", "outboundProxyEnabled", "k", "t2", "allowToFilterDnsRequests", "", "LI0/c;", "p2", "()Ljava/util/List;", "r2", "(Ljava/util/List;)V", "proxies", "", "v2", "()Ljava/lang/Integer;", "w1", "(Ljava/lang/Integer;)V", "selectedProxyId", "Lz1/n;", "q2", "s2", "outboundProxyPermissionsList", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface OutboundProxySettingsStorage {
    /* JADX INFO: renamed from: f0 */
    Boolean mo2323f0();

    /* JADX INFO: renamed from: k */
    Boolean mo2324k();

    /* JADX INFO: renamed from: p2 */
    List<OutboundProxy> mo2325p2();

    /* JADX INFO: renamed from: q2 */
    List<PersistentOutboundProxyPermissionBundle> mo2326q2();

    /* JADX INFO: renamed from: r2 */
    void mo2327r2(List<OutboundProxy> list);

    /* JADX INFO: renamed from: s2 */
    void mo2328s2(List<? extends PersistentOutboundProxyPermissionBundle> list);

    /* JADX INFO: renamed from: t2 */
    void mo2329t2(Boolean bool);

    /* JADX INFO: renamed from: u2 */
    void mo2330u2(Boolean bool);

    /* JADX INFO: renamed from: v2 */
    Integer mo2331v2();

    /* JADX INFO: renamed from: w1 */
    void mo2332w1(Integer num);
}
