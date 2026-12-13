package p323e7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p139N8.CharJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.G, reason: use source file name */
/* JADX INFO: compiled from: UnsignedUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"", "v1", "v2", "a", "(II)I", "", "b", "(JJ)I", "v", "", "c", "(J)Ljava/lang/String;", "base", DateTokenConverter.CONVERTER_KEY, "(JI)Ljava/lang/String;", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class UnsignedUtils {
    /* JADX INFO: renamed from: a */
    public static final int m27647a(int i10, int i11) {
        return Intrinsics3.m34269i(i10 ^ Integer.MIN_VALUE, i11 ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public static final int m27648b(long j10, long j11) {
        return Intrinsics3.m34270j(j10 ^ Long.MIN_VALUE, j11 ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static final String m27649c(long j10) {
        return m27650d(j10, 10);
    }

    /* JADX INFO: renamed from: d */
    public static final String m27650d(long j10, int i10) {
        if (j10 >= 0) {
            String string = Long.toString(j10, CharJVM.m8842a(i10));
            Intrinsics3.m34266f(string, "toString(...)");
            return string;
        }
        long j11 = i10;
        long j12 = ((j10 >>> 1) / j11) << 1;
        long j13 = j10 - (j12 * j11);
        if (j13 >= j11) {
            j13 -= j11;
            j12++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j12, CharJVM.m8842a(i10));
        Intrinsics3.m34266f(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j13, CharJVM.m8842a(i10));
        Intrinsics3.m34266f(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
