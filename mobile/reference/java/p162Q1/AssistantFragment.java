package p162Q1;

import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import kotlinx.datetime.internal.dateCalculations;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7996l;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Q1.i, reason: use source file name */
/* JADX INFO: compiled from: AssistantFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LQ1/i;", "LZ4/m;", "<init>", "()V", "", "time", "", "x", "(J)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public class AssistantFragment extends NavigationTelemetryTrackingFragment {
    /* JADX INFO: renamed from: x */
    public final String m10136x(long time) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - time) / 1000;
        if (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 60) {
            return (60 > jCurrentTimeMillis || jCurrentTimeMillis >= 3600) ? FragmentExtensions.m23996e(this, C7996l.f29681b3, new Object[]{Long.valueOf(jCurrentTimeMillis / ((long) dateCalculations.SECONDS_PER_HOUR))}, null, 4, null) : FragmentExtensions.m23996e(this, C7996l.f29723c3, new Object[]{Long.valueOf(jCurrentTimeMillis / ((long) 60))}, null, 4, null);
        }
        return FragmentExtensions.m23996e(this, C7996l.f29766d3, new Object[]{Long.valueOf(jCurrentTimeMillis)}, null, 4, null);
    }
}
