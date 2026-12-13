package p068H4;

import kotlinx.datetime.Instant;
import kotlinx.datetime.LocalDateTime;
import kotlinx.datetime.TimeZoneJvm2;
import kotlinx.datetime.TimeZoneKt;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: H4.j, reason: use source file name */
/* JADX INFO: compiled from: TruncateUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LH4/j;", "LH4/n;", "<init>", "()V", "", "timeInMs", "a", "(J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final /* data */ class TruncateUnit4 implements TruncateUnit5 {

    /* JADX INFO: renamed from: a */
    public static final TruncateUnit4 f1876a = new TruncateUnit4();

    @Override // p068H4.TruncateUnit5
    /* JADX INFO: renamed from: a */
    public long mo2199a(long timeInMs) {
        TimeZoneJvm2 timeZoneJvm2M2209a = TimeZone2.f1883a.m2209a();
        LocalDateTime localDateTime = TimeZoneKt.toLocalDateTime(Instant.INSTANCE.fromEpochMilliseconds(timeInMs), timeZoneJvm2M2209a);
        return TimeZoneKt.toInstant(new LocalDateTime(localDateTime.getYear(), localDateTime.getMonth(), localDateTime.getDayOfMonth(), (localDateTime.getHour() / 6) * 6, 0, 0, 0), timeZoneJvm2M2209a).toEpochMilliseconds();
    }

    public boolean equals(Object other) {
        return this == other || (other instanceof TruncateUnit4);
    }

    public int hashCode() {
        return 1938085616;
    }

    public String toString() {
        return "SixHoursUnit";
    }
}
