package p210V;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import java.util.List;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p334f7.Collections4;
import p334f7._Collections;
import p438p1.FilterTag;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilterMetaImpExEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b6\b\u0086\b\u0018\u0000 T2\u00020\u0001:\u0001%B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00112\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010'R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010$\u001a\u0004\b)\u0010\u001e\"\u0004\b*\u0010'R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010/R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010,\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010/R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010,\u001a\u0004\b4\u0010\u001c\"\u0004\b5\u0010/R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u0010,\u001a\u0004\b7\u0010\u001c\"\u0004\b8\u0010/R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u0010,\u001a\u0004\b:\u0010\u001c\"\u0004\b;\u0010/R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010,\u001a\u0004\b=\u0010\u001c\"\u0004\b>\u0010/R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0013\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010L\u001a\u0004\bR\u0010N\"\u0004\bS\u0010P¨\u0006U"}, m34209d2 = {"LV/b;", "LX3/b;", "", "id", "displayOrder", "", Action.NAME_ATTRIBUTE, "description", "version", "group", "subscriptionUrl", "homepage", "", "Lp1/c;", "tags", "Ljava/util/Date;", "lastTimeDownloaded", "", "enabled", "trusted", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "a", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "getDisplayOrder", "setDisplayOrder", "j", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "k", "getDescription", "setDescription", "l", "getVersion", "setVersion", "m", "getGroup", "setGroup", "n", "getSubscriptionUrl", "setSubscriptionUrl", "o", "getHomepage", "setHomepage", "p", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "q", "Ljava/util/Date;", "getLastTimeDownloaded", "()Ljava/util/Date;", "setLastTimeDownloaded", "(Ljava/util/Date;)V", "r", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "s", "getTrusted", "setTrusted", "t", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilterMetaImpExEntry implements JsonSerializable2 {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public int displayOrder;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String name;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String description;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public String version;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public String group;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public String subscriptionUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public String homepage;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public List<FilterTag> tags;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Date lastTimeDownloaded;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public Boolean enabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public Boolean trusted;

    /* JADX INFO: renamed from: V.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilterMetaImpExEntry.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LV/b$a;", "LX3/a;", "LV/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LV/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilterMetaImpExEntry> {

        /* JADX INFO: renamed from: V.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: FilterMetaImpExEntry.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lp1/c;", "a", "(Lc4/a;)Lp1/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C10992a extends Lambda implements Function1<DeserializedJsonView, FilterTag> {

            /* JADX INFO: renamed from: e */
            public static final C10992a f10568e = new C10992a();

            public C10992a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterTag invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (FilterTag) arrayView.mo13977o(FilterTag.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilterMetaImpExEntry mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            Integer numMo13964b2 = view.mo13964b("displayOrder");
            int iIntValue2 = numMo13964b2 != null ? numMo13964b2.intValue() : 0;
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            String strMo13978p2 = view.mo13978p("description");
            String strMo13978p3 = view.mo13978p("version");
            String str = strMo13978p3 == null ? "" : strMo13978p3;
            String strMo13978p4 = view.mo13978p("group");
            String strMo13978p5 = view.mo13978p("subscriptionUrl");
            String strMo13978p6 = view.mo13978p("homepage");
            String str2 = strMo13978p6 == null ? "" : strMo13978p6;
            Boolean boolMo13969g = view.mo13969g("enabled");
            Boolean boolMo13969g2 = view.mo13969g("trusted");
            Long lMo13963a = view.mo13963a("lastTimeDownloaded");
            Date date = lMo13963a != null ? new Date(lMo13963a.longValue()) : null;
            List listMo13975m = view.mo13975m("tags", C10992a.f10568e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new FilterMetaImpExEntry(iIntValue, iIntValue2, strMo13978p, strMo13978p2, str, strMo13978p4, strMo13978p5, str2, listM28624m, date, boolMo13969g, boolMo13969g2);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FilterMetaImpExEntry(int i10, int i11, String str, String str2, String version, String str3, String str4, String homepage, List<FilterTag> tags, Date date, Boolean bool, Boolean bool2) {
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(tags, "tags");
        this.id = i10;
        this.displayOrder = i11;
        this.name = str;
        this.description = str2;
        this.version = version;
        this.group = str3;
        this.subscriptionUrl = str4;
        this.homepage = homepage;
        this.tags = tags;
        this.lastTimeDownloaded = date;
        this.enabled = bool;
        this.trusted = bool2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilterMetaImpExEntry)) {
            return false;
        }
        FilterMetaImpExEntry filterMetaImpExEntry = (FilterMetaImpExEntry) other;
        return this.id == filterMetaImpExEntry.id && this.displayOrder == filterMetaImpExEntry.displayOrder && Intrinsics3.m34262b(this.name, filterMetaImpExEntry.name) && Intrinsics3.m34262b(this.description, filterMetaImpExEntry.description) && Intrinsics3.m34262b(this.version, filterMetaImpExEntry.version) && Intrinsics3.m34262b(this.group, filterMetaImpExEntry.group) && Intrinsics3.m34262b(this.subscriptionUrl, filterMetaImpExEntry.subscriptionUrl) && Intrinsics3.m34262b(this.homepage, filterMetaImpExEntry.homepage) && Intrinsics3.m34262b(this.tags, filterMetaImpExEntry.tags) && Intrinsics3.m34262b(this.lastTimeDownloaded, filterMetaImpExEntry.lastTimeDownloaded) && Intrinsics3.m34262b(this.enabled, filterMetaImpExEntry.enabled) && Intrinsics3.m34262b(this.trusted, filterMetaImpExEntry.trusted);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.displayOrder)) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.version.hashCode()) * 31;
        String str3 = this.group;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subscriptionUrl;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.homepage.hashCode()) * 31) + this.tags.hashCode()) * 31;
        Date date = this.lastTimeDownloaded;
        int iHashCode6 = (iHashCode5 + (date == null ? 0 : date.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.trusted;
        return iHashCode7 + (bool2 != null ? bool2.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo14002j("displayOrder", Integer.valueOf(this.displayOrder));
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("description", this.description);
        view.mo13997e("version", this.version);
        view.mo13997e("group", this.group);
        view.mo13997e("subscriptionUrl", this.subscriptionUrl);
        view.mo13997e("homepage", this.homepage);
        view.mo14007o("enabled", this.enabled);
        view.mo14007o("trusted", this.trusted);
        view.mo14008p("tags", this.tags);
        Date date = this.lastTimeDownloaded;
        if (date != null) {
            view.mo13998f("lastTimeDownloaded", Long.valueOf(date.getTime()));
        }
    }

    public String toString() {
        return "FilterMetaImpExEntry(id=" + this.id + ", displayOrder=" + this.displayOrder + ", name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", group=" + this.group + ", subscriptionUrl=" + this.subscriptionUrl + ", homepage=" + this.homepage + ", tags=" + this.tags + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ", enabled=" + this.enabled + ", trusted=" + this.trusted + ")";
    }
}
