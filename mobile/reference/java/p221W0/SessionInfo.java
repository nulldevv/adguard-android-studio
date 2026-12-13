package p221W0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.network.Protocol;
import com.adguard.corelibs.proxy.ConnectionInfo;
import com.adguard.corelibs.proxy.DnsMessageEvent;
import com.adguard.corelibs.proxy.FilterAction;
import com.adguard.corelibs.proxy.TlsInfoEvent;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W0.f, reason: use source file name */
/* JADX INFO: compiled from: SessionInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\"\u0010\"\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010%\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001f\"\u0004\b$\u0010!R\"\u0010(\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014\"\u0004\b&\u0010'R\"\u0010*\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\r\u0010\u0014\"\u0004\b)\u0010'R$\u00101\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.\"\u0004\b/\u00100R$\u00108\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u00069"}, m34209d2 = {"LW0/f;", "", "Lcom/adguard/corelibs/network/Protocol;", "protocol", "", "sessionId", "connectionId", "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "connectionInfo", "Lcom/adguard/corelibs/proxy/FilterAction;", "filterAction", "<init>", "(Lcom/adguard/corelibs/network/Protocol;JJLcom/adguard/corelibs/proxy/ConnectionInfo;Lcom/adguard/corelibs/proxy/FilterAction;)V", "a", "Lcom/adguard/corelibs/network/Protocol;", "f", "()Lcom/adguard/corelibs/network/Protocol;", "b", "J", IntegerTokenConverter.CONVERTER_KEY, "()J", "c", DateTokenConverter.CONVERTER_KEY, "Lcom/adguard/corelibs/proxy/ConnectionInfo;", "()Lcom/adguard/corelibs/proxy/ConnectionInfo;", "e", "Lcom/adguard/corelibs/proxy/FilterAction;", "()Lcom/adguard/corelibs/proxy/FilterAction;", "", "I", "h", "()I", "o", "(I)V", "requestsStarted", "g", "n", "requestsProcessed", "l", "(J)V", "bytesSent", "k", "bytesReceived", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "j", "Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "()Lcom/adguard/corelibs/proxy/TlsInfoEvent;", "p", "(Lcom/adguard/corelibs/proxy/TlsInfoEvent;)V", "tlsInfoEvent", "Lcom/adguard/corelibs/proxy/DnsMessageEvent;", "Lcom/adguard/corelibs/proxy/DnsMessageEvent;", "getDnsMessageEvent", "()Lcom/adguard/corelibs/proxy/DnsMessageEvent;", "m", "(Lcom/adguard/corelibs/proxy/DnsMessageEvent;)V", "dnsMessageEvent", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SessionInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Protocol protocol;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final long sessionId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final long connectionId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ConnectionInfo connectionInfo;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilterAction filterAction;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public int requestsStarted;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public int requestsProcessed;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public long bytesSent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public long bytesReceived;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TlsInfoEvent tlsInfoEvent;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DnsMessageEvent dnsMessageEvent;

    public SessionInfo(Protocol protocol, long j10, long j11, ConnectionInfo connectionInfo, FilterAction filterAction) {
        Intrinsics3.m34267g(protocol, "protocol");
        Intrinsics3.m34267g(connectionInfo, "connectionInfo");
        Intrinsics3.m34267g(filterAction, "filterAction");
        this.protocol = protocol;
        this.sessionId = j10;
        this.connectionId = j11;
        this.connectionInfo = connectionInfo;
        this.filterAction = filterAction;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getBytesReceived() {
        return this.bytesReceived;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getBytesSent() {
        return this.bytesSent;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getConnectionId() {
        return this.connectionId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final ConnectionInfo getConnectionInfo() {
        return this.connectionInfo;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final FilterAction getFilterAction() {
        return this.filterAction;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Protocol getProtocol() {
        return this.protocol;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final int getRequestsProcessed() {
        return this.requestsProcessed;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getRequestsStarted() {
        return this.requestsStarted;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final long getSessionId() {
        return this.sessionId;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TlsInfoEvent getTlsInfoEvent() {
        return this.tlsInfoEvent;
    }

    /* JADX INFO: renamed from: k */
    public final void m12838k(long j10) {
        this.bytesReceived = j10;
    }

    /* JADX INFO: renamed from: l */
    public final void m12839l(long j10) {
        this.bytesSent = j10;
    }

    /* JADX INFO: renamed from: m */
    public final void m12840m(DnsMessageEvent dnsMessageEvent) {
        this.dnsMessageEvent = dnsMessageEvent;
    }

    /* JADX INFO: renamed from: n */
    public final void m12841n(int i10) {
        this.requestsProcessed = i10;
    }

    /* JADX INFO: renamed from: o */
    public final void m12842o(int i10) {
        this.requestsStarted = i10;
    }

    /* JADX INFO: renamed from: p */
    public final void m12843p(TlsInfoEvent tlsInfoEvent) {
        this.tlsInfoEvent = tlsInfoEvent;
    }
}
