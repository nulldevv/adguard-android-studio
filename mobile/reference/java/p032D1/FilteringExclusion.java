package p032D1;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: D1.g, reason: use source file name and from toString */
/* JADX INFO: compiled from: FilteringExclusion.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u0019B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e¨\u0006\u001f"}, m34209d2 = {"LD1/g;", "LX3/b;", "", "packageName", "publicIssueUrl", "privateIssueId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "a", IntegerTokenConverter.CONVERTER_KEY, "b", "j", "getPrivateIssueId", "k", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class FilteringExclusion implements JsonSerializable2 {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String packageName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String publicIssueUrl;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final String privateIssueId;

    /* JADX INFO: renamed from: D1.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FilteringExclusion.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LD1/g$a;", "LX3/a;", "LD1/g;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)LD1/g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<FilteringExclusion> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public FilteringExclusion mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            String strMo13978p = view.mo13978p("package_name");
            if (strMo13978p == null) {
                strMo13978p = "";
            }
            return new FilteringExclusion(strMo13978p, view.mo13978p("public_issue_url"), view.mo13978p("private_issue_id"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public FilteringExclusion(String packageName, String str, String str2) {
        Intrinsics3.m34267g(packageName, "packageName");
        this.packageName = packageName;
        this.publicIssueUrl = str;
        this.privateIssueId = str2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getPublicIssueUrl() {
        return this.publicIssueUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FilteringExclusion)) {
            return false;
        }
        FilteringExclusion filteringExclusion = (FilteringExclusion) other;
        return Intrinsics3.m34262b(this.packageName, filteringExclusion.packageName) && Intrinsics3.m34262b(this.publicIssueUrl, filteringExclusion.publicIssueUrl) && Intrinsics3.m34262b(this.privateIssueId, filteringExclusion.privateIssueId);
    }

    public int hashCode() {
        int iHashCode = this.packageName.hashCode() * 31;
        String str = this.publicIssueUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.privateIssueId;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("package_name", this.packageName);
        view.mo13997e("public_issue_url", this.publicIssueUrl);
        view.mo13997e("private_issue_id", this.privateIssueId);
    }

    public String toString() {
        return "FilteringExclusion(packageName=" + this.packageName + ", publicIssueUrl=" + this.publicIssueUrl + ", privateIssueId=" + this.privateIssueId + ")";
    }
}
