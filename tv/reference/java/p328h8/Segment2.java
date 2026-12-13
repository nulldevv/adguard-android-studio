package p328h8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p386n6._ArraysJvm;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.o, reason: use source file name */
/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0017B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u001d\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u001bR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u001cR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001dR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b \u0010\u001e¨\u0006#"}, m19802d2 = {"Lh8/o;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", DateTokenConverter.CONVERTER_KEY, "()Lh8/o;", "b", "segment", "c", "(Lh8/o;)Lh8/o;", "byteCount", "e", "(I)Lh8/o;", "Lm6/E;", "a", "sink", "f", "(Lh8/o;I)V", "[B", "I", "Z", "Lh8/o;", "next", "g", "prev", "h", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Segment2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final byte[] data;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public int pos;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public int limit;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean shared;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean owner;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public Segment2 next;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Segment2 prev;

    public Segment2() {
        this.data = new byte[8192];
        this.owner = true;
        this.shared = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m15488a() {
        int i9;
        Segment2 segment2 = this.prev;
        if (segment2 == this) {
            throw new IllegalStateException("cannot compact".toString());
        }
        Intrinsics.m19856c(segment2);
        if (segment2.owner) {
            int i10 = this.limit - this.pos;
            Segment2 segment3 = this.prev;
            Intrinsics.m19856c(segment3);
            int i11 = 8192 - segment3.limit;
            Segment2 segment4 = this.prev;
            Intrinsics.m19856c(segment4);
            if (segment4.shared) {
                i9 = 0;
            } else {
                Segment2 segment5 = this.prev;
                Intrinsics.m19856c(segment5);
                i9 = segment5.pos;
            }
            if (i10 > i11 + i9) {
                return;
            }
            Segment2 segment6 = this.prev;
            Intrinsics.m19856c(segment6);
            m15493f(segment6, i10);
            m15489b();
            SegmentPool.m15494b(this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Segment2 m15489b() {
        Segment2 segment2 = this.next;
        if (segment2 == this) {
            segment2 = null;
        }
        Segment2 segment3 = this.prev;
        Intrinsics.m19856c(segment3);
        segment3.next = this.next;
        Segment2 segment4 = this.next;
        Intrinsics.m19856c(segment4);
        segment4.prev = this.prev;
        this.next = null;
        this.prev = null;
        return segment2;
    }

    /* JADX INFO: renamed from: c */
    public final Segment2 m15490c(Segment2 segment) {
        Intrinsics.m19859f(segment, "segment");
        segment.prev = this;
        segment.next = this.next;
        Segment2 segment2 = this.next;
        Intrinsics.m19856c(segment2);
        segment2.prev = segment;
        this.next = segment;
        return segment;
    }

    /* JADX INFO: renamed from: d */
    public final Segment2 m15491d() {
        this.shared = true;
        return new Segment2(this.data, this.pos, this.limit, true, false);
    }

    /* JADX INFO: renamed from: e */
    public final Segment2 m15492e(int byteCount) {
        Segment2 segment2M15495c;
        if (byteCount <= 0 || byteCount > this.limit - this.pos) {
            throw new IllegalArgumentException("byteCount out of range".toString());
        }
        if (byteCount >= 1024) {
            segment2M15495c = m15491d();
        } else {
            segment2M15495c = SegmentPool.m15495c();
            byte[] bArr = this.data;
            byte[] bArr2 = segment2M15495c.data;
            int i9 = this.pos;
            _ArraysJvm.m22139i(bArr, bArr2, 0, i9, i9 + byteCount, 2, null);
        }
        segment2M15495c.limit = segment2M15495c.pos + byteCount;
        this.pos += byteCount;
        Segment2 segment2 = this.prev;
        Intrinsics.m19856c(segment2);
        segment2.m15490c(segment2M15495c);
        return segment2M15495c;
    }

    /* JADX INFO: renamed from: f */
    public final void m15493f(Segment2 sink, int byteCount) {
        Intrinsics.m19859f(sink, "sink");
        if (!sink.owner) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i9 = sink.limit;
        if (i9 + byteCount > 8192) {
            if (sink.shared) {
                throw new IllegalArgumentException();
            }
            int i10 = sink.pos;
            if ((i9 + byteCount) - i10 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.data;
            _ArraysJvm.m22139i(bArr, bArr, 0, i10, i9, 2, null);
            sink.limit -= sink.pos;
            sink.pos = 0;
        }
        byte[] bArr2 = this.data;
        byte[] bArr3 = sink.data;
        int i11 = sink.limit;
        int i12 = this.pos;
        _ArraysJvm.m22137g(bArr2, bArr3, i11, i12, i12 + byteCount);
        sink.limit += byteCount;
        this.pos += byteCount;
    }

    public Segment2(byte[] data, int i9, int i10, boolean z9, boolean z10) {
        Intrinsics.m19859f(data, "data");
        this.data = data;
        this.pos = i9;
        this.limit = i10;
        this.shared = z9;
        this.owner = z10;
    }
}
