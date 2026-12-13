package p437p0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p032D1.DnsFilterLocalizationsSource;
import p032D1.FilterLocalizationsSource;
import p032D1.Links;
import p042E1.LocalizationSettingsStorage;
import p056F5.LocaleInfo;
import p056F5.Localization;
import p164Q3.HttpClient;
import p164Q3.HttpResponseJsonResult;
import p234X3.JsonSerializer2;
import p261a0.LocalizationSettingsImpExData;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Maps2;
import p449q1.LocalizationInfo;
import p460r1.FilterLocalizationsJson;
import p488t7.InterfaceC10177a;
import p528x3.MapExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: p0.b, reason: use source file name */
/* JADX INFO: compiled from: LocalizationManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b+\u0018\u0000 R2\u00020\u0001:\u0001SB?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\u00122\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00122\u0006\u0010$\u001a\u00020!H\u0016¢\u0006\u0004\b%\u0010&J+\u0010*\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'j\u0002`)0'H\u0002¢\u0006\u0004\b*\u0010+J+\u0010,\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'j\u0002`)0'H\u0002¢\u0006\u0004\b,\u0010+J\u0097\u0001\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'j\u0002`)0'*\"\u0012\u0004\u0012\u00020\u0016\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u0018\u0018\u00010'j\u0004\u0018\u0001`)0'2\"\u0010-\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'j\u0002`)0'2\"\u0010.\u001a\u001e\u0012\u0004\u0012\u00020\u0016\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'j\u0002`)0'H\u0002¢\u0006\u0004\b/\u00100J%\u00101\u001a\u0004\u0018\u00010\u0018*\u0012\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00180'j\u0002`)H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010E\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010B\u001a\u0004\bG\u0010DR$\u0010N\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u00168B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010Q\u001a\u00020\u00162\u0006\u0010I\u001a\u00020\u00168B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bO\u0010K\"\u0004\bP\u0010M¨\u0006T"}, m34209d2 = {"Lp0/b;", "Lp0/a;", "LE1/F;", "storage", "LF5/f;", "localization", "LD1/h;", "links", "LQ3/a;", "httpClient", "LX3/c;", "jsonSerializer", "LD1/f;", "presetFilterLocalizationsSource", "LD1/d;", "presetDnsFilterLocalizationsSource", "<init>", "(LE1/F;LF5/f;LD1/h;LQ3/a;LX3/c;LD1/f;LD1/d;)V", "Le7/E;", "k8", "()V", "hb", "", "id", "Lq1/a;", "P0", "(I)Lq1/a;", "j0", "W2", "Lr1/a;", "localizations", "C7", "(Lr1/a;)V", "La0/a;", "c2", "()La0/a;", "params", "K1", "(La0/a;)V", "", "", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "R0", "()Ljava/util/Map;", "U0", "perId", "whenEmpty", "T9", "(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;", "s6", "(Ljava/util/Map;)Lq1/a;", "c", "LE1/F;", DateTokenConverter.CONVERTER_KEY, "LF5/f;", "e", "LD1/h;", "f", "LQ3/a;", "g", "LX3/c;", "h", "LD1/f;", IntegerTokenConverter.CONVERTER_KEY, "LD1/d;", "j", "Le7/g;", "O2", "()Lr1/a;", "defaultFiltersAndTagsLocalizations", "k", "e2", "defaultDnsTagLocalizations", "value", "A5", "()I", "o7", "(I)V", "localizationUpdateCounter", "S2", "N6", "dnsLocalizationUpdateCounter", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LocalizationManagerImpl implements LocalizationManager {

    /* JADX INFO: renamed from: m */
    public static final Logger2 f39075m = LoggerFactory.f756a.m1215b(Reflection.m34216b(LocalizationManager.class));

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

    /* JADX INFO: renamed from: p0.b$b */
    /* JADX INFO: compiled from: LocalizationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr1/a;", "a", "()Lr1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<FilterLocalizationsJson> {
        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterLocalizationsJson invoke() {
            return LocalizationManagerImpl.this.presetDnsFilterLocalizationsSource.mo1670a();
        }
    }

    /* JADX INFO: renamed from: p0.b$c */
    /* JADX INFO: compiled from: LocalizationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lr1/a;", "a", "()Lr1/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<FilterLocalizationsJson> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final FilterLocalizationsJson invoke() {
            return LocalizationManagerImpl.this.presetFilterLocalizationsSource.mo1672a();
        }
    }

    public LocalizationManagerImpl(LocalizationSettingsStorage storage, Localization localization, Links links, HttpClient httpClient, JsonSerializer2 jsonSerializer, FilterLocalizationsSource presetFilterLocalizationsSource, DnsFilterLocalizationsSource presetDnsFilterLocalizationsSource) {
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(httpClient, "httpClient");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(presetFilterLocalizationsSource, "presetFilterLocalizationsSource");
        Intrinsics3.m34267g(presetDnsFilterLocalizationsSource, "presetDnsFilterLocalizationsSource");
        this.storage = storage;
        this.localization = localization;
        this.links = links;
        this.httpClient = httpClient;
        this.jsonSerializer = jsonSerializer;
        this.presetFilterLocalizationsSource = presetFilterLocalizationsSource;
        this.presetDnsFilterLocalizationsSource = presetDnsFilterLocalizationsSource;
        this.defaultFiltersAndTagsLocalizations = LazyJVM.m27662b(new c());
        this.defaultDnsTagLocalizations = LazyJVM.m27662b(new b());
    }

    /* JADX INFO: renamed from: A5 */
    public final int m37182A5() {
        Integer numMo2295h3 = this.storage.mo2295h3();
        if (numMo2295h3 != null) {
            return numMo2295h3.intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: C7 */
    public void m37183C7(FilterLocalizationsJson localizations) {
        Intrinsics3.m34267g(localizations, "localizations");
        this.storage.mo2296i3(localizations.m37716c());
        this.storage.mo2287Z2(localizations.m37717d());
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(LocalizationSettingsImpExData params) {
        Map<Integer, ? extends Map<String, LocalizationInfo>> mapM39828b;
        Map<Integer, ? extends Map<String, LocalizationInfo>> mapM39828b2;
        Intrinsics3.m34267g(params, "params");
        Map<Integer, Map<String, LocalizationInfo>> mapM14230b = params.m14230b();
        if (mapM14230b != null && (mapM39828b2 = MapExtensions.m39828b(mapM14230b)) != null) {
            this.storage.mo2293f3(mapM39828b2);
        }
        Map<Integer, Map<String, LocalizationInfo>> mapM14231c = params.m14231c();
        if (mapM14231c == null || (mapM39828b = MapExtensions.m39828b(mapM14231c)) == null) {
            return;
        }
        this.storage.mo2294g3(mapM39828b);
    }

    /* JADX INFO: renamed from: N6 */
    public final void m37185N6(int i10) {
        this.storage.mo2290c3(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: O2 */
    public final FilterLocalizationsJson m37186O2() {
        return (FilterLocalizationsJson) this.defaultFiltersAndTagsLocalizations.getValue();
    }

    @Override // p437p0.LocalizationManager
    /* JADX INFO: renamed from: P0 */
    public LocalizationInfo mo37175P0(int id) {
        Map<String, LocalizationInfo> mapMo2283P0 = this.storage.mo2283P0(id);
        if (mapMo2283P0 == null) {
            mapMo2283P0 = m37186O2().m37716c().get(Integer.valueOf(id));
        }
        if (mapMo2283P0 != null) {
            return m37194s6(mapMo2283P0);
        }
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final Map<Integer, Map<String, LocalizationInfo>> m37187R0() {
        return m37189T9(this.storage.mo2286Y2(), m37186O2().m37716c(), m37186O2().m37716c());
    }

    /* JADX INFO: renamed from: S2 */
    public final int m37188S2() {
        Integer numMo2292e3 = this.storage.mo2292e3();
        if (numMo2292e3 != null) {
            return numMo2292e3.intValue();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: T9 */
    public final Map<Integer, Map<String, LocalizationInfo>> m37189T9(Map<Integer, ? extends Map<String, LocalizationInfo>> map, Map<Integer, ? extends Map<String, LocalizationInfo>> map2, Map<Integer, ? extends Map<String, LocalizationInfo>> map3) {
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
            Tuples tuplesM27680a = map4 != null ? Tuples3.m27680a(Integer.valueOf(iIntValue), map4) : null;
            if (tuplesM27680a != null) {
                arrayList.add(tuplesM27680a);
            }
        }
        Map<Integer, Map<String, LocalizationInfo>> mapM39828b = MapExtensions.m39828b(Maps2.m28289s(arrayList));
        return mapM39828b == null ? map3 : mapM39828b;
    }

    /* JADX INFO: renamed from: U0 */
    public final Map<Integer, Map<String, LocalizationInfo>> m37190U0() {
        return m37189T9(this.storage.mo2288a3(), m37186O2().m37716c(), m37186O2().m37717d());
    }

    @Override // p437p0.LocalizationManager
    /* JADX INFO: renamed from: W2 */
    public LocalizationInfo mo37176W2(int id) {
        Map<String, LocalizationInfo> mapMo2284W2 = this.storage.mo2284W2(id);
        if (mapMo2284W2 == null) {
            mapMo2284W2 = m37192e2().m37717d().get(Integer.valueOf(id));
        }
        if (mapMo2284W2 != null) {
            return m37194s6(mapMo2284W2);
        }
        return null;
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: c2, reason: merged with bridge method [inline-methods] */
    public LocalizationSettingsImpExData mo1066sb() {
        return new LocalizationSettingsImpExData(m37187R0(), m37190U0());
    }

    /* JADX INFO: renamed from: e2 */
    public final FilterLocalizationsJson m37192e2() {
        return (FilterLocalizationsJson) this.defaultDnsTagLocalizations.getValue();
    }

    @Override // p437p0.LocalizationManager
    /* JADX INFO: renamed from: hb */
    public void mo37177hb() {
        m37185N6(m37188S2() + 1);
        if (m37188S2() < 10) {
            return;
        }
        FilterLocalizationsJson filterLocalizationsJson = (FilterLocalizationsJson) HttpResponseJsonResult.m10219a(HttpClient.a.m10166f(this.httpClient, this.links.mo1644d0(), null, 2, null), FilterLocalizationsJson.INSTANCE, this.jsonSerializer);
        m37185N6(0);
        if (filterLocalizationsJson != null) {
            f39075m.debug("Passing DNS tags localization to storage");
            this.storage.mo2291d3(filterLocalizationsJson.m37717d());
        }
    }

    @Override // p437p0.LocalizationManager
    /* JADX INFO: renamed from: j0 */
    public LocalizationInfo mo37178j0(int id) {
        Map<String, LocalizationInfo> mapMo2297j0 = this.storage.mo2297j0(id);
        if (mapMo2297j0 == null) {
            mapMo2297j0 = m37186O2().m37717d().get(Integer.valueOf(id));
        }
        if (mapMo2297j0 != null) {
            return m37194s6(mapMo2297j0);
        }
        return null;
    }

    @Override // p437p0.LocalizationManager
    /* JADX INFO: renamed from: k8 */
    public void mo37179k8() {
        m37193o7(m37182A5() + 1);
        if (m37182A5() < 10) {
            return;
        }
        FilterLocalizationsJson filterLocalizationsJson = (FilterLocalizationsJson) HttpResponseJsonResult.m10219a(HttpClient.a.m10166f(this.httpClient, this.links.mo1667x(), null, 2, null), FilterLocalizationsJson.INSTANCE, this.jsonSerializer);
        m37193o7(0);
        if (filterLocalizationsJson != null) {
            f39075m.debug("Passing filters localization to storage");
            m37183C7(filterLocalizationsJson);
        }
    }

    /* JADX INFO: renamed from: o7 */
    public final void m37193o7(int i10) {
        this.storage.mo2298j3(Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: s6 */
    public final LocalizationInfo m37194s6(Map<String, LocalizationInfo> map) {
        LocaleInfo localeInfoM3187a = this.localization.m3187a();
        LocalizationInfo localizationInfo = map.get(localeInfoM3187a.m3186d());
        if (localizationInfo != null) {
            return localizationInfo;
        }
        LocalizationInfo localizationInfo2 = map.get(localeInfoM3187a.m3185c());
        return localizationInfo2 == null ? map.get(localeInfoM3187a.getLanguage()) : localizationInfo2;
    }
}
