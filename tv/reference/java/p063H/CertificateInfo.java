package p063H;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Date;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H.b, reason: use source file name and from toString */
/* JADX INFO: compiled from: CertificateInfo.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001d\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0018\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010!\u001a\u0004\b\u001c\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010#\u001a\u0004\b \u0010%¨\u0006&"}, m19802d2 = {"LH/b;", "", "LH/c;", "state", "", "personalName", "intermediateName", "LH/a;", "certKeyPair", "Ljava/util/Date;", "personalValidationDate", "intermediateCertKeyPair", "intermediateValidationDate", "<init>", "(LH/c;Ljava/lang/String;Ljava/lang/String;LH/a;Ljava/util/Date;LH/a;Ljava/util/Date;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LH/c;", "g", "()LH/c;", "b", "Ljava/lang/String;", "e", "c", DateTokenConverter.CONVERTER_KEY, "LH/a;", "()LH/a;", "Ljava/util/Date;", "f", "()Ljava/util/Date;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        Intrinsics.m19859f(state, "state");
        Intrinsics.m19859f(personalName, "personalName");
        Intrinsics.m19859f(intermediateName, "intermediateName");
        Intrinsics.m19859f(certKeyPair, "certKeyPair");
        Intrinsics.m19859f(intermediateCertKeyPair, "intermediateCertKeyPair");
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
        return this.state == certificateInfo.state && Intrinsics.m19854a(this.personalName, certificateInfo.personalName) && Intrinsics.m19854a(this.intermediateName, certificateInfo.intermediateName) && Intrinsics.m19854a(this.certKeyPair, certificateInfo.certKeyPair) && Intrinsics.m19854a(this.personalValidationDate, certificateInfo.personalValidationDate) && Intrinsics.m19854a(this.intermediateCertKeyPair, certificateInfo.intermediateCertKeyPair) && Intrinsics.m19854a(this.intermediateValidationDate, certificateInfo.intermediateValidationDate);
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
