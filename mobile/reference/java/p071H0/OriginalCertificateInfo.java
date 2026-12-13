package p071H0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Date;
import java.util.List;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H0.a, reason: use source file name and from toString */
/* JADX INFO: compiled from: OriginalCertificateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b \u0010\u0014R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\"\u0010\u0014R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010#\u001a\u0004\b!\u0010$R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001b\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001c\u001a\u0004\b&\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b%\u0010\u0014R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,¨\u0006-"}, m34209d2 = {"LH0/a;", "", "", "issuedToCommonName", "issuedToOrganization", "issuedByCommonName", "issuedByOrganization", "serialNumber", "Ljava/util/Date;", "issuedOnDate", "expiresOnDate", "sha256fingerprint", "sha1fingerprint", "", "subjectAlternativeNames", "", "valid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "e", "b", "f", "c", DateTokenConverter.CONVERTER_KEY, "g", "Ljava/util/Date;", "()Ljava/util/Date;", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "Ljava/util/List;", "()Ljava/util/List;", "k", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class OriginalCertificateInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final String issuedToCommonName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String issuedToOrganization;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String issuedByCommonName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final String issuedByOrganization;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final String serialNumber;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final Date issuedOnDate;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Date expiresOnDate;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    public final String sha256fingerprint;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    public final String sha1fingerprint;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    public final List<String> subjectAlternativeNames;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean valid;

    public OriginalCertificateInfo(String issuedToCommonName, String issuedToOrganization, String issuedByCommonName, String issuedByOrganization, String str, Date issuedOnDate, Date expiresOnDate, String str2, String str3, List<String> subjectAlternativeNames, boolean z9) {
        Intrinsics3.m34267g(issuedToCommonName, "issuedToCommonName");
        Intrinsics3.m34267g(issuedToOrganization, "issuedToOrganization");
        Intrinsics3.m34267g(issuedByCommonName, "issuedByCommonName");
        Intrinsics3.m34267g(issuedByOrganization, "issuedByOrganization");
        Intrinsics3.m34267g(issuedOnDate, "issuedOnDate");
        Intrinsics3.m34267g(expiresOnDate, "expiresOnDate");
        Intrinsics3.m34267g(subjectAlternativeNames, "subjectAlternativeNames");
        this.issuedToCommonName = issuedToCommonName;
        this.issuedToOrganization = issuedToOrganization;
        this.issuedByCommonName = issuedByCommonName;
        this.issuedByOrganization = issuedByOrganization;
        this.serialNumber = str;
        this.issuedOnDate = issuedOnDate;
        this.expiresOnDate = expiresOnDate;
        this.sha256fingerprint = str2;
        this.sha1fingerprint = str3;
        this.subjectAlternativeNames = subjectAlternativeNames;
        this.valid = z9;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Date getExpiresOnDate() {
        return this.expiresOnDate;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getIssuedByCommonName() {
        return this.issuedByCommonName;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIssuedByOrganization() {
        return this.issuedByOrganization;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getIssuedOnDate() {
        return this.issuedOnDate;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getIssuedToCommonName() {
        return this.issuedToCommonName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OriginalCertificateInfo)) {
            return false;
        }
        OriginalCertificateInfo originalCertificateInfo = (OriginalCertificateInfo) other;
        return Intrinsics3.m34262b(this.issuedToCommonName, originalCertificateInfo.issuedToCommonName) && Intrinsics3.m34262b(this.issuedToOrganization, originalCertificateInfo.issuedToOrganization) && Intrinsics3.m34262b(this.issuedByCommonName, originalCertificateInfo.issuedByCommonName) && Intrinsics3.m34262b(this.issuedByOrganization, originalCertificateInfo.issuedByOrganization) && Intrinsics3.m34262b(this.serialNumber, originalCertificateInfo.serialNumber) && Intrinsics3.m34262b(this.issuedOnDate, originalCertificateInfo.issuedOnDate) && Intrinsics3.m34262b(this.expiresOnDate, originalCertificateInfo.expiresOnDate) && Intrinsics3.m34262b(this.sha256fingerprint, originalCertificateInfo.sha256fingerprint) && Intrinsics3.m34262b(this.sha1fingerprint, originalCertificateInfo.sha1fingerprint) && Intrinsics3.m34262b(this.subjectAlternativeNames, originalCertificateInfo.subjectAlternativeNames) && this.valid == originalCertificateInfo.valid;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getIssuedToOrganization() {
        return this.issuedToOrganization;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getSerialNumber() {
        return this.serialNumber;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getSha1fingerprint() {
        return this.sha1fingerprint;
    }

    public int hashCode() {
        int iHashCode = ((((((this.issuedToCommonName.hashCode() * 31) + this.issuedToOrganization.hashCode()) * 31) + this.issuedByCommonName.hashCode()) * 31) + this.issuedByOrganization.hashCode()) * 31;
        String str = this.serialNumber;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.issuedOnDate.hashCode()) * 31) + this.expiresOnDate.hashCode()) * 31;
        String str2 = this.sha256fingerprint;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sha1fingerprint;
        return ((((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.subjectAlternativeNames.hashCode()) * 31) + Boolean.hashCode(this.valid);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getSha256fingerprint() {
        return this.sha256fingerprint;
    }

    /* JADX INFO: renamed from: j */
    public final List<String> m4217j() {
        return this.subjectAlternativeNames;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getValid() {
        return this.valid;
    }

    public String toString() {
        return "OriginalCertificateInfo(issuedToCommonName=" + this.issuedToCommonName + ", issuedToOrganization=" + this.issuedToOrganization + ", issuedByCommonName=" + this.issuedByCommonName + ", issuedByOrganization=" + this.issuedByOrganization + ", serialNumber=" + this.serialNumber + ", issuedOnDate=" + this.issuedOnDate + ", expiresOnDate=" + this.expiresOnDate + ", sha256fingerprint=" + this.sha256fingerprint + ", sha1fingerprint=" + this.sha1fingerprint + ", subjectAlternativeNames=" + this.subjectAlternativeNames + ", valid=" + this.valid + ")";
    }
}
