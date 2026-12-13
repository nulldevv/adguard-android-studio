package p359i;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i.c, reason: use source file name and from toString */
/* JADX INFO: compiled from: AppBackendUpdateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0017"}, m34209d2 = {"Li/c;", "", "", "version", "versionTitle", "updateUrl", "releaseNotes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class AppBackendUpdateInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String version;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String versionTitle;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String updateUrl;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String releaseNotes;

    public AppBackendUpdateInfo(String str, String str2, String updateUrl, String str3) {
        Intrinsics3.m34267g(updateUrl, "updateUrl");
        this.version = str;
        this.versionTitle = str2;
        this.updateUrl = updateUrl;
        this.releaseNotes = str3;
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
        if (!(other instanceof AppBackendUpdateInfo)) {
            return false;
        }
        AppBackendUpdateInfo appBackendUpdateInfo = (AppBackendUpdateInfo) other;
        return Intrinsics3.m34262b(this.version, appBackendUpdateInfo.version) && Intrinsics3.m34262b(this.versionTitle, appBackendUpdateInfo.versionTitle) && Intrinsics3.m34262b(this.updateUrl, appBackendUpdateInfo.updateUrl) && Intrinsics3.m34262b(this.releaseNotes, appBackendUpdateInfo.releaseNotes);
    }

    public int hashCode() {
        String str = this.version;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.versionTitle;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.updateUrl.hashCode()) * 31;
        String str3 = this.releaseNotes;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AppBackendUpdateInfo(version=" + this.version + ", versionTitle=" + this.versionTitle + ", updateUrl=" + this.updateUrl + ", releaseNotes=" + this.releaseNotes + ")";
    }
}
