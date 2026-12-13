package p094J3;

import kotlin.Logger2;
import kotlin.LoggerFactory;
import p149O8.Duration2;
import p149O8.Duration3;
import p149O8.DurationUnitJvm;
import p530x5.C10608i;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J3.w, reason: use source file name */
/* JADX INFO: compiled from: EventsRetentionCohortCalculator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"LJ3/w;", "", "<init>", "()V", "", "userStartInteractionTimeMs", "LJ3/l;", "a", "(Ljava/lang/Long;)LJ3/l;", "LC3/n;", "b", "LC3/n;", "log", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventsRetentionCohortCalculator {

    /* JADX INFO: renamed from: a */
    public static final EventsRetentionCohortCalculator f5799a = new EventsRetentionCohortCalculator();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Logger2 log = LoggerFactory.f756a.m1215b(Reflection.m34216b(EventsRetentionCohortCalculator.class));

    /* JADX INFO: renamed from: a */
    public final EventRetentionCohort m6824a(Long userStartInteractionTimeMs) {
        if (userStartInteractionTimeMs != null) {
            if (userStartInteractionTimeMs.longValue() <= 0) {
                userStartInteractionTimeMs = null;
            }
            if (userStartInteractionTimeMs != null) {
                long jLongValue = userStartInteractionTimeMs.longValue();
                long jM39889a = C10608i.m39889a();
                long j10 = jM39889a - jLongValue;
                if (j10 >= 0) {
                    Duration2.Companion companion = Duration2.INSTANCE;
                    float fM9337i = Duration2.m9337i(Duration3.m9373q(j10, DurationUnitJvm.MILLISECONDS)) / 24.0f;
                    if (fM9337i <= 1.0f) {
                        return EventRetentionCohort.Day_1;
                    }
                    if (fM9337i <= 7.0f) {
                        return EventRetentionCohort.Week_1;
                    }
                    return fM9337i <= 30.0f ? EventRetentionCohort.Month_1 : EventRetentionCohort.Longtime;
                }
                log.warn("Negative elapsed time detected: current=" + jM39889a + ", start=" + jLongValue + ". Returning Day_1.");
                return EventRetentionCohort.Day_1;
            }
        }
        log.debug("Can't calculate retention cohort, user hasn't started interaction yet");
        return null;
    }
}
