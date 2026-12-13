package com.adguard.android.timevariance.timeline_type.N85;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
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

/* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N85.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsFilterMetaJsonDto_N85_7efee084.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b7\b\u0086\b\u0018\u0000 V2\u00020\u0001:\u00012B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00122\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001f\"\u0004\b'\u0010(R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010%\u001a\u0004\b*\u0010\u001f\"\u0004\b+\u0010(R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u00100R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u00100R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010-\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u00100R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R$\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010-\u001a\u0004\b,\u0010\u001d\"\u0004\b=\u00100R\"\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010-\u001a\u0004\b$\u0010\u001d\"\u0004\b?\u00100R(\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u0010A\u001a\u0004\b1\u0010B\"\u0004\bC\u0010DR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR$\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\b)\u0010S\"\u0004\bT\u0010U¨\u0006W"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N85/b;", "LX3/b;", "", "id", "displayOrder", "", Action.NAME_ATTRIBUTE, "description", "version", "Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;", "group", "subscriptionUrl", "homepage", "", "Lcom/adguard/android/timevariance/timeline_type/N85/e;", "tags", "Ljava/util/Date;", "lastTimeDownloaded", "", "enabled", "rulesCount", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;Ljava/lang/Integer;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "f", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "b", "setDisplayOrder", "j", "Ljava/lang/String;", "h", "setName", "(Ljava/lang/String;)V", "k", "a", "setDescription", "l", "setVersion", "m", "Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;", DateTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;", "setGroup", "(Lcom/adguard/android/timevariance/timeline_type/N85/FilterGroup_N85_7efee084;)V", "n", "setSubscriptionUrl", "o", "setHomepage", "p", "Ljava/util/List;", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "q", "Ljava/util/Date;", "g", "()Ljava/util/Date;", "setLastTimeDownloaded", "(Ljava/util/Date;)V", "r", "Ljava/lang/Boolean;", "c", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "s", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "setRulesCount", "(Ljava/lang/Integer;)V", "t", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class DnsFilterMetaJsonDto_N85_7efee084 implements JsonSerializable2 {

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
    public FilterGroup_N85_7efee084 group;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public String subscriptionUrl;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public String homepage;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
    public List<FilterTag_N85_7efee084> tags;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
    public Date lastTimeDownloaded;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata and from toString */
    public Boolean enabled;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata and from toString */
    public Integer rulesCount;

    /* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N85.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilterMetaJsonDto_N85_7efee084.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/timevariance/timeline_type/N85/b$a;", "LX3/a;", "Lcom/adguard/android/timevariance/timeline_type/N85/b;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsFilterMetaJsonDto_N85_7efee084> {

        /* JADX INFO: renamed from: com.adguard.android.timevariance.timeline_type.N85.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsFilterMetaJsonDto_N85_7efee084.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lc4/a;", "arrayView", "Lcom/adguard/android/timevariance/timeline_type/N85/e;", "a", "(Lc4/a;)Lcom/adguard/android/timevariance/timeline_type/N85/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11098a extends Lambda implements Function1<DeserializedJsonView, FilterTag_N85_7efee084> {

            /* JADX INFO: renamed from: e */
            public static final C11098a f16012e = new C11098a();

            public C11098a() {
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
        public DnsFilterMetaJsonDto_N85_7efee084 mo0a(DeserializedJsonView view) {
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
            FilterGroup_N85_7efee084 filterGroup_N85_7efee084M17097a = strMo13978p4 != null ? FilterGroup_N85_7efee084.INSTANCE.m17097a(strMo13978p4) : null;
            String strMo13978p5 = view.mo13978p("subscriptionUrl");
            String strMo13978p6 = view.mo13978p("homepage");
            String str2 = strMo13978p6 == null ? "" : strMo13978p6;
            Long lMo13963a = view.mo13963a("lastTimeDownloaded");
            Date date = lMo13963a != null ? new Date(lMo13963a.longValue()) : null;
            Boolean boolMo13969g = view.mo13969g("enabled");
            Integer numMo13964b3 = view.mo13964b("rulesCount");
            List listMo13975m = view.mo13975m("tags", C11098a.f16012e);
            if (listMo13975m == null || (listM28624m = _Collections.m28211i0(listMo13975m)) == null) {
                listM28624m = Collections4.m28624m();
            }
            return new DnsFilterMetaJsonDto_N85_7efee084(iIntValue, iIntValue2, strMo13978p, strMo13978p2, str, filterGroup_N85_7efee084M17097a, strMo13978p5, str2, listM28624m, date, boolMo13969g, numMo13964b3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DnsFilterMetaJsonDto_N85_7efee084(int i10, int i11, String str, String str2, String version, FilterGroup_N85_7efee084 filterGroup_N85_7efee084, String str3, String homepage, List<FilterTag_N85_7efee084> tags, Date date, Boolean bool, Integer num) {
        Intrinsics3.m34267g(version, "version");
        Intrinsics3.m34267g(homepage, "homepage");
        Intrinsics3.m34267g(tags, "tags");
        this.id = i10;
        this.displayOrder = i11;
        this.name = str;
        this.description = str2;
        this.version = version;
        this.group = filterGroup_N85_7efee084;
        this.subscriptionUrl = str3;
        this.homepage = homepage;
        this.tags = tags;
        this.lastTimeDownloaded = date;
        this.enabled = bool;
        this.rulesCount = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDisplayOrder() {
        return this.displayOrder;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final Boolean getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final FilterGroup_N85_7efee084 getGroup() {
        return this.group;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getHomepage() {
        return this.homepage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsFilterMetaJsonDto_N85_7efee084)) {
            return false;
        }
        DnsFilterMetaJsonDto_N85_7efee084 dnsFilterMetaJsonDto_N85_7efee084 = (DnsFilterMetaJsonDto_N85_7efee084) other;
        return this.id == dnsFilterMetaJsonDto_N85_7efee084.id && this.displayOrder == dnsFilterMetaJsonDto_N85_7efee084.displayOrder && Intrinsics3.m34262b(this.name, dnsFilterMetaJsonDto_N85_7efee084.name) && Intrinsics3.m34262b(this.description, dnsFilterMetaJsonDto_N85_7efee084.description) && Intrinsics3.m34262b(this.version, dnsFilterMetaJsonDto_N85_7efee084.version) && this.group == dnsFilterMetaJsonDto_N85_7efee084.group && Intrinsics3.m34262b(this.subscriptionUrl, dnsFilterMetaJsonDto_N85_7efee084.subscriptionUrl) && Intrinsics3.m34262b(this.homepage, dnsFilterMetaJsonDto_N85_7efee084.homepage) && Intrinsics3.m34262b(this.tags, dnsFilterMetaJsonDto_N85_7efee084.tags) && Intrinsics3.m34262b(this.lastTimeDownloaded, dnsFilterMetaJsonDto_N85_7efee084.lastTimeDownloaded) && Intrinsics3.m34262b(this.enabled, dnsFilterMetaJsonDto_N85_7efee084.enabled) && Intrinsics3.m34262b(this.rulesCount, dnsFilterMetaJsonDto_N85_7efee084.rulesCount);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final Date getLastTimeDownloaded() {
        return this.lastTimeDownloaded;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.displayOrder)) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.version.hashCode()) * 31;
        FilterGroup_N85_7efee084 filterGroup_N85_7efee084 = this.group;
        int iHashCode4 = (iHashCode3 + (filterGroup_N85_7efee084 == null ? 0 : filterGroup_N85_7efee084.hashCode())) * 31;
        String str3 = this.subscriptionUrl;
        int iHashCode5 = (((((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.homepage.hashCode()) * 31) + this.tags.hashCode()) * 31;
        Date date = this.lastTimeDownloaded;
        int iHashCode6 = (iHashCode5 + (date == null ? 0 : date.hashCode())) * 31;
        Boolean bool = this.enabled;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.rulesCount;
        return iHashCode7 + (num != null ? num.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getRulesCount() {
        return this.rulesCount;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSubscriptionUrl() {
        return this.subscriptionUrl;
    }

    /* JADX INFO: renamed from: k */
    public final List<FilterTag_N85_7efee084> m17111k() {
        return this.tags;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final String getVersion() {
        return this.version;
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
        view.mo14007o("enabled", this.enabled);
        view.mo14002j("rulesCount", this.rulesCount);
        view.mo14008p("tags", this.tags);
        FilterGroup_N85_7efee084 filterGroup_N85_7efee084 = this.group;
        if (filterGroup_N85_7efee084 != null) {
            view.mo13997e("group", filterGroup_N85_7efee084.toJsonString());
        }
        Date date = this.lastTimeDownloaded;
        if (date != null) {
            view.mo13998f("lastTimeDownloaded", Long.valueOf(date.getTime()));
        }
    }

    public String toString() {
        return "DnsFilterMetaJsonDto_N85_7efee084(id=" + this.id + ", displayOrder=" + this.displayOrder + ", name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", group=" + this.group + ", subscriptionUrl=" + this.subscriptionUrl + ", homepage=" + this.homepage + ", tags=" + this.tags + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ", enabled=" + this.enabled + ", rulesCount=" + this.rulesCount + ")";
    }
}
