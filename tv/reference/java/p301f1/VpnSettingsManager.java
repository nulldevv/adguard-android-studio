package p301f1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import p290e0.VpnSettingsImpexParamsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f1.a, reason: use source file name */
/* JADX INFO: compiled from: VpnSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0011J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\r\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0010\u001a\u00020\b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u0012"}, m19802d2 = {"Lf1/a;", "Le0/b;", "", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lf1/a$a;", "z1", "(Lcom/adguard/android/storage/RoutingMode;)Lf1/a$a;", "", "n", "()Z", "G1", "(Z)V", "includeGateway", "X", "f1", "writePcap", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface VpnSettingsManager extends VpnSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: f1.a$a, reason: from toString */
    /* JADX INFO: compiled from: VpnSettingsManager.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, m19802d2 = {"Lf1/a$a;", "", "", "mtu", "", "ipv4Address", "", "includeGateway", "forceIPv4DefaultRoute", "forceIPv4ComplexRoute", "ipv6Address", "writePcap", "<init>", "(ILjava/lang/String;ZZZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "Z", "()Z", "e", "g", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class ParamsForProtection {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final int mtu;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String ipv4Address;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean includeGateway;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean forceIPv4DefaultRoute;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean forceIPv4ComplexRoute;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final String ipv6Address;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        public final boolean writePcap;

        public ParamsForProtection(int i9, String ipv4Address, boolean z9, boolean z10, boolean z11, String ipv6Address, boolean z12) {
            Intrinsics.m19859f(ipv4Address, "ipv4Address");
            Intrinsics.m19859f(ipv6Address, "ipv6Address");
            this.mtu = i9;
            this.ipv4Address = ipv4Address;
            this.includeGateway = z9;
            this.forceIPv4DefaultRoute = z10;
            this.forceIPv4ComplexRoute = z11;
            this.ipv6Address = ipv6Address;
            this.writePcap = z12;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getForceIPv4ComplexRoute() {
            return this.forceIPv4ComplexRoute;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getForceIPv4DefaultRoute() {
            return this.forceIPv4DefaultRoute;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getIncludeGateway() {
            return this.includeGateway;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getIpv4Address() {
            return this.ipv4Address;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getIpv6Address() {
            return this.ipv6Address;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ParamsForProtection)) {
                return false;
            }
            ParamsForProtection paramsForProtection = (ParamsForProtection) other;
            return this.mtu == paramsForProtection.mtu && Intrinsics.m19854a(this.ipv4Address, paramsForProtection.ipv4Address) && this.includeGateway == paramsForProtection.includeGateway && this.forceIPv4DefaultRoute == paramsForProtection.forceIPv4DefaultRoute && this.forceIPv4ComplexRoute == paramsForProtection.forceIPv4ComplexRoute && Intrinsics.m19854a(this.ipv6Address, paramsForProtection.ipv6Address) && this.writePcap == paramsForProtection.writePcap;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getMtu() {
            return this.mtu;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getWritePcap() {
            return this.writePcap;
        }

        public int hashCode() {
            return (((((((((((Integer.hashCode(this.mtu) * 31) + this.ipv4Address.hashCode()) * 31) + Boolean.hashCode(this.includeGateway)) * 31) + Boolean.hashCode(this.forceIPv4DefaultRoute)) * 31) + Boolean.hashCode(this.forceIPv4ComplexRoute)) * 31) + this.ipv6Address.hashCode()) * 31) + Boolean.hashCode(this.writePcap);
        }

        public String toString() {
            return "ParamsForProtection(mtu=" + this.mtu + ", ipv4Address=" + this.ipv4Address + ", includeGateway=" + this.includeGateway + ", forceIPv4DefaultRoute=" + this.forceIPv4DefaultRoute + ", forceIPv4ComplexRoute=" + this.forceIPv4ComplexRoute + ", ipv6Address=" + this.ipv6Address + ", writePcap=" + this.writePcap + ")";
        }
    }

    /* JADX INFO: renamed from: G1 */
    void mo14798G1(boolean z9);

    /* JADX INFO: renamed from: X */
    boolean mo14799X();

    /* JADX INFO: renamed from: f1 */
    void mo14800f1(boolean z9);

    /* JADX INFO: renamed from: n */
    boolean mo14801n();

    /* JADX INFO: renamed from: z1 */
    ParamsForProtection mo14802z1(RoutingMode routingMode);
}
