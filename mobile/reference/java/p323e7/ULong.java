package p323e7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: e7.y, reason: use source file name */
/* JADX INFO: compiled from: ULong.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m34209d2 = {"Le7/y;", "", "", "data", DateTokenConverter.CONVERTER_KEY, "(J)J", "", IntegerTokenConverter.CONVERTER_KEY, "(J)Ljava/lang/String;", "", "f", "(J)I", "", "other", "", "e", "(JLjava/lang/Object;)Z", "J", "getData$annotations", "()V", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ULong implements Comparable<ULong> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long data;

    public /* synthetic */ ULong(long j10) {
        this.data = j10;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ ULong m27717c(long j10) {
        return new ULong(j10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27719e(long j10, Object obj) {
        return (obj instanceof ULong) && j10 == ((ULong) obj).getData();
    }

    /* JADX INFO: renamed from: f */
    public static int m27720f(long j10) {
        return Long.hashCode(j10);
    }

    /* JADX INFO: renamed from: i */
    public static String m27721i(long j10) {
        return UnsignedUtils.m27649c(j10);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ULong uLong) {
        return UnsignedUtils.m27648b(getData(), uLong.getData());
    }

    public boolean equals(Object obj) {
        return m27719e(this.data, obj);
    }

    public int hashCode() {
        return m27720f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ long getData() {
        return this.data;
    }

    public String toString() {
        return m27721i(this.data);
    }

    /* JADX INFO: renamed from: d */
    public static long m27718d(long j10) {
        return j10;
    }
}
