package p249Y8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p209U8.C2201I;
import p209U8.Symbol;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Y8.e, reason: use source file name */
/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a!\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f\"\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\f\"\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f\"\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\b¨\u0006\u0016"}, m34209d2 = {"", "id", "LY8/f;", "prev", "h", "(JLY8/f;)LY8/f;", "", "a", "I", "MAX_SPIN_CYCLES", "LU8/F;", "b", "LU8/F;", "PERMIT", "c", "TAKEN", DateTokenConverter.CONVERTER_KEY, "BROKEN", "e", "CANCELLED", "f", "SEGMENT_SIZE", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Semaphore2 {

    /* JADX INFO: renamed from: a */
    public static final int f12528a = C2201I.m11910e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    public static final Symbol f12529b = new Symbol("PERMIT");

    /* JADX INFO: renamed from: c */
    public static final Symbol f12530c = new Symbol("TAKEN");

    /* JADX INFO: renamed from: d */
    public static final Symbol f12531d = new Symbol("BROKEN");

    /* JADX INFO: renamed from: e */
    public static final Symbol f12532e = new Symbol("CANCELLED");

    /* JADX INFO: renamed from: f */
    public static final int f12533f = C2201I.m11910e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: h */
    public static final Semaphore3 m13942h(long j10, Semaphore3 semaphore3) {
        return new Semaphore3(j10, semaphore3, 0);
    }
}
