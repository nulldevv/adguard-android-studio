package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p126M5.TelemetryViewModel;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupply;
import p570o2.CatalogSupplyUpdated;
import p570o2.SettingsCatalog;

/* JADX INFO: renamed from: I2.p, reason: use source file name */
/* JADX INFO: compiled from: CatalogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\n\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B9\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\"\u001a\u00020\u001d8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R#\u0010'\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0$0#8F¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"LI2/p;", "LM5/a;", "LJ3/t;", "eventsManager", "Lm3/e;", "bus", "Lo2/l;", "store", "", "threadName", "Lkotlin/Function0;", "", "Lo2/k;", "seed", "Lm3/N;", "threading", "<init>", "(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lt7/a;Lm3/N;)V", "Lo2/G0;", "catalog", "(LJ3/t;Lm3/e;Lo2/l;Ljava/lang/String;Lo2/G0;Lm3/N;)V", "Le7/E;", "f", "()V", "onCleared", "Lo2/n;", "updated", "e", "(Lo2/n;)V", "Lo2/m;", "b", "Lo2/m;", DateTokenConverter.CONVERTER_KEY, "()Lo2/m;", "supply", "Lg5/l;", "LC5/b;", "c", "()Lg5/l;", "rowsLiveData", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class CatalogViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CatalogSupply supply;

    /* JADX INFO: renamed from: I2.p$a */
    /* JADX INFO: compiled from: CatalogViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Lo2/k;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends CatalogRow>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingsCatalog f4994e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ CatalogStore f4995i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SettingsCatalog settingsCatalog, CatalogStore catalogStore) {
            super(0);
            this.f4994e = settingsCatalog;
            this.f4995i = catalogStore;
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends CatalogRow> invoke() {
            return this.f4994e.mo35528b(this.f4995i);
        }
    }

    /* JADX INFO: renamed from: I2.p$b */
    /* JADX INFO: compiled from: CatalogViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<CatalogSupplyUpdated, Unit> {
        public b(Object obj) {
            super(1, obj, CatalogViewModel.class, "onSupplyUpdated", "onSupplyUpdated(Lcom/adguard/android/ui/preferences/catalog/CatalogSupplyUpdated;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m6018b(CatalogSupplyUpdated p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((CatalogViewModel) this.receiver).mo4650e(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(CatalogSupplyUpdated catalogSupplyUpdated) {
            m6018b(catalogSupplyUpdated);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CatalogViewModel(EventsManager eventsManager, Bus bus, CatalogStore store, String threadName, InterfaceC10177a<? extends List<CatalogRow>> seed, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threadName, "threadName");
        Intrinsics3.m34267g(seed, "seed");
        Intrinsics3.m34267g(threading, "threading");
        this.supply = new CatalogSupply(bus, threadName, store, seed, new b(this), threading);
    }

    /* JADX INFO: renamed from: c */
    public final RealTimeLiveData<OptionalHolder<List<CatalogRow>>> m6015c() {
        return this.supply.m36027r();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final CatalogSupply getSupply() {
        return this.supply;
    }

    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        Intrinsics3.m34267g(updated, "updated");
    }

    /* JADX INFO: renamed from: f */
    public final void m6017f() {
        this.supply.m36032w();
    }

    @Override // p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        this.supply.m36025o();
        super.onCleared();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CatalogViewModel(EventsManager eventsManager, Bus bus, CatalogStore store, String threadName, SettingsCatalog catalog, Threading threading) {
        this(eventsManager, bus, store, threadName, new a(catalog, store), threading);
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threadName, "threadName");
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(threading, "threading");
    }
}
