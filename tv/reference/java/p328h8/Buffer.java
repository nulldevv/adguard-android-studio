package p328h8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.FileAppender;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p338i8.Buffer2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h8.n, reason: use source file name and from toString */
/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0013J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0019H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b3\u0010.J\u001f\u00104\u001a\u00020\n2\u0006\u00102\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u00101J\u000f\u00105\u001a\u00020\u0001H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010\u0010J\u000f\u0010;\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020$H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010AR\u0016\u0010E\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bG\u0010<\u001a\u0004\bF\u0010\b¨\u0006I"}, m19802d2 = {"Lh8/n;", "Lh8/d;", "Lh8/s;", "source", "<init>", "(Lh8/s;)V", "Lh8/b;", "r", "()Lh8/b;", "sink", "", "byteCount", "J0", "(Lh8/b;J)J", "", "G", "()Z", "Lm6/E;", "E0", "(J)V", "k", "(J)Z", "", "readByte", "()B", "Lh8/e;", "s", "(J)Lh8/e;", "Lh8/j;", "options", "", "x", "(Lh8/j;)I", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "", "p", "(J)Ljava/lang/String;", "q0", "()I", "z0", "()J", "skip", "bytes", "n", "(Lh8/e;)J", "fromIndex", "f", "(Lh8/e;J)J", "targetBytes", "H", IntegerTokenConverter.CONVERTER_KEY, "peek", "()Lh8/d;", "Ljava/io/InputStream;", "I0", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "toString", "()Ljava/lang/String;", "e", "Lh8/s;", "Lh8/b;", "bufferField", "j", "Z", "closed", "F", "getBuffer$annotations", "buffer", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class buffer implements BufferedSource {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Source2 source;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Buffer bufferField;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean closed;

    public buffer(Source2 source) {
        Intrinsics.m19859f(source, "source");
        this.source = source;
        this.bufferField = new Buffer();
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: E0 */
    public void mo15392E0(long byteCount) throws EOFException {
        if (!mo15427k(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: F, reason: from getter */
    public Buffer getBufferField() {
        return this.bufferField;
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: G */
    public boolean mo15394G() {
        if (!this.closed) {
            return this.bufferField.mo15394G() && this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: H */
    public long mo15395H(ByteString2 targetBytes) {
        Intrinsics.m19859f(targetBytes, "targetBytes");
        return m15487i(targetBytes, 0L);
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: I0 */
    public InputStream mo15398I0() {
        return new a();
    }

    @Override // p328h8.Source2
    /* JADX INFO: renamed from: J0 */
    public long mo15400J0(Buffer sink, long byteCount) {
        Intrinsics.m19859f(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.bufferField.getSize() == 0 && this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
            return -1L;
        }
        return this.bufferField.mo15400J0(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    @Override // p328h8.Source2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p328h8.Sink
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.m15424f();
    }

    /* JADX INFO: renamed from: f */
    public long m15486f(ByteString2 bytes, long fromIndex) {
        Intrinsics.m19859f(bytes, "bytes");
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jM15409S = this.bufferField.m15409S(bytes, fromIndex);
            if (jM15409S != -1) {
                return jM15409S;
            }
            long size = this.bufferField.getSize();
            if (this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, (size - ((long) bytes.m15459u())) + 1);
        }
    }

    /* JADX INFO: renamed from: i */
    public long m15487i(ByteString2 targetBytes, long fromIndex) {
        Intrinsics.m19859f(targetBytes, "targetBytes");
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jM15411T = this.bufferField.m15411T(targetBytes, fromIndex);
            if (jM15411T != -1) {
                return jM15411T;
            }
            long size = this.bufferField.getSize();
            if (this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: k */
    public boolean mo15427k(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: n */
    public long mo15430n(ByteString2 bytes) {
        Intrinsics.m19859f(bytes, "bytes");
        return m15486f(bytes, 0L);
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: p */
    public String mo15432p(long byteCount) throws EOFException {
        mo15392E0(byteCount);
        return this.bufferField.mo15432p(byteCount);
    }

    @Override // p328h8.BufferedSource
    public BufferedSource peek() {
        return C5556g.m15465b(new PeekSource(this));
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: q0 */
    public int mo15433q0() throws EOFException {
        mo15392E0(4L);
        return this.bufferField.mo15433q0();
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: r */
    public Buffer mo15434r() {
        return this.bufferField;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.m19859f(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }

    @Override // p328h8.BufferedSource
    public byte readByte() throws EOFException {
        mo15392E0(1L);
        return this.bufferField.readByte();
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: s */
    public ByteString2 mo15435s(long byteCount) throws EOFException {
        mo15392E0(byteCount);
        return this.bufferField.mo15435s(byteCount);
    }

    @Override // p328h8.BufferedSource
    public void skip(long byteCount) throws EOFException {
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.skip(jMin);
            byteCount -= jMin;
        }
    }

    public String toString() {
        return "buffer(" + this.source + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: x */
    public int mo15440x(Options options) {
        Intrinsics.m19859f(options, "options");
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            int iM15786c = Buffer2.m15786c(this.bufferField, options, true);
            if (iM15786c != -2) {
                if (iM15786c == -1) {
                    break;
                }
                this.bufferField.skip(options.getByteStrings()[iM15786c].m15459u());
                return iM15786c;
            }
        } while (this.source.mo15400J0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) != -1);
        return -1;
    }

    @Override // p328h8.BufferedSource
    /* JADX INFO: renamed from: z0 */
    public long mo15441z0() throws EOFException {
        mo15392E0(8L);
        return this.bufferField.mo15441z0();
    }

    /* JADX INFO: renamed from: h8.n$a */
    /* JADX INFO: compiled from: RealBufferedSource.kt */
    @Metadata(m19801d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"h8/n$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "([BII)I", "available", "Lm6/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends InputStream {
        public a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            return (int) Math.min(bufferVar.bufferField.getSize(), Integer.MAX_VALUE);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            buffer.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            buffer bufferVar = buffer.this;
            if (bufferVar.closed) {
                throw new IOException("closed");
            }
            if (bufferVar.bufferField.getSize() == 0) {
                buffer bufferVar2 = buffer.this;
                if (bufferVar2.source.mo15400J0(bufferVar2.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                    return -1;
                }
            }
            return buffer.this.bufferField.readByte() & 255;
        }

        public String toString() {
            return buffer.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int offset, int byteCount) throws IOException {
            Intrinsics.m19859f(data, "data");
            if (!buffer.this.closed) {
                Util4.m15381b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.mo15400J0(bufferVar.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.read(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }
}
