package p570o2;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.p, reason: use source file name and from toString */
/* JADX INFO: compiled from: HttpsFilteringSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lo2/p;", "", "Lo2/F0;", "summary", "note", "<init>", "(Lo2/F0;Lo2/F0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lo2/F0;", "b", "()Lo2/F0;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class CertificateRowTexts {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final SettingText summary;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final SettingText note;

    public CertificateRowTexts(SettingText summary, SettingText settingText) {
        Intrinsics3.m34267g(summary, "summary");
        this.summary = summary;
        this.note = settingText;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final SettingText getNote() {
        return this.note;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final SettingText getSummary() {
        return this.summary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CertificateRowTexts)) {
            return false;
        }
        CertificateRowTexts certificateRowTexts = (CertificateRowTexts) other;
        return Intrinsics3.m34262b(this.summary, certificateRowTexts.summary) && Intrinsics3.m34262b(this.note, certificateRowTexts.note);
    }

    public int hashCode() {
        int iHashCode = this.summary.hashCode() * 31;
        SettingText settingText = this.note;
        return iHashCode + (settingText == null ? 0 : settingText.hashCode());
    }

    public String toString() {
        return "CertificateRowTexts(summary=" + this.summary + ", note=" + this.note + ")";
    }
}
