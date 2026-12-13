package p391o1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p293e3.ObjectValueMapDeserializers2;
import p293e3.PrimitiveValueMapDeserializer;
import p351k1.CompaniesDescriptionsJson;
import p372m2.CacheBox;
import p372m2.CacheExpire;
import p386n6.Maps2;
import p386n6.MapsJVM;
import p444t4.AssetsProvider;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o1.a, reason: use source file name */
/* JADX INFO: compiled from: AssetDescriptionsSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R&\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR2\u0010\u000f\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f¨\u0006\u0010"}, m19802d2 = {"Lo1/a;", "Lo1/e;", "La3/c;", "jsonSerializer", "<init>", "(La3/c;)V", "a", "La3/c;", "Lm2/a;", "", "", "b", "Lm2/a;", "defaultsCache", "c", "i18nCache", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AssetDescriptionsSource implements DescriptionsSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CacheBox<Map<String, String>> defaultsCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CacheBox<Map<String, Map<String, String>>> i18nCache;

    /* JADX INFO: renamed from: o1.a$a */
    /* JADX INFO: compiled from: AssetDescriptionsSource.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<Map<String, ? extends String>> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<String, ? extends String> invoke() {
            Map<String, CompaniesDescriptionsJson.CompanyDescriptionJson> mapM19199a;
            AssetsProvider assetsProvider = AssetsProvider.f20767a;
            CompaniesDescriptionsJson.Companion companion = CompaniesDescriptionsJson.INSTANCE;
            JsonSerializer2 jsonSerializer2 = AssetDescriptionsSource.this.jsonSerializer;
            String strM24704d = assetsProvider.m24704d("/preset/companies.json");
            CompaniesDescriptionsJson companiesDescriptionsJson = (CompaniesDescriptionsJson) (strM24704d == null ? null : jsonSerializer2.mo8706a(strM24704d, companion));
            if (companiesDescriptionsJson == null || (mapM19199a = companiesDescriptionsJson.m19199a()) == null) {
                return Maps2.m21986h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(mapM19199a.size()));
            Iterator<T> it = mapM19199a.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), ((CompaniesDescriptionsJson.CompanyDescriptionJson) entry.getValue()).getDescription());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                if (((String) entry2.getValue()).length() > 0) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            return linkedHashMap2;
        }
    }

    /* JADX INFO: renamed from: o1.a$b */
    /* JADX INFO: compiled from: AssetDescriptionsSource.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class b extends Lambda implements InterfaceC0107a<Map<String, ? extends Map<String, ? extends String>>> {

        /* JADX INFO: renamed from: o1.a$b$a */
        /* JADX INFO: compiled from: AssetDescriptionsSource.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"La3/a;", "", "", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<JsonDeserializable<Map<String, ? extends String>>> {

            /* JADX INFO: renamed from: e */
            public static final a f18921e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<Map<String, String>> invoke() {
                return PrimitiveValueMapDeserializer.INSTANCE.m14492d();
            }
        }

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Map<String, ? extends Map<String, ? extends String>> invoke() {
            AssetsProvider assetsProvider = AssetsProvider.f20767a;
            ObjectValueMapDeserializers2 objectValueMapDeserializers2 = new ObjectValueMapDeserializers2(a.f18921e);
            JsonSerializer2 jsonSerializer2 = AssetDescriptionsSource.this.jsonSerializer;
            String strM24704d = assetsProvider.m24704d("/preset/companies_i18n.json");
            Map map = (Map) (strM24704d == null ? null : jsonSerializer2.mo8706a(strM24704d, objectValueMapDeserializers2));
            if (map == null) {
                return Maps2.m21986h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Map map2 = (Map) entry.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : map2.entrySet()) {
                    if (((String) entry2.getValue()).length() > 0) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsJVM.m21982d(linkedHashMap2.size()));
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    String lowerCase = ((String) entry3.getKey()).toLowerCase(Locale.ROOT);
                    Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
                    linkedHashMap3.put(lowerCase, entry3.getValue());
                }
                linkedHashMap.put(key, linkedHashMap3);
            }
            return linkedHashMap;
        }
    }

    public AssetDescriptionsSource(JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
        CacheExpire.b bVar = CacheExpire.b.f18368b;
        this.defaultsCache = new CacheBox<>(bVar, false, false, new a(), 6, null);
        this.i18nCache = new CacheBox<>(bVar, false, false, new b(), 6, null);
    }
}
