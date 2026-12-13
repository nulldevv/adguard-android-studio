package p437p0;

import p261a0.LocalizationSettingsImpexParamsApplier;
import p261a0.LocalizationSettingsImpexParamsProvider;
import p449q1.LocalizationInfo;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: p0.a, reason: use source file name */
/* JADX INFO: compiled from: LocalizationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\u00020\u0002J\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0007J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH&¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lp0/a;", "La0/c;", "La0/b;", "", "id", "Lq1/a;", "P0", "(I)Lq1/a;", "j0", "W2", "Le7/E;", "k8", "()V", "hb", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface LocalizationManager extends LocalizationSettingsImpexParamsProvider, LocalizationSettingsImpexParamsApplier {
    /* JADX INFO: renamed from: P0 */
    LocalizationInfo mo37175P0(int id);

    /* JADX INFO: renamed from: W2 */
    LocalizationInfo mo37176W2(int id);

    /* JADX INFO: renamed from: hb */
    void mo37177hb();

    /* JADX INFO: renamed from: j0 */
    LocalizationInfo mo37178j0(int id);

    /* JADX INFO: renamed from: k8 */
    void mo37179k8();
}
