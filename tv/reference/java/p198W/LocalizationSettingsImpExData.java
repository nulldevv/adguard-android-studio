package p198W;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p081J.DataKey;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p293e3.ObjectValueMapDeserializers;
import p293e3.ObjectValueMapDeserializers2;
import p293e3.ObjectValueMapSerializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p331i1.LocalizationInfo;
import p386n6.MapsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: W.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001\u0010BS\u0012$\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u0002\u0012$\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ`\u0010\u0010\u001a\u00020\u00002&\b\u0002\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u00022&\b\u0002\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR5\u0010\u0007\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR5\u0010\b\u001a \u0012\u0004\u0012\u00020\u0003\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u0006\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006\""}, m19802d2 = {"LW/a;", "La3/b;", "", "", "", "Li1/a;", "Lcom/adguard/android/model/filter_base/support/LanguageLocalizationInfo;", "filtersLocalizations", "tagsLocalization", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "a", "(Ljava/util/Map;Ljava/util/Map;)LW/a;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/util/Map;", "b", "()Ljava/util/Map;", IntegerTokenConverter.CONVERTER_KEY, "c", "j", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class LocalizationSettingsImpExData implements JsonSerializable2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> filtersLocalizations;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final Map<Integer, Map<String, LocalizationInfo>> tagsLocalization;

    /* JADX INFO: renamed from: W.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LW/a$a;", "La3/a;", "LW/a;", "<init>", "()V", "c", "()LW/a;", "Lf3/a;", "view", "b", "(Lf3/a;)LW/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<LocalizationSettingsImpExData> {

        /* JADX INFO: renamed from: W.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"La3/a;", "", "", "Li1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7725a extends Lambda implements InterfaceC0107a<JsonDeserializable<Map<String, ? extends LocalizationInfo>>> {

            /* JADX INFO: renamed from: e */
            public static final C7725a f5995e = new C7725a();

            /* JADX INFO: renamed from: W.a$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Li1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7726a extends Lambda implements InterfaceC0107a<JsonDeserializable<LocalizationInfo>> {

                /* JADX INFO: renamed from: e */
                public static final C7726a f5996e = new C7726a();

                public C7726a() {
                    super(0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final JsonDeserializable<LocalizationInfo> invoke() {
                    return LocalizationInfo.INSTANCE;
                }
            }

            public C7725a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<Map<String, LocalizationInfo>> invoke() {
                return new ObjectValueMapDeserializers2(C7726a.f5996e);
            }
        }

        /* JADX INFO: renamed from: W.a$a$b */
        /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
        @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"La3/a;", "", "", "Li1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC0107a<JsonDeserializable<Map<String, ? extends LocalizationInfo>>> {

            /* JADX INFO: renamed from: e */
            public static final b f5997e = new b();

            /* JADX INFO: renamed from: W.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: LocalizationSettingsImpExData.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Li1/a;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7727a extends Lambda implements InterfaceC0107a<JsonDeserializable<LocalizationInfo>> {

                /* JADX INFO: renamed from: e */
                public static final C7727a f5998e = new C7727a();

                public C7727a() {
                    super(0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final JsonDeserializable<LocalizationInfo> invoke() {
                    return LocalizationInfo.INSTANCE;
                }
            }

            public b() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<Map<String, LocalizationInfo>> invoke() {
                return new ObjectValueMapDeserializers2(C7727a.f5998e);
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public LocalizationSettingsImpExData mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            return new LocalizationSettingsImpExData((Map) view.mo10222p(DataKey.FiltersLocalizations.getIdentifier(), new ObjectValueMapDeserializers(C7725a.f5995e)), (Map) view.mo10222p(DataKey.TagsLocalizations.getIdentifier(), new ObjectValueMapDeserializers(b.f5997e)));
        }

        /* JADX INFO: renamed from: c */
        public final LocalizationSettingsImpExData m7226c() {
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
    public final LocalizationSettingsImpExData m7222a(Map<Integer, ? extends Map<String, LocalizationInfo>> filtersLocalizations, Map<Integer, ? extends Map<String, LocalizationInfo>> tagsLocalization) {
        return new LocalizationSettingsImpExData(filtersLocalizations, tagsLocalization);
    }

    /* JADX INFO: renamed from: b */
    public final Map<Integer, Map<String, LocalizationInfo>> m7223b() {
        return this.filtersLocalizations;
    }

    /* JADX INFO: renamed from: c */
    public final Map<Integer, Map<String, LocalizationInfo>> m7224c() {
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
        return Intrinsics.m19854a(this.filtersLocalizations, localizationSettingsImpExData.filtersLocalizations) && Intrinsics.m19854a(this.tagsLocalization, localizationSettingsImpExData.tagsLocalization);
    }

    public int hashCode() {
        Map<Integer, Map<String, LocalizationInfo>> map = this.filtersLocalizations;
        int iHashCode = (map == null ? 0 : map.hashCode()) * 31;
        Map<Integer, Map<String, LocalizationInfo>> map2 = this.tagsLocalization;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        Map<Integer, Map<String, LocalizationInfo>> map = this.filtersLocalizations;
        if (map != null) {
            String identifier = DataKey.FiltersLocalizations.getIdentifier();
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), new ObjectValueMapSerializer((Map) entry.getValue()));
            }
            view.mo10248n(identifier, new ObjectValueMapSerializer(linkedHashMap));
        }
        Map<Integer, Map<String, LocalizationInfo>> map2 = this.tagsLocalization;
        if (map2 != null) {
            String identifier2 = DataKey.TagsLocalizations.getIdentifier();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsJVM.m21982d(map2.size()));
            Iterator<T> it2 = map2.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it2.next();
                linkedHashMap2.put(entry2.getKey(), new ObjectValueMapSerializer((Map) entry2.getValue()));
            }
            view.mo10248n(identifier2, new ObjectValueMapSerializer(linkedHashMap2));
        }
    }

    public String toString() {
        return "LocalizationSettingsImpExData(filtersLocalizations=" + this.filtersLocalizations + ", tagsLocalization=" + this.tagsLocalization + ")";
    }
}
