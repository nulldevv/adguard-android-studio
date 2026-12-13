package p441t1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiConsumer;
import p016B6.InterfaceC0107a;
import p070H6._Ranges;
import p197V7.StringNumberConversions;
import p197V7.Strings2;
import p197V7.StringsJVM;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p293e3.ObjectValueMapDeserializers2;
import p293e3.ObjectValueMapSerializer;
import p323h3.StorageKey;
import p331i1.LocalizationInfo;
import p376m6.Unit;
import p386n6.Iterables2;
import p386n6.MapsJVM;
import p391o1.LocalizationsStorageKey;
import p391o1.LocalizationsStorageKey2;
import p391o1.LocalizationsStorageKey3;
import p391o1.StorageKey2;
import p423r3.PreferencesAdapter;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: t1.I, reason: use source file name */
/* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\u0018\u0000 \u00152\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0010\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r0\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f\u0018\u00010\nj\u0004\u0018\u0001`\r0\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J3\u0010\u0015\u001a\u00020\u00142\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J3\u0010\u0017\u001a\u00020\u00142\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0016J3\u0010\u0018\u001a\u00020\u00142\"\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001eRP\u0010\"\u001a>\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r0\u001fj\u001e\u0012\u0004\u0012\u00020\u000b\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nj\u0002`\r` 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010'\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%R.\u0010/\u001a\u0004\u0018\u00010\b2\b\u0010(\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R.\u00100\u001a\u0004\u0018\u00010\b2\b\u0010(\u001a\u0004\u0018\u00010\b8V@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010*\u001a\u0004\b)\u0010,\"\u0004\b$\u0010.¨\u00061"}, m19802d2 = {"Lt1/I;", "Lt1/F;", "Lr3/b;", "prefsAdapter", "La3/c;", "jsonSerializer", "<init>", "(Lr3/b;La3/c;)V", "", "id", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "o", "(I)Ljava/util/Map;", "a", "()Ljava/util/Map;", "c", "newLocalizations", "Lm6/E;", "h", "(Ljava/util/Map;)V", "b", "e", "", "q", "()Ljava/util/List;", "p", "Lr3/b;", "La3/c;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "prefsLocalizationsCache", "", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/Object;", "filtersSynchronizer", "tagsSynchronizer", "value", "f", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Integer;)V", "localizationUpdateCounter", "dnsLocalizationUpdateCounter", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class LocalizationSettingsStorageImpl implements LocalizationSettingsStorage {

    /* JADX INFO: renamed from: i */
    public static final Logger2 f20456i = LoggerFactory.f1319a.m1582b(Reflection.m19809b(LocalizationSettingsStorage.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PreferencesAdapter prefsAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final JsonSerializer2 jsonSerializer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<String, Map<String, LocalizationInfo>> prefsLocalizationsCache;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Object filtersSynchronizer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Object tagsSynchronizer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Integer localizationUpdateCounter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Integer dnsLocalizationUpdateCounter;

    /* JADX INFO: renamed from: t1.I$b */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\u0004\u0018\u0001`\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m19802d2 = {"", "it", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "a", "(Ljava/lang/String;)Ljava/util/Map;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<String, Map<String, ? extends LocalizationInfo>> {

        /* JADX INFO: renamed from: t1.I$b$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Li1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<JsonDeserializable<LocalizationInfo>> {

            /* JADX INFO: renamed from: e */
            public static final a f20465e = new a();

            public a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<LocalizationInfo> invoke() {
                return LocalizationInfo.INSTANCE;
            }
        }

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map<String, LocalizationInfo> invoke(String it) {
            Intrinsics.m19859f(it, "it");
            return (Map) LocalizationSettingsStorageImpl.this.jsonSerializer.mo8706a(it, new ObjectValueMapDeserializers2(a.f20465e));
        }
    }

    /* JADX INFO: renamed from: t1.I$c */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"", Action.KEY_ATTRIBUTE, "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "info", "Lm6/E;", "a", "(Ljava/lang/Integer;Ljava/util/Map;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements Function2<Integer, Map<String, ? extends LocalizationInfo>, Unit> {

        /* JADX INFO: renamed from: t1.I$c$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "", "Li1/a;", "info", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Map<String, ? extends LocalizationInfo>, String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LocalizationSettingsStorageImpl f20467e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalizationSettingsStorageImpl localizationSettingsStorageImpl) {
                super(1);
                this.f20467e = localizationSettingsStorageImpl;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(Map<String, LocalizationInfo> info) {
                Intrinsics.m19859f(info, "info");
                return this.f20467e.jsonSerializer.mo8708c(new ObjectValueMapSerializer(info));
            }
        }

        public c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m24346a(Integer key, Map<String, LocalizationInfo> info) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(info, "info");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(info.size()));
            Iterator<T> it = info.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(StringsJVM.m7128E((String) entry.getKey(), "_", "-", false, 4, null), entry.getValue());
            }
            LocalizationsStorageKey localizationsStorageKey = new LocalizationsStorageKey(key.intValue());
            LocalizationSettingsStorageImpl localizationSettingsStorageImpl = LocalizationSettingsStorageImpl.this;
            localizationSettingsStorageImpl.prefsAdapter.mo18798s(localizationsStorageKey, linkedHashMap, new a(localizationSettingsStorageImpl));
            localizationSettingsStorageImpl.prefsLocalizationsCache.put(localizationsStorageKey.getValue(), linkedHashMap);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Integer num, Map<String, ? extends LocalizationInfo> map) {
            m24346a(num, map);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: t1.I$d */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "", "Li1/a;", "info", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Map<String, ? extends LocalizationInfo>, String> {
        public d() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke(Map<String, LocalizationInfo> info) {
            Intrinsics.m19859f(info, "info");
            return LocalizationSettingsStorageImpl.this.jsonSerializer.mo8708c(new ObjectValueMapSerializer(info));
        }
    }

    /* JADX INFO: renamed from: t1.I$e */
    /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u0002`\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m19802d2 = {"", Action.KEY_ATTRIBUTE, "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "info", "Lm6/E;", "a", "(Ljava/lang/Integer;Ljava/util/Map;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<Integer, Map<String, ? extends LocalizationInfo>, Unit> {

        /* JADX INFO: renamed from: t1.I$e$a */
        /* JADX INFO: compiled from: LocalizationSettingsStorageImpl.kt */
        @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "", "Li1/a;", "info", "a", "(Ljava/util/Map;)Ljava/lang/String;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Map<String, ? extends LocalizationInfo>, String> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LocalizationSettingsStorageImpl f20470e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalizationSettingsStorageImpl localizationSettingsStorageImpl) {
                super(1);
                this.f20470e = localizationSettingsStorageImpl;
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final String invoke(Map<String, LocalizationInfo> info) {
                Intrinsics.m19859f(info, "info");
                return this.f20470e.jsonSerializer.mo8708c(new ObjectValueMapSerializer(info));
            }
        }

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m24349a(Integer key, Map<String, LocalizationInfo> info) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(info, "info");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(info.size()));
            Iterator<T> it = info.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(StringsJVM.m7128E((String) entry.getKey(), "_", "-", false, 4, null), entry.getValue());
            }
            LocalizationsStorageKey3 localizationsStorageKey3 = new LocalizationsStorageKey3(key.intValue());
            LocalizationSettingsStorageImpl localizationSettingsStorageImpl = LocalizationSettingsStorageImpl.this;
            localizationSettingsStorageImpl.prefsAdapter.mo18798s(localizationsStorageKey3, linkedHashMap, new a(localizationSettingsStorageImpl));
            localizationSettingsStorageImpl.prefsLocalizationsCache.put(localizationsStorageKey3.getValue(), linkedHashMap);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Integer num, Map<String, ? extends LocalizationInfo> map) {
            m24349a(num, map);
            return Unit.f18551a;
        }
    }

    public LocalizationSettingsStorageImpl(PreferencesAdapter prefsAdapter, JsonSerializer2 jsonSerializer) {
        Intrinsics.m19859f(prefsAdapter, "prefsAdapter");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        this.prefsAdapter = prefsAdapter;
        this.jsonSerializer = jsonSerializer;
        this.prefsLocalizationsCache = new HashMap<>();
        this.filtersSynchronizer = new Object();
        this.tagsSynchronizer = new Object();
    }

    /* JADX INFO: renamed from: r */
    public static final void m24339r(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.m19859f(tmp0, "$tmp0");
        tmp0.mo26418invoke(obj, obj2);
    }

    /* JADX INFO: renamed from: s */
    public static final void m24340s(Function2 tmp0, Object obj, Object obj2) {
        Intrinsics.m19859f(tmp0, "$tmp0");
        tmp0.mo26418invoke(obj, obj2);
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: a */
    public Map<Integer, Map<String, LocalizationInfo>> mo24325a() {
        LinkedHashMap linkedHashMap;
        synchronized (this.filtersSynchronizer) {
            List<Integer> listM24342p = m24342p();
            linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listM24342p, 10)), 16));
            for (Object obj : listM24342p) {
                linkedHashMap.put(obj, m24341o(((Number) obj).intValue()));
            }
        }
        return linkedHashMap;
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: b */
    public void mo24326b(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics.m19859f(newLocalizations, "newLocalizations");
        synchronized (this.tagsSynchronizer) {
            final e eVar = new e();
            newLocalizations.forEach(new BiConsumer() { // from class: t1.H
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    LocalizationSettingsStorageImpl.m24340s(eVar, obj, obj2);
                }
            });
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: c */
    public Map<Integer, Map<String, LocalizationInfo>> mo24327c() {
        LinkedHashMap linkedHashMap;
        synchronized (this.tagsSynchronizer) {
            List<Integer> listM24343q = m24343q();
            linkedHashMap = new LinkedHashMap(_Ranges.m2279c(MapsJVM.m21982d(Iterables2.m22336x(listM24343q, 10)), 16));
            for (Object obj : listM24343q) {
                linkedHashMap.put(obj, m24341o(((Number) obj).intValue()));
            }
        }
        return linkedHashMap;
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: d */
    public void mo24328d(Integer num) {
        this.prefsAdapter.mo18793n(StorageKey2.DnsLocalizationUpdateCounter, num);
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: e */
    public void mo24329e(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics.m19859f(newLocalizations, "newLocalizations");
        synchronized (this.tagsSynchronizer) {
            final c cVar = new c();
            newLocalizations.forEach(new BiConsumer() { // from class: t1.G
                @Override // java.util.function.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    LocalizationSettingsStorageImpl.m24339r(cVar, obj, obj2);
                }
            });
            Unit unit = Unit.f18551a;
        }
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: f */
    public Integer mo24330f() {
        return this.prefsAdapter.mo18795p(StorageKey2.DnsLocalizationUpdateCounter, this.dnsLocalizationUpdateCounter);
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: g */
    public Integer mo24331g() {
        return this.prefsAdapter.mo18795p(StorageKey2.LocalizationUpdateCounter, this.localizationUpdateCounter);
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: h */
    public void mo24332h(Map<Integer, ? extends Map<String, LocalizationInfo>> newLocalizations) {
        Intrinsics.m19859f(newLocalizations, "newLocalizations");
        synchronized (this.filtersSynchronizer) {
            try {
                for (Map.Entry<Integer, ? extends Map<String, LocalizationInfo>> entry : newLocalizations.entrySet()) {
                    int iIntValue = entry.getKey().intValue();
                    Map<String, LocalizationInfo> value = entry.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(value.size()));
                    for (Object obj : value.entrySet()) {
                        linkedHashMap.put(StringsJVM.m7128E((String) ((Map.Entry) obj).getKey(), "_", "-", false, 4, null), ((Map.Entry) obj).getValue());
                    }
                    LocalizationsStorageKey2 localizationsStorageKey2 = new LocalizationsStorageKey2(iIntValue);
                    this.prefsAdapter.mo18798s(localizationsStorageKey2, linkedHashMap, new d());
                    this.prefsLocalizationsCache.put(localizationsStorageKey2.getValue(), linkedHashMap);
                }
                Unit unit = Unit.f18551a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p441t1.LocalizationSettingsStorage
    /* JADX INFO: renamed from: i */
    public void mo24333i(Integer num) {
        this.prefsAdapter.mo18793n(StorageKey2.LocalizationUpdateCounter, num);
    }

    /* JADX INFO: renamed from: o */
    public Map<String, LocalizationInfo> m24341o(int id) {
        LocalizationsStorageKey2 localizationsStorageKey2 = new LocalizationsStorageKey2(id);
        Map<String, LocalizationInfo> map = (Map) this.prefsAdapter.mo18794o(localizationsStorageKey2, this.prefsLocalizationsCache.get(localizationsStorageKey2.getValue()), new b());
        if (map == null) {
            return null;
        }
        this.prefsLocalizationsCache.put(localizationsStorageKey2.getValue(), map);
        return map;
    }

    /* JADX INFO: renamed from: p */
    public final List<Integer> m24342p() {
        Set<StorageKey> setMo18791l = this.prefsAdapter.mo18791l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setMo18791l) {
            if (StringsJVM.m7134K(((StorageKey) obj).getValue(), "filter_", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer numM7120m = StringNumberConversions.m7120m(Strings2.m7167Q0(((StorageKey) it.next()).getValue(), "filter_", null, 2, null));
            if (numM7120m != null) {
                arrayList2.add(numM7120m);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: q */
    public final List<Integer> m24343q() {
        Set<StorageKey> setMo18791l = this.prefsAdapter.mo18791l();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setMo18791l) {
            if (StringsJVM.m7134K(((StorageKey) obj).getValue(), "tag_", false, 2, null)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Integer numM7120m = StringNumberConversions.m7120m(Strings2.m7167Q0(((StorageKey) it.next()).getValue(), "tag_", null, 2, null));
            if (numM7120m != null) {
                arrayList2.add(numM7120m);
            }
        }
        return arrayList2;
    }
}
