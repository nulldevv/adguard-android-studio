package p546z1;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p280b4.ObjectValueMapDeserializers2;
import p280b4.PrimitiveValueMapDeserializer;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p374j3.CacheBox;
import p374j3.CacheExpire;
import p482t1.CompaniesDescriptionsJson;
import p488t7.InterfaceC10177a;
import p530x5.AssetsProvider;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: z1.a, reason: use source file name */
/* JADX INFO: compiled from: AssetDescriptionsSource.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ)\u0010\n\u001a\u001c\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u000bR&\u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\rR2\u0010\u0010\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00060\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\r¨\u0006\u0011"}, m34209d2 = {"Lz1/a;", "Lz1/e;", "LX3/c;", "jsonSerializer", "<init>", "(LX3/c;)V", "", "", "a", "()Ljava/util/Map;", "b", "LX3/c;", "Lj3/a;", "Lj3/a;", "defaultsCache", "c", "i18nCache", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AssetDescriptionsSource implements DescriptionsSource {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CacheBox<Map<String, String>> defaultsCache;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CacheBox<Map<String, Map<String, String>>> i18nCache;

    /* JADX INFO: renamed from: z1.a$a */
    /* JADX INFO: compiled from: AssetDescriptionsSource.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Map<String, ? extends String>> {
        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<String, ? extends String> invoke() {
            Map<String, CompaniesDescriptionsJson.CompanyDescriptionJson> mapM38013a;
            AssetsProvider assetsProvider = AssetsProvider.f41761a;
            CompaniesDescriptionsJson.Companion companion = CompaniesDescriptionsJson.INSTANCE;
            JsonSerializer2 jsonSerializer2 = AssetDescriptionsSource.this.jsonSerializer;
            String strM39880d = assetsProvider.m39880d("/preset/companies.json");
            CompaniesDescriptionsJson companiesDescriptionsJson = (CompaniesDescriptionsJson) (strM39880d == null ? null : jsonSerializer2.mo13517b(strM39880d, companion));
            if (companiesDescriptionsJson == null || (mapM38013a = companiesDescriptionsJson.m38013a()) == null) {
                return Maps2.m28278h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(mapM38013a.size()));
            Iterator<T> it = mapM38013a.entrySet().iterator();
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

    /* JADX INFO: renamed from: z1.a$b */
    /* JADX INFO: compiled from: AssetDescriptionsSource.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u001c\u0012\u0004\u0012\u00020\u0002\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Map<String, ? extends Map<String, ? extends String>>> {

        /* JADX INFO: renamed from: z1.a$b$a */
        /* JADX INFO: compiled from: AssetDescriptionsSource.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LX3/a;", "", "", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends String>>> {

            /* JADX INFO: renamed from: e */
            public static final a f42270e = new a();

            public a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<Map<String, String>> invoke() {
                return PrimitiveValueMapDeserializer.INSTANCE.m15538d();
            }
        }

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Map<String, ? extends Map<String, ? extends String>> invoke() {
            AssetsProvider assetsProvider = AssetsProvider.f41761a;
            ObjectValueMapDeserializers2 objectValueMapDeserializers2 = new ObjectValueMapDeserializers2(a.f42270e);
            JsonSerializer2 jsonSerializer2 = AssetDescriptionsSource.this.jsonSerializer;
            String strM39880d = assetsProvider.m39880d("/preset/companies_i18n.json");
            Map map = (Map) (strM39880d == null ? null : jsonSerializer2.mo13517b(strM39880d, objectValueMapDeserializers2));
            if (map == null) {
                return Maps2.m28278h();
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map.size()));
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Map map2 = (Map) entry.getValue();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : map2.entrySet()) {
                    if (((String) entry2.getValue()).length() > 0) {
                        linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                    }
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(MapsJVM.m28274d(linkedHashMap2.size()));
                for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
                    String lowerCase = ((String) entry3.getKey()).toLowerCase(Locale.ROOT);
                    Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                    linkedHashMap3.put(lowerCase, entry3.getValue());
                }
                linkedHashMap.put(key, linkedHashMap3);
            }
            return linkedHashMap;
        }
    }

    public AssetDescriptionsSource(JsonSerializer2 jsonSerializer) {
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        this.jsonSerializer = jsonSerializer;
        CacheExpire.b bVar = CacheExpire.b.f36033b;
        this.defaultsCache = new CacheBox<>(bVar, false, false, new a(), 6, null);
        this.i18nCache = new CacheBox<>(bVar, false, false, new b(), 6, null);
    }

    @Override // p546z1.DescriptionsSource
    /* JADX INFO: renamed from: a */
    public Map<String, String> mo40611a() {
        return this.defaultsCache.m33053b();
    }

    @Override // p546z1.DescriptionsSource
    /* JADX INFO: renamed from: b */
    public Map<String, Map<String, String>> mo40612b() {
        return this.i18nCache.m33053b();
    }
}
