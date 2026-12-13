package p552z7;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z7.c, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u001b2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u001cB\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0019¨\u0006\u001d"}, m34209d2 = {"Lz7/c;", "Lz7/a;", "Lz7/e;", "", "", "start", "endInclusive", "<init>", "(CC)V", "value", "", "e", "(C)Z", "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "h", "()Ljava/lang/Character;", "g", "l", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrimitiveRanges extends Progressions implements Range3<Character> {

    /* JADX INFO: renamed from: m */
    public static final PrimitiveRanges f42498m = new PrimitiveRanges(1, 0);

    public PrimitiveRanges(char c10, char c11) {
        super(c10, c11, 1);
    }

    @Override // p552z7.Range3
    public /* bridge */ /* synthetic */ boolean contains(Comparable comparable) {
        return m40775e(((Character) comparable).charValue());
    }

    /* JADX INFO: renamed from: e */
    public boolean m40775e(char value) {
        return Intrinsics3.m34269i(getFirst(), value) <= 0 && Intrinsics3.m34269i(value, getLast()) <= 0;
    }

    public boolean equals(Object other) {
        if (other instanceof PrimitiveRanges) {
            if (!isEmpty() || !((PrimitiveRanges) other).isEmpty()) {
                PrimitiveRanges primitiveRanges = (PrimitiveRanges) other;
                if (getFirst() != primitiveRanges.getFirst() || getLast() != primitiveRanges.getLast()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p552z7.Range3
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Character getEndInclusive() {
        return Character.valueOf(getLast());
    }

    @Override // p552z7.Range3
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Character getStart() {
        return Character.valueOf(getFirst());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // p552z7.Range3
    public boolean isEmpty() {
        return Intrinsics3.m34269i(getFirst(), getLast()) > 0;
    }

    public String toString() {
        return getFirst() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + getLast();
    }
}
