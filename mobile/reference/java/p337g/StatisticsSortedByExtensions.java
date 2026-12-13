package p337g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p298ui.viewmodel.statistics.support.GroupedStatisticsSortedBy;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.n, reason: use source file name */
/* JADX INFO: compiled from: StatisticsSortedByExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "a", "(Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;Landroid/content/Context;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StatisticsSortedByExtensions {

    /* JADX INFO: renamed from: g.n$a */
    /* JADX INFO: compiled from: StatisticsSortedByExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32016a;

        static {
            int[] iArr = new int[GroupedStatisticsSortedBy.values().length];
            try {
                iArr[GroupedStatisticsSortedBy.MostBlocked.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GroupedStatisticsSortedBy.MostTracked.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GroupedStatisticsSortedBy.MostRequested.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32016a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28751a(GroupedStatisticsSortedBy groupedStatisticsSortedBy, Context context) {
        Intrinsics3.m34267g(groupedStatisticsSortedBy, "<this>");
        Intrinsics3.m34267g(context, "context");
        int i10 = a.f32016a[groupedStatisticsSortedBy.ordinal()];
        if (i10 == 1) {
            String string = context.getString(C7996l.f29860fB);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = context.getString(C7996l.f29903gB);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = context.getString(C7996l.f29817eB);
        Intrinsics3.m34266f(string3, "getString(...)");
        return string3;
    }
}
