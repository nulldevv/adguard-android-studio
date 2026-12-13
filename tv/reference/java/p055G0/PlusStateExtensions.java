package p055G0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p046F0.FullFunctionalityStrategy;
import p064H0.PlusState;
import p376m6.NoWhenBranchMatchedException;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G0.a, reason: use source file name */
/* JADX INFO: compiled from: PlusStateExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\"\u0017\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0015\u0010\n\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007\"\u0015\u0010\f\u001a\u00020\u0005*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007¨\u0006\r"}, m19802d2 = {"LH0/i;", "LF0/b;", "b", "(LH0/i;)LF0/b;", "fullFunctionalityStrategy", "", "a", "(LH0/i;)Z", "fullFunctionalityAvailable", "c", "paid", DateTokenConverter.CONVERTER_KEY, "trial", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class PlusStateExtensions {
    /* JADX INFO: renamed from: a */
    public static final boolean m1668a(PlusState plusState) {
        Intrinsics.m19859f(plusState, "<this>");
        if ((plusState instanceof PlusState.Trial) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.CachedPaid)) {
            return true;
        }
        if ((plusState instanceof PlusState.t) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.d) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.a)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: b */
    public static final FullFunctionalityStrategy m1669b(PlusState plusState) {
        Intrinsics.m19859f(plusState, "<this>");
        if (plusState instanceof PlusState.ExpiredLicense) {
            return FullFunctionalityStrategy.b.f1242b;
        }
        if (plusState instanceof PlusState.ExpiredTrial) {
            return FullFunctionalityStrategy.d.f1244b;
        }
        if ((plusState instanceof PlusState.d) || (plusState instanceof PlusState.a) || (plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.Free)) {
            return FullFunctionalityStrategy.a.f1241b;
        }
        if ((plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.Trial)) {
            return FullFunctionalityStrategy.c.f1243b;
        }
        if (Intrinsics.m19854a(plusState, PlusState.t.f1854e)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m1670c(PlusState plusState) {
        Intrinsics.m19859f(plusState, "<this>");
        if ((plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || (plusState instanceof PlusState.CachedPaid)) {
            return true;
        }
        if ((plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.CachedTrial) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.Trial) || Intrinsics.m19854a(plusState, PlusState.d.f1793e) || Intrinsics.m19854a(plusState, PlusState.a.f1780e) || Intrinsics.m19854a(plusState, PlusState.t.f1854e)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m1671d(PlusState plusState) {
        Intrinsics.m19859f(plusState, "<this>");
        if ((plusState instanceof PlusState.Trial) || (plusState instanceof PlusState.CachedTrial)) {
            return true;
        }
        if ((plusState instanceof PlusState.BlockedLicense) || (plusState instanceof PlusState.BlockedTrial) || (plusState instanceof PlusState.CachedPaid) || (plusState instanceof PlusState.ExpiredLicense) || (plusState instanceof PlusState.ExpiredTrial) || (plusState instanceof PlusState.Free) || (plusState instanceof PlusState.PaidLicense) || (plusState instanceof PlusState.PaidSubscription) || (plusState instanceof PlusState.PastDueSubscription) || Intrinsics.m19854a(plusState, PlusState.d.f1793e) || Intrinsics.m19854a(plusState, PlusState.a.f1780e) || Intrinsics.m19854a(plusState, PlusState.t.f1854e)) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }
}
