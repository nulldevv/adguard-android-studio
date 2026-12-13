package p183S2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p090J.HttpsFilteringManager;
import p094J3.EventsManager;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.Threading;
import p554I2.CatalogViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupplyUpdated;
import p570o2.HttpsFilteringSettingsCatalog;

/* JADX INFO: renamed from: S2.d, reason: use source file name */
/* JADX INFO: compiled from: HttpsFilteringViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001!B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R#\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00178\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f¨\u0006\""}, m34209d2 = {"LS2/d;", "LI2/p;", "Lo2/L;", "catalog", "LJ/i;", "httpsFilteringManager", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(Lo2/L;LJ/i;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "Lo2/n;", "updated", "Le7/E;", "e", "(Lo2/n;)V", "c", "LJ/i;", "Lg5/l;", "LC5/b;", "LS2/d$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "g", "()Lg5/l;", "configurationLiveData", "LC5/b;", "holder", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteringViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<a>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<a> holder;

    /* JADX INFO: renamed from: S2.d$a */
    /* JADX INFO: compiled from: HttpsFilteringViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LS2/d$a;", "", "", "Lo2/k;", "rows", "LX4/a;", "colorStrategy", "<init>", "(Ljava/util/List;LX4/a;)V", "a", "Ljava/util/List;", "b", "()Ljava/util/List;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final List<CatalogRow> rows;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        public a(List<CatalogRow> rows, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(rows, "rows");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.rows = rows;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b */
        public final List<CatalogRow> m10653b() {
            return this.rows;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpsFilteringViewModel(HttpsFilteringSettingsCatalog catalog, HttpsFilteringManager httpsFilteringManager, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "https-filtering-vm", catalog, threading);
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.httpsFilteringManager = httpsFilteringManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.holder = new OptionalHolder<>(null, 1, null);
    }

    @Override // p554I2.CatalogViewModel
    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        Intrinsics3.m34267g(updated, "updated");
        this.holder.m1367e(new a(updated.m36040b(), ViewColorStrategyExtensions.m13529j(this.httpsFilteringManager.mo6546B4().m6684e())));
        this.configurationLiveData.postValue(this.holder);
    }

    /* JADX INFO: renamed from: g */
    public final RealTimeLiveData<OptionalHolder<a>> m10651g() {
        return this.configurationLiveData;
    }
}
