package p288c1;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: c1.i, reason: use source file name and from toString */
/* JADX INFO: compiled from: LongPoints3.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m34209d2 = {"Lc1/i;", "", "", "x", "y1", "y2", "y3", "<init>", "(JJJJ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class LongPoints3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    public final long x;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    public final long y1;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    public final long y2;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    public final long y3;

    public LongPoints3(long j10, long j11, long j12, long j13) {
        this.x = j10;
        this.y1 = j11;
        this.y2 = j12;
        this.y3 = j13;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getX() {
        return this.x;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getY1() {
        return this.y1;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getY2() {
        return this.y2;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getY3() {
        return this.y3;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LongPoints3)) {
            return false;
        }
        LongPoints3 longPoints3 = (LongPoints3) other;
        return this.x == longPoints3.x && this.y1 == longPoints3.y1 && this.y2 == longPoints3.y2 && this.y3 == longPoints3.y3;
    }

    public int hashCode() {
        return (((((Long.hashCode(this.x) * 31) + Long.hashCode(this.y1)) * 31) + Long.hashCode(this.y2)) * 31) + Long.hashCode(this.y3);
    }

    public String toString() {
        return "LongPoints3(x=" + this.x + ", y1=" + this.y1 + ", y2=" + this.y2 + ", y3=" + this.y3 + ")";
    }
}
