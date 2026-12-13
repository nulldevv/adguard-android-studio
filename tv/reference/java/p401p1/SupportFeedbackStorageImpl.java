package p401p1;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: p1.h, reason: use source file name */
/* JADX INFO: compiled from: SupportFeedbackStorageImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\u0005\u0010\n¨\u0006\u000e"}, m19802d2 = {"Lp1/h;", "Lp1/g;", "<init>", "()V", "", "a", "Ljava/lang/String;", "getBugReport", "()Ljava/lang/String;", "b", "(Ljava/lang/String;)V", "bugReport", "getFeatureRequest", "featureRequest", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SupportFeedbackStorageImpl implements SupportFeedbackStorage {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String bugReport;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String featureRequest;

    @Override // p401p1.SupportFeedbackStorage
    /* JADX INFO: renamed from: a */
    public void mo22943a(String str) {
        this.featureRequest = str;
    }

    @Override // p401p1.SupportFeedbackStorage
    /* JADX INFO: renamed from: b */
    public void mo22944b(String str) {
        this.bugReport = str;
    }
}
