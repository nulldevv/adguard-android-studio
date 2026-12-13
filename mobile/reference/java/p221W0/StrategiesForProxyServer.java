package p221W0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.corelibs.proxy.FilterAction;
import p070H.AbstractC0712w;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W0.g, reason: use source file name */
/* JADX INFO: compiled from: StrategiesForProxyServer.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0007\n\r\u000f\u0013\u0014\u0015\u0016B!\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012\u0082\u0001\u0007\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, m34209d2 = {"LW0/g;", "", "Lcom/adguard/corelibs/proxy/FilterAction;", "filterAction", "", "throughOutboundProxy", "", "reason", "<init>", "(Lcom/adguard/corelibs/proxy/FilterAction;ZLjava/lang/String;)V", "a", "Lcom/adguard/corelibs/proxy/FilterAction;", "()Lcom/adguard/corelibs/proxy/FilterAction;", "b", "Z", "c", "()Z", "Ljava/lang/String;", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "LW0/g$a;", "LW0/g$b;", "LW0/g$c;", "LW0/g$d;", "LW0/g$e;", "LW0/g$f;", "LW0/g$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class StrategiesForProxyServer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FilterAction filterAction;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final boolean throughOutboundProxy;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String reason;

    /* JADX INFO: renamed from: W0.g$a */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LW0/g$a;", "LW0/g;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends StrategiesForProxyServer {
        public a(boolean z9) {
            super(FilterAction.BYPASS, z9, "Ad blocking should not be used for this connection, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: W0.g$b */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LW0/g$b;", "LW0/g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends StrategiesForProxyServer {

        /* JADX INFO: renamed from: d */
        public static final b f11402d = new b();

        public b() {
            super(FilterAction.REJECT, true, "Destination address is null but the routing mode is not 'Manual proxy'", null);
        }
    }

    /* JADX INFO: renamed from: W0.g$c */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"LW0/g$c;", "LW0/g;", "", "uid", "LH/w;", "firewallBlockingStrategy", "<init>", "(ILH/w;)V", DateTokenConverter.CONVERTER_KEY, "I", "getUid", "()I", "e", "LH/w;", "getFirewallBlockingStrategy", "()LH/w;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends StrategiesForProxyServer {

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final AbstractC0712w firewallBlockingStrategy;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10, AbstractC0712w firewallBlockingStrategy) {
            super(FilterAction.REJECT, true, "Firewall blocked the connection " + i10 + ", network type is " + firewallBlockingStrategy.getNetworkType() + ", the Firewall's reason: [" + firewallBlockingStrategy.getReason() + "]", null);
            Intrinsics3.m34267g(firewallBlockingStrategy, "firewallBlockingStrategy");
            this.uid = i10;
            this.firewallBlockingStrategy = firewallBlockingStrategy;
        }
    }

    /* JADX INFO: renamed from: W0.g$d */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LW0/g$d;", "LW0/g;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends StrategiesForProxyServer {
        public d(boolean z9) {
            super(FilterAction.BYPASS_HTTPS, z9, "HTTPS traffic is disallowed for this app, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: W0.g$e */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LW0/g$e;", "LW0/g;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends StrategiesForProxyServer {
        public e(boolean z9) {
            super(FilterAction.DEFAULT, z9, "Filter all, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: W0.g$f */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LW0/g$f;", "LW0/g;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends StrategiesForProxyServer {

        /* JADX INFO: renamed from: d */
        public static final f f11405d = new f();

        public f() {
            super(FilterAction.REJECT, true, "Open connections limit is maxed out", null);
        }
    }

    /* JADX INFO: renamed from: W0.g$g */
    /* JADX INFO: compiled from: StrategiesForProxyServer.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"LW0/g$g;", "LW0/g;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends StrategiesForProxyServer {
        public g(boolean z9) {
            super(FilterAction.BYPASS, z9, "Traffic must not be filtered for this app, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through outbound proxy", null);
        }
    }

    public /* synthetic */ StrategiesForProxyServer(FilterAction filterAction, boolean z9, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(filterAction, z9, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final FilterAction getFilterAction() {
        return this.filterAction;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getThroughOutboundProxy() {
        return this.throughOutboundProxy;
    }

    public StrategiesForProxyServer(FilterAction filterAction, boolean z9, String str) {
        this.filterAction = filterAction;
        this.throughOutboundProxy = z9;
        this.reason = str;
    }
}
