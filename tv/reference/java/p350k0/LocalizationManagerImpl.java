package p350k0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p003A2.MapExtensions;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p174T2.HttpClient;
import p174T2.HttpResponseJsonResult;
import p198W.LocalizationSettingsImpExData;
import p238a3.JsonSerializer2;
import p331i1.LocalizationInfo;
import p341j1.FilterLocalizationsJson;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Maps2;
import p431s1.DnsFilterLocalizationsSource;
import p431s1.FilterLocalizationsSource;
import p431s1.Links;
import p441t1.LocalizationSettingsStorage;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k0.b, reason: use source file name */
/* JADX INFO: compiled from: LocalizationManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b)\u0018\u0000 H2\u00020\u0001:\u0001IB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001dj\u0002`!0\u001dH\u0002¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001dj\u0002`!0\u001dH\u0002¢\u0006\u0004\b$\u0010#J\u0097\u0001\u0010'\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001dj\u0002`!0\u001d*\"\u0012\u0004\u0012\u00020\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 \u0018\u00010\u001dj\u0004\u0018\u0001`!0\u001d2\"\u0010%\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001dj\u0002`!0\u001d2\"\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\u001e\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020 0\u001dj\u0002`!0\u001dH\u0002¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001b\u0010;\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R$\u0010D\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\u001e8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010G\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020\u001e8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bE\u0010A\"\u0004\bF\u0010C¨\u0006J"}, m19802d2 = {"Lk0/b;", "Lk0/a;", "Lt1/F;", "storage", "LB4/f;", "localization", "Ls1/h;", "links", "LT2/a;", "httpClient", "La3/c;", "jsonSerializer", "Ls1/f;", "presetFilterLocalizationsSource", "Ls1/d;", "presetDnsFilterLocalizationsSource", "<init>", "(Lt1/F;LB4/f;Ls1/h;LT2/a;La3/c;Ls1/f;Ls1/d;)V", "Lm6/E;", "q1", "()V", "M1", "Lj1/a;", "localizations", "Z1", "(Lj1/a;)V", "LW/a;", "T1", "()LW/a;", "", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "R1", "()Ljava/util/Map;", "S1", "perId", "whenEmpty", "a2", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "c", "Lt1/F;", DateTokenConverter.CONVERTER_KEY, "LB4/f;", "e", "Ls1/h;", "f", "LT2/a;", "g", "La3/c;", "h", "Ls1/f;", IntegerTokenConverter.CONVERTER_KEY, "Ls1/d;", "j", "Lm6/g;", "U1", "()Lj1/a;", "defaultFiltersAndTagsLocalizations", "k", "getDefaultDnsTagLocalizations", "defaultDnsTagLocalizations", "value", "W1", "()I", "Y1", "(I)V", "localizationUpdateCounter", "V1", "X1", "dnsLocalizationUpdateCounter", "l", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LocalizationManagerImpl implements LocalizationManager {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f16536m = LoggerFactory.f1319a.m1582b(Reflection.m19809b(LocalizationManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LocalizationSettingsStorage storage;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final FilterLocalizationsSource presetFilterLocalizationsSource;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final DnsFilterLocalizationsSource presetDnsFilterLocalizationsSource;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 defaultFiltersAndTagsLocalizations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 defaultDnsTagLocalizations;

    /* JADX INFO: renamed from: k0.b$b */
    /* JADX INFO: compiled from: LocalizationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lj1/a;", "a", "()Lj1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<FilterLocalizationsJson> {
        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterLocalizationsJson invoke() {
            return LocalizationManagerImpl.this.presetDnsFilterLocalizationsSource.mo23861a();
        }
    }

    /* JADX INFO: renamed from: k0.b$c */
    /* JADX INFO: compiled from: LocalizationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lj1/a;", "a", "()Lj1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<FilterLocalizationsJson> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterLocalizationsJson invoke() {
            return LocalizationManagerImpl.this.presetFilterLocalizationsSource.mo23863a();
        }
    }

    public LocalizationManagerImpl(LocalizationSettingsStorage storage, Localization localization, Links links, HttpClient httpClient, JsonSerializer2 jsonSerializer, FilterLocalizationsSource presetFilterLocalizationsSource, DnsFilterLocalizationsSource presetDnsFilterLocalizationsSource) {
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(links, "links");
        Intrinsics.m19859f(httpClient, "httpClient");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(presetFilterLocalizationsSource, "presetFilterLocalizationsSource");
        Intrinsics.m19859f(presetDnsFilterLocalizationsSource, "presetDnsFilterLocalizationsSource");
        this.storage = storage;
        this.localization = localization;
        this.links = links;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.presetFilterLocalizationsSource = presetFilterLocalizationsSource;
        this.presetDnsFilterLocalizationsSource = presetDnsFilterLocalizationsSource;
        this.defaultFiltersAndTagsLocalizations = LazyJVM.m21605a(new c());
        this.defaultDnsTagLocalizations = LazyJVM.m21605a(new b());
    }

    @Override // p350k0.LocalizationManager
    /* JADX INFO: renamed from: M1 */
    public void mo19183M1() {
        m19193X1(m19191V1() + 1);
        if (m19191V1() < 10) {
            return;
        }
        FilterLocalizationsJson filterLocalizationsJson = (FilterLocalizationsJson) HttpResponseJsonResult.m6282a(HttpClient.a.m6229f(this.httpClient, this.links.mo15059G(), null, 2, null), FilterLocalizationsJson.INSTANCE, this.jsonSerializer);
        m19193X1(0);
        if (filterLocalizationsJson != null) {
            f16536m.debug("Passing DNS tags localization to storage");
            this.storage.mo24329e(filterLocalizationsJson.m18744d());
        }
    }

    /* JADX INFO: renamed from: R1 */
    public final Map<Integer, Map<String, LocalizationInfo>> m19187R1() {
        return m19196a2(this.storage.mo24325a(), m19190U1().m18743c(), m19190U1().m18743c());
    }

    /* JADX INFO: renamed from: S1 */
    public final Map<Integer, Map<String, LocalizationInfo>> m19188S1() {
        return m19196a2(this.storage.mo24327c(), m19190U1().m18743c(), m19190U1().m18744d());
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public LocalizationSettingsImpExData mo44P1() {
        return new LocalizationSettingsImpExData(m19187R1(), m19188S1());
    }

    /* JADX INFO: renamed from: U1 */
    public final FilterLocalizationsJson m19190U1() {
        return (FilterLocalizationsJson) this.defaultFiltersAndTagsLocalizations.getValue();
    }

    /* JADX INFO: renamed from: V1 */
    public final int m19191V1() {
        Integer numMo24330f = this.storage.mo24330f();
        if (numMo24330f != null) {
            return numMo24330f.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: W1 */
    public final int m19192W1() {
        Integer numMo24331g = this.storage.mo24331g();
        if (numMo24331g != null) {
            return numMo24331g.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: X1 */
    public final void m19193X1(int i9) {
        this.storage.mo24328d(Integer.valueOf(i9));
    }

    /* JADX INFO: renamed from: Y1 */
    public final void m19194Y1(int i9) {
        this.storage.mo24333i(Integer.valueOf(i9));
    }

    /* JADX INFO: renamed from: Z1 */
    public void m19195Z1(FilterLocalizationsJson localizations) {
        Intrinsics.m19859f(localizations, "localizations");
        this.storage.mo24332h(localizations.m18743c());
        this.storage.mo24326b(localizations.m18744d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a2 */
    public final Map<Integer, Map<String, LocalizationInfo>> m19196a2(Map<Integer, ? extends Map<String, LocalizationInfo>> map, Map<Integer, ? extends Map<String, LocalizationInfo>> map2, Map<Integer, ? extends Map<String, LocalizationInfo>> map3) {
        Set<Map.Entry<Integer, ? extends Map<String, LocalizationInfo>>> setEntrySet = map.entrySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            int iIntValue = ((Number) entry.getKey()).intValue();
            Map<String, LocalizationInfo> map4 = (Map) entry.getValue();
            if (map4 == null) {
                map4 = map2.get(Integer.valueOf(iIntValue));
            }
            Tuples tuplesM21624a = map4 != null ? Tuples3.m21624a(Integer.valueOf(iIntValue), map4) : null;
            if (tuplesM21624a != null) {
                arrayList.add(tuplesM21624a);
            }
        }
        Map<Integer, Map<String, LocalizationInfo>> mapM98b = MapExtensions.m98b(Maps2.m21997s(arrayList));
        return mapM98b == null ? map3 : mapM98b;
    }

    @Override // p350k0.LocalizationManager
    /* JADX INFO: renamed from: q1 */
    public void mo19184q1() {
        m19194Y1(m19192W1() + 1);
        if (m19192W1() < 10) {
            return;
        }
        FilterLocalizationsJson filterLocalizationsJson = (FilterLocalizationsJson) HttpResponseJsonResult.m6282a(HttpClient.a.m6229f(this.httpClient, this.links.mo15072m(), null, 2, null), FilterLocalizationsJson.INSTANCE, this.jsonSerializer);
        m19194Y1(0);
        if (filterLocalizationsJson != null) {
            f16536m.debug("Passing filters localization to storage");
            m19195Z1(filterLocalizationsJson);
        }
    }
}
