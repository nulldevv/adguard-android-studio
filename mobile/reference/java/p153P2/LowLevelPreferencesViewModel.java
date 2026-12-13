package p153P2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.ArrayList;
import p081I0.OutboundProxyManager;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p241Y0.ProtectionSettingsManager;
import p251Z0.SamsungPayManager;
import p323e7.Unit;
import p372j1.UiSettingsManager;
import p394l1.VpnSettingsManager;
import p407m3.Bus;
import p407m3.Threading;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p517w3.PrivateDnsConflict2;
import p524x.DistributionManager;
import p534y.DnsFilteringManager;
import p554I2.CatalogViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogStore;
import p570o2.LowLevelSettingsCatalog3;

/* JADX INFO: renamed from: P2.e, reason: use source file name */
/* JADX INFO: compiled from: LowLevelPreferencesViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\"H\u0014¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010A\u001a\u0012\u0012\u0004\u0012\u00020=0<j\b\u0012\u0004\u0012\u00020=`>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006B"}, m34209d2 = {"LP2/e;", "LI2/p;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "LI0/d;", "outboundProxyManager", "LY0/c;", "protectionSettingsManager", "Ll1/a;", "vpnSettingsManager", "LZ0/a;", "samsungPayManager", "LJ/i;", "httpsFilteringManager", "Lj1/c;", "uiSettingsManager", "Lx/a;", "distributionManager", "Lm3/e;", "bus", "Lo2/a0;", "catalog", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;Ly/c;LI0/d;LY0/c;Ll1/a;LZ0/a;LJ/i;Lj1/c;Lx/a;Lm3/e;Lo2/a0;LJ3/t;Lo2/l;Lm3/N;)V", "Lw3/e;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "r", "(Lw3/e;)V", "onCleared", "()V", "s", "c", "Lcom/adguard/android/management/filtering/a;", DateTokenConverter.CONVERTER_KEY, "Ly/c;", "e", "LI0/d;", "f", "LY0/c;", "g", "Ll1/a;", "h", "LZ0/a;", IntegerTokenConverter.CONVERTER_KEY, "LJ/i;", "j", "Lj1/c;", "k", "Lx/a;", "l", "Lm3/e;", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "m", "Ljava/util/ArrayList;", "subscriptions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final VpnSettingsManager vpnSettingsManager;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final UiSettingsManager uiSettingsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: P2.e$a */
    /* JADX INFO: compiled from: LowLevelPreferencesViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<PrivateDnsConflict2, Unit> {
        public a(Object obj) {
            super(1, obj, LowLevelPreferencesViewModel.class, "onPrivateDnsConflict", "onPrivateDnsConflict(Lcom/adguard/mobile/multikit/common/dns/privatedns/PrivateDnsConflictEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m9536b(PrivateDnsConflict2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((LowLevelPreferencesViewModel) this.receiver).m9534r(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PrivateDnsConflict2 privateDnsConflict2) {
            m9536b(privateDnsConflict2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: P2.e$b */
    /* JADX INFO: compiled from: LowLevelPreferencesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesViewModel.this.getSupply().m36033x();
        }
    }

    /* JADX INFO: renamed from: P2.e$c */
    /* JADX INFO: compiled from: LowLevelPreferencesViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40131s4();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40052L4();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40120o4();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40029C6();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40082a6();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40031Ca();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40100h8();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40078X3();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40037E5();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40024A7();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40108j4();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40068S3();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40064Q8();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40030C8();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40083ab();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40116n4();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40090d6();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40098g8();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40042I5();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40048K8();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40141z9();
            LowLevelPreferencesViewModel.this.dnsFilteringManager.mo40109ka();
            LowLevelPreferencesViewModel.this.httpsFilteringManager.mo6570Xa();
            LowLevelPreferencesViewModel.this.httpsFilteringManager.mo6584p9();
            LowLevelPreferencesViewModel.this.httpsFilteringManager.mo6589u4();
            LowLevelPreferencesViewModel.this.filteringManager.mo16465B5();
            LowLevelPreferencesViewModel.this.outboundProxyManager.mo4581n6();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13729x8();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13731y5();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13713i9();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13727w6();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13685La();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13691Q9();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13694S9();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13688O4();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13708d4();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13693Ra();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13689O7();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13697U9();
            LowLevelPreferencesViewModel.this.protectionSettingsManager.mo13680F7();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34327ya();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34308G4();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34311W4();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34320q9();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34312W6();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34314ga();
            LowLevelPreferencesViewModel.this.vpnSettingsManager.mo34321t8();
            LowLevelPreferencesViewModel.this.uiSettingsManager.mo32999ea();
            LowLevelPreferencesViewModel.this.distributionManager.mo39730f();
            LowLevelPreferencesViewModel.this.samsungPayManager.mo13950S5();
            LowLevelPreferencesViewModel.this.m6017f();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LowLevelPreferencesViewModel(FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, OutboundProxyManager outboundProxyManager, ProtectionSettingsManager protectionSettingsManager, VpnSettingsManager vpnSettingsManager, SamsungPayManager samsungPayManager, HttpsFilteringManager httpsFilteringManager, UiSettingsManager uiSettingsManager, DistributionManager distributionManager, Bus bus, LowLevelSettingsCatalog3 catalog, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "low-level-settings", catalog, threading);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(vpnSettingsManager, "vpnSettingsManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(uiSettingsManager, "uiSettingsManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.outboundProxyManager = outboundProxyManager;
        this.protectionSettingsManager = protectionSettingsManager;
        this.vpnSettingsManager = vpnSettingsManager;
        this.samsungPayManager = samsungPayManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.uiSettingsManager = uiSettingsManager;
        this.distributionManager = distributionManager;
        this.bus = bus;
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(PrivateDnsConflict2.class), true, true, true, new a(this)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final void m9534r(PrivateDnsConflict2 event) {
        getSupply().getSingleThread().mo34931d(new b());
    }

    @Override // p554I2.CatalogViewModel, p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        super.onCleared();
    }

    /* JADX INFO: renamed from: s */
    public final void m9535s() {
        getSupply().getSingleThread().mo34931d(new c());
    }
}
