package p259Z8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.a, reason: use source file name */
/* JADX INFO: compiled from: Util.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a'\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0000*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\r\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u0011\u001a\u0017\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001b\u0010\u0018\u001a\u00020\u0007*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\" \u0010\u001f\u001a\u00020\u00128\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001c\"\u001a\u0010#\u001a\u00020\u00078\u0000X\u0080D¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m34209d2 = {"", "size", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "Le7/E;", "b", "(JJJ)V", "", "e", "(I)I", "f", "(J)J", "", "a", "aOffset", "bOffset", "", "([BI[BII)Z", "LZ8/b$a;", "unsafeCursor", DateTokenConverter.CONVERTER_KEY, "(LZ8/b$a;)LZ8/b$a;", "LZ8/e;", "position", "c", "(LZ8/e;I)I", "LZ8/b$a;", "getDEFAULT__new_UnsafeCursor", "()LZ8/b$a;", "getDEFAULT__new_UnsafeCursor$annotations", "()V", "DEFAULT__new_UnsafeCursor", "I", "getDEFAULT__ByteString_size", "()I", "DEFAULT__ByteString_size", "okio"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class Util2 {

    /* JADX INFO: renamed from: a */
    public static final Buffer.a f12744a = new Buffer.a();

    /* JADX INFO: renamed from: b */
    public static final int f12745b = -1234567890;

    /* JADX INFO: renamed from: a */
    public static final boolean m14100a(byte[] a10, int i10, byte[] b10, int i11, int i12) {
        Intrinsics3.m34267g(a10, "a");
        Intrinsics3.m34267g(b10, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b10[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public static final void m14101b(long j10, long j11, long j12) {
        if ((j11 | j12) < 0 || j11 > j10 || j10 - j11 < j12) {
            throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m14102c(ByteString byteString, int i10) {
        Intrinsics3.m34267g(byteString, "<this>");
        return i10 == f12745b ? byteString.m14179u() : i10;
    }

    /* JADX INFO: renamed from: d */
    public static final Buffer.a m14103d(Buffer.a unsafeCursor) {
        Intrinsics3.m34267g(unsafeCursor, "unsafeCursor");
        return unsafeCursor == f12744a ? new Buffer.a() : unsafeCursor;
    }

    /* JADX INFO: renamed from: e */
    public static final int m14104e(int i10) {
        return ((i10 & 255) << 24) | (((-16777216) & i10) >>> 24) | ((16711680 & i10) >>> 8) | ((65280 & i10) << 8);
    }

    /* JADX INFO: renamed from: f */
    public static final long m14105f(long j10) {
        return ((j10 & 255) << 56) | (((-72057594037927936L) & j10) >>> 56) | ((71776119061217280L & j10) >>> 40) | ((280375465082880L & j10) >>> 24) | ((1095216660480L & j10) >>> 8) | ((4278190080L & j10) << 8) | ((16711680 & j10) << 24) | ((65280 & j10) << 40);
    }
}
