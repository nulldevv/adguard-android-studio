package p351k1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p016B6.InterfaceC0107a;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p293e3.ObjectValueMapDeserializers2;
import p293e3.PrimitiveValueMapDeserializer;
import p293e3.PrimitiveValueMapSerializer;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p386n6.MapsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: k1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: CompaniesJson.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0002)&BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR0\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$¨\u0006,"}, m19802d2 = {"Lk1/b;", "La3/b;", "", "timeUpdated", "", "categories", "Lk1/b$b;", "trackers", "trackerDomains", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "getTimeUpdated", "setTimeUpdated", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Map;", "getCategories", "()Ljava/util/Map;", "setCategories", "(Ljava/util/Map;)V", "j", "b", "setTrackers", "k", "a", "setTrackerDomains", "l", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class CompaniesJson implements JsonSerializable2 {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String timeUpdated;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public Map<String, String> categories;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public Map<String, TrackerJson> trackers;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public Map<String, String> trackerDomains;

    /* JADX INFO: renamed from: k1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CompaniesJson.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lk1/b$a;", "La3/a;", "Lk1/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lk1/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<CompaniesJson> {

        /* JADX INFO: renamed from: k1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompaniesJson.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"La3/a;", "Lk1/b$b;", "a", "()La3/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7815a extends Lambda implements InterfaceC0107a<JsonDeserializable<TrackerJson>> {

            /* JADX INFO: renamed from: e */
            public static final C7815a f16558e = new C7815a();

            public C7815a() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<TrackerJson> invoke() {
                return TrackerJson.INSTANCE;
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompaniesJson mo7a(DeserializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            String strMo10221o = view.mo10221o("timeUpdated");
            if (strMo10221o == null) {
                strMo10221o = "";
            }
            PrimitiveValueMapDeserializer.Companion companion = PrimitiveValueMapDeserializer.INSTANCE;
            return new CompaniesJson(strMo10221o, (Map) view.mo10222p("categories", companion.m14492d()), (Map) view.mo10222p("trackers", new ObjectValueMapDeserializers2(C7815a.f16558e)), (Map) view.mo10222p("trackerDomains", companion.m14492d()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: k1.b$b, reason: from toString */
    /* JADX INFO: compiled from: CompaniesJson.kt */
    @Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001\u001fB1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u001c¨\u0006)"}, m19802d2 = {"Lk1/b$b;", "La3/b;", "", Action.NAME_ATTRIBUTE, "", "categoryId", "url", "companyId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", "setName", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "I", "a", "setCategoryId", "(I)V", "j", DateTokenConverter.CONVERTER_KEY, "setUrl", "k", "b", "setCompanyId", "l", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class TrackerJson implements JsonSerializable2 {

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        public int categoryId;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        public String url;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        public String companyId;

        /* JADX INFO: renamed from: k1.b$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: CompaniesJson.kt */
        @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lk1/b$b$a;", "La3/a;", "Lk1/b$b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)Lk1/b$b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<TrackerJson> {
            public Companion() {
            }

            @Override // p238a3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public TrackerJson mo7a(DeserializedJsonView view) {
                Intrinsics.m19859f(view, "view");
                String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
                if (strMo10221o == null) {
                    strMo10221o = "";
                }
                Integer numMo10208b = view.mo10208b("categoryId");
                return new TrackerJson(strMo10221o, numMo10208b != null ? numMo10208b.intValue() : 0, view.mo10221o("url"), view.mo10221o("companyId"));
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public TrackerJson(String name, int i9, String str, String str2) {
            Intrinsics.m19859f(name, "name");
            this.name = name;
            this.categoryId = i9;
            this.url = str;
            this.companyId = str2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCompanyId() {
            return this.companyId;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TrackerJson)) {
                return false;
            }
            TrackerJson trackerJson = (TrackerJson) other;
            return Intrinsics.m19854a(this.name, trackerJson.name) && this.categoryId == trackerJson.categoryId && Intrinsics.m19854a(this.url, trackerJson.url) && Intrinsics.m19854a(this.companyId, trackerJson.companyId);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + Integer.hashCode(this.categoryId)) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.companyId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // p238a3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics.m19859f(view, "view");
            view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
            view.mo10241g("categoryId", Integer.valueOf(this.categoryId));
            view.mo10236b("url", this.url);
            view.mo10236b("companyId", this.companyId);
        }

        public String toString() {
            return "TrackerJson(name=" + this.name + ", categoryId=" + this.categoryId + ", url=" + this.url + ", companyId=" + this.companyId + ")";
        }
    }

    public CompaniesJson(String timeUpdated, Map<String, String> map, Map<String, TrackerJson> map2, Map<String, String> map3) {
        Intrinsics.m19859f(timeUpdated, "timeUpdated");
        this.timeUpdated = timeUpdated;
        this.categories = map;
        this.trackers = map2;
        this.trackerDomains = map3;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m19204a() {
        return this.trackerDomains;
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, TrackerJson> m19205b() {
        return this.trackers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CompaniesJson)) {
            return false;
        }
        CompaniesJson companiesJson = (CompaniesJson) other;
        return Intrinsics.m19854a(this.timeUpdated, companiesJson.timeUpdated) && Intrinsics.m19854a(this.categories, companiesJson.categories) && Intrinsics.m19854a(this.trackers, companiesJson.trackers) && Intrinsics.m19854a(this.trackerDomains, companiesJson.trackerDomains);
    }

    public int hashCode() {
        int iHashCode = this.timeUpdated.hashCode() * 31;
        Map<String, String> map = this.categories;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, TrackerJson> map2 = this.trackers;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, String> map3 = this.trackerDomains;
        return iHashCode3 + (map3 != null ? map3.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10236b("timeUpdated", this.timeUpdated);
        Map<String, String> map = this.categories;
        if (map != null) {
            view.mo10248n("categories", new PrimitiveValueMapSerializer(map));
        }
        Map<String, TrackerJson> map2 = this.trackers;
        if (map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m21982d(map2.size()));
            Iterator<T> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), (TrackerJson) entry.getValue());
            }
            view.mo10248n("trackers", new PrimitiveValueMapSerializer(linkedHashMap));
        }
        Map<String, String> map3 = this.trackerDomains;
        if (map3 != null) {
            view.mo10248n("trackerDomains", new PrimitiveValueMapSerializer(map3));
        }
    }

    public String toString() {
        return "CompaniesJson(timeUpdated=" + this.timeUpdated + ", categories=" + this.categories + ", trackers=" + this.trackers + ", trackerDomains=" + this.trackerDomains + ")";
    }
}
