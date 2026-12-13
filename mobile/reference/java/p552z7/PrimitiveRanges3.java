package p552z7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: z7.k, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001cB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001d"}, m34209d2 = {"Lz7/k;", "Lz7/i;", "Lz7/e;", "", "", "start", "endInclusive", "<init>", "(JJ)V", "value", "", "h", "(J)Z", "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "k", "()Ljava/lang/Long;", "j", "l", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrimitiveRanges3 extends Progressions3 implements Range3<Long> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    public static final PrimitiveRanges3 f42518m = new PrimitiveRanges3(1, 0);

    /* JADX INFO: renamed from: z7.k$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrimitiveRanges.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz7/k$a;", "", "<init>", "()V", "Lz7/k;", "EMPTY", "Lz7/k;", "a", "()Lz7/k;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PrimitiveRanges3 m40800a() {
            return PrimitiveRanges3.f42518m;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PrimitiveRanges3(long j10, long j11) {
        super(j10, j11, 1L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p552z7.Range3
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m40797h(((Number) comparable).longValue());
    }

    @Override // p552z7.Progressions3
    public boolean equals(Object other) {
        if (other instanceof PrimitiveRanges3) {
            if (!isEmpty() || !((PrimitiveRanges3) other).isEmpty()) {
                PrimitiveRanges3 primitiveRanges3 = (PrimitiveRanges3) other;
                if (getFirst() != primitiveRanges3.getFirst() || getLast() != primitiveRanges3.getLast()) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public boolean m40797h(long value) {
        return getFirst() <= value && value <= getLast();
    }

    @Override // p552z7.Progressions3
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (getFirst() ^ (getFirst() >>> 32))) + (getLast() ^ (getLast() >>> 32)));
    }

    @Override // p552z7.Progressions3, p552z7.Range3
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // p552z7.Range3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Long getEndInclusive() {
        return Long.valueOf(getLast());
    }

    @Override // p552z7.Range3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long getStart() {
        return Long.valueOf(getFirst());
    }

    @Override // p552z7.Progressions3
    public String toString() {
        return getFirst() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + getLast();
    }
}
