package p070H6;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p025C6.KMarkers;
import p386n6.PrimitiveIterators2;
import p466v6.progressionUtil;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: H6.i, reason: use source file name */
/* JADX INFO: compiled from: Progressions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0016\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u001e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u001a¨\u0006#"}, m19802d2 = {"LH6/i;", "", "", "start", "endInclusive", "step", "<init>", "(JJJ)V", "Ln6/J;", "e", "()Ln6/J;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "b", "()J", "first", IntegerTokenConverter.CONVERTER_KEY, "c", "last", "j", DateTokenConverter.CONVERTER_KEY, "k", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Progressions3 implements Iterable<Long>, KMarkers {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long first;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final long last;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final long step;

    /* JADX INFO: renamed from: H6.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Progressions.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"LH6/i$a;", "", "<init>", "()V", "", "rangeStart", "rangeEnd", "step", "LH6/i;", "a", "(JJJ)LH6/i;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Progressions3 m2257a(long rangeStart, long rangeEnd, long step) {
            return new Progressions3(rangeStart, rangeEnd, step);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public Progressions3(long j9, long j10, long j11) {
        if (j11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j11 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.first = j9;
        this.last = progressionUtil.m25465d(j9, j10, j11);
        this.step = j11;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getLast() {
        return this.last;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getStep() {
        return this.step;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public PrimitiveIterators2 iterator() {
        return new ProgressionIterators3(this.first, this.last, this.step);
    }

    public boolean equals(Object other) {
        if (other instanceof Progressions3) {
            if (!isEmpty() || !((Progressions3) other).isEmpty()) {
                Progressions3 progressions3 = (Progressions3) other;
                if (this.first != progressions3.first || this.last != progressions3.last || this.step != progressions3.step) {
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j9 = 31;
        long j10 = this.first;
        long j11 = this.last;
        long j12 = j9 * (((j10 ^ (j10 >>> 32)) * j9) + (j11 ^ (j11 >>> 32)));
        long j13 = this.step;
        return (int) (j12 + (j13 ^ (j13 >>> 32)));
    }

    public boolean isEmpty() {
        long j9 = this.step;
        long j10 = this.first;
        long j11 = this.last;
        if (j9 > 0) {
            if (j10 <= j11) {
                return false;
            }
        } else if (j10 >= j11) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb;
        long j9;
        if (this.step > 0) {
            sb = new StringBuilder();
            sb.append(this.first);
            sb.append(CallerDataConverter.DEFAULT_RANGE_DELIMITER);
            sb.append(this.last);
            sb.append(" step ");
            j9 = this.step;
        } else {
            sb = new StringBuilder();
            sb.append(this.first);
            sb.append(" downTo ");
            sb.append(this.last);
            sb.append(" step ");
            j9 = -this.step;
        }
        sb.append(j9);
        return sb.toString();
    }
}
