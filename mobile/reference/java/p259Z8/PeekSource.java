package p259Z8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.l, reason: use source file name */
/* JADX INFO: compiled from: PeekSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, m34209d2 = {"LZ8/l;", "LZ8/s;", "LZ8/d;", "upstream", "<init>", "(LZ8/d;)V", "LZ8/b;", "sink", "", "byteCount", "t0", "(LZ8/b;J)J", "Le7/E;", "close", "()V", "e", "LZ8/d;", IntegerTokenConverter.CONVERTER_KEY, "LZ8/b;", "buffer", "LZ8/o;", "j", "LZ8/o;", "expectedSegment", "", "k", "I", "expectedPos", "", "l", "Z", "closed", "m", "J", "pos", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeekSource implements Source2 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final BufferedSource upstream;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Buffer buffer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Segment2 expectedSegment;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int expectedPos;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean closed;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public long pos;

    public PeekSource(BufferedSource upstream) {
        Intrinsics3.m34267g(upstream, "upstream");
        this.upstream = upstream;
        Buffer bufferMo14111G = upstream.getBufferField();
        this.buffer = bufferMo14111G;
        Segment2 segment2 = bufferMo14111G.head;
        this.expectedSegment = segment2;
        this.expectedPos = segment2 != null ? segment2.pos : -1;
    }

    @Override // p259Z8.Source2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p259Z8.Sink
    public void close() {
        this.closed = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        if (r3 == r4.pos) goto L15;
     */
    @Override // p259Z8.Source2
    /* JADX INFO: renamed from: t0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long mo14156t0(p259Z8.Buffer r9, long r10) {
        /*
            r8 = this;
            java.lang.String r0 = "sink"
            p568kotlin.jvm.internal.Intrinsics3.m34267g(r9, r0)
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L7f
            boolean r3 = r8.closed
            r3 = r3 ^ 1
            if (r3 == 0) goto L73
            Z8.o r3 = r8.expectedSegment
            if (r3 == 0) goto L31
            Z8.b r4 = r8.buffer
            Z8.o r4 = r4.head
            if (r3 != r4) goto L25
            int r3 = r8.expectedPos
            p568kotlin.jvm.internal.Intrinsics3.m34264d(r4)
            int r4 = r4.pos
            if (r3 != r4) goto L25
            goto L31
        L25:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Peek source is invalid because upstream source was used"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L31:
            if (r2 != 0) goto L34
            return r0
        L34:
            Z8.d r0 = r8.upstream
            long r1 = r8.pos
            r3 = 1
            long r1 = r1 + r3
            boolean r0 = r0.mo14147l(r1)
            if (r0 != 0) goto L44
            r9 = -1
            return r9
        L44:
            Z8.o r0 = r8.expectedSegment
            if (r0 != 0) goto L57
            Z8.b r0 = r8.buffer
            Z8.o r0 = r0.head
            if (r0 == 0) goto L57
            r8.expectedSegment = r0
            p568kotlin.jvm.internal.Intrinsics3.m34264d(r0)
            int r0 = r0.pos
            r8.expectedPos = r0
        L57:
            Z8.b r0 = r8.buffer
            long r0 = r0.getSize()
            long r2 = r8.pos
            long r0 = r0 - r2
            long r10 = java.lang.Math.min(r10, r0)
            Z8.b r2 = r8.buffer
            long r4 = r8.pos
            r3 = r9
            r6 = r10
            r2.m14158v(r3, r4, r6)
            long r0 = r8.pos
            long r0 = r0 + r10
            r8.pos = r0
            return r10
        L73:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "closed"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
        L7f:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            java.lang.String r0 = "byteCount < 0: "
            r9.append(r0)
            r9.append(r10)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p259Z8.PeekSource.mo14156t0(Z8.b, long):long");
    }
}
