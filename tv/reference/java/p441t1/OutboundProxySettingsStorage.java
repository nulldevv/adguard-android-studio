package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p019C0.OutboundProxy;
import p391o1.PersistentOutboundProxyPermissionBundle;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.J, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxySettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\n\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\u0004\"\u0004\b\t\u0010\u0006R$\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u00128&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u0010¨\u0006\u001c"}, m19802d2 = {"Lt1/J;", "", "", "s", "()Ljava/lang/Boolean;", "e", "(Ljava/lang/Boolean;)V", "outboundProxyEnabled", "a", "setAllowToFilterDnsRequests", "allowToFilterDnsRequests", "", "LC0/c;", "g", "()Ljava/util/List;", "c", "(Ljava/util/List;)V", "proxies", "", "h", "()Ljava/lang/Integer;", "f", "(Ljava/lang/Integer;)V", "selectedProxyId", "Lo1/n;", "b", DateTokenConverter.CONVERTER_KEY, "outboundProxyPermissionsList", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface OutboundProxySettingsStorage {
    /* JADX INFO: renamed from: a */
    Boolean mo24351a();

    /* JADX INFO: renamed from: b */
    List<PersistentOutboundProxyPermissionBundle> mo24352b();

    /* JADX INFO: renamed from: c */
    void mo24353c(List<OutboundProxy> list);

    /* JADX INFO: renamed from: d */
    void mo24354d(List<? extends PersistentOutboundProxyPermissionBundle> list);

    /* JADX INFO: renamed from: e */
    void mo24355e(Boolean bool);

    /* JADX INFO: renamed from: f */
    void mo24356f(Integer num);

    /* JADX INFO: renamed from: g */
    List<OutboundProxy> mo24357g();

    /* JADX INFO: renamed from: h */
    Integer mo24358h();

    /* JADX INFO: renamed from: s */
    Boolean mo24359s();
}
