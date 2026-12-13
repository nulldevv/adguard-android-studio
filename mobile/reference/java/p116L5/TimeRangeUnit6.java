package p116L5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlinx.datetime.DateTimeUnit;
import kotlinx.datetime.Instant;
import kotlinx.datetime.Instant2;
import p552z7.PrimitiveRanges3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L5.l, reason: use source file name */
/* JADX INFO: compiled from: TimeRangeUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u0000  2\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R*\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR*\u0010\"\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b8\u0006@DX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR\u0011\u0010%\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b\u001f\u0010$¨\u0006&"}, m34209d2 = {"LL5/l;", "", "", "inclusiveTo", "LL5/n;", "truncateUnit", "<init>", "(ZLL5/n;)V", "", "value", "b", "(J)Z", "", "toString", "()Ljava/lang/String;", "timeInMs", "", "days", "a", "(JI)J", "Z", "LL5/n;", "f", "()LL5/n;", "<set-?>", "c", "J", "()J", "g", "(J)V", "from", DateTokenConverter.CONVERTER_KEY, "e", "h", "to", "Lz7/k;", "()Lz7/k;", "range", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class TimeRangeUnit6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean inclusiveTo;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final TruncateUnit5 truncateUnit;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public long from;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public long to;

    public TimeRangeUnit6(boolean z9, TruncateUnit5 truncateUnit) {
        Intrinsics3.m34267g(truncateUnit, "truncateUnit");
        this.inclusiveTo = z9;
        this.truncateUnit = truncateUnit;
    }

    /* JADX INFO: renamed from: a */
    public final long m7716a(long timeInMs, int days) {
        return Instant2.plus(Instant.INSTANCE.fromEpochMilliseconds(timeInMs), days, (DateTimeUnit) DateTimeUnit.INSTANCE.getDAY(), TimeZone2.f6684a.m7724a()).toEpochMilliseconds();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m7717b(long value) {
        return this.from <= value && (!this.inclusiveTo ? value >= this.to : value > this.to);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getFrom() {
        return this.from;
    }

    /* JADX INFO: renamed from: d */
    public final PrimitiveRanges3 m7719d() {
        return new PrimitiveRanges3(this.from, this.inclusiveTo ? this.to : this.to - 1);
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getTo() {
        return this.to;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final TruncateUnit5 getTruncateUnit() {
        return this.truncateUnit;
    }

    /* JADX INFO: renamed from: g */
    public final void m7722g(long j10) {
        this.from = j10;
    }

    /* JADX INFO: renamed from: h */
    public final void m7723h(long j10) {
        this.to = j10;
    }

    public String toString() {
        return "TimeRangeUnit[inclusiveTo=" + this.inclusiveTo + ", truncateUnit=" + this.truncateUnit + ", from=" + this.from + ", to=" + this.to + ", range=" + m7719d() + "]";
    }
}
