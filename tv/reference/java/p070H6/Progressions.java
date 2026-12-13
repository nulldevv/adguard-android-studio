package p070H6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p025C6.KMarkers;
import p386n6.PrimitiveIterators4;
import p466v6.progressionUtil;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: H6.a, reason: use source file name */
/* JADX INFO: compiled from: Progressions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m19802d2 = {"LH6/a;", "", "", "start", "endInclusive", "", "step", "<init>", "(CCI)V", "Ln6/p;", DateTokenConverter.CONVERTER_KEY, "()Ln6/p;", "e", "C", "b", "()C", "first", IntegerTokenConverter.CONVERTER_KEY, "c", "last", "j", "I", "getStep", "()I", "k", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public class Progressions implements Iterable<Character>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final char first;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final char last;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int step;

    public Progressions(char c9, char c10, int i9) {
        if (i9 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i9 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.first = c9;
        this.last = (char) progressionUtil.m25464c(c9, c10, i9);
        this.step = i9;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final char getFirst() {
        return this.first;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final char getLast() {
        return this.last;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public PrimitiveIterators4 iterator() {
        return new ProgressionIterators(this.first, this.last, this.step);
    }
}
