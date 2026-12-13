package p339g1;

import java.util.Calendar;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g1.c, reason: use source file name */
/* JADX INFO: compiled from: ReduceStrategyExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a-\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\b\u001a-\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, m34209d2 = {"Lg1/b;", "", "timeInMs", "", "amount", "", "inclusive", "c", "(Lg1/b;JIZ)J", "g", "a", "e", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ReduceStrategyExtensions {
    /* JADX INFO: renamed from: a */
    public static final long m28810a(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9) {
        Intrinsics3.m34267g(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar.add(5, i10);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m28811b(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m28810a(reduceStrategy, j10, i10, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final long m28812c(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9) {
        Intrinsics3.m34267g(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar.add(10, i10);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ long m28813d(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m28812c(reduceStrategy, j10, i10, z9);
    }

    /* JADX INFO: renamed from: e */
    public static final long m28814e(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9) {
        Intrinsics3.m34267g(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar.add(2, i10);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m28815f(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m28814e(reduceStrategy, j10, i10, z9);
    }

    /* JADX INFO: renamed from: g */
    public static final long m28816g(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9) {
        Intrinsics3.m34267g(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j10);
        calendar.add(10, i10 * 6);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ long m28817h(ReduceStrategy reduceStrategy, long j10, int i10, boolean z9, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = 1;
        }
        if ((i11 & 4) != 0) {
            z9 = false;
        }
        return m28816g(reduceStrategy, j10, i10, z9);
    }
}
