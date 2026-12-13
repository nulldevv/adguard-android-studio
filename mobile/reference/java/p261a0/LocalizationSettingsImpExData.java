package p261a0;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p110L.DataKey;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p280b4.ObjectValueMapDeserializers;
import p280b4.ObjectValueMapDeserializers2;
import p280b4.ObjectValueMapSerializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7.MapsJVM;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: a0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\u0010BS\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u0002\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ`\u0010\u0010\u001a\u00020\u00002&\b\u0002\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u00022&\b\u0002\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR5\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006\""}, m34209d2 = {"La0/a;", "LX3/b;", "", "", "", "Lq1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "filtersLocalizations", "tagsLocalization", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "a", "(Ljava/util/Map;Ljava/util/Map;)La0/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Map;", "b", "()Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, "c", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LocalizationSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> filtersLocalizations;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> tagsLocalization;

    /* JADX INFO: renamed from: a0.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"La0/a$a;", "LX3/a;", "La0/a;", "<init>", "()V", "c", "()La0/a;", "Lc4/a;", "view", "b", "(Lc4/a;)La0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<LocalizationSettingsImpExData> {

        /* JADX INFO: renamed from: a0.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11017a extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo>>> {

            /* JADX INFO: renamed from: e */
            public static final C11017a f12805e = new C11017a();

            /* JADX INFO: renamed from: a0.a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11018a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

                /* JADX INFO: renamed from: e */
                public static final C11018a f12806e = new C11018a();

                public C11018a() {
                    super(0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final JsonDeserializable<LocalizationInfo> invoke() {
                    return LocalizationInfo.INSTANCE;
                }
            }

            public C11017a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<Map<String, LocalizationInfo>> invoke() {
                return new ObjectValueMapDeserializers2(C11018a.f12806e);
            }
        }

        /* JADX INFO: renamed from: a0.a$a$b */
        /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LX3/a;", "", "", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<JsonDeserializable<Map<String, ? extends LocalizationInfo>>> {

            /* JADX INFO: renamed from: e */
            public static final b f12807e = new b();

            /* JADX INFO: renamed from: a0.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lq1/a;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11019a extends Lambda implements InterfaceC10177a<JsonDeserializable<LocalizationInfo>> {

                /* JADX INFO: renamed from: e */
                public static final C11019a f12808e = new C11019a();

                public C11019a() {
                    super(0);
                }

                @Override // p488t7.InterfaceC10177a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final JsonDeserializable<LocalizationInfo> invoke() {
                    return LocalizationInfo.INSTANCE;
                }
            }

            public b() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<Map<String, LocalizationInfo>> invoke() {
                return new ObjectValueMapDeserializers2(C11019a.f12808e);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalizationSettingsImpExData mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new LocalizationSettingsImpExData((Map) view.mo13979q(DataKey.FiltersLocalizations.getIdentifier(), new ObjectValueMapDeserializers(C11017a.f12805e)), (Map) view.mo13979q(DataKey.TagsLocalizations.getIdentifier(), new ObjectValueMapDeserializers(b.f12807e)));
        }

        /* JADX INFO: renamed from: c */
        public final LocalizationSettingsImpExData m14233c() {
            return new LocalizationSettingsImpExData(null, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LocalizationSettingsImpExData(Map<Integer, ? extends Map<String, LocalizationInfo>> map, Map<Integer, ? extends Map<String, LocalizationInfo>> map2) {
        this.filtersLocalizations = map;
        this.tagsLocalization = map2;
    }

    /* JADX INFO: renamed from: a */
    public final LocalizationSettingsImpExData m14229a(Map<Integer, ? extends Map<String, LocalizationInfo>> filtersLocalizations, Map<Integer, ? extends Map<String, LocalizationInfo>> tagsLocalization) {
        return new LocalizationSettingsImpExData(filtersLocalizations, tagsLocalization);
    }

    /* JADX INFO: renamed from: b */
    public final Map<Integer, Map<String, LocalizationInfo>> m14230b() {
        return this.filtersLocalizations;
    }

    /* JADX INFO: renamed from: c */
    public final Map<Integer, Map<String, LocalizationInfo>> m14231c() {
        return this.tagsLocalization;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalizationSettingsImpExData)) {
            return false;
        }
        LocalizationSettingsImpExData localizationSettingsImpExData = (LocalizationSettingsImpExData) other;
        return Intrinsics3.m34262b(this.filtersLocalizations, localizationSettingsImpExData.filtersLocalizations) && Intrinsics3.m34262b(this.tagsLocalization, localizationSettingsImpExData.tagsLocalization);
    }

    public int hashCode() {
        Map<Integer, Map<String, LocalizationInfo>> map = this.filtersLocalizations;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<Integer, Map<String, LocalizationInfo>> map2 = this.tagsLocalization;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        Map<Integer, Map<String, LocalizationInfo>> map = this.filtersLocalizations;
        if (map != null) {
            String identifier = DataKey.FiltersLocalizations.getIdentifier();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), new ObjectValueMapSerializer((Map) entry.getValue()));
            }
            view.mo13995c(identifier, new ObjectValueMapSerializer(linkedHashMap));
        }
        Map<Integer, Map<String, LocalizationInfo>> map2 = this.tagsLocalization;
        if (map2 != null) {
            String identifier2 = DataKey.TagsLocalizations.getIdentifier();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m28274d(map2.size()));
            Iterator<T> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                linkedHashMap2.put(entry2.getKey(), new ObjectValueMapSerializer((Map) entry2.getValue()));
            }
            view.mo13995c(identifier2, new ObjectValueMapSerializer(linkedHashMap2));
        }
    }

    public String toString() {
        return "LocalizationSettingsImpExData(filtersLocalizations=" + this.filtersLocalizations + ", tagsLocalization=" + this.tagsLocalization + ")";
    }
}
