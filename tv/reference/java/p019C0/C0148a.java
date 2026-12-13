package p019C0;

import com.adguard.corelibs.network.OutboundProxyConfig;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C0.a */
/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LC0/c;", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "a", "(LC0/c;)Lcom/adguard/corelibs/network/OutboundProxyConfig;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class C0148a {
    /* JADX INFO: renamed from: a */
    public static final OutboundProxyConfig m481a(OutboundProxy outboundProxy) {
        Intrinsics.m19859f(outboundProxy, "<this>");
        OutboundProxyConfig outboundProxyConfig = new OutboundProxyConfig();
        outboundProxyConfig.setMode(outboundProxy.getSettings().getProxyMode());
        outboundProxyConfig.setHost(outboundProxy.getSettings().getProxyHost());
        outboundProxyConfig.setPort(outboundProxy.getSettings().getProxyPort());
        outboundProxyConfig.setUser(outboundProxy.getSettings().getUsername());
        outboundProxyConfig.setPass(outboundProxy.getSettings().getPassword());
        outboundProxyConfig.setTrustAnyCertificate(outboundProxy.getSettings().getTrustAnyCertificate());
        outboundProxyConfig.setUdpThroughSocks5Enabled(outboundProxy.getSettings().getUdpThroughSocks5Enabled());
        return outboundProxyConfig;
    }
}
