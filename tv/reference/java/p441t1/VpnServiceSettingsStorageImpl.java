package p441t1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t1.Z, reason: use source file name */
/* JADX INFO: compiled from: VpnServiceSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0017\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R.\u0010\u001e\u001a\u0004\u0018\u00010\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\n\u0010\u001dR.\u0010!\u001a\u0004\u0018\u00010\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001f\u0010\u001c\"\u0004\b \u0010\u001dR.\u0010#\u001a\u0004\u0018\u00010\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u0006\u0010\u001c\"\u0004\b\"\u0010\u001dR.\u0010&\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b%\u0010\u0016R.\u0010)\u001a\u0004\u0018\u00010\u00182\b\u0010\t\u001a\u0004\u0018\u00010\u00188V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b'\u0010\u001a\u001a\u0004\b(\u0010\u001c\"\u0004\b$\u0010\u001d¨\u0006*"}, m19802d2 = {"Lt1/Z;", "Lt1/Y;", "Lr3/b;", "prefsAdapter", "<init>", "(Lr3/b;)V", "a", "Lr3/b;", "", "value", "b", "Ljava/lang/Integer;", "c", "()Ljava/lang/Integer;", "setMtu", "(Ljava/lang/Integer;)V", "mtu", "", "Ljava/lang/String;", "e", "()Ljava/lang/String;", "setIpv4Address", "(Ljava/lang/String;)V", "ipv4Address", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "n", "()Ljava/lang/Boolean;", "(Ljava/lang/Boolean;)V", "includeGateway", "f", "setForceIPv4DefaultRoute", "forceIPv4DefaultRoute", "setForceIPv4ComplexRoute", "forceIPv4ComplexRoute", "g", "setIpv6Address", "ipv6Address", "h", "X", "writePcap", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class VpnServiceSettingsStorageImpl implements VpnServiceSettingsStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Integer mtu;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String ipv4Address;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Boolean includeGateway;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Boolean forceIPv4DefaultRoute;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Boolean forceIPv4ComplexRoute;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public String ipv6Address;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Boolean writePcap;

    public VpnServiceSettingsStorageImpl(PreferencesAdapter prefsAdapter) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: X */
    public Boolean mo24447X() {
        return this.prefsAdapter.mo18780a(StorageKey2.WritePcap, this.writePcap);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: a */
    public Boolean mo24448a() {
        return this.prefsAdapter.mo18780a(StorageKey2.ForceIPv4ComplexRoute, this.forceIPv4ComplexRoute);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo24449b(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.IncludeGateway, bool);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: c */
    public Integer mo24450c() {
        return this.prefsAdapter.mo18795p(StorageKey2.Mtu, this.mtu);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: d */
    public String mo24451d() {
        return this.prefsAdapter.mo18782c(StorageKey2.IPv6Address, this.ipv6Address);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: e */
    public String mo24452e() {
        return this.prefsAdapter.mo18782c(StorageKey2.IPv4Address, this.ipv4Address);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: f */
    public Boolean mo24453f() {
        return this.prefsAdapter.mo18780a(StorageKey2.ForceIPv4DefaultRoute, this.forceIPv4DefaultRoute);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: g */
    public void mo24454g(Boolean bool) {
        this.prefsAdapter.mo18796q(StorageKey2.WritePcap, bool);
    }

    @Override // p441t1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: n */
    public Boolean mo24455n() {
        return this.prefsAdapter.mo18780a(StorageKey2.IncludeGateway, this.includeGateway);
    }
}
