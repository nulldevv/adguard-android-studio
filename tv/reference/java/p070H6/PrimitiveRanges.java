package p070H6;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H6.c, reason: use source file name */
/* JADX INFO: compiled from: PrimitiveRanges.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00182\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u00020\u00030\u0004:\u0001\u0019B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u001a"}, m19802d2 = {"LH6/c;", "LH6/a;", "LH6/e;", "", "", "start", "endInclusive", "<init>", "(CC)V", "", "isEmpty", "()Z", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "g", "()Ljava/lang/Character;", "e", "l", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrimitiveRanges extends Progressions implements Range2<Character> {

    /* JADX INFO: renamed from: m */
    public static final PrimitiveRanges f1923m = new PrimitiveRanges(1, 0);

    public PrimitiveRanges(char c9, char c10) {
        super(c9, c10, 1);
    }

    @Override // p070H6.Range2
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Character getEndInclusive() {
        return Character.valueOf(getLast());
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

    @Override // p070H6.Range2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public Character getStart() {
        return Character.valueOf(getFirst());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (getFirst() * 31) + getLast();
    }

    @Override // p070H6.Range2
    public boolean isEmpty() {
        return Intrinsics.m19861h(getFirst(), getLast()) > 0;
    }

    public String toString() {
        return getFirst() + CallerDataConverter.DEFAULT_RANGE_DELIMITER + getLast();
    }
}
