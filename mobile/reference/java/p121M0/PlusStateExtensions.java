package p121M0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p111L0.FullFunctionalityStrategy;
import p131N0.PlusState;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: M0.a, reason: use source file name */
/* JADX INFO: compiled from: PlusStateExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\n\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\"\u0015\u0010\f\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\r"}, m34209d2 = {"LN0/k;", "LL0/b;", "b", "(LN0/k;)LL0/b;", "fullFunctionalityStrategy", "", "a", "(LN0/k;)Z", "fullFunctionalityAvailable", "c", "paid", DateTokenConverter.CONVERTER_KEY, "trial", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class PlusStateExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m7806a(PlusState plusState) {
        Intrinsics3.m34267g(plusState, "<this>");
        if ((plusState instanceof PlusState.Trial) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.CachedPaid)) {
            return true;
        }
        if ((plusState instanceof PlusState.t) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.d) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.a)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public static final FullFunctionalityStrategy m7807b(PlusState plusState) {
        Intrinsics3.m34267g(plusState, "<this>");
        if (plusState instanceof PlusState.ExpiredLicense) {
            return FullFunctionalityStrategy.b.f6266b;
        }
        if (plusState instanceof PlusState.ExpiredTrial) {
            return FullFunctionalityStrategy.d.f6268b;
        }
        if ((plusState instanceof PlusState.d) || (plusState instanceof PlusState.a) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.Free)) {
            return FullFunctionalityStrategy.a.f6265b;
        }
        if ((plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.Trial)) {
            return FullFunctionalityStrategy.c.f6267b;
        }
        if (Intrinsics3.m34262b(plusState, PlusState.t.f7274e)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m7808c(PlusState plusState) {
        Intrinsics3.m34267g(plusState, "<this>");
        if ((plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.CachedPaid)) {
            return true;
        }
        if ((plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.Trial) || Intrinsics3.m34262b(plusState, PlusState.d.f7213e) || Intrinsics3.m34262b(plusState, PlusState.a.f7200e) || Intrinsics3.m34262b(plusState, PlusState.t.f7274e)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m7809d(PlusState plusState) {
        Intrinsics3.m34267g(plusState, "<this>");
        if ((plusState instanceof PlusState.Trial) || (plusState instanceof PlusState.CachedTrial)) {
            return true;
        }
        if ((plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || Intrinsics3.m34262b(plusState, PlusState.d.f7213e) || Intrinsics3.m34262b(plusState, PlusState.a.f7200e) || Intrinsics3.m34262b(plusState, PlusState.t.f7274e)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
