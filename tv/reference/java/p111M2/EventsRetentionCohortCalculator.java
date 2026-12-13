package p111M2;

import p206W7.Duration2;
import p206W7.Duration3;
import p206W7.DurationUnitJvm;
import p444t4.C7179i;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: M2.v, reason: use source file name */
/* JADX INFO: compiled from: EventsRetentionCohortCalculator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"LM2/v;", "", "<init>", "()V", "", "userStartInteractionTimeMs", "LM2/k;", "a", "(Ljava/lang/Long;)LM2/k;", "LF2/n;", "b", "LF2/n;", "log", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventsRetentionCohortCalculator {

    /* JADX INFO: renamed from: a */
    public static final EventsRetentionCohortCalculator f3359a = new EventsRetentionCohortCalculator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f1319a.m1582b(Reflection.m19809b(EventsRetentionCohortCalculator.class));

    /* JADX INFO: renamed from: a */
    public final EventRetentionCohort m4072a(Long userStartInteractionTimeMs) {
        if (userStartInteractionTimeMs != null) {
            if (userStartInteractionTimeMs.longValue() <= 0) {
                userStartInteractionTimeMs = null;
            }
            if (userStartInteractionTimeMs != null) {
                long jLongValue = userStartInteractionTimeMs.longValue();
                long jM24713a = C7179i.m24713a();
                long j9 = jM24713a - jLongValue;
                if (j9 >= 0) {
                    Duration2.Companion companion = Duration2.INSTANCE;
                    float fM7403i = Duration2.m7403i(Duration3.m7439q(j9, DurationUnitJvm.MILLISECONDS)) / 24.0f;
                    if (fM7403i <= 1.0f) {
                        return EventRetentionCohort.Day_1;
                    }
                    if (fM7403i <= 7.0f) {
                        return EventRetentionCohort.Week_1;
                    }
                    return fM7403i <= 30.0f ? EventRetentionCohort.Month_1 : EventRetentionCohort.Longtime;
                }
                log.warn("Negative elapsed time detected: current=" + jM24713a + ", start=" + jLongValue + ". Returning Day_1.");
                return EventRetentionCohort.Day_1;
            }
        }
        log.debug("Can't calculate retention cohort, user hasn't started interaction yet");
        return null;
    }
}
