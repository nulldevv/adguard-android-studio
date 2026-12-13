package p290e0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: VpnSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0017\b\u0086\b\u0018\u0000 /2\u00020\u0001:\u0001\u0013BM\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012Jd\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b,\u0010\u0016R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b-\u0010$\u001a\u0004\b.\u0010&¨\u00060"}, m19802d2 = {"Le0/a;", "La3/b;", "", "mtu", "", "ipv4Address", "", "includeGateway", "forceIPv4DefaultRoute", "forceIPv4ComplexRoute", "ipv6Address", "writePcap", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;)Le0/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "Ljava/lang/Boolean;", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Boolean;", "k", "c", "l", "b", "m", "f", "n", "h", "o", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class VpnSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer mtu;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String ipv4Address;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean includeGateway;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean forceIPv4DefaultRoute;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean forceIPv4ComplexRoute;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public final String ipv6Address;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean writePcap;

    /* JADX INFO: renamed from: e0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VpnSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Le0/a$a;", "La3/a;", "Le0/a;", "<init>", "()V", "c", "()Le0/a;", "Lf3/a;", "view", "b", "(Lf3/a;)Le0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<VpnSettingsImpExData> {
        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public VpnSettingsImpExData mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new VpnSettingsImpExData(view.mo10208b(DataKey.VpnMtu.getIdentifier()), view.mo10221o(DataKey.VpnIpv4Address.getIdentifier()), view.mo10213g(DataKey.VpnIncludeGateway.getIdentifier()), view.mo10213g(DataKey.VpnForceIPv4DefaultRoute.getIdentifier()), view.mo10213g(DataKey.VpnForceIPv4ComplexRoute.getIdentifier()), view.mo10221o(DataKey.VpnIpv6Address.getIdentifier()), view.mo10213g(DataKey.VpnWritePcap.getIdentifier()));
        }

        /* JADX INFO: renamed from: c */
        public final VpnSettingsImpExData m14448c() {
            return new VpnSettingsImpExData(null, null, null, null, null, null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public VpnSettingsImpExData(Integer num, String str, Boolean bool, Boolean bool2, Boolean bool3, String str2, Boolean bool4) {
        this.mtu = num;
        this.ipv4Address = str;
        this.includeGateway = bool;
        this.forceIPv4DefaultRoute = bool2;
        this.forceIPv4ComplexRoute = bool3;
        this.ipv6Address = str2;
        this.writePcap = bool4;
    }

    /* JADX INFO: renamed from: a */
    public final VpnSettingsImpExData m14439a(Integer mtu, String ipv4Address, Boolean includeGateway, Boolean forceIPv4DefaultRoute, Boolean forceIPv4ComplexRoute, String ipv6Address, Boolean writePcap) {
        return new VpnSettingsImpExData(mtu, ipv4Address, includeGateway, forceIPv4DefaultRoute, forceIPv4ComplexRoute, ipv6Address, writePcap);
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Boolean getForceIPv4ComplexRoute() {
        return this.forceIPv4ComplexRoute;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getForceIPv4DefaultRoute() {
        return this.forceIPv4DefaultRoute;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Boolean getIncludeGateway() {
        return this.includeGateway;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIpv4Address() {
        return this.ipv4Address;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VpnSettingsImpExData)) {
            return false;
        }
        VpnSettingsImpExData vpnSettingsImpExData = (VpnSettingsImpExData) other;
        return Intrinsics.m19854a(this.mtu, vpnSettingsImpExData.mtu) && Intrinsics.m19854a(this.ipv4Address, vpnSettingsImpExData.ipv4Address) && Intrinsics.m19854a(this.includeGateway, vpnSettingsImpExData.includeGateway) && Intrinsics.m19854a(this.forceIPv4DefaultRoute, vpnSettingsImpExData.forceIPv4DefaultRoute) && Intrinsics.m19854a(this.forceIPv4ComplexRoute, vpnSettingsImpExData.forceIPv4ComplexRoute) && Intrinsics.m19854a(this.ipv6Address, vpnSettingsImpExData.ipv6Address) && Intrinsics.m19854a(this.writePcap, vpnSettingsImpExData.writePcap);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIpv6Address() {
        return this.ipv6Address;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getMtu() {
        return this.mtu;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Boolean getWritePcap() {
        return this.writePcap;
    }

    public int hashCode() {
        Integer num = this.mtu;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.ipv4Address;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.includeGateway;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.forceIPv4DefaultRoute;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.forceIPv4ComplexRoute;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.ipv6Address;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool4 = this.writePcap;
        return iHashCode6 + (bool4 != null ? bool4.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g(DataKey.VpnMtu.getIdentifier(), this.mtu);
        view.mo10236b(DataKey.VpnIpv4Address.getIdentifier(), this.ipv4Address);
        view.mo10246l(DataKey.VpnIncludeGateway.getIdentifier(), this.includeGateway);
        view.mo10246l(DataKey.VpnForceIPv4DefaultRoute.getIdentifier(), this.forceIPv4DefaultRoute);
        view.mo10246l(DataKey.VpnForceIPv4ComplexRoute.getIdentifier(), this.forceIPv4ComplexRoute);
        view.mo10236b(DataKey.VpnIpv6Address.getIdentifier(), this.ipv6Address);
        view.mo10246l(DataKey.VpnWritePcap.getIdentifier(), this.writePcap);
    }

    public String toString() {
        return "VpnSettingsImpExData(mtu=" + this.mtu + ", ipv4Address=" + this.ipv4Address + ", includeGateway=" + this.includeGateway + ", forceIPv4DefaultRoute=" + this.forceIPv4DefaultRoute + ", forceIPv4ComplexRoute=" + this.forceIPv4ComplexRoute + ", ipv6Address=" + this.ipv6Address + ", writePcap=" + this.writePcap + ")";
    }
}
