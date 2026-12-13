package p391o1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p199W0.StatisticsDataResolver;
import p238a3.JsonSerializer2;
import p351k1.CompaniesJson;
import p351k1.Company;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p386n6.Collections5;
import p386n6.Maps2;
import p386n6.Sets2;
import p386n6._Collections;
import p444t4.AssetsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o1.d, reason: use source file name */
/* JADX INFO: compiled from: CompaniesDataProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R*\u0010\u0019\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u00170\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0018R \u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0018R6\u0010!\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001b0\u001ej\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001b`\u001f0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u0018R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00160\"8F¢\u0006\u0006\u001a\u0004\b \u0010#R\u0017\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010%R\u001d\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001b0'8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010(¨\u0006*"}, m19802d2 = {"Lo1/d;", "", "Lo1/e;", "descriptionsSource", "LW0/b;", "statisticsDataResolver", "La3/c;", "jsonSerializer", "<init>", "(Lo1/e;LW0/b;La3/c;)V", "a", "Lo1/e;", "b", "La3/c;", "Lo1/c;", "c", "Lm6/g;", DateTokenConverter.CONVERTER_KEY, "()Lo1/c;", "companiesConfigurator", "Lm2/a;", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "Lm2/a;", "publicSuffixesCache", "", "Lk1/c;", "e", "companiesCache", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "domainsWithCompaniesCache", "", "()Ljava/util/Set;", "publicSuffixes", "()Ljava/util/List;", "companies", "", "()Ljava/util/Map;", "domainsWithCompanies", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CompaniesDataProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DescriptionsSource descriptionsSource;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 companiesConfigurator;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final CacheBox<HashSet<String>> publicSuffixesCache;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CacheBox<List<Company>> companiesCache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final CacheBox<HashMap<String, Company>> domainsWithCompaniesCache;

    /* JADX INFO: renamed from: o1.d$a */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"", "Lk1/c;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<List<? extends Company>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final List<? extends Company> invoke() {
            CompaniesConfigurator companiesConfiguratorM22450d = CompaniesDataProvider.this.m22450d();
            AssetsProvider assetsProvider = AssetsProvider.f20767a;
            CompaniesJson.Companion companion = CompaniesJson.INSTANCE;
            JsonSerializer2 jsonSerializer2 = CompaniesDataProvider.this.jsonSerializer;
            String strM24704d = assetsProvider.m24704d("/preset/trackers.json");
            return companiesConfiguratorM22450d.m22446b((CompaniesJson) (strM24704d == null ? null : jsonSerializer2.mo8706a(strM24704d, companion)));
        }
    }

    /* JADX INFO: renamed from: o1.d$b */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lo1/c;", "a", "()Lo1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<CompaniesConfigurator> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StatisticsDataResolver f18932e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StatisticsDataResolver statisticsDataResolver) {
            super(0);
            this.f18932e = statisticsDataResolver;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompaniesConfigurator invoke() {
            return new CompaniesConfigurator(this.f18932e);
        }
    }

    /* JADX INFO: renamed from: o1.d$c */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ljava/util/HashMap;", "", "Lk1/c;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<HashMap<String, Company>> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, Company> invoke() {
            List<Company> listM22449c = CompaniesDataProvider.this.m22449c();
            HashMap<String, Company> map = new HashMap<>();
            for (Company company : listM22449c) {
                Iterator<T> it = company.m19214b().iterator();
                while (it.hasNext()) {
                    map.putIfAbsent((String) it.next(), company);
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: o1.d$d */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "a", "()Ljava/util/HashSet;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<HashSet<String>> {

        /* JADX INFO: renamed from: e */
        public static final d f18934e = new d();

        public d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashSet<String> invoke() {
            List listM24702f = AssetsProvider.m24702f(AssetsProvider.f20767a, "/preset/public_suffix_list.dat", false, 2, null);
            if (listM24702f != null) {
                return _Collections.m21898X0(listM24702f);
            }
            return null;
        }
    }

    public CompaniesDataProvider(DescriptionsSource descriptionsSource, StatisticsDataResolver statisticsDataResolver, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(descriptionsSource, "descriptionsSource");
        Intrinsics.m19859f(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.descriptionsSource = descriptionsSource;
        this.jsonSerializer = jsonSerializer;
        this.companiesConfigurator = LazyJVM.m21605a(new b(statisticsDataResolver));
        CacheExpire.b bVar = CacheExpire.b.f18368b;
        this.publicSuffixesCache = new CacheBox<>(bVar, false, false, d.f18934e, 6, null);
        this.companiesCache = new CacheBox<>(bVar, false, false, new a(), 6, null);
        this.domainsWithCompaniesCache = new CacheBox<>(bVar, false, false, new c(), 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final List<Company> m22449c() {
        List<Company> listM21424b = this.companiesCache.m21424b();
        return listM21424b == null ? Collections5.m22325m() : listM21424b;
    }

    /* JADX INFO: renamed from: d */
    public final CompaniesConfigurator m22450d() {
        return (CompaniesConfigurator) this.companiesConfigurator.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final Map<String, Company> m22451e() {
        HashMap<String, Company> mapM21424b = this.domainsWithCompaniesCache.m21424b();
        return mapM21424b != null ? mapM21424b : Maps2.m21986h();
    }

    /* JADX INFO: renamed from: f */
    public final Set<String> m22452f() {
        HashSet<String> hashSetM21424b = this.publicSuffixesCache.m21424b();
        return hashSetM21424b != null ? hashSetM21424b : Sets2.m22029d();
    }
}
