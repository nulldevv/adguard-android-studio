package p081I0;

import com.adguard.corelibs.network.OutboundProxyConfig;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I0.a */
/* JADX INFO: compiled from: Extensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI0/c;", "Lcom/adguard/corelibs/network/OutboundProxyConfig;", "a", "(LI0/c;)Lcom/adguard/corelibs/network/OutboundProxyConfig;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class C0810a {
    /* JADX INFO: renamed from: a */
    public static final OutboundProxyConfig m4507a(OutboundProxy outboundProxy) {
        Intrinsics3.m34267g(outboundProxy, "<this>");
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
