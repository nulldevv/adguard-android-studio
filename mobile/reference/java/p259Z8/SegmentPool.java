package p259Z8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.atomic.AtomicReference;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.p, reason: use source file name */
/* JADX INFO: compiled from: SegmentPool.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000bH\u0002¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0006X\u0086D¢\u0006\f\n\u0004\b\t\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u000fR\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u000b0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LZ8/p;", "", "<init>", "()V", "LZ8/o;", "c", "()LZ8/o;", "segment", "Le7/E;", "b", "(LZ8/o;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "a", "()Ljava/util/concurrent/atomic/AtomicReference;", "", "I", "getMAX_SIZE", "()I", "MAX_SIZE", "LZ8/o;", "LOCK", DateTokenConverter.CONVERTER_KEY, "HASH_BUCKET_COUNT", "", "e", "[Ljava/util/concurrent/atomic/AtomicReference;", "hashBuckets", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SegmentPool {

    /* JADX INFO: renamed from: a */
    public static final SegmentPool f12790a = new SegmentPool();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final int MAX_SIZE = 65536;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Segment2 LOCK = new Segment2(new byte[0], 0, 0, false, false);

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final int HASH_BUCKET_COUNT;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final AtomicReference<Segment2>[] hashBuckets;

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        HASH_BUCKET_COUNT = iHighestOneBit;
        AtomicReference<Segment2>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i10 = 0; i10 < iHighestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        hashBuckets = atomicReferenceArr;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final void m14214b(Segment2 segment) {
        AtomicReference<Segment2> atomicReferenceM14216a;
        Segment2 segment2;
        Segment2 andSet;
        Intrinsics3.m34267g(segment, "segment");
        if (segment.next != null || segment.prev != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (segment.shared || (andSet = (atomicReferenceM14216a = f12790a.m14216a()).getAndSet((segment2 = LOCK))) == segment2) {
            return;
        }
        int i10 = andSet != null ? andSet.limit : 0;
        if (i10 >= MAX_SIZE) {
            atomicReferenceM14216a.set(andSet);
            return;
        }
        segment.next = andSet;
        segment.pos = 0;
        segment.limit = i10 + 8192;
        atomicReferenceM14216a.set(segment);
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: c */
    public static final Segment2 m14215c() {
        AtomicReference<Segment2> atomicReferenceM14216a = f12790a.m14216a();
        Segment2 segment2 = LOCK;
        Segment2 andSet = atomicReferenceM14216a.getAndSet(segment2);
        if (andSet == segment2) {
            return new Segment2();
        }
        if (andSet == null) {
            atomicReferenceM14216a.set(null);
            return new Segment2();
        }
        atomicReferenceM14216a.set(andSet.next);
        andSet.next = null;
        andSet.limit = 0;
        return andSet;
    }

    /* JADX INFO: renamed from: a */
    public final AtomicReference<Segment2> m14216a() {
        return hashBuckets[(int) (Thread.currentThread().getId() & (((long) HASH_BUCKET_COUNT) - 1))];
    }
}
