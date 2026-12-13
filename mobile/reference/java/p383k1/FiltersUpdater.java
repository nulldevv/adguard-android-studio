package p383k1;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p040E.FlmFilterCrudDelegate;
import p040E.FlmUpdateDelegate;
import p124M3.BaseUpdatableModule;
import p124M3.UpdatableModule;
import p124M3.UpdateState;
import p139N8.StringNumberConversions;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Maps2;
import p407m3.Threading;
import p437p0.LocalizationManager;
import p488t7.InterfaceC10177a;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k1.a, reason: use source file name */
/* JADX INFO: compiled from: FiltersUpdater.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 42\u00020\u0001:\u0003\u0016\u0018\u001aB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R*\u0010+\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R*\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010&\u001a\u0004\b,\u0010(\"\u0004\b-\u0010*R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u0013\u00100\u001a\u0004\b1\u00102R\u0017\u00105\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b'\u00100\u001a\u0004\b4\u00102R\u0017\u00107\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b,\u00100\u001a\u0004\b6\u00102R\u0017\u0010:\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b8\u00100\u001a\u0004\b9\u00102R\u0017\u0010;\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b1\u00100\u001a\u0004\b8\u00102R\u0017\u0010=\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b<\u00100\u001a\u0004\b<\u00102¨\u0006>"}, m34209d2 = {"Lk1/a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LE/d;", "flmCrud", "LE/f;", "flmUpdate", "Lp0/a;", "localizationManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Ly/c;", "dnsFilteringManager", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LE/d;LE/f;Lp0/a;Lcom/adguard/android/management/filtering/a;Ly/c;Lm3/N;)V", "Le7/E;", "j", "()V", IntegerTokenConverter.CONVERTER_KEY, "a", "Landroid/content/Context;", "b", "LE/d;", "c", "LE/f;", DateTokenConverter.CONVERTER_KEY, "Lp0/a;", "e", "Lcom/adguard/android/management/filtering/a;", "f", "Ly/c;", "g", "Lm3/N;", "Lkotlin/Function0;", "h", "Lt7/a;", "k", "()Lt7/a;", "s", "(Lt7/a;)V", "onDnsFiltersUpdated", "l", "t", "onStandardFiltersUpdated", "LM3/b;", "LM3/b;", "n", "()LM3/b;", "updatableDnsFiltersWithLocalesModule", "p", "updatableFiltersWithLocalesModule", "q", "updatableForcedDnsFiltersWithLocalesModule", "m", "r", "updatableForcedFiltersWithLocalesModule", "updatableDnsFiltersModule", "o", "updatableFiltersModule", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersUpdater {

    /* JADX INFO: renamed from: q */
    public static final Logger2 f36418q = LoggerFactory.f756a.m1215b(Reflection.m34216b(FiltersUpdater.class));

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
    public InterfaceC10177a<Unit> onDnsFiltersUpdated;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> onStandardFiltersUpdated;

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
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(flmCrud, "flmCrud");
        Intrinsics3.m34267g(flmUpdate, "flmUpdate");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.flmCrud = flmCrud;
        this.flmUpdate = flmUpdate;
        this.localizationManager = localizationManager;
        this.filteringManager = filteringManager;
        this.dnsFilteringManager = dnsFilteringManager;
        this.threading = threading;
        this.updatableDnsFiltersWithLocalesModule = new b(this, "dns-filters-with-locales", false, 2, null);
        int i10 = 2;
        DefaultConstructorMarker defaultConstructorMarker = null;
        boolean z9 = false;
        this.updatableFiltersWithLocalesModule = new c(this, "filters-with-locales", z9, i10, defaultConstructorMarker);
        this.updatableForcedDnsFiltersWithLocalesModule = new b(this, "dns-filters-forced-with-locales", true);
        this.updatableForcedFiltersWithLocalesModule = new c(this, "filters-forced-with-locales", true);
        this.updatableDnsFiltersModule = new b(this, "dns-filters", z9, i10, defaultConstructorMarker);
        this.updatableFiltersModule = new c(this, "filters", false, 2, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m33719i() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("flm_staged_filter_states", 0);
        Set<String> stringSet = sharedPreferences.getStringSet("dns_enabled_ids", null);
        if (stringSet == null || stringSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringSet) {
            Intrinsics3.m34264d(str);
            Integer numM8974m = StringNumberConversions.m8974m(str);
            if (numM8974m != null) {
                arrayList.add(numM8974m);
            }
        }
        if (!arrayList.isEmpty()) {
            f36418q.debug("Applying staged DNS filter states for " + arrayList.size() + " filters");
            this.flmCrud.m2144c(arrayList, true);
        }
        sharedPreferences.edit().remove("dns_enabled_ids").apply();
    }

    /* JADX INFO: renamed from: j */
    public final void m33720j() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("flm_staged_filter_states", 0);
        Set<String> stringSet = sharedPreferences.getStringSet("enabled_ids", null);
        if (stringSet == null || stringSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : stringSet) {
            Intrinsics3.m34264d(str);
            Integer numM8974m = StringNumberConversions.m8974m(str);
            if (numM8974m != null) {
                arrayList.add(numM8974m);
            }
        }
        if (!arrayList.isEmpty()) {
            f36418q.debug("Applying staged filter states for " + arrayList.size() + " filters");
            this.flmCrud.m2145d(arrayList, true);
        }
        sharedPreferences.edit().remove("enabled_ids").apply();
    }

    /* JADX INFO: renamed from: k */
    public final InterfaceC10177a<Unit> m33721k() {
        return this.onDnsFiltersUpdated;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC10177a<Unit> m33722l() {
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
    public final void m33729s(InterfaceC10177a<Unit> interfaceC10177a) {
        this.onDnsFiltersUpdated = interfaceC10177a;
    }

    /* JADX INFO: renamed from: t */
    public final void m33730t(InterfaceC10177a<Unit> interfaceC10177a) {
        this.onStandardFiltersUpdated = interfaceC10177a;
    }

    /* JADX INFO: renamed from: k1.a$b */
    /* JADX INFO: compiled from: FiltersUpdater.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lk1/a$b;", "LM3/a;", "", "id", "", "forceFullUpdate", "<init>", "(Lk1/a;Ljava/lang/String;Z)V", "", "Lkotlin/Function0;", "Le7/n;", "LM3/d;", "z", "()Ljava/util/List;", "S2", "()Z", "g", "Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class b extends BaseUpdatableModule {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean forceFullUpdate;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FiltersUpdater f36435h;

        /* JADX INFO: renamed from: k1.a$b$a */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LM3/d;", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersUpdater f36437i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersUpdater filtersUpdater) {
                super(0);
                this.f36437i = filtersUpdater;
            }

            @Override // p488t7.InterfaceC10177a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                if (b.this.m33733S2()) {
                    FiltersUpdater.f36418q.debug("DNS filters: pullMetadata via FLM");
                    this.f36437i.flmUpdate.m2181a();
                    this.f36437i.localizationManager.mo37177hb();
                    this.f36437i.m33719i();
                } else {
                    FiltersUpdater.f36418q.debug("DNS filtering disabled, skipping DNS filters update");
                }
                return Tuples3.m27680a(new InProgress(Maps2.m28278h()), Boolean.TRUE);
            }
        }

        /* JADX INFO: renamed from: k1.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LM3/d;", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11603b extends Lambda implements InterfaceC10177a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersUpdater f36439i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11603b(FiltersUpdater filtersUpdater) {
                super(0);
                this.f36439i = filtersUpdater;
            }

            @Override // p488t7.InterfaceC10177a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                int i10;
                List<UpdateFilterError> filters_errors;
                List<FullFilterList> updated_list;
                if (!b.this.m33733S2()) {
                    FiltersUpdater.f36418q.debug("DNS filtering disabled, skipping DNS filters update");
                    return Tuples3.m27680a(new Finished(false, Maps2.m28278h()), Boolean.TRUE);
                }
                FiltersUpdater.f36418q.debug("DNS filters: updateAll via FLM (forceFullUpdate=" + b.this.forceFullUpdate + ")");
                UpdateResult updateResultM2178d = FlmUpdateDelegate.m2178d(this.f36439i.flmUpdate, b.this.forceFullUpdate, 0, false, 6, null);
                HashMap map = new HashMap();
                if (updateResultM2178d != null && (updated_list = updateResultM2178d.getUpdated_list()) != null) {
                    Iterator<T> it = updated_list.iterator();
                    while (it.hasNext()) {
                        map.put(Integer.valueOf(((FullFilterList) it.next()).getId()), Boolean.TRUE);
                    }
                }
                if (updateResultM2178d != null && (filters_errors = updateResultM2178d.getFilters_errors()) != null) {
                    Iterator<T> it2 = filters_errors.iterator();
                    while (it2.hasNext()) {
                        map.putIfAbsent(Integer.valueOf(((UpdateFilterError) it2.next()).getFilter_id()), Boolean.FALSE);
                    }
                }
                if (!map.isEmpty()) {
                    Iterator it3 = map.entrySet().iterator();
                    while (it3.hasNext()) {
                        if (((Boolean) ((Map.Entry) it3.next()).getValue()).booleanValue()) {
                            Logger2 logger2 = FiltersUpdater.f36418q;
                            if (map.isEmpty()) {
                                i10 = 0;
                            } else {
                                Iterator it4 = map.entrySet().iterator();
                                i10 = 0;
                                while (it4.hasNext()) {
                                    if (((Boolean) ((Map.Entry) it4.next()).getValue()).booleanValue()) {
                                        i10++;
                                    }
                                }
                            }
                            logger2.debug("DNS filters updated (" + i10 + "), requesting protection restart");
                            InterfaceC10177a<Unit> interfaceC10177aM33721k = this.f36439i.m33721k();
                            if (interfaceC10177aM33721k == null) {
                                break;
                            }
                            interfaceC10177aM33721k.invoke();
                            break;
                        }
                    }
                }
                return Tuples3.m27680a(new Finished(false, map), Boolean.TRUE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FiltersUpdater filtersUpdater, String id, boolean z9) {
            super(id, filtersUpdater.threading);
            Intrinsics3.m34267g(id, "id");
            this.f36435h = filtersUpdater;
            this.forceFullUpdate = z9;
        }

        /* JADX INFO: renamed from: S2 */
        public final boolean m33733S2() {
            return this.f36435h.dnsFilteringManager.mo40089d2() && this.f36435h.dnsFilteringManager.mo40103i3();
        }

        @Override // p124M3.UpdatableModule
        /* JADX INFO: renamed from: z */
        public List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z() {
            return Collections4.m28627p(new a(this.f36435h), new C11603b(this.f36435h));
        }

        public /* synthetic */ b(FiltersUpdater filtersUpdater, String str, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(filtersUpdater, str, (i10 & 2) != 0 ? false : z9);
        }
    }

    /* JADX INFO: renamed from: k1.a$c */
    /* JADX INFO: compiled from: FiltersUpdater.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n0\t0\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lk1/a$c;", "LM3/a;", "", "id", "", "forceFullUpdate", "<init>", "(Lk1/a;Ljava/lang/String;Z)V", "", "Lkotlin/Function0;", "Le7/n;", "LM3/d;", "z", "()Ljava/util/List;", "g", "Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class c extends BaseUpdatableModule {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean forceFullUpdate;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FiltersUpdater f36441h;

        /* JADX INFO: renamed from: k1.a$c$a */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LM3/d;", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FiltersUpdater f36442e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FiltersUpdater filtersUpdater) {
                super(0);
                this.f36442e = filtersUpdater;
            }

            @Override // p488t7.InterfaceC10177a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                FiltersUpdater.f36418q.debug("Standard filters: pullMetadata via FLM");
                this.f36442e.flmUpdate.m2182b();
                this.f36442e.localizationManager.mo37179k8();
                this.f36442e.m33720j();
                return Tuples3.m27680a(new InProgress(Maps2.m28278h()), Boolean.TRUE);
            }
        }

        /* JADX INFO: renamed from: k1.a$c$b */
        /* JADX INFO: compiled from: FiltersUpdater.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Le7/n;", "LM3/d;", "", "invoke", "()Le7/n;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Tuples<? extends UpdateState, ? extends Boolean>> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FiltersUpdater f36444i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FiltersUpdater filtersUpdater) {
                super(0);
                this.f36444i = filtersUpdater;
            }

            @Override // p488t7.InterfaceC10177a
            public final Tuples<? extends UpdateState, ? extends Boolean> invoke() {
                int i10;
                List<UpdateFilterError> filters_errors;
                List<FullFilterList> updated_list;
                FiltersUpdater.f36418q.debug("Standard filters: update by IDs via FLM (forceFullUpdate=" + c.this.forceFullUpdate + ")");
                List<Integer> listMo16480G6 = this.f36444i.filteringManager.mo16480G6();
                UpdateResult updateResultM2180h = listMo16480G6.isEmpty() ? null : FlmUpdateDelegate.m2180h(this.f36444i.flmUpdate, listMo16480G6, c.this.forceFullUpdate, 0, false, 12, null);
                HashMap map = new HashMap();
                if (updateResultM2180h != null && (updated_list = updateResultM2180h.getUpdated_list()) != null) {
                    Iterator<T> it = updated_list.iterator();
                    while (it.hasNext()) {
                        map.put(Integer.valueOf(((FullFilterList) it.next()).getId()), Boolean.TRUE);
                    }
                }
                if (updateResultM2180h != null && (filters_errors = updateResultM2180h.getFilters_errors()) != null) {
                    Iterator<T> it2 = filters_errors.iterator();
                    while (it2.hasNext()) {
                        map.putIfAbsent(Integer.valueOf(((UpdateFilterError) it2.next()).getFilter_id()), Boolean.FALSE);
                    }
                }
                if (!map.isEmpty()) {
                    Iterator it3 = map.entrySet().iterator();
                    while (it3.hasNext()) {
                        if (((Boolean) ((Map.Entry) it3.next()).getValue()).booleanValue()) {
                            Logger2 logger2 = FiltersUpdater.f36418q;
                            if (map.isEmpty()) {
                                i10 = 0;
                            } else {
                                Iterator it4 = map.entrySet().iterator();
                                i10 = 0;
                                while (it4.hasNext()) {
                                    if (((Boolean) ((Map.Entry) it4.next()).getValue()).booleanValue()) {
                                        i10++;
                                    }
                                }
                            }
                            logger2.debug("Standard filters updated (" + i10 + "), requesting protection restart");
                            InterfaceC10177a<Unit> interfaceC10177aM33722l = this.f36444i.m33722l();
                            if (interfaceC10177aM33722l == null) {
                                break;
                            }
                            interfaceC10177aM33722l.invoke();
                            break;
                        }
                    }
                }
                return Tuples3.m27680a(new Finished(false, map), Boolean.TRUE);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(FiltersUpdater filtersUpdater, String id, boolean z9) {
            super(id, filtersUpdater.threading);
            Intrinsics3.m34267g(id, "id");
            this.f36441h = filtersUpdater;
            this.forceFullUpdate = z9;
        }

        @Override // p124M3.UpdatableModule
        /* JADX INFO: renamed from: z */
        public List<InterfaceC10177a<Tuples<UpdateState, Boolean>>> mo1070z() {
            return Collections4.m28627p(new a(this.f36441h), new b(this.f36441h));
        }

        public /* synthetic */ c(FiltersUpdater filtersUpdater, String str, boolean z9, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(filtersUpdater, str, (i10 & 2) != 0 ? false : z9);
        }
    }
}
