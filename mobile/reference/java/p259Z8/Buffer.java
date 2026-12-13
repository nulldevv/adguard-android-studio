package p259Z8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.FileAppender;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import p270a9.Buffer2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z8.n, reason: use source file name and from toString */
/* JADX INFO: compiled from: RealBufferedSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u001e2\u0006\u0010\t\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b+\u0010\u0013J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0019H\u0016¢\u0006\u0004\b-\u0010.J\u001f\u00100\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\n2\u0006\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b3\u0010.J\u001f\u00104\u001a\u00020\n2\u0006\u00102\u001a\u00020\u00192\u0006\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b4\u00101J\u000f\u00105\u001a\u00020\u0001H\u0016¢\u0006\u0004\b5\u00106J\u000f\u00108\u001a\u000207H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u000eH\u0016¢\u0006\u0004\b:\u0010\u0010J\u000f\u0010;\u001a\u00020\u0011H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020$H\u0016¢\u0006\u0004\b=\u0010>R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b?\u0010@R\u0014\u0010B\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b4\u0010AR\u0016\u0010E\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u001b\u0010H\u001a\u00020\u00068Ö\u0002X\u0096\u0004¢\u0006\f\u0012\u0004\bG\u0010<\u001a\u0004\bF\u0010\b¨\u0006I"}, m34209d2 = {"LZ8/n;", "LZ8/d;", "LZ8/s;", "source", "<init>", "(LZ8/s;)V", "LZ8/b;", "t", "()LZ8/b;", "sink", "", "byteCount", "t0", "(LZ8/b;J)J", "", "I", "()Z", "Le7/E;", "L0", "(J)V", "l", "(J)Z", "", "readByte", "()B", "LZ8/e;", "u", "(J)LZ8/e;", "LZ8/j;", "options", "", "y", "(LZ8/j;)I", "Ljava/nio/ByteBuffer;", "read", "(Ljava/nio/ByteBuffer;)I", "", "r", "(J)Ljava/lang/String;", "r0", "()I", "D0", "()J", "skip", "bytes", "G0", "(LZ8/e;)J", "fromIndex", "f", "(LZ8/e;J)J", "targetBytes", "W", IntegerTokenConverter.CONVERTER_KEY, "peek", "()LZ8/d;", "Ljava/io/InputStream;", "o", "()Ljava/io/InputStream;", "isOpen", "close", "()V", "toString", "()Ljava/lang/String;", "e", "LZ8/s;", "LZ8/b;", "bufferField", "j", "Z", "closed", "G", "getBuffer$annotations", "buffer", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class buffer implements BufferedSource {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Source2 source;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Buffer bufferField;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public boolean closed;

    public buffer(Source2 source) {
        Intrinsics3.m34267g(source, "source");
        this.source = source;
        this.bufferField = new Buffer();
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: D0 */
    public long mo14109D0() throws EOFException {
        mo14119L0(8L);
        return this.bufferField.mo14109D0();
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: G, reason: from getter */
    public Buffer getBufferField() {
        return this.bufferField;
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: G0 */
    public long mo14112G0(ByteString bytes) {
        Intrinsics3.m34267g(bytes, "bytes");
        return m14206f(bytes, 0L);
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: I */
    public boolean mo14114I() {
        if (!this.closed) {
            return this.bufferField.mo14114I() && this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1;
        }
        throw new IllegalStateException("closed".toString());
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: L0 */
    public void mo14119L0(long byteCount) throws EOFException {
        if (!mo14147l(byteCount)) {
            throw new EOFException();
        }
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: W */
    public long mo14128W(ByteString targetBytes) {
        Intrinsics3.m34267g(targetBytes, "targetBytes");
        return m14207i(targetBytes, 0L);
    }

    @Override // p259Z8.Source2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, p259Z8.Sink
    public void close() {
        if (this.closed) {
            return;
        }
        this.closed = true;
        this.source.close();
        this.bufferField.m14139f();
    }

    /* JADX INFO: renamed from: f */
    public long m14206f(ByteString bytes, long fromIndex) {
        Intrinsics3.m34267g(bytes, "bytes");
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jM14122R = this.bufferField.m14122R(bytes, fromIndex);
            if (jM14122R != -1) {
                return jM14122R;
            }
            long size = this.bufferField.getSize();
            if (this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, (size - ((long) bytes.m14179u())) + 1);
        }
    }

    /* JADX INFO: renamed from: i */
    public long m14207i(ByteString targetBytes, long fromIndex) {
        Intrinsics3.m34267g(targetBytes, "targetBytes");
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (true) {
            long jM14148l0 = this.bufferField.m14148l0(targetBytes, fromIndex);
            if (jM14148l0 != -1) {
                return jM14148l0;
            }
            long size = this.bufferField.getSize();
            if (this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                return -1L;
            }
            fromIndex = Math.max(fromIndex, size);
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.closed;
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: l */
    public boolean mo14147l(long byteCount) {
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (this.bufferField.getSize() < byteCount) {
            if (this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: o */
    public InputStream mo14150o() {
        return new a();
    }

    @Override // p259Z8.BufferedSource
    public BufferedSource peek() {
        return C2707g.m14185b(new PeekSource(this));
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: r */
    public String mo14152r(long byteCount) throws EOFException {
        mo14119L0(byteCount);
        return this.bufferField.mo14152r(byteCount);
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: r0 */
    public int mo14153r0() throws EOFException {
        mo14119L0(4L);
        return this.bufferField.mo14153r0();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics3.m34267g(sink, "sink");
        if (this.bufferField.getSize() == 0 && this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
            return -1;
        }
        return this.bufferField.read(sink);
    }

    @Override // p259Z8.BufferedSource
    public byte readByte() throws EOFException {
        mo14119L0(1L);
        return this.bufferField.readByte();
    }

    @Override // p259Z8.BufferedSource
    public void skip(long byteCount) throws EOFException {
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        while (byteCount > 0) {
            if (this.bufferField.getSize() == 0 && this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(byteCount, this.bufferField.getSize());
            this.bufferField.skip(jMin);
            byteCount -= jMin;
        }
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: t */
    public Buffer mo14155t() {
        return this.bufferField;
    }

    @Override // p259Z8.Source2
    /* JADX INFO: renamed from: t0 */
    public long mo14156t0(Buffer sink, long byteCount) {
        Intrinsics3.m34267g(sink, "sink");
        if (byteCount < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + byteCount).toString());
        }
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        if (this.bufferField.getSize() == 0 && this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
            return -1L;
        }
        return this.bufferField.mo14156t0(sink, Math.min(byteCount, this.bufferField.getSize()));
    }

    public String toString() {
        return "buffer(" + this.source + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: u */
    public ByteString mo14157u(long byteCount) throws EOFException {
        mo14119L0(byteCount);
        return this.bufferField.mo14157u(byteCount);
    }

    @Override // p259Z8.BufferedSource
    /* JADX INFO: renamed from: y */
    public int mo14161y(Options options) {
        Intrinsics3.m34267g(options, "options");
        if (!(!this.closed)) {
            throw new IllegalStateException("closed".toString());
        }
        do {
            int iM14551c = Buffer2.m14551c(this.bufferField, options, true);
            if (iM14551c != -2) {
                if (iM14551c == -1) {
                    break;
                }
                this.bufferField.skip(options.getByteStrings()[iM14551c].m14179u());
                return iM14551c;
            }
        } while (this.source.mo14156t0(this.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) != -1);
        return -1;
    }

    /* JADX INFO: renamed from: Z8.n$a */
    /* JADX INFO: compiled from: RealBufferedSource.kt */
    @Metadata(m34208d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Z8/n$a", "Ljava/io/InputStream;", "", "read", "()I", "", "data", TypedValues.Cycle.S_WAVE_OFFSET, "byteCount", "([BII)I", "available", "Le7/E;", "close", "()V", "", "toString", "()Ljava/lang/String;", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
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
                if (bufferVar2.source.mo14156t0(bufferVar2.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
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
            Intrinsics3.m34267g(data, "data");
            if (!buffer.this.closed) {
                Util2.m14101b(data.length, offset, byteCount);
                if (buffer.this.bufferField.getSize() == 0) {
                    buffer bufferVar = buffer.this;
                    if (bufferVar.source.mo14156t0(bufferVar.bufferField, FileAppender.DEFAULT_BUFFER_SIZE) == -1) {
                        return -1;
                    }
                }
                return buffer.this.bufferField.read(data, offset, byteCount);
            }
            throw new IOException("closed");
        }
    }
}
