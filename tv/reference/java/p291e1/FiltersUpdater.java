package p291e1;

import android.content.Context;
import android.content.SharedPreferences;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.flm.protobuf.FullFilterList;
import com.adguard.flm.protobuf.UpdateFilterError;
import com.adguard.flm.protobuf.UpdateResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p018C.FlmFilterCrudDelegate;
import p018C.FlmUpdateDelegate;
import p138P2.BaseUpdatableModule;
import p138P2.UpdatableModule;
import p138P2.UpdateState;
import p197V7.StringNumberConversions;
import p350k0.LocalizationManager;
import p376m6.Tuples;
import p376m6.Tuples3;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.Maps2;
import p402p2.Threading;
import p469w.DnsFilteringManager;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e1.a, reason: use source file name */
/* JADX INFO: compiled from: FiltersUpdater.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 42\u00020\u0001:\u0003\u0016\u0018\u001aB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R*\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u0013\u00100\u001a\u0004\b1\u00102R\u0017\u00105\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b'\u00100\u001a\u0004\b4\u00102R\u0017\u00107\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b6\u00102R\u0017\u0010:\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00102R\u0017\u0010;\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b8\u00102R\u0017\u0010=\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b<\u00102¨\u0006>"}, m19802d2 = {"Le1/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LC/d;", "flmCrud", "LC/f;", "flmUpdate", "Lk0/a;", "localizationManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lw/b;", "dnsFilteringManager", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LC/d;LC/f;Lk0/a;Lcom/adguard/android/management/filtering/a;Lw/b;Lp2/M;)V", "Lm6/E;", "j", "()V", IntegerTokenConverter.CONVERTER_KEY, "a", "Landroid/content/Context;", "b", "LC/d;", "c", "LC/f;", DateTokenConverter.CONVERTER_KEY, "Lk0/a;", "e", "Lcom/adguard/android/management/filtering/a;", "f", "Lw/b;", "g", "Lp2/M;", "Lkotlin/Function0;", "h", "LB6/a;", "k", "()LB6/a;", "s", "(LB6/a;)V", "onDnsFiltersUpdated", "l", "t", "onStandardFiltersUpdated", "LP2/b;", "LP2/b;", "n", "()LP2/b;", "updatableDnsFiltersWithLocalesModule", "p", "updatableFiltersWithLocalesModule", "q", "updatableForcedDnsFiltersWithLocalesModule", "m", "r", "updatableForcedFiltersWithLocalesModule", "updatableDnsFiltersModule", "o", "updatableFiltersModule", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FiltersUpdater {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f12828q = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FiltersUpdater.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FlmFilterCrudDelegate flmCrud;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final FlmUpdateDelegate flmUpdate;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> onDnsFiltersUpdated;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> onStandardFiltersUpdated;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final UpdatableModule updatableDnsFiltersWithLocalesModule;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final UpdatableModule updatableFiltersWithLocalesModule;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final UpdatableModule updatableForcedDnsFiltersWithLocalesModule;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final UpdatableModule updatableForcedFiltersWithLocalesModule;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final UpdatableModule updatableDnsFiltersModule;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final UpdatableModule updatableFiltersModule;

    public FiltersUpdater(Context context, FlmFilterCrudDelegate flmCrud, FlmUpdateDelegate flmUpdate, LocalizationManager localizationManager, FilteringManager filteringManager, DnsFilteringManager dnsFilteringManager, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(flmCrud, "flmCrud");
        Intrinsics.m19859f(flmUpdate, "flmUpdate");
        Intrinsics.m19859f(localizationManager, "localizationManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.flmCrud = flmCrud;
        this.flmUpdate = flmUpdate;
        this.localizationManager = localizationManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.threading = threading;
        this.updatableDnsFiltersWithLocalesModule = new b(this, "dns-filters-with-locales", false, 2, null);
        int i9 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z9 = false;
        this.updatableFiltersWithLocalesModule = new c(this, "filters-with-locales", z9, i9, defaultConstructorMarker);
        this.updatableForcedDnsFiltersWithLocalesModule = new b(this, "dns-filters-forced-with-locales", true);
        this.updatableForcedFiltersWithLocalesModule = new c(this, "filters-forced-with-locales", true);
        this.updatableDnsFiltersModule = new b(this, "dns-filters", z9, i9, defaultConstructorMarker);
        this.updatableFiltersModule = new c(this, "filters", false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m14457i() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("flm_staged_filter_states", 0);
        Set<String> stringSet = sharedPreferences.getStringSet("dns_enabled_ids", null);
        if (stringSet == null || stringSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringSet) {
            Intrinsics.m19856c(str);
            Integer numM7120m = StringNumberConversions.m7120m(str);
            if (numM7120m != null) {
                arrayList.add(numM7120m);
            }
        }
        if (!arrayList.isEmpty()) {
            f12828q.debug("Applying staged DNS filter states for " + arrayList.size() + " filters");
            this.flmCrud.m457a(arrayList, true);
        }
        sharedPreferences.edit().remove("dns_enabled_ids").apply();
    }

    /* JADX INFO: renamed from: j */
    public final void m14458j() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("flm_staged_filter_states", 0);
        Set<String> stringSet = sharedPreferences.getStringSet("enabled_ids", null);
        if (stringSet == null || stringSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringSet) {
            Intrinsics.m19856c(str);
            Integer numM7120m = StringNumberConversions.m7120m(str);
            if (numM7120m != null) {
                arrayList.add(numM7120m);
            }
        }
        if (!arrayList.isEmpty()) {
            f12828q.debug("Applying staged filter states for " + arrayList.size() + " filters");
            this.flmCrud.m458b(arrayList, true);
        }
        sharedPreferences.edit().remove("enabled_ids").apply();
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC0107a<Unit> m14459k() {
        return this.onDnsFiltersUpdated;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0107a<Unit> m14460l() {
        return this.onStandardFiltersUpdated;
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final UpdatableModule getUpdatableDnsFiltersModule() {
        return this.updatableDnsFiltersModule;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final UpdatableModule getUpdatableDnsFiltersWithLocalesModule() {
        return this.updatableDnsFiltersWithLocalesModule;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final UpdatableModule getUpdatableFiltersModule() {
        return this.updatableFiltersModule;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final UpdatableModule getUpdatableFiltersWithLocalesModule() {
        return this.updatableFiltersWithLocalesModule;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final UpdatableModule getUpdatableForcedDnsFiltersWithLocalesModule() {
        return this.updatableForcedDnsFiltersWithLocalesModule;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final UpdatableModule getUpdatableForcedFiltersWithLocalesModule() {
        return this.updatableForcedFiltersWithLocalesModule;
    }

    /* JADX INFO: renamed from: s */
    public final void m14467s(InterfaceC0107a<Unit> interfaceC0107a) {
        this.onDnsFiltersUpdated = interfaceC0107a;
    }

    /* JADX INFO: renamed from: t */
    public final void m14468t(InterfaceC0107a<Unit> interfaceC0107a) {
        this.onStandardFiltersUpdated = interfaceC0107a;
    }

    /* JADX INFO: renamed from: e1.a$b */
    /* JADX INFO: compiled from: FiltersUpdater.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Le1/a$b;", "LP2/a;", "", "id", "", "forceFullUpdate", "<init>", "(Le1/a;Ljava/lang/String;Z)V", "", "Lkotlin/Function0;", "Lm6/n;", "LP2/d;", "O0", "()Ljava/util/List;", "X1", "()Z", "g", "Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class b extends BaseUpdatableModule {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean forceFullUpdate;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FiltersUpdater f12845h;

        /* JADX INFO: renamed from: e1.a$b$a */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LP2/d;", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersUpdater f12847i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersUpdater filtersUpdater) {
                super(0);
                this.f12847i = filtersUpdater;
            }

            @Override // p016B6.InterfaceC0107a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                if (b.this.m14471X1()) {
                    FiltersUpdater.f12828q.debug("DNS filters: pullMetadata via FLM");
                    this.f12847i.flmUpdate.m476a();
                    this.f12847i.localizationManager.mo19183M1();
                    this.f12847i.m14457i();
                } else {
                    FiltersUpdater.f12828q.debug("DNS filtering disabled, skipping DNS filters update");
                }
                return Tuples3.m21624a(new InProgress(Maps2.m21986h()), Boolean.TRUE);
            }
        }

        /* JADX INFO: renamed from: e1.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LP2/d;", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7793b extends Lambda implements InterfaceC0107a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersUpdater f12849i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7793b(FiltersUpdater filtersUpdater) {
                super(0);
                this.f12849i = filtersUpdater;
            }

            @Override // p016B6.InterfaceC0107a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                int i9;
                List<UpdateFilterError> filters_errors;
                List<FullFilterList> updated_list;
                if (!b.this.m14471X1()) {
                    FiltersUpdater.f12828q.debug("DNS filtering disabled, skipping DNS filters update");
                    return Tuples3.m21624a(new Finished(false, Maps2.m21986h()), Boolean.TRUE);
                }
                FiltersUpdater.f12828q.debug("DNS filters: updateAll via FLM (forceFullUpdate=" + b.this.forceFullUpdate + ")");
                UpdateResult updateResultM473d = FlmUpdateDelegate.m473d(this.f12849i.flmUpdate, b.this.forceFullUpdate, 0, false, 6, null);
                HashMap map = new HashMap();
                if (updateResultM473d != null && (updated_list = updateResultM473d.getUpdated_list()) != null) {
                    Iterator<T> it = updated_list.iterator();
                    while (it.hasNext()) {
                        map.put(Integer.valueOf(((FullFilterList) it.next()).getId()), Boolean.TRUE);
                    }
                }
                if (updateResultM473d != null && (filters_errors = updateResultM473d.getFilters_errors()) != null) {
                    Iterator<T> it2 = filters_errors.iterator();
                    while (it2.hasNext()) {
                        map.putIfAbsent(Integer.valueOf(((UpdateFilterError) it2.next()).getFilter_id()), Boolean.FALSE);
                    }
                }
                if (!map.isEmpty()) {
                    Iterator it3 = map.entrySet().iterator();
                    while (it3.hasNext()) {
                        if (((Boolean) ((Map.Entry) it3.next()).getValue()).booleanValue()) {
                            Logger2 logger2 = FiltersUpdater.f12828q;
                            if (map.isEmpty()) {
                                i9 = 0;
                            } else {
                                Iterator it4 = map.entrySet().iterator();
                                i9 = 0;
                                while (it4.hasNext()) {
                                    if (((Boolean) ((Map.Entry) it4.next()).getValue()).booleanValue()) {
                                        i9++;
                                    }
                                }
                            }
                            logger2.debug("DNS filters updated (" + i9 + "), requesting protection restart");
                            InterfaceC0107a<Unit> interfaceC0107aM14459k = this.f12849i.m14459k();
                            if (interfaceC0107aM14459k == null) {
                                break;
                            }
                            interfaceC0107aM14459k.invoke();
                            break;
                        }
                    }
                }
                return Tuples3.m21624a(new Finished(false, map), Boolean.TRUE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FiltersUpdater filtersUpdater, String id, boolean z9) {
            super(id, filtersUpdater.threading);
            Intrinsics.m19859f(id, "id");
            this.f12845h = filtersUpdater;
            this.forceFullUpdate = z9;
        }

        @Override // p138P2.UpdatableModule
        /* JADX INFO: renamed from: O0 */
        public List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> mo43O0() {
            return Collections5.m22328p(new a(this.f12845h), new C7793b(this.f12845h));
        }

        /* JADX INFO: renamed from: X1 */
        public final boolean m14471X1() {
            return this.f12845h.dnsFilteringManager.mo25492R() && this.f12845h.dnsFilteringManager.mo25503l0();
        }

        public /* synthetic */ b(FiltersUpdater filtersUpdater, String str, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(filtersUpdater, str, (i9 & 2) != 0 ? false : z9);
        }
    }

    /* JADX INFO: renamed from: e1.a$c */
    /* JADX INFO: compiled from: FiltersUpdater.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Le1/a$c;", "LP2/a;", "", "id", "", "forceFullUpdate", "<init>", "(Le1/a;Ljava/lang/String;Z)V", "", "Lkotlin/Function0;", "Lm6/n;", "LP2/d;", "O0", "()Ljava/util/List;", "g", "Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public final class c extends BaseUpdatableModule {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean forceFullUpdate;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FiltersUpdater f12851h;

        /* JADX INFO: renamed from: e1.a$c$a */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LP2/d;", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersUpdater f12852e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersUpdater filtersUpdater) {
                super(0);
                this.f12852e = filtersUpdater;
            }

            @Override // p016B6.InterfaceC0107a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                FiltersUpdater.f12828q.debug("Standard filters: pullMetadata via FLM");
                this.f12852e.flmUpdate.m477b();
                this.f12852e.localizationManager.mo19184q1();
                this.f12852e.m14458j();
                return Tuples3.m21624a(new InProgress(Maps2.m21986h()), Boolean.TRUE);
            }
        }

        /* JADX INFO: renamed from: e1.a$c$b */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lm6/n;", "LP2/d;", "", "invoke", "()Lm6/n;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersUpdater f12854i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FiltersUpdater filtersUpdater) {
                super(0);
                this.f12854i = filtersUpdater;
            }

            @Override // p016B6.InterfaceC0107a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                int i9;
                List<UpdateFilterError> filters_errors;
                List<FullFilterList> updated_list;
                FiltersUpdater.f12828q.debug("Standard filters: update by IDs via FLM (forceFullUpdate=" + c.this.forceFullUpdate + ")");
                List<Integer> listMo10483U0 = this.f12854i.filteringManager.mo10483U0();
                UpdateResult updateResultM475h = listMo10483U0.isEmpty() ? null : FlmUpdateDelegate.m475h(this.f12854i.flmUpdate, listMo10483U0, c.this.forceFullUpdate, 0, false, 12, null);
                HashMap map = new HashMap();
                if (updateResultM475h != null && (updated_list = updateResultM475h.getUpdated_list()) != null) {
                    Iterator<T> it = updated_list.iterator();
                    while (it.hasNext()) {
                        map.put(Integer.valueOf(((FullFilterList) it.next()).getId()), Boolean.TRUE);
                    }
                }
                if (updateResultM475h != null && (filters_errors = updateResultM475h.getFilters_errors()) != null) {
                    Iterator<T> it2 = filters_errors.iterator();
                    while (it2.hasNext()) {
                        map.putIfAbsent(Integer.valueOf(((UpdateFilterError) it2.next()).getFilter_id()), Boolean.FALSE);
                    }
                }
                if (!map.isEmpty()) {
                    Iterator it3 = map.entrySet().iterator();
                    while (it3.hasNext()) {
                        if (((Boolean) ((Map.Entry) it3.next()).getValue()).booleanValue()) {
                            Logger2 logger2 = FiltersUpdater.f12828q;
                            if (map.isEmpty()) {
                                i9 = 0;
                            } else {
                                Iterator it4 = map.entrySet().iterator();
                                i9 = 0;
                                while (it4.hasNext()) {
                                    if (((Boolean) ((Map.Entry) it4.next()).getValue()).booleanValue()) {
                                        i9++;
                                    }
                                }
                            }
                            logger2.debug("Standard filters updated (" + i9 + "), requesting protection restart");
                            InterfaceC0107a<Unit> interfaceC0107aM14460l = this.f12854i.m14460l();
                            if (interfaceC0107aM14460l == null) {
                                break;
                            }
                            interfaceC0107aM14460l.invoke();
                            break;
                        }
                    }
                }
                return Tuples3.m21624a(new Finished(false, map), Boolean.TRUE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FiltersUpdater filtersUpdater, String id, boolean z9) {
            super(id, filtersUpdater.threading);
            Intrinsics.m19859f(id, "id");
            this.f12851h = filtersUpdater;
            this.forceFullUpdate = z9;
        }

        @Override // p138P2.UpdatableModule
        /* JADX INFO: renamed from: O0 */
        public List<InterfaceC0107a<Tuples<UpdateState, Boolean>>> mo43O0() {
            return Collections5.m22328p(new a(this.f12851h), new b(this.f12851h));
        }

        public /* synthetic */ c(FiltersUpdater filtersUpdater, String str, boolean z9, int i9, DefaultConstructorMarker defaultConstructorMarker) {
            this(filtersUpdater, str, (i9 & 2) != 0 ? false : z9);
        }
    }
}
