package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: t1.Y, reason: use source file name */
/* JADX INFO: compiled from: VpnServiceSettingsStorage.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u00028&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006R\u001e\u0010\r\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001e\u0010\u001c\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010\n\"\u0004\b\u001b\u0010\fR\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u000e8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u0010\"\u0004\b\u001e\u0010\u0012¨\u0006 "}, m19802d2 = {"Lt1/Y;", "", "", "c", "()Ljava/lang/Integer;", "setMtu", "(Ljava/lang/Integer;)V", "mtu", "", "e", "()Ljava/lang/String;", "setIpv4Address", "(Ljava/lang/String;)V", "ipv4Address", "", "n", "()Ljava/lang/Boolean;", "b", "(Ljava/lang/Boolean;)V", "includeGateway", "f", "setForceIPv4DefaultRoute", "forceIPv4DefaultRoute", "a", "setForceIPv4ComplexRoute", "forceIPv4ComplexRoute", DateTokenConverter.CONVERTER_KEY, "setIpv6Address", "ipv6Address", "X", "g", "writePcap", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface VpnServiceSettingsStorage {
    /* JADX INFO: renamed from: X */
    Boolean mo24447X();

    /* JADX INFO: renamed from: a */
    Boolean mo24448a();

    /* JADX INFO: renamed from: b */
    void mo24449b(Boolean bool);

    /* JADX INFO: renamed from: c */
    Integer mo24450c();

    /* JADX INFO: renamed from: d */
    String mo24451d();

    /* JADX INFO: renamed from: e */
    String mo24452e();

    /* JADX INFO: renamed from: f */
    Boolean mo24453f();

    /* JADX INFO: renamed from: g */
    void mo24454g(Boolean bool);

    /* JADX INFO: renamed from: n */
    Boolean mo24455n();
}
