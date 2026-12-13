package p359i;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializable2;
import p291c4.DeserializedJsonView;
import p291c4.SerializedJsonView;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i.e, reason: use source file name and from toString */
/* JADX INFO: compiled from: ApplicationUpdateResponse.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001%B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\u001c\u0010\u001dR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u001dR$\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011\"\u0004\b&\u0010\u001dR$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006."}, m34209d2 = {"Li/e;", "LX3/b;", "", "version", "versionTitle", "updateUrl", "releaseNotes", "", "forced", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lc4/b;", "view", "Le7/E;", "serialize", "(Lc4/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "c", "setVersion", "(Ljava/lang/String;)V", IntegerTokenConverter.CONVERTER_KEY, DateTokenConverter.CONVERTER_KEY, "setVersionTitle", "j", "b", "setUpdateUrl", "k", "a", "setReleaseNotes", "l", "Ljava/lang/Boolean;", "getForced", "()Ljava/lang/Boolean;", "setForced", "(Ljava/lang/Boolean;)V", "m", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ApplicationUpdateResponse implements JsonSerializable2 {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public String version;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public String versionTitle;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public String updateUrl;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public String releaseNotes;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    public Boolean forced;

    /* JADX INFO: renamed from: i.e$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ApplicationUpdateResponse.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Li/e$a;", "LX3/a;", "Li/e;", "<init>", "()V", "Lc4/a;", "view", "b", "(Lc4/a;)Li/e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion implements JsonDeserializable<ApplicationUpdateResponse> {
        public Companion() {
        }

        @Override // p234X3.JsonDeserializable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ApplicationUpdateResponse mo0a(DeserializedJsonView view) {
            Intrinsics3.m34267g(view, "view");
            return new ApplicationUpdateResponse(view.mo13978p("version"), view.mo13978p("versionTitle"), view.mo13978p("updateURL"), view.mo13978p("releaseNotes"), view.mo13969g("forced"));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public ApplicationUpdateResponse(String str, String str2, String str3, String str4, Boolean bool) {
        this.version = str;
        this.versionTitle = str2;
        this.updateUrl = str3;
        this.releaseNotes = str4;
        this.forced = bool;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getReleaseNotes() {
        return this.releaseNotes;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getUpdateUrl() {
        return this.updateUrl;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getVersionTitle() {
        return this.versionTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationUpdateResponse)) {
            return false;
        }
        ApplicationUpdateResponse applicationUpdateResponse = (ApplicationUpdateResponse) other;
        return Intrinsics3.m34262b(this.version, applicationUpdateResponse.version) && Intrinsics3.m34262b(this.versionTitle, applicationUpdateResponse.versionTitle) && Intrinsics3.m34262b(this.updateUrl, applicationUpdateResponse.updateUrl) && Intrinsics3.m34262b(this.releaseNotes, applicationUpdateResponse.releaseNotes) && Intrinsics3.m34262b(this.forced, applicationUpdateResponse.forced);
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.versionTitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.updateUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.releaseNotes;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.forced;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    @Override // p234X3.JsonSerializable2
    public void serialize(SerializedJsonView view) {
        Intrinsics3.m34267g(view, "view");
        view.mo13997e("version", this.version);
        view.mo13997e("versionTitle", this.versionTitle);
        view.mo13997e("updateURL", this.updateUrl);
        view.mo13997e("releaseNotes", this.releaseNotes);
        view.mo14007o("forced", this.forced);
    }

    public String toString() {
        return "ApplicationUpdateResponse(version=" + this.version + ", versionTitle=" + this.versionTitle + ", updateUrl=" + this.updateUrl + ", releaseNotes=" + this.releaseNotes + ", forced=" + this.forced + ")";
    }
}
