package p323e7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.u, reason: use source file name */
/* JADX INFO: compiled from: UByte.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m34209d2 = {"Le7/u;", "", "", "data", DateTokenConverter.CONVERTER_KEY, "(B)B", "", IntegerTokenConverter.CONVERTER_KEY, "(B)Ljava/lang/String;", "", "f", "(B)I", "", "other", "", "e", "(BLjava/lang/Object;)Z", "B", "getData$annotations", "()V", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UByte implements Comparable<UByte> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte data;

    public /* synthetic */ UByte(byte b10) {
        this.data = b10;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ UByte m27681c(byte b10) {
        return new UByte(b10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27683e(byte b10, Object obj) {
        return (obj instanceof UByte) && b10 == ((UByte) obj).getData();
    }

    /* JADX INFO: renamed from: f */
    public static int m27684f(byte b10) {
        return Byte.hashCode(b10);
    }

    /* JADX INFO: renamed from: i */
    public static String m27685i(byte b10) {
        return String.valueOf(b10 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UByte uByte) {
        return Intrinsics3.m34269i(getData() & 255, uByte.getData() & 255);
    }

    public boolean equals(Object obj) {
        return m27683e(this.data, obj);
    }

    public int hashCode() {
        return m27684f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ byte getData() {
        return this.data;
    }

    public String toString() {
        return m27685i(this.data);
    }

    /* JADX INFO: renamed from: d */
    public static byte m27682d(byte b10) {
        return b10;
    }
}
