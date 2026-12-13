package p394l1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import p042E1.VpnServiceSettingsStorage;
import p066G5.C0661e;
import p323e7.Unit;
import p360i0.VpnSettingsImpExData;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: l1.b, reason: use source file name */
/* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0014\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\f\u0010\rJ?\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000b0\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\tH\u0016¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\tH\u0016¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u000f\u0010#\u001a\u00020\tH\u0016¢\u0006\u0004\b#\u0010\u001fJ\u000f\u0010$\u001a\u00020\tH\u0016¢\u0006\u0004\b$\u0010\u001fJ\u000f\u0010%\u001a\u00020\tH\u0016¢\u0006\u0004\b%\u0010\u001fJ\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\t2\u0006\u0010)\u001a\u00020&H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102R$\u00108\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R$\u0010=\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010@\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b>\u0010:\"\u0004\b?\u0010<R$\u0010C\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bA\u0010:\"\u0004\bB\u0010<R$\u0010F\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u000e8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bD\u00105\"\u0004\bE\u00107R$\u0010I\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u000b8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010:\"\u0004\bH\u0010<¨\u0006J"}, m34209d2 = {"Ll1/b;", "Ll1/a;", "LE1/Y;", "storage", "<init>", "(LE1/Y;)V", "", "value", "Lkotlin/Function1;", "Le7/E;", "write", "", "U0", "(Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;)Z", "", "isValid", "z", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Z", "e2", "(Ljava/lang/Integer;)V", "M7", "(Ljava/lang/Integer;)Z", "h4", "(Ljava/lang/String;)Z", "q6", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "Ll1/a$a;", "d9", "(Lcom/adguard/android/storage/RoutingMode;)Ll1/a$a;", "ya", "()V", "G4", "W4", "q9", "W6", "ga", "t8", "Li0/a;", "R0", "()Li0/a;", "params", "D", "(Li0/a;)V", "c", "LE1/Y;", DateTokenConverter.CONVERTER_KEY, "Ll1/a$a;", "defaults", "m0", "()I", "mtu", "l2", "()Ljava/lang/String;", "K1", "(Ljava/lang/String;)V", "ipv4Address", "Q", "()Z", "xa", "(Z)V", "includeGateway", "v2", "w8", "forceIPv4DefaultRoute", "l", "y4", "forceIPv4ComplexRoute", "z0", "c2", "ipv6Address", "u2", "z7", "writePcap", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VpnSettingsManagerImpl implements VpnSettingsManager {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final VpnServiceSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final VpnSettingsManager.ParamsForProtection defaults;

    /* JADX INFO: renamed from: l1.b$a */
    /* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final a f36766e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(C0661e.f2609n.m3792e(it, false));
        }
    }

    /* JADX INFO: renamed from: l1.b$b */
    /* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34344a(String it) {
            Intrinsics3.m34267g(it, "it");
            VpnSettingsManagerImpl.this.m34339K1(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m34344a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l1.b$c */
    /* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "it", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements Function1<String, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final c f36768e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final Boolean invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(C0661e.f2609n.m3796k(it, false));
        }
    }

    /* JADX INFO: renamed from: l1.b$d */
    /* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<String, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34345a(String it) {
            Intrinsics3.m34267g(it, "it");
            VpnSettingsManagerImpl.this.m34342c2(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m34345a(str);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: l1.b$e */
    /* JADX INFO: compiled from: VpnSettingsManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Ljava/lang/Integer;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m34346a(Integer num) {
            VpnSettingsManagerImpl.this.m34343e2(num);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m34346a(num);
            return Unit.f31232a;
        }
    }

    public VpnSettingsManagerImpl(VpnServiceSettingsStorage storage) {
        Intrinsics3.m34267g(storage, "storage");
        this.storage = storage;
        this.defaults = new VpnSettingsManager.ParamsForProtection(9000, "172.18.11.218", true, false, false, "2001:db8:ad:0:ff::", false);
    }

    /* JADX INFO: renamed from: z */
    private final boolean m34337z(String value, Function1<? super String, Boolean> isValid, Function1<? super String, Unit> write) {
        if (value.length() > 0 && !isValid.invoke(value).booleanValue()) {
            return false;
        }
        write.invoke(value);
        return true;
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(VpnSettingsImpExData params) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        boolean zBooleanValue3;
        boolean zBooleanValue4;
        int iIntValue;
        Intrinsics3.m34267g(params, "params");
        Integer mtu = params.getMtu();
        if (mtu != null && mo34318m0() != (iIntValue = mtu.intValue())) {
            m34343e2(Integer.valueOf(iIntValue));
        }
        String ipv4Address = params.getIpv4Address();
        if (ipv4Address != null && !Intrinsics3.m34262b(mo34317l2(), ipv4Address)) {
            m34339K1(ipv4Address);
        }
        Boolean includeGateway = params.getIncludeGateway();
        if (includeGateway != null && mo34310Q() != (zBooleanValue4 = includeGateway.booleanValue())) {
            mo34325xa(zBooleanValue4);
        }
        Boolean forceIPv4DefaultRoute = params.getForceIPv4DefaultRoute();
        if (forceIPv4DefaultRoute != null && mo34323v2() != (zBooleanValue3 = forceIPv4DefaultRoute.booleanValue())) {
            mo34324w8(zBooleanValue3);
        }
        Boolean forceIPv4ComplexRoute = params.getForceIPv4ComplexRoute();
        if (forceIPv4ComplexRoute != null && mo34316l() != (zBooleanValue2 = forceIPv4ComplexRoute.booleanValue())) {
            mo34326y4(zBooleanValue2);
        }
        String ipv6Address = params.getIpv6Address();
        if (ipv6Address != null && !Intrinsics3.m34262b(mo34328z0(), ipv6Address)) {
            m34342c2(ipv6Address);
        }
        Boolean writePcap = params.getWritePcap();
        if (writePcap == null || mo34322u2() == (zBooleanValue = writePcap.booleanValue())) {
            return;
        }
        mo34329z7(zBooleanValue);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: G4 */
    public void mo34308G4() {
        this.storage.mo2506A2(null);
    }

    /* JADX INFO: renamed from: K1 */
    public void m34339K1(String value) {
        Intrinsics3.m34267g(value, "value");
        VpnServiceSettingsStorage vpnServiceSettingsStorage = this.storage;
        if (value.length() == 0) {
            value = this.defaults.getIpv4Address();
        }
        vpnServiceSettingsStorage.mo2506A2(value);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: M7 */
    public boolean mo34309M7(Integer value) {
        return m34341U0(value, new e());
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: Q */
    public boolean mo34310Q() {
        Boolean boolMo2509Q = this.storage.mo2509Q();
        return boolMo2509Q != null ? boolMo2509Q.booleanValue() : this.defaults.getIncludeGateway();
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: R0, reason: merged with bridge method [inline-methods] */
    public VpnSettingsImpExData mo1066sb() {
        return new VpnSettingsImpExData(Integer.valueOf(mo34318m0()), mo34317l2(), Boolean.valueOf(mo34310Q()), Boolean.valueOf(mo34323v2()), Boolean.valueOf(mo34316l()), mo34328z0(), Boolean.valueOf(mo34322u2()));
    }

    /* JADX INFO: renamed from: U0 */
    public final boolean m34341U0(Integer value, Function1<? super Integer, Unit> write) {
        if (value != null && value.intValue() <= 0) {
            return false;
        }
        write.invoke(value);
        return true;
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: W4 */
    public void mo34311W4() {
        this.storage.mo2515w2(null);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: W6 */
    public void mo34312W6() {
        this.storage.mo2516x2(null);
    }

    /* JADX INFO: renamed from: c2 */
    public void m34342c2(String value) {
        Intrinsics3.m34267g(value, "value");
        VpnServiceSettingsStorage vpnServiceSettingsStorage = this.storage;
        if (value.length() == 0) {
            value = this.defaults.getIpv6Address();
        }
        vpnServiceSettingsStorage.mo2519z2(value);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: d9 */
    public VpnSettingsManager.ParamsForProtection mo34313d9(RoutingMode routingMode) {
        Intrinsics3.m34267g(routingMode, "routingMode");
        VpnSettingsManager.ParamsForProtection paramsForProtection = new VpnSettingsManager.ParamsForProtection(mo34318m0(), mo34317l2(), mo34310Q(), mo34323v2(), mo34316l(), mo34328z0(), mo34322u2());
        if (routingMode == RoutingMode.LocalVpn) {
            return paramsForProtection;
        }
        return null;
    }

    /* JADX INFO: renamed from: e2 */
    public void m34343e2(Integer value) {
        VpnServiceSettingsStorage vpnServiceSettingsStorage = this.storage;
        if (value == null) {
            value = Integer.valueOf(this.defaults.getMtu());
        }
        vpnServiceSettingsStorage.mo2517y2(value);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: ga */
    public void mo34314ga() {
        this.storage.mo2519z2(null);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: h4 */
    public boolean mo34315h4(String value) {
        Intrinsics3.m34267g(value, "value");
        return m34337z(value, a.f36766e, new b());
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: l */
    public boolean mo34316l() {
        Boolean boolMo2510l = this.storage.mo2510l();
        return boolMo2510l != null ? boolMo2510l.booleanValue() : this.defaults.getForceIPv4ComplexRoute();
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: l2 */
    public String mo34317l2() {
        String strMo2511l2 = this.storage.mo2511l2();
        return strMo2511l2 == null ? this.defaults.getIpv4Address() : strMo2511l2;
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: m0 */
    public int mo34318m0() {
        Integer numMo2512m0 = this.storage.mo2512m0();
        return numMo2512m0 != null ? numMo2512m0.intValue() : this.defaults.getMtu();
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: q6 */
    public boolean mo34319q6(String value) {
        Intrinsics3.m34267g(value, "value");
        return m34337z(value, c.f36768e, new d());
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: q9 */
    public void mo34320q9() {
        this.storage.mo2507B2(null);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: t8 */
    public void mo34321t8() {
        this.storage.mo2508C2(null);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: u2 */
    public boolean mo34322u2() {
        Boolean boolMo2513u2 = this.storage.mo2513u2();
        return boolMo2513u2 != null ? boolMo2513u2.booleanValue() : this.defaults.getWritePcap();
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: v2 */
    public boolean mo34323v2() {
        Boolean boolMo2514v2 = this.storage.mo2514v2();
        return boolMo2514v2 != null ? boolMo2514v2.booleanValue() : this.defaults.getForceIPv4DefaultRoute();
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: w8 */
    public void mo34324w8(boolean z9) {
        this.storage.mo2507B2(Boolean.valueOf(z9));
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: xa */
    public void mo34325xa(boolean z9) {
        this.storage.mo2515w2(Boolean.valueOf(z9));
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: y4 */
    public void mo34326y4(boolean z9) {
        this.storage.mo2516x2(Boolean.valueOf(z9));
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: ya */
    public void mo34327ya() {
        this.storage.mo2517y2(null);
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: z0 */
    public String mo34328z0() {
        String strMo2518z0 = this.storage.mo2518z0();
        return strMo2518z0 == null ? this.defaults.getIpv6Address() : strMo2518z0;
    }

    @Override // p394l1.VpnSettingsManager
    /* JADX INFO: renamed from: z7 */
    public void mo34329z7(boolean z9) {
        this.storage.mo2508C2(Boolean.valueOf(z9));
    }
}
