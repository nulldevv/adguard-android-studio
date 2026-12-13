package p223W2;

import com.adguard.android.p298ui.viewmodel.statistics.support.NetworkTypeForUI;
import com.adguard.mobile.multikit.common.management.connectivity.NetworkType;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: W2.f, reason: use source file name */
/* JADX INFO: compiled from: NetworkTypeForUI.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;", "Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/NetworkTypeForUI;)Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class NetworkTypeForUI2 {

    /* JADX INFO: renamed from: W2.f$a */
    /* JADX INFO: compiled from: NetworkTypeForUI.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11621a;

        static {
            int[] iArr = new int[NetworkTypeForUI.values().length];
            try {
                iArr[NetworkTypeForUI.Any.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NetworkTypeForUI.Cellular.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NetworkTypeForUI.WiFi.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f11621a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final NetworkType m12877a(NetworkTypeForUI networkTypeForUI) {
        Intrinsics3.m34267g(networkTypeForUI, "<this>");
        int i10 = a.f11621a[networkTypeForUI.ordinal()];
        if (i10 == 1) {
            return null;
        }
        if (i10 == 2) {
            return NetworkType.Cellular;
        }
        if (i10 == 3) {
            return NetworkType.WiFi;
        }
        throw new NoWhenBranchMatchedException();
    }
}
