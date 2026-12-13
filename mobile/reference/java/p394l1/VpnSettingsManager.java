package p394l1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import p360i0.VpnSettingsImpexParamsApplier;
import p360i0.VpnSettingsImpexParamsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l1.a, reason: use source file name */
/* JADX INFO: compiled from: VpnSettingsManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u00013J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH&¢\u0006\u0004\b\r\u0010\nJ\u000f\u0010\u000e\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\nJ\u000f\u0010\u000f\u001a\u00020\bH&¢\u0006\u0004\b\u000f\u0010\nJ\u000f\u0010\u0010\u001a\u00020\bH&¢\u0006\u0004\b\u0010\u0010\nJ\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0016H&¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0016H&¢\u0006\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00118&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u001c\u0010!\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001c\u0010'\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010,\u001a\u00020\u00168&@&X¦\u000e¢\u0006\f\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010/\u001a\u00020\u00168&@&X¦\u000e¢\u0006\f\u001a\u0004\b-\u0010)\"\u0004\b.\u0010+R\u001c\u00102\u001a\u00020\u00138&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u0010\u001e\"\u0004\b1\u0010 ¨\u00064"}, m34209d2 = {"Ll1/a;", "Li0/c;", "Li0/b;", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Ll1/a$a;", "d9", "(Lcom/adguard/android/storage/RoutingMode;)Ll1/a$a;", "Le7/E;", "W6", "()V", "q9", "W4", "G4", "ga", "ya", "t8", "", "value", "", "M7", "(Ljava/lang/Integer;)Z", "", "h4", "(Ljava/lang/String;)Z", "q6", "m0", "()I", "mtu", "l", "()Z", "y4", "(Z)V", "forceIPv4ComplexRoute", "v2", "w8", "forceIPv4DefaultRoute", "Q", "xa", "includeGateway", "l2", "()Ljava/lang/String;", "setIpv4Address", "(Ljava/lang/String;)V", "ipv4Address", "z0", "setIpv6Address", "ipv6Address", "u2", "z7", "writePcap", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface VpnSettingsManager extends VpnSettingsImpexParamsProvider, VpnSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: l1.a$a, reason: from toString */
    /* JADX INFO: compiled from: VpnSettingsManager.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0017\u0010\n\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001e\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001d¨\u0006 "}, m34209d2 = {"Ll1/a$a;", "", "", "mtu", "", "ipv4Address", "", "includeGateway", "forceIPv4DefaultRoute", "forceIPv4ComplexRoute", "ipv6Address", "writePcap", "<init>", "(ILjava/lang/String;ZZZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "f", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "Z", "()Z", "e", "g", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        public ParamsForProtection(int i10, String ipv4Address, boolean z9, boolean z10, boolean z11, String ipv6Address, boolean z12) {
            Intrinsics3.m34267g(ipv4Address, "ipv4Address");
            Intrinsics3.m34267g(ipv6Address, "ipv6Address");
            this.mtu = i10;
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
            return this.mtu == paramsForProtection.mtu && Intrinsics3.m34262b(this.ipv4Address, paramsForProtection.ipv4Address) && this.includeGateway == paramsForProtection.includeGateway && this.forceIPv4DefaultRoute == paramsForProtection.forceIPv4DefaultRoute && this.forceIPv4ComplexRoute == paramsForProtection.forceIPv4ComplexRoute && Intrinsics3.m34262b(this.ipv6Address, paramsForProtection.ipv6Address) && this.writePcap == paramsForProtection.writePcap;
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

    /* JADX INFO: renamed from: G4 */
    void mo34308G4();

    /* JADX INFO: renamed from: M7 */
    boolean mo34309M7(Integer value);

    /* JADX INFO: renamed from: Q */
    boolean mo34310Q();

    /* JADX INFO: renamed from: W4 */
    void mo34311W4();

    /* JADX INFO: renamed from: W6 */
    void mo34312W6();

    /* JADX INFO: renamed from: d9 */
    ParamsForProtection mo34313d9(RoutingMode routingMode);

    /* JADX INFO: renamed from: ga */
    void mo34314ga();

    /* JADX INFO: renamed from: h4 */
    boolean mo34315h4(String value);

    /* JADX INFO: renamed from: l */
    boolean mo34316l();

    /* JADX INFO: renamed from: l2 */
    String mo34317l2();

    /* JADX INFO: renamed from: m0 */
    int mo34318m0();

    /* JADX INFO: renamed from: q6 */
    boolean mo34319q6(String value);

    /* JADX INFO: renamed from: q9 */
    void mo34320q9();

    /* JADX INFO: renamed from: t8 */
    void mo34321t8();

    /* JADX INFO: renamed from: u2 */
    boolean mo34322u2();

    /* JADX INFO: renamed from: v2 */
    boolean mo34323v2();

    /* JADX INFO: renamed from: w8 */
    void mo34324w8(boolean z9);

    /* JADX INFO: renamed from: xa */
    void mo34325xa(boolean z9);

    /* JADX INFO: renamed from: y4 */
    void mo34326y4(boolean z9);

    /* JADX INFO: renamed from: ya */
    void mo34327ya();

    /* JADX INFO: renamed from: z0 */
    String mo34328z0();

    /* JADX INFO: renamed from: z7 */
    void mo34329z7(boolean z9);
}
