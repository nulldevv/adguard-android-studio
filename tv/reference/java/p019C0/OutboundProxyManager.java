package p019C0;

import java.util.Map;
import p207X.OutboundProxySettingsImpexParamsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C0.d, reason: use source file name */
/* JADX INFO: compiled from: OutboundProxyManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0002\u0014\u0006J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001c\u0010\u0013\u001a\u00020\u00038&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m19802d2 = {"LC0/d;", "LX/b;", "", "", "integrationEnabled", "LC0/d$b;", "b", "(Z)LC0/d$b;", "Lm6/E;", "J1", "()V", "LC0/c;", "E0", "()LC0/c;", "selectedProxy", "s", "()Z", "s1", "(Z)V", "outboundProxyEnabled", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface OutboundProxyManager extends OutboundProxySettingsImpexParamsProvider {

    /* JADX INFO: renamed from: C0.d$a */
    /* JADX INFO: compiled from: OutboundProxyManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LC0/d$a;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f399a = new a();
    }

    /* JADX INFO: renamed from: C0.d$b, reason: from toString */
    /* JADX INFO: compiled from: OutboundProxyManager.kt */
    @Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m19802d2 = {"LC0/d$b;", "", "LC0/d$b$a;", "outboundProxyParams", "", "", "LC0/f;", "outboundProxyPermissions", "<init>", "(LC0/d$b$a;Ljava/util/Map;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC0/d$b$a;", "()LC0/d$b$a;", "b", "Ljava/util/Map;", "()Ljava/util/Map;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final OutboundProxyParams outboundProxyParams;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Map<Integer, OutboundProxyPermissionBundle> outboundProxyPermissions;

        /* JADX INFO: renamed from: C0.d$b$a, reason: from toString */
        /* JADX INFO: compiled from: OutboundProxyManager.kt */
        @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LC0/d$b$a;", "", "LC0/c;", "selectedOutboundProxy", "<init>", "(LC0/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC0/c;", "()LC0/c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final /* data */ class OutboundProxyParams {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final OutboundProxy selectedOutboundProxy;

            public OutboundProxyParams(OutboundProxy selectedOutboundProxy) {
                Intrinsics.m19859f(selectedOutboundProxy, "selectedOutboundProxy");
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
                return (other instanceof OutboundProxyParams) && Intrinsics.m19854a(this.selectedOutboundProxy, ((OutboundProxyParams) other).selectedOutboundProxy);
            }

            public int hashCode() {
                return this.selectedOutboundProxy.hashCode();
            }

            public String toString() {
                return "OutboundProxyParams(selectedOutboundProxy=" + this.selectedOutboundProxy + ")";
            }
        }

        public ParamsForProtection(OutboundProxyParams outboundProxyParams, Map<Integer, OutboundProxyPermissionBundle> outboundProxyPermissions) {
            Intrinsics.m19859f(outboundProxyPermissions, "outboundProxyPermissions");
            this.outboundProxyParams = outboundProxyParams;
            this.outboundProxyPermissions = outboundProxyPermissions;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final OutboundProxyParams getOutboundProxyParams() {
            return this.outboundProxyParams;
        }

        /* JADX INFO: renamed from: b */
        public final Map<Integer, OutboundProxyPermissionBundle> m524b() {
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
            return Intrinsics.m19854a(this.outboundProxyParams, paramsForProtection.outboundProxyParams) && Intrinsics.m19854a(this.outboundProxyPermissions, paramsForProtection.outboundProxyPermissions);
        }

        public int hashCode() {
            OutboundProxyParams outboundProxyParams = this.outboundProxyParams;
            return ((outboundProxyParams == null ? 0 : outboundProxyParams.hashCode()) * 31) + this.outboundProxyPermissions.hashCode();
        }

        public String toString() {
            return "ParamsForProtection(outboundProxyParams=" + this.outboundProxyParams + ", outboundProxyPermissions=" + this.outboundProxyPermissions + ")";
        }
    }

    /* JADX INFO: renamed from: E0 */
    OutboundProxy mo518E0();

    /* JADX INFO: renamed from: J1 */
    void mo519J1();

    /* JADX INFO: renamed from: b */
    ParamsForProtection mo520b(boolean integrationEnabled);

    /* JADX INFO: renamed from: s */
    boolean mo521s();

    /* JADX INFO: renamed from: s1 */
    void mo522s1(boolean z9);
}
