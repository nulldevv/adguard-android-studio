package com.adguard.android.timevariance.timeline_type.N85;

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
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N85.f, reason: use source file name and from toString */
/* JADX INFO: compiled from: Filter_N85_7efee084.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b0\b\u0086\b\u0018\u0000 M2\u00020\u0001:\u0001NBg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001c\"\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u001c\"\u0004\b)\u0010&R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001a\"\u0004\b-\u0010.R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010.R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010+\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010.R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010\u001a\"\u0004\b=\u0010.R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010+\u001a\u0004\b?\u0010\u001a\"\u0004\b@\u0010.R*\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006O"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N85/f;", "LX3/b;", "", "id", "displayOrder", "", Action.NAME_ATTRIBUTE, "description", "version", "Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;", "group", "subscriptionUrl", "homepage", "", "Lcom/adguard/android/timevariance/timeline_type/N85/e;", "tags", "Ljava/util/Date;", "lastTimeDownloaded", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "I", "getId", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "getDisplayOrder", "setDisplayOrder", "j", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "k", "getDescription", "setDescription", "l", "getVersion", "setVersion", "m", "Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;", "getGroup", "()Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;", "setGroup", "(Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;)V", "n", "getSubscriptionUrl", "setSubscriptionUrl", "o", "getHomepage", "setHomepage", "p", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "q", "Ljava/util/Date;", "getLastTimeDownloaded", "()Ljava/util/Date;", "setLastTimeDownloaded", "(Ljava/util/Date;)V", "r", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Filter_N85_7efee084 implements JsonSerializable2 {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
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
    public FilterGroup_N85_7efee084 group;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public String subscriptionUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public String homepage;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public List<FilterTag_N85_7efee084> tags;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Date lastTimeDownloaded;

    /* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N85.f$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Filter_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N85/f$a;", "LX3/a;", "Lcom/adguard/android/timevariance/timeline_type/N85/f;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/f;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Filter_N85_7efee084> {

        /* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N85.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Filter_N85_7efee084.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lcom/adguard/android/timevariance/timeline_type/N85/e;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11100a extends Lambda implements Function1<DeserializedJsonView, FilterTag_N85_7efee084> {

            /* JADX INFO: renamed from: e */
            public static final C11100a f16044e = new C11100a();

            public C11100a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterTag_N85_7efee084 invoke(DeserializedJsonView arrayView) {
                Intrinsics3.m34267g(arrayView, "arrayView");
                return (FilterTag_N85_7efee084) arrayView.mo13977o(FilterTag_N85_7efee084.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Filter_N85_7efee084 mo0a(DeserializedJsonView view) {
            List listM28624m;
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            Integer numMo13964b2 = view.mo13964b("displayOrder");
            int iIntValue2 = numMo13964b2 != null ? numMo13964b2.intValue() : 0;
            String strMo13978p = view.mo13978p(Action.NAME_ATTRIBUTE);
            String str = strMo13978p == null ? "" : strMo13978p;
            String strMo13978p2 = view.mo13978p("description");
            String strMo13978p3 = view.mo13978p("version");
            String str2 = strMo13978p3 == null ? "" : strMo13978p3;
            FilterGroup_N85_7efee084 filterGroup_N85_7efee084M17097a = FilterGroup_N85_7efee084.INSTANCE.m17097a(view.mo13978p("group"));
            String strMo13978p4 = view.mo13978p("subscriptionUrl");
            String strMo13978p5 = view.mo13978p("homepage");
            String str3 = strMo13978p5 == null ? "" : strMo13978p5;
            Long lMo13963a = view.mo13963a("lastTimeDownloaded");
            Date date = lMo13963a != null ? new Date(lMo13963a.longValue()) : null;
            List listMo13975m = view.mo13975m("tags", C11100a.f16044e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new Filter_N85_7efee084(iIntValue, iIntValue2, str, strMo13978p2, str2, filterGroup_N85_7efee084M17097a, strMo13978p4, str3, listM28624m, date);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Filter_N85_7efee084(int i10, int i11, String name, String str, String version, FilterGroup_N85_7efee084 filterGroup_N85_7efee084, String str2, String homepage, List<FilterTag_N85_7efee084> list, Date date) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(homepage, "homepage");
        this.id = i10;
        this.displayOrder = i11;
        this.name = name;
        this.description = str;
        this.version = version;
        this.group = filterGroup_N85_7efee084;
        this.subscriptionUrl = str2;
        this.homepage = homepage;
        this.tags = list;
        this.lastTimeDownloaded = date;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Filter_N85_7efee084)) {
            return false;
        }
        Filter_N85_7efee084 filter_N85_7efee084 = (Filter_N85_7efee084) other;
        return this.id == filter_N85_7efee084.id && this.displayOrder == filter_N85_7efee084.displayOrder && Intrinsics3.m34262b(this.name, filter_N85_7efee084.name) && Intrinsics3.m34262b(this.description, filter_N85_7efee084.description) && Intrinsics3.m34262b(this.version, filter_N85_7efee084.version) && this.group == filter_N85_7efee084.group && Intrinsics3.m34262b(this.subscriptionUrl, filter_N85_7efee084.subscriptionUrl) && Intrinsics3.m34262b(this.homepage, filter_N85_7efee084.homepage) && Intrinsics3.m34262b(this.tags, filter_N85_7efee084.tags) && Intrinsics3.m34262b(this.lastTimeDownloaded, filter_N85_7efee084.lastTimeDownloaded);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.displayOrder)) * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.version.hashCode()) * 31;
        FilterGroup_N85_7efee084 filterGroup_N85_7efee084 = this.group;
        int iHashCode3 = (iHashCode2 + (filterGroup_N85_7efee084 == null ? 0 : filterGroup_N85_7efee084.hashCode())) * 31;
        String str2 = this.subscriptionUrl;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.homepage.hashCode()) * 31;
        List<FilterTag_N85_7efee084> list = this.tags;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Date date = this.lastTimeDownloaded;
        return iHashCode5 + (date != null ? date.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo14002j("displayOrder", Integer.valueOf(this.displayOrder));
        view.mo13997e(Action.NAME_ATTRIBUTE, this.name);
        view.mo13997e("description", this.description);
        view.mo13997e("version", this.version);
        view.mo13997e("subscriptionUrl", this.subscriptionUrl);
        view.mo13997e("homepage", this.homepage);
        FilterGroup_N85_7efee084 filterGroup_N85_7efee084 = this.group;
        if (filterGroup_N85_7efee084 != null) {
            view.mo13997e("group", filterGroup_N85_7efee084.toJsonString());
        }
        List<FilterTag_N85_7efee084> list = this.tags;
        if (list != null) {
            view.mo14008p("tags", list);
        }
        Date date = this.lastTimeDownloaded;
        if (date != null) {
            view.mo13998f("lastTimeDownloaded", Long.valueOf(date.getTime()));
        }
    }

    public String toString() {
        return "Filter_N85_7efee084(id=" + this.id + ", displayOrder=" + this.displayOrder + ", name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", group=" + this.group + ", subscriptionUrl=" + this.subscriptionUrl + ", homepage=" + this.homepage + ", tags=" + this.tags + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ")";
    }
}
