package p073H2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: H2.c, reason: use source file name */
/* JADX INFO: compiled from: Pixels.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, m34209d2 = {"LH2/c;", "", "", "value", "b", "(I)I", "", "e", "(I)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "other", "", "c", "(ILjava/lang/Object;)Z", "a", "I", "getValue", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Pixels {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final int value;

    public /* synthetic */ Pixels(int i10) {
        this.value = i10;
    }

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ Pixels m4269a(int i10) {
        return new Pixels(i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4271c(int i10, Object obj) {
        return (obj instanceof Pixels) && i10 == ((Pixels) obj).getValue();
    }

    /* JADX INFO: renamed from: d */
    public static int m4272d(int i10) {
        return Integer.hashCode(i10);
    }

    /* JADX INFO: renamed from: e */
    public static String m4273e(int i10) {
        return "Pixels(value=" + i10 + ")";
    }

    public boolean equals(Object obj) {
        return m4271c(this.value, obj);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final /* synthetic */ int getValue() {
        return this.value;
    }

    public int hashCode() {
        return m4272d(this.value);
    }

    public String toString() {
        return m4273e(this.value);
    }

    /* JADX INFO: renamed from: b */
    public static int m4270b(int i10) {
        return i10;
    }
}
