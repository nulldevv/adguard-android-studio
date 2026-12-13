package p236a1;

import java.util.Calendar;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a1.c, reason: use source file name */
/* JADX INFO: compiled from: ReduceStrategyExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u001a-\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a-\u0010\t\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\b\u001a-\u0010\n\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\b\u001a-\u0010\u000b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\b¨\u0006\f"}, m19802d2 = {"La1/b;", "", "timeInMs", "", "amount", "", "inclusive", "c", "(La1/b;JIZ)J", "g", "a", "e", "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ReduceStrategyExtensions {
    /* JADX INFO: renamed from: a */
    public static final long m8696a(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9) {
        Intrinsics.m19859f(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j9);
        calendar.add(5, i9);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m8697b(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 1;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8696a(reduceStrategy, j9, i9, z9);
    }

    /* JADX INFO: renamed from: c */
    public static final long m8698c(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9) {
        Intrinsics.m19859f(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j9);
        calendar.add(10, i9);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ long m8699d(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 1;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8698c(reduceStrategy, j9, i9, z9);
    }

    /* JADX INFO: renamed from: e */
    public static final long m8700e(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9) {
        Intrinsics.m19859f(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j9);
        calendar.add(2, i9);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m8701f(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 1;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8700e(reduceStrategy, j9, i9, z9);
    }

    /* JADX INFO: renamed from: g */
    public static final long m8702g(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9) {
        Intrinsics.m19859f(reduceStrategy, "<this>");
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j9);
        calendar.add(10, i9 * 6);
        return calendar.getTimeInMillis() - ((long) (!z9 ? 1 : 0));
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ long m8703h(ReduceStrategy reduceStrategy, long j9, int i9, boolean z9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 1;
        }
        if ((i10 & 4) != 0) {
            z9 = false;
        }
        return m8702g(reduceStrategy, j9, i9, z9);
    }
}
