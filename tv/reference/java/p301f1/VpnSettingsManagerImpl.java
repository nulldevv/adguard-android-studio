package p301f1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import p290e0.VpnSettingsImpExData;
import p441t1.VpnServiceSettingsStorage;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f1.b, reason: use source file name */
/* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010#\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010&\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010 \"\u0004\b%\u0010\"R$\u0010)\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b'\u0010 \"\u0004\b(\u0010\"R$\u0010,\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00178V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010\u001a\"\u0004\b+\u0010\u001cR$\u0010/\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u001e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"¨\u00060"}, m19802d2 = {"Lf1/b;", "Lf1/a;", "Lt1/Y;", "storage", "<init>", "(Lt1/Y;)V", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Lf1/a$a;", "z1", "(Lcom/adguard/android/storage/RoutingMode;)Lf1/a$a;", "Le0/a;", "z0", "()Le0/a;", "c", "Lt1/Y;", DateTokenConverter.CONVERTER_KEY, "Lf1/a$a;", "defaults", "", "U1", "()I", "mtu", "", "value", "S1", "()Ljava/lang/String;", "setIpv4Address", "(Ljava/lang/String;)V", "ipv4Address", "", "n", "()Z", "G1", "(Z)V", "includeGateway", "R1", "setForceIPv4DefaultRoute", "forceIPv4DefaultRoute", "O0", "setForceIPv4ComplexRoute", "forceIPv4ComplexRoute", "T1", "setIpv6Address", "ipv6Address", "X", "f1", "writePcap", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class VpnSettingsManagerImpl implements VpnSettingsManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final VpnServiceSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final VpnSettingsManager.ParamsForProtection defaults;

    public VpnSettingsManagerImpl(VpnServiceSettingsStorage storage) {
        Intrinsics.m19859f(storage, "storage");
        this.storage = storage;
        this.defaults = new VpnSettingsManager.ParamsForProtection(9000, "172.18.11.218", true, false, false, "2001:db8:ad:0:ff::", false);
    }

    @Override // p301f1.VpnSettingsManager
    /* JADX INFO: renamed from: G1 */
    public void mo14798G1(boolean z9) {
        this.storage.mo24449b(Boolean.valueOf(z9));
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m14810O0() {
        Boolean boolMo24448a = this.storage.mo24448a();
        return boolMo24448a != null ? boolMo24448a.booleanValue() : this.defaults.getForceIPv4ComplexRoute();
    }

    /* JADX INFO: renamed from: R1 */
    public boolean m14811R1() {
        Boolean boolMo24453f = this.storage.mo24453f();
        return boolMo24453f != null ? boolMo24453f.booleanValue() : this.defaults.getForceIPv4DefaultRoute();
    }

    /* JADX INFO: renamed from: S1 */
    public String m14812S1() {
        String strMo24452e = this.storage.mo24452e();
        return strMo24452e == null ? this.defaults.getIpv4Address() : strMo24452e;
    }

    /* JADX INFO: renamed from: T1 */
    public String m14813T1() {
        String strMo24451d = this.storage.mo24451d();
        return strMo24451d == null ? this.defaults.getIpv6Address() : strMo24451d;
    }

    /* JADX INFO: renamed from: U1 */
    public int m14814U1() {
        Integer numMo24450c = this.storage.mo24450c();
        return numMo24450c != null ? numMo24450c.intValue() : this.defaults.getMtu();
    }

    @Override // p301f1.VpnSettingsManager
    /* JADX INFO: renamed from: X */
    public boolean mo14799X() {
        Boolean boolMo24447X = this.storage.mo24447X();
        return boolMo24447X != null ? boolMo24447X.booleanValue() : this.defaults.getWritePcap();
    }

    @Override // p301f1.VpnSettingsManager
    /* JADX INFO: renamed from: f1 */
    public void mo14800f1(boolean z9) {
        this.storage.mo24454g(Boolean.valueOf(z9));
    }

    @Override // p301f1.VpnSettingsManager
    /* JADX INFO: renamed from: n */
    public boolean mo14801n() {
        Boolean boolMo24455n = this.storage.mo24455n();
        return boolMo24455n != null ? boolMo24455n.booleanValue() : this.defaults.getIncludeGateway();
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: z0, reason: merged with bridge method [inline-methods] */
    public VpnSettingsImpExData mo44P1() {
        return new VpnSettingsImpExData(Integer.valueOf(m14814U1()), m14812S1(), Boolean.valueOf(mo14801n()), Boolean.valueOf(m14811R1()), Boolean.valueOf(m14810O0()), m14813T1(), Boolean.valueOf(mo14799X()));
    }

    @Override // p301f1.VpnSettingsManager
    /* JADX INFO: renamed from: z1 */
    public VpnSettingsManager.ParamsForProtection mo14802z1(RoutingMode routingMode) {
        Intrinsics.m19859f(routingMode, "routingMode");
        VpnSettingsManager.ParamsForProtection paramsForProtection = new VpnSettingsManager.ParamsForProtection(m14814U1(), m14812S1(), mo14801n(), m14811R1(), m14810O0(), m14813T1(), mo14799X());
        if (routingMode == RoutingMode.LocalVpn) {
            return paramsForProtection;
        }
        return null;
    }
}
