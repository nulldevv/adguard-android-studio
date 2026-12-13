package p546z1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p234X3.JsonSerializer2;
import p288c1.StatisticsDataResolver;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p334f7.Collections4;
import p334f7.Maps2;
import p334f7.Sets2;
import p334f7._Collections;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p482t1.CompaniesJson;
import p482t1.Company;
import p488t7.InterfaceC10177a;
import p530x5.AssetsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z1.d, reason: use source file name */
/* JADX INFO: compiled from: CompaniesDataProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000e\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000fJa\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2 \u0010\u0011\u001a\u001c\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0010\u0018\u00010\u00102\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR*\u0010#\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\n0 j\b\u0012\u0004\u0012\u00020\n`!0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\"R \u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\"R6\u0010*\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020%0'j\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020%`(0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\"R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0+8F¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0017\u00100\u001a\b\u0012\u0004\u0012\u00020%0$8F¢\u0006\u0006\u001a\u0004\b\u001a\u0010/R\u001d\u00102\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020%0\u00108F¢\u0006\u0006\u001a\u0004\b)\u00101¨\u00063"}, m34209d2 = {"Lz1/d;", "", "Lz1/e;", "descriptionsSource", "Lc1/l;", "statisticsDataResolver", "LX3/c;", "jsonSerializer", "<init>", "(Lz1/e;Lc1/l;LX3/c;)V", "", "companyId", "localeWithCountry", "localeLanguage", "e", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "i18n", "defaults", "h", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;)Ljava/lang/String;", "a", "Lz1/e;", "b", "LX3/c;", "Lz1/c;", "c", "Le7/g;", DateTokenConverter.CONVERTER_KEY, "()Lz1/c;", "companiesConfigurator", "Lj3/a;", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "Lj3/a;", "publicSuffixesCache", "", "Lt1/c;", "companiesCache", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "f", "domainsWithCompaniesCache", "", "g", "()Ljava/util/Set;", "publicSuffixes", "()Ljava/util/List;", "companies", "()Ljava/util/Map;", "domainsWithCompanies", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: z1.d$a */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"", "Lt1/c;", "invoke", "()Ljava/util/List;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<List<? extends Company>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final List<? extends Company> invoke() {
            CompaniesConfigurator companiesConfiguratorM40621d = CompaniesDataProvider.this.m40621d();
            AssetsProvider assetsProvider = AssetsProvider.f41761a;
            CompaniesJson.Companion companion = CompaniesJson.INSTANCE;
            JsonSerializer2 jsonSerializer2 = CompaniesDataProvider.this.jsonSerializer;
            String strM39880d = assetsProvider.m39880d("/preset/trackers.json");
            return companiesConfiguratorM40621d.m40617b((CompaniesJson) (strM39880d == null ? null : jsonSerializer2.mo13517b(strM39880d, companion)));
        }
    }

    /* JADX INFO: renamed from: z1.d$b */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lz1/c;", "a", "()Lz1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<CompaniesConfigurator> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ StatisticsDataResolver f42281e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(StatisticsDataResolver statisticsDataResolver) {
            super(0);
            this.f42281e = statisticsDataResolver;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CompaniesConfigurator invoke() {
            return new CompaniesConfigurator(this.f42281e);
        }
    }

    /* JADX INFO: renamed from: z1.d$c */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\"\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0000j\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Ljava/util/HashMap;", "", "Lt1/c;", "Lkotlin/collections/HashMap;", "a", "()Ljava/util/HashMap;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<HashMap<String, Company>> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashMap<String, Company> invoke() {
            List<Company> listM40620c = CompaniesDataProvider.this.m40620c();
            HashMap<String, Company> map = new HashMap<>();
            for (Company company : listM40620c) {
                Iterator<T> it = company.m38030d().iterator();
                while (it.hasNext()) {
                    map.putIfAbsent((String) it.next(), company);
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: z1.d$d */
    /* JADX INFO: compiled from: CompaniesDataProvider.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000j\n\u0012\u0004\u0012\u00020\u0001\u0018\u0001`\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "a", "()Ljava/util/HashSet;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<HashSet<String>> {

        /* JADX INFO: renamed from: e */
        public static final d f42283e = new d();

        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HashSet<String> invoke() {
            List listM39878f = AssetsProvider.m39878f(AssetsProvider.f41761a, "/preset/public_suffix_list.dat", false, 2, null);
            if (listM39878f != null) {
                return _Collections.m28190X0(listM39878f);
            }
            return null;
        }
    }

    public CompaniesDataProvider(DescriptionsSource descriptionsSource, StatisticsDataResolver statisticsDataResolver, JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(descriptionsSource, "descriptionsSource");
        Intrinsics3.m34267g(statisticsDataResolver, "statisticsDataResolver");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.descriptionsSource = descriptionsSource;
        this.jsonSerializer = jsonSerializer;
        this.companiesConfigurator = LazyJVM.m27662b(new b(statisticsDataResolver));
        CacheExpire.b bVar = CacheExpire.b.f36033b;
        this.publicSuffixesCache = new CacheBox<>(bVar, false, false, d.f42283e, 6, null);
        this.companiesCache = new CacheBox<>(bVar, false, false, new a(), 6, null);
        this.domainsWithCompaniesCache = new CacheBox<>(bVar, false, false, new c(), 6, null);
    }

    /* JADX INFO: renamed from: c */
    public final List<Company> m40620c() {
        List<Company> listM33053b = this.companiesCache.m33053b();
        return listM33053b == null ? Collections4.m28624m() : listM33053b;
    }

    /* JADX INFO: renamed from: d */
    public final CompaniesConfigurator m40621d() {
        return (CompaniesConfigurator) this.companiesConfigurator.getValue();
    }

    /* JADX INFO: renamed from: e */
    public final String m40622e(String companyId, String localeWithCountry, String localeLanguage) {
        Intrinsics3.m34267g(localeWithCountry, "localeWithCountry");
        Intrinsics3.m34267g(localeLanguage, "localeLanguage");
        if (companyId == null) {
            return null;
        }
        return m40625h(companyId, localeWithCountry, localeLanguage, this.descriptionsSource.mo40612b(), this.descriptionsSource.mo40611a());
    }

    /* JADX INFO: renamed from: f */
    public final Map<String, Company> m40623f() {
        HashMap<String, Company> mapM33053b = this.domainsWithCompaniesCache.m33053b();
        return mapM33053b != null ? mapM33053b : Maps2.m28278h();
    }

    /* JADX INFO: renamed from: g */
    public final Set<String> m40624g() {
        HashSet<String> hashSetM33053b = this.publicSuffixesCache.m33053b();
        return hashSetM33053b != null ? hashSetM33053b : Sets2.m28321d();
    }

    /* JADX INFO: renamed from: h */
    public final String m40625h(String companyId, String localeWithCountry, String localeLanguage, Map<String, ? extends Map<String, String>> i18n, Map<String, String> defaults) {
        Map<String, String> map;
        if (i18n != null && (map = i18n.get(companyId)) != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = localeWithCountry.toLowerCase(locale);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            String str = map.get(lowerCase);
            if (str != null) {
                return str;
            }
            String lowerCase2 = localeLanguage.toLowerCase(locale);
            Intrinsics3.m34266f(lowerCase2, "toLowerCase(...)");
            String str2 = map.get(lowerCase2);
            if (str2 != null) {
                return str2;
            }
        }
        if (defaults != null) {
            return defaults.get(companyId);
        }
        return null;
    }
}
