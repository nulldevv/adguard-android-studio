package p552z7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: z7.h, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001a2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001bB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, m34209d2 = {"Lz7/h;", "Lz7/f;", "Lz7/e;", "", "", "start", "endInclusive", "<init>", "(II)V", "value", "", "h", "(I)Z", "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "k", "()Ljava/lang/Integer;", "j", "l", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrimitiveRanges2 extends Progressions2 implements Range3<Integer> {

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: m */
    public static final PrimitiveRanges2 f42508m = new PrimitiveRanges2(1, 0);

    /* JADX INFO: renamed from: z7.h$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PrimitiveRanges.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lz7/h$a;", "", "<init>", "()V", "Lz7/h;", "EMPTY", "Lz7/h;", "a", "()Lz7/h;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final PrimitiveRanges2 m40790a() {
            return PrimitiveRanges2.f42508m;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public PrimitiveRanges2(int i10, int i11) {
        super(i10, i11, 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p552z7.Range3
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m40787h(((Number) comparable).intValue());
    }

    @Override // p552z7.Progressions2
    public boolean equals(Object other) {
        if (other instanceof PrimitiveRanges2) {
            if (!isEmpty() || !((PrimitiveRanges2) other).isEmpty()) {
                PrimitiveRanges2 primitiveRanges2 = (PrimitiveRanges2) other;
                if (getFirst() != primitiveRanges2.getFirst() || getLast() != primitiveRanges2.getLast()) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    public boolean m40787h(int value) {
        return getFirst() <= value && value <= getLast();
    }

    @Override // p552z7.Progressions2
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // p552z7.Progressions2, p552z7.Range3
    public boolean isEmpty() {
        return getFirst() > getLast();
    }

    @Override // p552z7.Range3
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Integer getEndInclusive() {
        return Integer.valueOf(getLast());
    }

    @Override // p552z7.Range3
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer getStart() {
        return Integer.valueOf(getFirst());
    }

    @Override // p552z7.Progressions2
    public String toString() {
        return getFirst() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + getLast();
    }
}
