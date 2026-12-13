package p376m6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p197V7.CharJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.G, reason: use source file name */
/* JADX INFO: compiled from: UnsignedUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"", "v1", "v2", "a", "(II)I", "", "b", "(JJ)I", "v", "", "c", "(J)Ljava/lang/String;", "base", DateTokenConverter.CONVERTER_KEY, "(JI)Ljava/lang/String;", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class UnsignedUtils {
    /* JADX INFO: renamed from: a */
    public static final int m21591a(int i9, int i10) {
        return Intrinsics.m19861h(i9 ^ Integer.MIN_VALUE, i10 ^ Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: b */
    public static final int m21592b(long j9, long j10) {
        return Intrinsics.m19862i(j9 ^ Long.MIN_VALUE, j10 ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: c */
    public static final String m21593c(long j9) {
        return m21594d(j9, 10);
    }

    /* JADX INFO: renamed from: d */
    public static final String m21594d(long j9, int i9) {
        if (j9 >= 0) {
            String string = Long.toString(j9, CharJVM.m6993a(i9));
            Intrinsics.m19858e(string, "toString(...)");
            return string;
        }
        long j10 = i9;
        long j11 = ((j9 >>> 1) / j10) << 1;
        long j12 = j9 - (j11 * j10);
        if (j12 >= j10) {
            j12 -= j10;
            j11++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j11, CharJVM.m6993a(i9));
        Intrinsics.m19858e(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j12, CharJVM.m6993a(i9));
        Intrinsics.m19858e(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }
}
