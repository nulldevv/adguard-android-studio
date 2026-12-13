package p323e7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.B, reason: use source file name */
/* JADX INFO: compiled from: UShort.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\n\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u0012\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, m34209d2 = {"Le7/B;", "", "", "data", DateTokenConverter.CONVERTER_KEY, "(S)S", "", IntegerTokenConverter.CONVERTER_KEY, "(S)Ljava/lang/String;", "", "f", "(S)I", "", "other", "", "e", "(SLjava/lang/Object;)Z", "S", "getData$annotations", "()V", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UShort implements Comparable<UShort> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final short data;

    public /* synthetic */ UShort(short s10) {
        this.data = s10;
    }

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ UShort m27629c(short s10) {
        return new UShort(s10);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m27631e(short s10, Object obj) {
        return (obj instanceof UShort) && s10 == ((UShort) obj).getData();
    }

    /* JADX INFO: renamed from: f */
    public static int m27632f(short s10) {
        return Short.hashCode(s10);
    }

    /* JADX INFO: renamed from: i */
    public static String m27633i(short s10) {
        return String.valueOf(s10 & 65535);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(UShort uShort) {
        return Intrinsics3.m34269i(getData() & 65535, uShort.getData() & 65535);
    }

    public boolean equals(Object obj) {
        return m27631e(this.data, obj);
    }

    public int hashCode() {
        return m27632f(this.data);
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final /* synthetic */ short getData() {
        return this.data;
    }

    public String toString() {
        return m27633i(this.data);
    }

    /* JADX INFO: renamed from: d */
    public static short m27630d(short s10) {
        return s10;
    }
}
