package p376m6;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.u, reason: use source file name */
/* JADX INFO: compiled from: UByte.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m19802d2 = {"Lm6/u;", "", "", "data", "e", "(B)B", "", IntegerTokenConverter.CONVERTER_KEY, "(B)Ljava/lang/String;", "", "g", "(B)I", "", "other", "", "f", "(BLjava/lang/Object;)Z", "B", "getData$annotations", "()V", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UByte implements Comparable<UByte> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte data;

    public /* synthetic */ UByte(byte b9) {
        this.data = b9;
    }

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ UByte m21625d(byte b9) {
        return new UByte(b9);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m21627f(byte b9, Object obj) {
        return (obj instanceof UByte) && b9 == ((UByte) obj).getData();
    }

    /* JADX INFO: renamed from: g */
    public static int m21628g(byte b9) {
        return Byte.hashCode(b9);
    }

    /* JADX INFO: renamed from: i */
    public static String m21629i(byte b9) {
        return String.valueOf(b9 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics.m19861h(getData() & 255, uByte.getData() & 255);
    }

    public boolean equals(Object obj) {
        return m21627f(this.data, obj);
    }

    public int hashCode() {
        return m21628g(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ byte getData() {
        return this.data;
    }

    public String toString() {
        return m21629i(this.data);
    }

    /* JADX INFO: renamed from: e */
    public static byte m21626e(byte b9) {
        return b9;
    }
}
