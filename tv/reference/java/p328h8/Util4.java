package p328h8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.a, reason: use source file name */
/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0007*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\" \u0010\u001f\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c\"\u001a\u0010#\u001a\u00020\u00078\u0000X\u0080D¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m19802d2 = {"", "size", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Lm6/E;", "b", "(JJJ)V", "", "e", "(I)I", "f", "(J)J", "", "a", "aOffset", "bOffset", "", "([BI[BII)Z", "Lh8/b$a;", "unsafeCursor", DateTokenConverter.CONVERTER_KEY, "(Lh8/b$a;)Lh8/b$a;", "Lh8/e;", "position", "c", "(Lh8/e;I)I", "Lh8/b$a;", "getDEFAULT__new_UnsafeCursor", "()Lh8/b$a;", "getDEFAULT__new_UnsafeCursor$annotations", "()V", "DEFAULT__new_UnsafeCursor", "I", "getDEFAULT__ByteString_size", "()I", "DEFAULT__ByteString_size", "okio"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class Util4 {

    /* JADX INFO: renamed from: a */
    public static final Buffer.a f13757a = new Buffer.a();

    /* JADX INFO: renamed from: b */
    public static final int f13758b = -1234567890;

    /* JADX INFO: renamed from: a */
    public static final boolean m15380a(byte[] a9, int i9, byte[] b9, int i10, int i11) {
        Intrinsics.m19859f(a9, "a");
        Intrinsics.m19859f(b9, "b");
        for (int i12 = 0; i12 < i11; i12++) {
            if (a9[i12 + i9] != b9[i12 + i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m15381b(long j9, long j10, long j11) {
        if ((j10 | j11) < 0 || j10 > j9 || j9 - j10 < j11) {
            throw new ArrayIndexOutOfBoundsException("size=" + j9 + " offset=" + j10 + " byteCount=" + j11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m15382c(ByteString2 byteString2, int i9) {
        Intrinsics.m19859f(byteString2, "<this>");
        return i9 == f13758b ? byteString2.m15459u() : i9;
    }

    /* JADX INFO: renamed from: d */
    public static final Buffer.a m15383d(Buffer.a unsafeCursor) {
        Intrinsics.m19859f(unsafeCursor, "unsafeCursor");
        return unsafeCursor == f13757a ? new Buffer.a() : unsafeCursor;
    }

    /* JADX INFO: renamed from: e */
    public static final int m15384e(int i9) {
        return ((i9 & 255) << 24) | (((-16777216) & i9) >>> 24) | ((16711680 & i9) >>> 8) | ((65280 & i9) << 8);
    }

    /* JADX INFO: renamed from: f */
    public static final long m15385f(long j9) {
        return ((j9 & 255) << 56) | (((-72057594037927936L) & j9) >>> 56) | ((71776119061217280L & j9) >>> 40) | ((280375465082880L & j9) >>> 24) | ((1095216660480L & j9) >>> 8) | ((4278190080L & j9) << 8) | ((16711680 & j9) << 24) | ((65280 & j9) << 40);
    }
}
