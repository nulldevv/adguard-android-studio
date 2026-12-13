package p002A1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: A1.h, reason: use source file name */
/* JADX INFO: compiled from: SupportFeedbackStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\t¨\u0006\u000e"}, m34209d2 = {"LA1/h;", "LA1/g;", "<init>", "()V", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)V", "bugReport", "b", "c", "featureRequest", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SupportFeedbackStorageImpl implements SupportFeedbackStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String bugReport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String featureRequest;

    @Override // p002A1.SupportFeedbackStorage
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getBugReport() {
        return this.bugReport;
    }

    @Override // p002A1.SupportFeedbackStorage
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getFeatureRequest() {
        return this.featureRequest;
    }

    @Override // p002A1.SupportFeedbackStorage
    /* JADX INFO: renamed from: c */
    public void mo89c(String str) {
        this.featureRequest = str;
    }

    @Override // p002A1.SupportFeedbackStorage
    /* JADX INFO: renamed from: d */
    public void mo90d(String str) {
        this.bugReport = str;
    }
}
