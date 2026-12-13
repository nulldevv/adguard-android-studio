package p554I2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p126M5.TelemetryViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: I2.d, reason: use source file name */
/* JADX INFO: compiled from: AdBlockingViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0001'B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R#\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\"R\u0014\u0010&\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%¨\u0006("}, m34209d2 = {"LI2/d;", "LM5/a;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LK0/a;", "plusManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(Lcom/adguard/android/management/filtering/a;LK0/a;LJ3/t;Lm3/N;)V", "Le7/E;", "f", "()V", "", "enabled", IntegerTokenConverter.CONVERTER_KEY, "(Z)V", "h", "j", "g", "b", "Lcom/adguard/android/management/filtering/a;", "c", "LK0/a;", "Lg5/l;", "LC5/b;", "LI2/d$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "e", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdBlockingViewModel extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.d$a, reason: from toString */
    /* JADX INFO: compiled from: AdBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006!"}, m34209d2 = {"LI2/d$a;", "", "", "adBlockingEnabled", "baseProtectionEnabled", "languageSpecificAdBlockingEnabled", "", "Lp1/d;", "otherEnabledFilters", "LX4/a;", "itemsColorStrategy", "<init>", "(ZZZLjava/util/List;LX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "c", DateTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "e", "()Ljava/util/List;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean adBlockingEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean baseProtectionEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean languageSpecificAdBlockingEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<FilterWithMeta> otherEnabledFilters;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final ColorStrategy itemsColorStrategy;

        /* JADX WARN: Multi-variable type inference failed */
        public Configuration(boolean z9, boolean z10, boolean z11, List<? extends FilterWithMeta> list, ColorStrategy itemsColorStrategy) {
            Intrinsics3.m34267g(itemsColorStrategy, "itemsColorStrategy");
            this.adBlockingEnabled = z9;
            this.baseProtectionEnabled = z10;
            this.languageSpecificAdBlockingEnabled = z11;
            this.otherEnabledFilters = list;
            this.itemsColorStrategy = itemsColorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAdBlockingEnabled() {
            return this.adBlockingEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getBaseProtectionEnabled() {
            return this.baseProtectionEnabled;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getItemsColorStrategy() {
            return this.itemsColorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getLanguageSpecificAdBlockingEnabled() {
            return this.languageSpecificAdBlockingEnabled;
        }

        /* JADX INFO: renamed from: e */
        public final List<FilterWithMeta> m5560e() {
            return this.otherEnabledFilters;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return this.adBlockingEnabled == configuration.adBlockingEnabled && this.baseProtectionEnabled == configuration.baseProtectionEnabled && this.languageSpecificAdBlockingEnabled == configuration.languageSpecificAdBlockingEnabled && Intrinsics3.m34262b(this.otherEnabledFilters, configuration.otherEnabledFilters) && this.itemsColorStrategy == configuration.itemsColorStrategy;
        }

        public int hashCode() {
            int iHashCode = ((((Boolean.hashCode(this.adBlockingEnabled) * 31) + Boolean.hashCode(this.baseProtectionEnabled)) * 31) + Boolean.hashCode(this.languageSpecificAdBlockingEnabled)) * 31;
            List<FilterWithMeta> list = this.otherEnabledFilters;
            return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.itemsColorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(adBlockingEnabled=" + this.adBlockingEnabled + ", baseProtectionEnabled=" + this.baseProtectionEnabled + ", languageSpecificAdBlockingEnabled=" + this.languageSpecificAdBlockingEnabled + ", otherEnabledFilters=" + this.otherEnabledFilters + ", itemsColorStrategy=" + this.itemsColorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.d$b */
    /* JADX INFO: compiled from: AdBlockingViewModel.kt */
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
            AdBlockingViewModel.this.m5552g();
        }
    }

    /* JADX INFO: renamed from: I2.d$c */
    /* JADX INFO: compiled from: AdBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4521i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z9) {
            super(0);
            this.f4521i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdBlockingViewModel.this.filteringManager.mo16528c6(this.f4521i);
            AdBlockingViewModel.this.m5552g();
        }
    }

    /* JADX INFO: renamed from: I2.d$d */
    /* JADX INFO: compiled from: AdBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4523i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9) {
            super(0);
            this.f4523i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            List<Integer> listM16595b = FilteringManager.INSTANCE.m16595b();
            AdBlockingViewModel adBlockingViewModel = AdBlockingViewModel.this;
            boolean z9 = this.f4523i;
            Iterator<T> it = listM16595b.iterator();
            while (it.hasNext()) {
                FilterWithMeta filterWithMetaMo16488L3 = adBlockingViewModel.filteringManager.mo16488L3(((Number) it.next()).intValue());
                if (filterWithMetaMo16488L3 != null) {
                    adBlockingViewModel.filteringManager.mo16513Y9(filterWithMetaMo16488L3, z9);
                }
            }
            AdBlockingViewModel.this.m5552g();
        }
    }

    /* JADX INFO: renamed from: I2.d$e */
    /* JADX INFO: compiled from: AdBlockingViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f4525i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(boolean z9) {
            super(0);
            this.f4525i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AdBlockingViewModel.this.filteringManager.mo16532e9(this.f4525i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdBlockingViewModel(FilteringManager filteringManager, PlusManager plusManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager);
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.filteringManager = filteringManager;
        this.plusManager = plusManager;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("ad-blocking-view-model");
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m5550e() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final void m5551f() {
        this.singleThread.mo34931d(new b());
    }

    /* JADX INFO: renamed from: g */
    public final void m5552g() {
        FilterMeta meta;
        FilterMeta meta2;
        FilterWithMeta filterWithMetaMo16488L3 = this.filteringManager.mo16488L3(2);
        boolean z9 = (filterWithMetaMo16488L3 == null || (meta2 = filterWithMetaMo16488L3.getMeta()) == null || !meta2.getEnabled()) ? false : true;
        FilterWithMeta filterWithMetaMo16488L4 = this.filteringManager.mo16488L3(11);
        boolean z10 = (filterWithMetaMo16488L4 == null || (meta = filterWithMetaMo16488L4.getMeta()) == null || !meta.getEnabled()) ? false : true;
        boolean zMo16565p0 = this.filteringManager.mo16565p0();
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(FilterGroup.Custom);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listMo16512X5) {
            if (zM7806a) {
                arrayList.add(obj);
            }
        }
        OptionalHolder<Configuration> optionalHolder = this.configurationHolder;
        boolean z11 = z9 || z10;
        boolean zMo16506T0 = this.filteringManager.mo16506T0();
        List listM28174H0 = _Collections.m28174H0(_Collections.m28174H0(this.filteringManager.mo16512X5(FilterGroup.Ads), this.filteringManager.mo16512X5(FilterGroup.Other)), arrayList);
        List<FilterWithMeta> listMo16512X6 = this.filteringManager.mo16512X5(FilterGroup.Language);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listMo16512X6) {
            if (!((FilterWithMeta) obj2).getFilter().m37206j()) {
                arrayList2.add(obj2);
            }
        }
        List listM28174H1 = _Collections.m28174H0(listM28174H0, arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : listM28174H1) {
            FilterWithMeta filterWithMeta = (FilterWithMeta) obj3;
            if (!FilteringManager.INSTANCE.m16595b().contains(Integer.valueOf(filterWithMeta.m37226b())) && filterWithMeta.getMeta().getEnabled()) {
                arrayList3.add(obj3);
            }
        }
        optionalHolder.m1367e(new Configuration(zMo16565p0, z11, zMo16506T0, (List) CollectionExtensions.m39815b(arrayList3), ViewColorStrategyExtensions.m13529j(zMo16565p0)));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: h */
    public final void m5553h(boolean enabled) {
        this.singleThread.mo34931d(new c(enabled));
    }

    /* JADX INFO: renamed from: i */
    public final void m5554i(boolean enabled) {
        this.singleThread.mo34931d(new d(enabled));
    }

    /* JADX INFO: renamed from: j */
    public final void m5555j(boolean enabled) {
        this.singleThread.mo34931d(new e(enabled));
    }
}
