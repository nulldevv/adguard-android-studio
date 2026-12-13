package p122M1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M1.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: Filter_N97_b4ffe63840.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b&\b\u0086\b\u0018\u0000 >2\u00020\u0001:\u0001(BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010!R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010&R$\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0016\"\u0004\b)\u0010&R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010&R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R\"\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b\u001d\u00108\"\u0004\b9\u0010:R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010#\u001a\u0004\b<\u0010\u0016\"\u0004\b=\u0010&¨\u0006?"}, m34209d2 = {"LM1/a;", "LX3/b;", "", "id", "", "title", "description", "downloadUrl", "", "isEnabled", "isTrusted", "", "lastDownloadTime", "filterBody", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/Long;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "I", DateTokenConverter.CONVERTER_KEY, "setId", "(I)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "f", "setTitle", "(Ljava/lang/String;)V", "j", "a", "setDescription", "k", "b", "setDownloadUrl", "l", "Z", "g", "()Z", "setEnabled", "(Z)V", "m", "h", "setTrusted", "n", "Ljava/lang/Long;", "()Ljava/lang/Long;", "setLastDownloadTime", "(Ljava/lang/Long;)V", "o", "c", "setFilterBody", "p", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class Filter_N97_b4ffe63840 implements JsonSerializable2 {

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public int id;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String title;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String description;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String downloadUrl;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public boolean isEnabled;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
    public boolean isTrusted;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
    public Long lastDownloadTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
    public String filterBody;

    /* JADX INFO: renamed from: M1.a$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Filter_N97_b4ffe63840.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LM1/a$a;", "LX3/a;", "LM1/a;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LM1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<Filter_N97_b4ffe63840> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Filter_N97_b4ffe63840 mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            Integer numMo13964b = view.mo13964b("id");
            int iIntValue = numMo13964b != null ? numMo13964b.intValue() : 0;
            String strMo13978p = view.mo13978p("title");
            String strMo13978p2 = view.mo13978p("description");
            String strMo13978p3 = view.mo13978p("downloadUrl");
            String str = strMo13978p3 == null ? "" : strMo13978p3;
            Boolean boolMo13969g = view.mo13969g("isEnabled");
            boolean zBooleanValue = boolMo13969g != null ? boolMo13969g.booleanValue() : false;
            Boolean boolMo13969g2 = view.mo13969g("isTrusted");
            boolean zBooleanValue2 = boolMo13969g2 != null ? boolMo13969g2.booleanValue() : false;
            Long lMo13963a = view.mo13963a("lastDownloadTime");
            String strMo13978p4 = view.mo13978p("filterBody");
            if (strMo13978p4 == null) {
                strMo13978p4 = "";
            }
            return new Filter_N97_b4ffe63840(iIntValue, strMo13978p, strMo13978p2, str, zBooleanValue, zBooleanValue2, lMo13963a, strMo13978p4);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Filter_N97_b4ffe63840(int i10, String str, String str2, String downloadUrl, boolean z9, boolean z10, Long l10, String filterBody) {
        Intrinsics3.m34267g(downloadUrl, "downloadUrl");
        Intrinsics3.m34267g(filterBody, "filterBody");
        this.id = i10;
        this.title = str;
        this.description = str2;
        this.downloadUrl = downloadUrl;
        this.isEnabled = z9;
        this.isTrusted = z10;
        this.lastDownloadTime = l10;
        this.filterBody = filterBody;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getFilterBody() {
        return this.filterBody;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Long getLastDownloadTime() {
        return this.lastDownloadTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Filter_N97_b4ffe63840)) {
            return false;
        }
        Filter_N97_b4ffe63840 filter_N97_b4ffe63840 = (Filter_N97_b4ffe63840) other;
        return this.id == filter_N97_b4ffe63840.id && Intrinsics3.m34262b(this.title, filter_N97_b4ffe63840.title) && Intrinsics3.m34262b(this.description, filter_N97_b4ffe63840.description) && Intrinsics3.m34262b(this.downloadUrl, filter_N97_b4ffe63840.downloadUrl) && this.isEnabled == filter_N97_b4ffe63840.isEnabled && this.isTrusted == filter_N97_b4ffe63840.isTrusted && Intrinsics3.m34262b(this.lastDownloadTime, filter_N97_b4ffe63840.lastDownloadTime) && Intrinsics3.m34262b(this.filterBody, filter_N97_b4ffe63840.filterBody);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getIsEnabled() {
        return this.isEnabled;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final boolean getIsTrusted() {
        return this.isTrusted;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.downloadUrl.hashCode()) * 31) + Boolean.hashCode(this.isEnabled)) * 31) + Boolean.hashCode(this.isTrusted)) * 31;
        Long l10 = this.lastDownloadTime;
        return ((iHashCode3 + (l10 != null ? l10.hashCode() : 0)) * 31) + this.filterBody.hashCode();
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo14002j("id", Integer.valueOf(this.id));
        view.mo13997e("title", this.title);
        view.mo13997e("description", this.description);
        view.mo13997e("downloadUrl", this.downloadUrl);
        view.mo14007o("isEnabled", Boolean.valueOf(this.isEnabled));
        view.mo14007o("isTrusted", Boolean.valueOf(this.isTrusted));
        view.mo13997e("filterBody", this.filterBody);
        Long l10 = this.lastDownloadTime;
        if (l10 != null) {
            view.mo13998f("lastDownloadTime", Long.valueOf(l10.longValue()));
        }
    }

    public String toString() {
        return "Filter_N97_b4ffe63840(id=" + this.id + ", title=" + this.title + ", description=" + this.description + ", downloadUrl=" + this.downloadUrl + ", isEnabled=" + this.isEnabled + ", isTrusted=" + this.isTrusted + ", lastDownloadTime=" + this.lastDownloadTime + ", filterBody=" + this.filterBody + ")";
    }
}
