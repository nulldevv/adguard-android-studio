package p536y1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.corelibs.tcpip.ConnectionRequestResult;
import com.adguard.filter.NativeFilterRule;
import p070H.AbstractC0712w;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y1.i, reason: use source file name */
/* JADX INFO: compiled from: StrategiesForNativeStack.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\b\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r\u0082\u0001\r\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%¨\u0006&"}, m34209d2 = {"Ly1/i;", "", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "requestResult", "", "reason", "<init>", "(Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;Ljava/lang/String;)V", "a", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "b", "()Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "Ljava/lang/String;", "()Ljava/lang/String;", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "m", "Ly1/i$a;", "Ly1/i$b;", "Ly1/i$c;", "Ly1/i$d;", "Ly1/i$e;", "Ly1/i$f;", "Ly1/i$g;", "Ly1/i$h;", "Ly1/i$i;", "Ly1/i$j;", "Ly1/i$k;", "Ly1/i$l;", "Ly1/i$m;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class StrategiesForNativeStack {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ConnectionRequestResult requestResult;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String reason;

    /* JADX INFO: renamed from: y1.i$a */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ly1/i$a;", "Ly1/i;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends StrategiesForNativeStack {
        /* JADX WARN: Illegal instructions before constructor call */
        public a(boolean z9) {
            ConnectionRequestResult connectionRequestResultBypass = ConnectionRequestResult.bypass(!z9);
            Intrinsics3.m34266f(connectionRequestResultBypass, "bypass(...)");
            super(connectionRequestResultBypass, "Ad blocking should not be used for this connection, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through the outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$b */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ly1/i$b;", "Ly1/i;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c */
        public static final b f42017c = new b();

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            ConnectionRequestResult REJECT = ConnectionRequestResult.REJECT;
            Intrinsics3.m34266f(REJECT, "REJECT");
            super(REJECT, "The GQUIC protocol is not supported", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$c */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ly1/i$c;", "Ly1/i;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c */
        public static final c f42018c = new c();

        /* JADX WARN: Illegal instructions before constructor call */
        public c() {
            ConnectionRequestResult REJECT = ConnectionRequestResult.REJECT;
            Intrinsics3.m34266f(REJECT, "REJECT");
            super(REJECT, "The UDP request to 443 port is likely the GQUIC that is not supported yet", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$d */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Ly1/i$d;", "Ly1/i;", "Lcom/adguard/filter/NativeFilterRule;", "filterRule", "<init>", "(Lcom/adguard/filter/NativeFilterRule;)V", "c", "Lcom/adguard/filter/NativeFilterRule;", "()Lcom/adguard/filter/NativeFilterRule;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final NativeFilterRule filterRule;

        /* JADX WARN: Illegal instructions before constructor call */
        public d(NativeFilterRule filterRule) {
            Intrinsics3.m34267g(filterRule, "filterRule");
            ConnectionRequestResult REJECT = ConnectionRequestResult.REJECT;
            Intrinsics3.m34266f(REJECT, "REJECT");
            super(REJECT, "Connection blocked by the rule '" + filterRule + "'", null);
            this.filterRule = filterRule;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final NativeFilterRule getFilterRule() {
            return this.filterRule;
        }
    }

    /* JADX INFO: renamed from: y1.i$e */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Ly1/i$e;", "Ly1/i;", "", "packageName", "", "throughOutboundProxy", "<init>", "(Ljava/lang/String;Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends StrategiesForNativeStack {
        /* JADX WARN: Illegal instructions before constructor call */
        public e(String packageName, boolean z9) {
            Intrinsics3.m34267g(packageName, "packageName");
            ConnectionRequestResult connectionRequestResultBypass = ConnectionRequestResult.bypass(!z9);
            Intrinsics3.m34266f(connectionRequestResultBypass, "bypass(...)");
            super(connectionRequestResultBypass, "Bypassing QUIC connection for app " + packageName + " from exclusions list, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through the outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$f */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ly1/i$f;", "Ly1/i;", "Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;", "requestResult", "<init>", "(Lcom/adguard/corelibs/tcpip/ConnectionRequestResult;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends StrategiesForNativeStack {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ConnectionRequestResult requestResult) {
            super(requestResult, "Connection redirected by redirect rule, the redirect address: " + requestResult.getRedirectAddress() + ", traffic " + (!requestResult.isForceDirectConnection() ? "allowed" : "not allowed") + " to be routed through the proxy", null);
            Intrinsics3.m34267g(requestResult, "requestResult");
        }
    }

    /* JADX INFO: renamed from: y1.i$g */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ly1/i$g;", "Ly1/i;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c */
        public static final g f42020c = new g();

        /* JADX WARN: Illegal instructions before constructor call */
        public g() {
            ConnectionRequestResult BYPASS = ConnectionRequestResult.BYPASS;
            Intrinsics3.m34266f(BYPASS, "BYPASS");
            super(BYPASS, "Connection to AdGuard DNS should be bypassed if no redirect rule found", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$h */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Ly1/i$h;", "Ly1/i;", "Lcom/adguard/filter/NativeFilterRule;", "filterRule", "", "throughOutboundProxy", "<init>", "(Lcom/adguard/filter/NativeFilterRule;Z)V", "c", "Lcom/adguard/filter/NativeFilterRule;", "getFilterRule", "()Lcom/adguard/filter/NativeFilterRule;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final NativeFilterRule filterRule;

        /* JADX WARN: Illegal instructions before constructor call */
        public h(NativeFilterRule filterRule, boolean z9) {
            Intrinsics3.m34267g(filterRule, "filterRule");
            ConnectionRequestResult connectionRequestResultBypass = ConnectionRequestResult.bypass(!z9);
            Intrinsics3.m34266f(connectionRequestResultBypass, "bypass(...)");
            super(connectionRequestResultBypass, "Connection whitelisted by the rule '" + filterRule + "', traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through the outbound proxy", null);
            this.filterRule = filterRule;
        }
    }

    /* JADX INFO: renamed from: y1.i$i */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ly1/i$i;", "Ly1/i;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class i extends StrategiesForNativeStack {
        /* JADX WARN: Illegal instructions before constructor call */
        public i(boolean z9) {
            ConnectionRequestResult connectionRequestResultBypass = ConnectionRequestResult.bypass(!z9);
            Intrinsics3.m34266f(connectionRequestResultBypass, "bypass(...)");
            super(connectionRequestResultBypass, "Dest address is null, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through the outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$j */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\b\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Ly1/i$j;", "Ly1/i;", "", "uid", "LH/w;", "firewallBlockingStrategy", "<init>", "(ILH/w;)V", "c", "I", "getUid", "()I", DateTokenConverter.CONVERTER_KEY, "LH/w;", "()LH/w;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class j extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final AbstractC0712w firewallBlockingStrategy;

        /* JADX WARN: Illegal instructions before constructor call */
        public j(int i10, AbstractC0712w firewallBlockingStrategy) {
            Intrinsics3.m34267g(firewallBlockingStrategy, "firewallBlockingStrategy");
            ConnectionRequestResult REJECT = ConnectionRequestResult.REJECT;
            Intrinsics3.m34266f(REJECT, "REJECT");
            super(REJECT, "Firewall blocked the connection " + i10 + ", network type is " + firewallBlockingStrategy.getNetworkType() + ", the Firewall's reason: [" + firewallBlockingStrategy.getReason() + "]", null);
            this.uid = i10;
            this.firewallBlockingStrategy = firewallBlockingStrategy;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final AbstractC0712w getFirewallBlockingStrategy() {
            return this.firewallBlockingStrategy;
        }
    }

    /* JADX INFO: renamed from: y1.i$k */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ly1/i$k;", "Ly1/i;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class k extends StrategiesForNativeStack {
        /* JADX WARN: Illegal instructions before constructor call */
        public k(boolean z9) {
            ConnectionRequestResult connectionRequestResultBypass = ConnectionRequestResult.bypass(!z9);
            Intrinsics3.m34266f(connectionRequestResultBypass, "bypass(...)");
            super(connectionRequestResultBypass, "Nothing of the protection configuration is applied, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through the outbound proxy", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$l */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ly1/i$l;", "Ly1/i;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class l extends StrategiesForNativeStack {

        /* JADX INFO: renamed from: c */
        public static final l f42024c = new l();

        /* JADX WARN: Illegal instructions before constructor call */
        public l() {
            ConnectionRequestResult REJECT = ConnectionRequestResult.REJECT;
            Intrinsics3.m34266f(REJECT, "REJECT");
            super(REJECT, "Open connections limit is maxed out", null);
        }
    }

    /* JADX INFO: renamed from: y1.i$m */
    /* JADX INFO: compiled from: StrategiesForNativeStack.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ly1/i$m;", "Ly1/i;", "", "throughOutboundProxy", "<init>", "(Z)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class m extends StrategiesForNativeStack {
        /* JADX WARN: Illegal instructions before constructor call */
        public m(boolean z9) {
            ConnectionRequestResult connectionRequestResultBypass = ConnectionRequestResult.bypass(!z9);
            Intrinsics3.m34266f(connectionRequestResultBypass, "bypass(...)");
            super(connectionRequestResultBypass, "Traffic must not be filtered for this app, traffic " + (z9 ? "allowed" : "not allowed") + " to be routed through the outbound proxy", null);
        }
    }

    public /* synthetic */ StrategiesForNativeStack(ConnectionRequestResult connectionRequestResult, String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(connectionRequestResult, str);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getReason() {
        return this.reason;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final ConnectionRequestResult getRequestResult() {
        return this.requestResult;
    }

    public StrategiesForNativeStack(ConnectionRequestResult connectionRequestResult, String str) {
        this.requestResult = connectionRequestResult;
        this.reason = str;
    }
}
