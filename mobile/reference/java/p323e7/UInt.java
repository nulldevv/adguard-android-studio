package p323e7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: e7.w, reason: use source file name */
/* JADX INFO: compiled from: UInt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\r\u0010\u000f\u0012\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, m34209d2 = {"Le7/w;", "", "", "data", DateTokenConverter.CONVERTER_KEY, "(I)I", "", IntegerTokenConverter.CONVERTER_KEY, "(I)Ljava/lang/String;", "f", "", "other", "", "e", "(ILjava/lang/Object;)Z", "I", "getData$annotations", "()V", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UInt implements Comparable<UInt> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int data;

    public /* synthetic */ UInt(int i10) {
        this.data = i10;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ UInt m27699c(int i10) {
        return new UInt(i10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27701e(int i10, Object obj) {
        return (obj instanceof UInt) && i10 == ((UInt) obj).getData();
    }

    /* JADX INFO: renamed from: f */
    public static int m27702f(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: i */
    public static String m27703i(int i10) {
        return String.valueOf(((long) i10) & 4294967295L);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UInt uInt) {
        return UnsignedUtils.m27647a(getData(), uInt.getData());
    }

    public boolean equals(Object obj) {
        return m27701e(this.data, obj);
    }

    public int hashCode() {
        return m27702f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ int getData() {
        return this.data;
    }

    public String toString() {
        return m27703i(this.data);
    }

    /* JADX INFO: renamed from: d */
    public static int m27700d(int i10) {
        return i10;
    }
}
