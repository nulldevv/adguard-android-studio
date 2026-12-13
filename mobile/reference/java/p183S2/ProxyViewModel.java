package p183S2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p081I0.OutboundProxyManager;
import p094J3.EventsManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.Threading;
import p415n0.IntegrationManager;
import p554I2.CatalogViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupplyUpdated;
import p570o2.ProxySettingsCatalog;

/* JADX INFO: renamed from: S2.g, reason: use source file name */
/* JADX INFO: compiled from: ProxyViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001%B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001c0\u001b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, m34209d2 = {"LS2/g;", "LI2/p;", "LI0/d;", "outboundProxyManager", "Ln0/b;", "integrationManager", "Lo2/i0;", "catalog", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(LI0/d;Ln0/b;Lo2/i0;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "Lo2/n;", "updated", "Le7/E;", "e", "(Lo2/n;)V", "c", "LI0/d;", DateTokenConverter.CONVERTER_KEY, "Ln0/b;", "Lg5/l;", "LC5/b;", "LS2/g$a;", "Lg5/l;", "g", "()Lg5/l;", "configurationLiveData", "f", "LC5/b;", "configurationHolder", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxyViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OutboundProxyManager outboundProxyManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final IntegrationManager integrationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final OptionalHolder<a> configurationHolder;

    /* JADX INFO: renamed from: S2.g$a */
    /* JADX INFO: compiled from: ProxyViewModel.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"LS2/g$a;", "", "", "Lo2/k;", "rows", "LX4/a;", "colorStrategy", "", "integrationEnabled", "orbotInstalled", "<init>", "(Ljava/util/List;LX4/a;ZZ)V", "a", "Ljava/util/List;", DateTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "b", "LX4/a;", "()LX4/a;", "c", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<CatalogRow> rows;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean integrationEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final boolean orbotInstalled;

        public a(List<CatalogRow> rows, ColorStrategy colorStrategy, boolean z9, boolean z10) {
            Intrinsics3.m34267g(rows, "rows");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.rows = rows;
            this.colorStrategy = colorStrategy;
            this.integrationEnabled = z9;
            this.orbotInstalled = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getIntegrationEnabled() {
            return this.integrationEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getOrbotInstalled() {
            return this.orbotInstalled;
        }

        /* JADX INFO: renamed from: d */
        public final List<CatalogRow> m10674d() {
            return this.rows;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProxyViewModel(OutboundProxyManager outboundProxyManager, IntegrationManager integrationManager, ProxySettingsCatalog catalog, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "proxy-view-model", catalog, threading);
        Intrinsics3.m34267g(outboundProxyManager, "outboundProxyManager");
        Intrinsics3.m34267g(integrationManager, "integrationManager");
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.outboundProxyManager = outboundProxyManager;
        this.integrationManager = integrationManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
    }

    @Override // p554I2.CatalogViewModel
    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        Intrinsics3.m34267g(updated, "updated");
        boolean zMo4575f0 = this.outboundProxyManager.mo4575f0();
        boolean zMo35322A8 = this.integrationManager.mo35322A8();
        this.configurationHolder.m1367e(new a(updated.m36040b(), ViewColorStrategyExtensions.m13529j(zMo4575f0 && !zMo35322A8), zMo35322A8, this.outboundProxyManager.mo4564F4()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<a>> m10670g() {
        return this.configurationLiveData;
    }
}
