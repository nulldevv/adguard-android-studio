package p318g8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p267c8.C3487I;
import p267c8.Symbol;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: g8.e, reason: use source file name */
/* JADX INFO: compiled from: Semaphore.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001a!\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\f\"\u0014\u0010\u0011\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\f\"\u0014\u0010\u0013\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\f\"\u0014\u0010\u0015\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\b¨\u0006\u0016"}, m19802d2 = {"", "id", "Lg8/f;", "prev", "h", "(JLg8/f;)Lg8/f;", "", "a", "I", "MAX_SPIN_CYCLES", "Lc8/F;", "b", "Lc8/F;", "PERMIT", "c", "TAKEN", DateTokenConverter.CONVERTER_KEY, "BROKEN", "e", "CANCELLED", "f", "SEGMENT_SIZE", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Semaphore2 {

    /* JADX INFO: renamed from: a */
    public static final int f13618a = C3487I.m10332e("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b */
    public static final Symbol f13619b = new Symbol("PERMIT");

    /* JADX INFO: renamed from: c */
    public static final Symbol f13620c = new Symbol("TAKEN");

    /* JADX INFO: renamed from: d */
    public static final Symbol f13621d = new Symbol("BROKEN");

    /* JADX INFO: renamed from: e */
    public static final Symbol f13622e = new Symbol("CANCELLED");

    /* JADX INFO: renamed from: f */
    public static final int f13623f = C3487I.m10332e("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: renamed from: h */
    public static final Semaphore3 m15246h(long j9, Semaphore3 semaphore3) {
        return new Semaphore3(j9, semaphore3, 0);
    }
}
