package p135P;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import java.util.List;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializable2;
import p303f3.DeserializedJsonView;
import p303f3.SerializedJsonView;
import p321h1.FilterTag;
import p386n6.Collections5;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: P.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: DnsFilterMetaImpExEntry.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b3\b\u0086\b\u0018\u0000 P2\u00020\u0001:\u0001$Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00112\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010&R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001b\"\u0004\b-\u0010.R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010+\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u0010.R\"\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u0010+\u001a\u0004\b3\u0010\u001b\"\u0004\b4\u0010.R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010+\u001a\u0004\b6\u0010\u001b\"\u0004\b7\u0010.R$\u0010\n\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010+\u001a\u0004\b9\u0010\u001b\"\u0004\b:\u0010.R\"\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010+\u001a\u0004\b<\u0010\u001b\"\u0004\b=\u0010.R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR$\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR$\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006Q"}, m19802d2 = {"LP/b;", "La3/b;", "", "id", "displayOrder", "", Action.NAME_ATTRIBUTE, "description", "version", "group", "subscriptionUrl", "homepage", "", "Lh1/c;", "tags", "Ljava/util/Date;", "lastTimeDownloaded", "", "enabled", "<init>", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/Date;Ljava/lang/Boolean;)V", "Lf3/b;", "view", "Lm6/E;", "serialize", "(Lf3/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", "a", "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "getDisplayOrder", "setDisplayOrder", "j", "Ljava/lang/String;", "getName", "setName", "(Ljava/lang/String;)V", "k", "getDescription", "setDescription", "l", "getVersion", "setVersion", "m", "getGroup", "setGroup", "n", "getSubscriptionUrl", "setSubscriptionUrl", "o", "getHomepage", "setHomepage", "p", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "q", "Ljava/util/Date;", "getLastTimeDownloaded", "()Ljava/util/Date;", "setLastTimeDownloaded", "(Ljava/util/Date;)V", "r", "Ljava/lang/Boolean;", "getEnabled", "()Ljava/lang/Boolean;", "setEnabled", "(Ljava/lang/Boolean;)V", "s", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class DnsFilterMetaImpExEntry implements JsonSerializable2 {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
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

    /* JADX INFO: renamed from: P.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DnsFilterMetaImpExEntry.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"LP/b$a;", "La3/a;", "LP/b;", "<init>", "()V", "Lf3/a;", "view", "b", "(Lf3/a;)LP/b;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<DnsFilterMetaImpExEntry> {

        /* JADX INFO: renamed from: P.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DnsFilterMetaImpExEntry.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lf3/a;", "arrayView", "Lh1/c;", "a", "(Lf3/a;)Lh1/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7705a extends Lambda implements Function1<DeserializedJsonView, FilterTag> {

            /* JADX INFO: renamed from: e */
            public static final C7705a f4208e = new C7705a();

            public C7705a() {
                super(1);
            }

            @Override // p522kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FilterTag invoke(DeserializedJsonView arrayView) {
                Intrinsics.m19859f(arrayView, "arrayView");
                return (FilterTag) arrayView.mo10218l(FilterTag.INSTANCE);
            }
        }

        public Companion() {
        }

        @Override // p238a3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public DnsFilterMetaImpExEntry mo7a(DeserializedJsonView view) {
            List listM22325m;
            Intrinsics.m19859f(view, "view");
            Integer numMo10208b = view.mo10208b("id");
            int iIntValue = numMo10208b != null ? numMo10208b.intValue() : 0;
            Integer numMo10208b2 = view.mo10208b("displayOrder");
            int iIntValue2 = numMo10208b2 != null ? numMo10208b2.intValue() : 0;
            String strMo10221o = view.mo10221o(Action.NAME_ATTRIBUTE);
            String strMo10221o2 = view.mo10221o("description");
            String strMo10221o3 = view.mo10221o("version");
            String str = strMo10221o3 == null ? "" : strMo10221o3;
            String strMo10221o4 = view.mo10221o("group");
            String strMo10221o5 = view.mo10221o("subscriptionUrl");
            String strMo10221o6 = view.mo10221o("homepage");
            String str2 = strMo10221o6 == null ? "" : strMo10221o6;
            Long lMo10207a = view.mo10207a("lastTimeDownloaded");
            Date date = lMo10207a != null ? new Date(lMo10207a.longValue()) : null;
            Boolean boolMo10213g = view.mo10213g("enabled");
            List listMo10219m = view.mo10219m("tags", C7705a.f4208e);
            if (listMo10219m == null || (listM22325m = _Collections.m21920j0(listMo10219m)) == null) {
                listM22325m = Collections5.m22325m();
            }
            return new DnsFilterMetaImpExEntry(iIntValue, iIntValue2, strMo10221o, strMo10221o2, str, strMo10221o4, strMo10221o5, str2, listM22325m, date, boolMo10213g);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DnsFilterMetaImpExEntry(int i9, int i10, String str, String str2, String version, String str3, String str4, String homepage, List<FilterTag> tags, Date date, Boolean bool) {
        Intrinsics.m19859f(version, "version");
        Intrinsics.m19859f(homepage, "homepage");
        Intrinsics.m19859f(tags, "tags");
        this.id = i9;
        this.displayOrder = i10;
        this.name = str;
        this.description = str2;
        this.version = version;
        this.group = str3;
        this.subscriptionUrl = str4;
        this.homepage = homepage;
        this.tags = tags;
        this.lastTimeDownloaded = date;
        this.enabled = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DnsFilterMetaImpExEntry)) {
            return false;
        }
        DnsFilterMetaImpExEntry dnsFilterMetaImpExEntry = (DnsFilterMetaImpExEntry) other;
        return this.id == dnsFilterMetaImpExEntry.id && this.displayOrder == dnsFilterMetaImpExEntry.displayOrder && Intrinsics.m19854a(this.name, dnsFilterMetaImpExEntry.name) && Intrinsics.m19854a(this.description, dnsFilterMetaImpExEntry.description) && Intrinsics.m19854a(this.version, dnsFilterMetaImpExEntry.version) && Intrinsics.m19854a(this.group, dnsFilterMetaImpExEntry.group) && Intrinsics.m19854a(this.subscriptionUrl, dnsFilterMetaImpExEntry.subscriptionUrl) && Intrinsics.m19854a(this.homepage, dnsFilterMetaImpExEntry.homepage) && Intrinsics.m19854a(this.tags, dnsFilterMetaImpExEntry.tags) && Intrinsics.m19854a(this.lastTimeDownloaded, dnsFilterMetaImpExEntry.lastTimeDownloaded) && Intrinsics.m19854a(this.enabled, dnsFilterMetaImpExEntry.enabled);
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
        return iHashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // p238a3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics.m19859f(view, "view");
        view.mo10241g("id", Integer.valueOf(this.id));
        view.mo10241g("displayOrder", Integer.valueOf(this.displayOrder));
        view.mo10236b(Action.NAME_ATTRIBUTE, this.name);
        view.mo10236b("description", this.description);
        view.mo10236b("version", this.version);
        view.mo10236b("group", this.group);
        view.mo10236b("subscriptionUrl", this.subscriptionUrl);
        view.mo10236b("homepage", this.homepage);
        view.mo10247m("tags", this.tags);
        view.mo10246l("enabled", this.enabled);
        Date date = this.lastTimeDownloaded;
        if (date != null) {
            view.mo10237c("lastTimeDownloaded", Long.valueOf(date.getTime()));
        }
    }

    public String toString() {
        return "DnsFilterMetaImpExEntry(id=" + this.id + ", displayOrder=" + this.displayOrder + ", name=" + this.name + ", description=" + this.description + ", version=" + this.version + ", group=" + this.group + ", subscriptionUrl=" + this.subscriptionUrl + ", homepage=" + this.homepage + ", tags=" + this.tags + ", lastTimeDownloaded=" + this.lastTimeDownloaded + ", enabled=" + this.enabled + ")";
    }
}
