package p042E1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p430o4.PreferencesAdapter;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: E1.Z, reason: use source file name */
/* JADX INFO: compiled from: VpnServiceSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R.\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0018\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R.\u0010 \u001a\u0004\u0018\u00010\u00192\b\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR.\u0010$\u001a\u0004\u0018\u00010\u00192\b\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001b\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR.\u0010(\u001a\u0004\u0018\u00010\u00192\b\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001b\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR.\u0010,\u001a\u0004\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00118V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0013\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R.\u00100\u001a\u0004\u0018\u00010\u00192\b\u0010\t\u001a\u0004\u0018\u00010\u00198V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b-\u0010\u001b\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001f¨\u00061"}, m34209d2 = {"LE1/Z;", "LE1/Y;", "Lo4/b;", "prefsAdapter", "<init>", "(Lo4/b;)V", "a", "Lo4/b;", "", "value", "b", "Ljava/lang/Integer;", "m0", "()Ljava/lang/Integer;", "y2", "(Ljava/lang/Integer;)V", "mtu", "", "c", "Ljava/lang/String;", "l2", "()Ljava/lang/String;", "A2", "(Ljava/lang/String;)V", "ipv4Address", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Boolean;", "Q", "()Ljava/lang/Boolean;", "w2", "(Ljava/lang/Boolean;)V", "includeGateway", "e", "v2", "B2", "forceIPv4DefaultRoute", "f", "l", "x2", "forceIPv4ComplexRoute", "g", "z0", "z2", "ipv6Address", "h", "u2", "C2", "writePcap", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
        Intrinsics3.m34267g(prefsAdapter, "prefsAdapter");
        this.prefsAdapter = prefsAdapter;
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: A2 */
    public void mo2506A2(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.IPv4Address, str);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: B2 */
    public void mo2507B2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ForceIPv4DefaultRoute, bool);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: C2 */
    public void mo2508C2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.WritePcap, bool);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: Q */
    public Boolean mo2509Q() {
        return this.prefsAdapter.mo9397s(StorageKey2.IncludeGateway, this.includeGateway);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: l */
    public Boolean mo2510l() {
        return this.prefsAdapter.mo9397s(StorageKey2.ForceIPv4ComplexRoute, this.forceIPv4ComplexRoute);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: l2 */
    public String mo2511l2() {
        return this.prefsAdapter.mo9392n(StorageKey2.IPv4Address, this.ipv4Address);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: m0 */
    public Integer mo2512m0() {
        return this.prefsAdapter.mo9386h(StorageKey2.Mtu, this.mtu);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: u2 */
    public Boolean mo2513u2() {
        return this.prefsAdapter.mo9397s(StorageKey2.WritePcap, this.writePcap);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: v2 */
    public Boolean mo2514v2() {
        return this.prefsAdapter.mo9397s(StorageKey2.ForceIPv4DefaultRoute, this.forceIPv4DefaultRoute);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: w2 */
    public void mo2515w2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.IncludeGateway, bool);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: x2 */
    public void mo2516x2(Boolean bool) {
        this.prefsAdapter.mo9391m(StorageKey2.ForceIPv4ComplexRoute, bool);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: y2 */
    public void mo2517y2(Integer num) {
        this.prefsAdapter.mo9398t(StorageKey2.Mtu, num);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: z0 */
    public String mo2518z0() {
        return this.prefsAdapter.mo9392n(StorageKey2.IPv6Address, this.ipv6Address);
    }

    @Override // p042E1.VpnServiceSettingsStorage
    /* JADX INFO: renamed from: z2 */
    public void mo2519z2(String str) {
        this.prefsAdapter.mo9388j(StorageKey2.IPv6Address, str);
    }
}
