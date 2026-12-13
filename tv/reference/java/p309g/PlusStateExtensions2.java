package p309g;

import p064H0.PlusState;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: g.e, reason: use source file name */
/* JADX INFO: compiled from: PlusStateExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"LH0/i;", "", "a", "(LH0/i;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class PlusStateExtensions2 {
    /* JADX INFO: renamed from: a */
    public static final String m14999a(PlusState plusState) {
        String licenseKey;
        if (plusState instanceof PlusState.Trial) {
            licenseKey = ((PlusState.Trial) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.ExpiredLicense) {
            licenseKey = ((PlusState.ExpiredLicense) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.ExpiredTrial) {
            licenseKey = ((PlusState.ExpiredTrial) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.BlockedTrial) {
            licenseKey = ((PlusState.BlockedTrial) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.BlockedLicense) {
            licenseKey = ((PlusState.BlockedLicense) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.CachedPaid) {
            licenseKey = ((PlusState.CachedPaid) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.PaidLicense) {
            licenseKey = ((PlusState.PaidLicense) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.PaidSubscription) {
            licenseKey = ((PlusState.PaidSubscription) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.PastDueSubscription) {
            licenseKey = ((PlusState.PastDueSubscription) plusState).getLicenseKey();
        } else if (plusState instanceof PlusState.Free) {
            licenseKey = ((PlusState.Free) plusState).getLicenseKey();
        } else {
            if (!(plusState instanceof PlusState.d) && !(plusState instanceof PlusState.CachedTrial) && !(plusState instanceof PlusState.t) && !(plusState instanceof PlusState.a) && plusState != null) {
                throw new NoWhenBranchMatchedException();
            }
            licenseKey = "";
        }
        return licenseKey == null ? "" : licenseKey;
    }
}
