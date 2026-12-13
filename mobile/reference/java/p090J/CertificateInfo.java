package p090J;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Date;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: CertificateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u001c\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b \u0010%¨\u0006&"}, m34209d2 = {"LJ/b;", "", "LJ/c;", "state", "", "personalName", "intermediateName", "LJ/a;", "certKeyPair", "Ljava/util/Date;", "personalValidationDate", "intermediateCertKeyPair", "intermediateValidationDate", "<init>", "(LJ/c;Ljava/lang/String;Ljava/lang/String;LJ/a;Ljava/util/Date;LJ/a;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LJ/c;", "g", "()LJ/c;", "b", "Ljava/lang/String;", "e", "c", DateTokenConverter.CONVERTER_KEY, "LJ/a;", "()LJ/a;", "Ljava/util/Date;", "f", "()Ljava/util/Date;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CertificateInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final CertificateState state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final String personalName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final String intermediateName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final CertKeyPair certKeyPair;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    public final Date personalValidationDate;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    public final CertKeyPair intermediateCertKeyPair;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    public final Date intermediateValidationDate;

    public CertificateInfo(CertificateState state, String personalName, String intermediateName, CertKeyPair certKeyPair, Date date, CertKeyPair intermediateCertKeyPair, Date date2) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(personalName, "personalName");
        Intrinsics3.m34267g(intermediateName, "intermediateName");
        Intrinsics3.m34267g(certKeyPair, "certKeyPair");
        Intrinsics3.m34267g(intermediateCertKeyPair, "intermediateCertKeyPair");
        this.state = state;
        this.personalName = personalName;
        this.intermediateName = intermediateName;
        this.certKeyPair = certKeyPair;
        this.personalValidationDate = date;
        this.intermediateCertKeyPair = intermediateCertKeyPair;
        this.intermediateValidationDate = date2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CertKeyPair getCertKeyPair() {
        return this.certKeyPair;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final CertKeyPair getIntermediateCertKeyPair() {
        return this.intermediateCertKeyPair;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIntermediateName() {
        return this.intermediateName;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Date getIntermediateValidationDate() {
        return this.intermediateValidationDate;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getPersonalName() {
        return this.personalName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateInfo)) {
            return false;
        }
        CertificateInfo certificateInfo = (CertificateInfo) other;
        return this.state == certificateInfo.state && Intrinsics3.m34262b(this.personalName, certificateInfo.personalName) && Intrinsics3.m34262b(this.intermediateName, certificateInfo.intermediateName) && Intrinsics3.m34262b(this.certKeyPair, certificateInfo.certKeyPair) && Intrinsics3.m34262b(this.personalValidationDate, certificateInfo.personalValidationDate) && Intrinsics3.m34262b(this.intermediateCertKeyPair, certificateInfo.intermediateCertKeyPair) && Intrinsics3.m34262b(this.intermediateValidationDate, certificateInfo.intermediateValidationDate);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Date getPersonalValidationDate() {
        return this.personalValidationDate;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final CertificateState getState() {
        return this.state;
    }

    public int hashCode() {
        int iHashCode = ((((((this.state.hashCode() * 31) + this.personalName.hashCode()) * 31) + this.intermediateName.hashCode()) * 31) + this.certKeyPair.hashCode()) * 31;
        Date date = this.personalValidationDate;
        int iHashCode2 = (((iHashCode + (date == null ? 0 : date.hashCode())) * 31) + this.intermediateCertKeyPair.hashCode()) * 31;
        Date date2 = this.intermediateValidationDate;
        return iHashCode2 + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "CertificateInfo(state=" + this.state + ", personalName=" + this.personalName + ", intermediateName=" + this.intermediateName + ", certKeyPair=" + this.certKeyPair + ", personalValidationDate=" + this.personalValidationDate + ", intermediateCertKeyPair=" + this.intermediateCertKeyPair + ", intermediateValidationDate=" + this.intermediateValidationDate + ")";
    }
}
