package p482t1;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p280b4.ObjectValueMapDeserializers2;
import p280b4.PrimitiveValueMapDeserializer;
import p280b4.PrimitiveValueMapSerializer;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7.MapsJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: t1.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: CompaniesJson.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0002)&BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u001eR0\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R0\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R0\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010 \u001a\u0004\b)\u0010\"\"\u0004\b*\u0010$¨\u0006,"}, m34209d2 = {"Lt1/b;", "LX3/b;", "", "timeUpdated", "", "categories", "Lt1/b$b;", "trackers", "trackerDomains", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "getTimeUpdated", "setTimeUpdated", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/Map;", "getCategories", "()Ljava/util/Map;", "setCategories", "(Ljava/util/Map;)V", "j", "b", "setTrackers", "k", "a", "setTrackerDomains", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: t1.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CompaniesJson.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lt1/b$a;", "LX3/a;", "Lt1/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lt1/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<CompaniesJson> {

        /* JADX INFO: renamed from: t1.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CompaniesJson.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LX3/a;", "Lt1/b$b;", "a", "()LX3/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11683a extends Lambda implements InterfaceC10177a<JsonDeserializable<TrackerJson>> {

            /* JADX INFO: renamed from: e */
            public static final C11683a f39831e = new C11683a();

            public C11683a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JsonDeserializable<TrackerJson> invoke() {
                return TrackerJson.INSTANCE;
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompaniesJson mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("timeUpdated");
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            PrimitiveValueMapDeserializer.Companion companion = PrimitiveValueMapDeserializer.INSTANCE;
            return new CompaniesJson(strMo13978p, (Map) view.mo13979q("categories", companion.m15538d()), (Map) view.mo13979q("trackers", new ObjectValueMapDeserializers2(C11683a.f39831e)), (Map) view.mo13979q("trackerDomains", companion.m15538d()));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: t1.b$b, reason: from toString */
    /* JADX INFO: compiled from: CompaniesJson.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001\u001fB1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010!R$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u001cR$\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u0010\"\u0004\b'\u0010\u001c¨\u0006)"}, m34209d2 = {"Lt1/b$b;", "LX3/b;", "", Action.NAME_ATTRIBUTE, "", "categoryId", "url", "companyId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", "setName", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, "I", "a", "setCategoryId", "(I)V", "j", DateTokenConverter.CONVERTER_KEY, "setUrl", "k", "b", "setCompanyId", "l", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: t1.b$b$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: CompaniesJson.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lt1/b$b$a;", "LX3/a;", "Lt1/b$b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lt1/b$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion implements JsonDeserializable<TrackerJson> {
            public Companion() {
            }

            @Override // p234X3.JsonDeserializable
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public TrackerJson mo0a(DeserializedJsonView view) {
                Intrinsics3.m34267g(view, "view");
                String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
                if (strMo13978p == null) {
                    strMo13978p = "";
                }
                Integer numMo13964b = view.mo13964b("categoryId");
                return new TrackerJson(strMo13978p, numMo13964b != null ? numMo13964b.intValue() : 0, view.mo13978p("url"), view.mo13978p("companyId"));
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public TrackerJson(String name, int i10, String str, String str2) {
            Intrinsics3.m34267g(name, "name");
            this.name = name;
            this.categoryId = i10;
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
            return Intrinsics3.m34262b(this.name, trackerJson.name) && this.categoryId == trackerJson.categoryId && Intrinsics3.m34262b(this.url, trackerJson.url) && Intrinsics3.m34262b(this.companyId, trackerJson.companyId);
        }

        public int hashCode() {
            int iHashCode = ((this.name.hashCode() * 31) + Integer.hashCode(this.categoryId)) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.companyId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @Override // p234X3.JsonSerializable2
        public void serialize(SerializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
            view.mo14002j("categoryId", Integer.valueOf(this.categoryId));
            view.mo13997e("url", this.url);
            view.mo13997e("companyId", this.companyId);
        }

        public String toString() {
            return "TrackerJson(name=" + this.name + ", categoryId=" + this.categoryId + ", url=" + this.url + ", companyId=" + this.companyId + ")";
        }
    }

    public CompaniesJson(String timeUpdated, Map<String, String> map, Map<String, TrackerJson> map2, Map<String, String> map3) {
        Intrinsics3.m34267g(timeUpdated, "timeUpdated");
        this.timeUpdated = timeUpdated;
        this.categories = map;
        this.trackers = map2;
        this.trackerDomains = map3;
    }

    /* JADX INFO: renamed from: a */
    public final Map<String, String> m38018a() {
        return this.trackerDomains;
    }

    /* JADX INFO: renamed from: b */
    public final Map<String, TrackerJson> m38019b() {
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
        return Intrinsics3.m34262b(this.timeUpdated, companiesJson.timeUpdated) && Intrinsics3.m34262b(this.categories, companiesJson.categories) && Intrinsics3.m34262b(this.trackers, companiesJson.trackers) && Intrinsics3.m34262b(this.trackerDomains, companiesJson.trackerDomains);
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

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("timeUpdated", this.timeUpdated);
        Map<String, String> map = this.categories;
        if (map != null) {
            view.mo13995c("categories", new PrimitiveValueMapSerializer(map));
        }
        Map<String, TrackerJson> map2 = this.trackers;
        if (map2 != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsJVM.m28274d(map2.size()));
            Iterator<T> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(entry.getKey(), (TrackerJson) entry.getValue());
            }
            view.mo13995c("trackers", new PrimitiveValueMapSerializer(linkedHashMap));
        }
        Map<String, String> map3 = this.trackerDomains;
        if (map3 != null) {
            view.mo13995c("trackerDomains", new PrimitiveValueMapSerializer(map3));
        }
    }

    public String toString() {
        return "CompaniesJson(timeUpdated=" + this.timeUpdated + ", categories=" + this.categories + ", trackers=" + this.trackers + ", trackerDomains=" + this.trackerDomains + ")";
    }
}
