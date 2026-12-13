package p081I0;

import com.adguard.corelibs.proxy.ProxyUtils;
import java.util.List;
import java.util.Map;
import p276b0.OutboundProxySettingsImpexParamsApplier;
import p276b0.OutboundProxySettingsImpexParamsProvider;
import p407m3.Future;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: I0.d, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxyManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0002F\u0006J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0003H&¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H&¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0017H&¢\u0006\u0004\b\u001b\u0010\u0019J\u0013\u0010\u001c\u001a\u0006\u0012\u0002\b\u00030\u0012H&¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0017H&¢\u0006\u0004\b\u001e\u0010\u0019J\u001f\u0010!\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010 \u001a\u00020\bH&¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u00172\u0006\u0010\u001f\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0003H&¢\u0006\u0004\b$\u0010%J#\u0010'\u001a\u0006\u0012\u0002\b\u00030\u00122\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b'\u0010(J)\u0010+\u001a\u0006\u0012\u0002\b\u00030\u00122\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0)2\u0006\u0010&\u001a\u00020\u0003H&¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0017H&¢\u0006\u0004\b-\u0010\u0019J\u000f\u0010.\u001a\u00020\u0003H&¢\u0006\u0004\b.\u0010\u000eJ\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010\u001f\u001a\u00020\nH&¢\u0006\u0004\b0\u00101R\u0016\u00104\u001a\u0004\u0018\u00010\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b2\u00103R\u001c\u00108\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b5\u0010\u000e\"\u0004\b6\u00107R\u001c\u0010;\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b9\u0010\u000e\"\u0004\b:\u00107R\"\u0010@\u001a\b\u0012\u0004\u0012\u00020\n0)8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001e\u0010E\u001a\u0004\u0018\u00010\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006G"}, m34209d2 = {"LI0/d;", "Lb0/c;", "Lb0/b;", "", "integrationEnabled", "LI0/d$b;", "b", "(Z)LI0/d$b;", "", "id", "LI0/c;", "N7", "(I)LI0/c;", "F4", "()Z", "uid", "S4", "(I)Z", "Lm3/s;", "V8", "(I)Lm3/s;", "n9", "(I)I", "Le7/E;", "n6", "()V", "Ea", "C4", "f6", "()Lm3/s;", "Ma", "outboundProxy", "position", "O6", "(LI0/c;I)V", "select", "E7", "(LI0/c;Z)V", "processThroughOutboundProxy", "j9", "(IZ)Lm3/s;", "", "uids", "S6", "(Ljava/util/List;Z)Lm3/s;", "Va", "f4", "Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;", "P4", "(LI0/c;)Lcom/adguard/corelibs/proxy/ProxyUtils$TestProxyStatus;", "h5", "()LI0/c;", "selectedProxy", "k", "Ga", "(Z)V", "allowToFilterDnsRequests", "f0", "s8", "outboundProxyEnabled", "p2", "()Ljava/util/List;", "setProxies", "(Ljava/util/List;)V", "proxies", "getSelectedProxyId", "()Ljava/lang/Integer;", "w1", "(Ljava/lang/Integer;)V", "selectedProxyId", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface OutboundProxyManager extends OutboundProxySettingsImpexParamsProvider, OutboundProxySettingsImpexParamsApplier {

    /* JADX INFO: renamed from: I0.d$a */
    /* JADX INFO: compiled from: OutboundProxyManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"LI0/d$a;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f3420a = new a();
    }

    /* JADX INFO: renamed from: I0.d$b, reason: from toString */
    /* JADX INFO: compiled from: OutboundProxyManager.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LI0/d$b;", "", "LI0/d$b$a;", "outboundProxyParams", "", "", "LI0/g;", "outboundProxyPermissions", "<init>", "(LI0/d$b$a;Ljava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI0/d$b$a;", "()LI0/d$b$a;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final OutboundProxyParams outboundProxyParams;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Map<Integer, OutboundProxyPermissionBundle> outboundProxyPermissions;

        /* JADX INFO: renamed from: I0.d$b$a, reason: from toString */
        /* JADX INFO: compiled from: OutboundProxyManager.kt */
        @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LI0/d$b$a;", "", "LI0/c;", "selectedOutboundProxy", "<init>", "(LI0/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LI0/c;", "()LI0/c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class OutboundProxyParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final OutboundProxy selectedOutboundProxy;

            public OutboundProxyParams(OutboundProxy selectedOutboundProxy) {
                Intrinsics3.m34267g(selectedOutboundProxy, "selectedOutboundProxy");
                this.selectedOutboundProxy = selectedOutboundProxy;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final OutboundProxy getSelectedOutboundProxy() {
                return this.selectedOutboundProxy;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OutboundProxyParams) && Intrinsics3.m34262b(this.selectedOutboundProxy, ((OutboundProxyParams) other).selectedOutboundProxy);
            }

            public int hashCode() {
                return this.selectedOutboundProxy.hashCode();
            }

            public String toString() {
                return "OutboundProxyParams(selectedOutboundProxy=" + this.selectedOutboundProxy + ")";
            }
        }

        public ParamsForProtection(OutboundProxyParams outboundProxyParams, Map<Integer, OutboundProxyPermissionBundle> outboundProxyPermissions) {
            Intrinsics3.m34267g(outboundProxyPermissions, "outboundProxyPermissions");
            this.outboundProxyParams = outboundProxyParams;
            this.outboundProxyPermissions = outboundProxyPermissions;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OutboundProxyParams getOutboundProxyParams() {
            return this.outboundProxyParams;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, OutboundProxyPermissionBundle> m4587b() {
            return this.outboundProxyPermissions;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return Intrinsics3.m34262b(this.outboundProxyParams, paramsForProtection.outboundProxyParams) && Intrinsics3.m34262b(this.outboundProxyPermissions, paramsForProtection.outboundProxyPermissions);
        }

        public int hashCode() {
            OutboundProxyParams outboundProxyParams = this.outboundProxyParams;
            return ((outboundProxyParams == null ? 0 : outboundProxyParams.hashCode()) * 31) + this.outboundProxyPermissions.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(outboundProxyParams=" + this.outboundProxyParams + ", outboundProxyPermissions=" + this.outboundProxyPermissions + ")";
        }
    }

    /* JADX INFO: renamed from: C4 */
    void mo4561C4();

    /* JADX INFO: renamed from: E7 */
    void mo4562E7(OutboundProxy outboundProxy, boolean select);

    /* JADX INFO: renamed from: Ea */
    void mo4563Ea();

    /* JADX INFO: renamed from: F4 */
    boolean mo4564F4();

    /* JADX INFO: renamed from: Ga */
    void mo4565Ga(boolean z9);

    /* JADX INFO: renamed from: Ma */
    void mo4566Ma();

    /* JADX INFO: renamed from: N7 */
    OutboundProxy mo4567N7(int id);

    /* JADX INFO: renamed from: O6 */
    void mo4568O6(OutboundProxy outboundProxy, int position);

    /* JADX INFO: renamed from: P4 */
    ProxyUtils.TestProxyStatus mo4569P4(OutboundProxy outboundProxy);

    /* JADX INFO: renamed from: S4 */
    boolean mo4570S4(int uid);

    /* JADX INFO: renamed from: S6 */
    Future<?> mo4571S6(List<Integer> uids, boolean processThroughOutboundProxy);

    /* JADX INFO: renamed from: V8 */
    Future<?> mo4572V8(int uid);

    /* JADX INFO: renamed from: Va */
    void mo4573Va();

    /* JADX INFO: renamed from: b */
    ParamsForProtection mo4574b(boolean integrationEnabled);

    /* JADX INFO: renamed from: f0 */
    boolean mo4575f0();

    /* JADX INFO: renamed from: f4 */
    boolean mo4576f4();

    /* JADX INFO: renamed from: f6 */
    Future<?> mo4577f6();

    /* JADX INFO: renamed from: h5 */
    OutboundProxy mo4578h5();

    /* JADX INFO: renamed from: j9 */
    Future<?> mo4579j9(int uid, boolean processThroughOutboundProxy);

    /* JADX INFO: renamed from: k */
    boolean mo4580k();

    /* JADX INFO: renamed from: n6 */
    void mo4581n6();

    /* JADX INFO: renamed from: n9 */
    int mo4582n9(int id);

    /* JADX INFO: renamed from: p2 */
    List<OutboundProxy> mo4583p2();

    /* JADX INFO: renamed from: s8 */
    void mo4584s8(boolean z9);

    /* JADX INFO: renamed from: w1 */
    void mo4585w1(Integer num);
}
