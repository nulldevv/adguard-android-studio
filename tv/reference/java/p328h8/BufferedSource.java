package p328h8;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: h8.d, reason: use source file name */
/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0019H&¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0019H&¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0000H&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0005\u0082\u0001\u0002\u0003/ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00060À\u0006\u0001"}, m19802d2 = {"Lh8/d;", "Lh8/s;", "Ljava/nio/channels/ReadableByteChannel;", "Lh8/b;", "r", "()Lh8/b;", "", "G", "()Z", "", "byteCount", "Lm6/E;", "E0", "(J)V", "k", "(J)Z", "", "readByte", "()B", "", "q0", "()I", "z0", "()J", "skip", "Lh8/e;", "s", "(J)Lh8/e;", "Lh8/j;", "options", "x", "(Lh8/j;)I", "", "p", "(J)Ljava/lang/String;", "bytes", "n", "(Lh8/e;)J", "targetBytes", "H", "peek", "()Lh8/d;", "Ljava/io/InputStream;", "I0", "()Ljava/io/InputStream;", "F", "buffer", "Lh8/n;", "okio"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface BufferedSource extends Source2, ReadableByteChannel {
    /* JADX INFO: renamed from: E0 */
    void mo15392E0(long byteCount);

    /* JADX INFO: renamed from: F */
    Buffer mo15393F();

    /* JADX INFO: renamed from: G */
    boolean mo15394G();

    /* JADX INFO: renamed from: H */
    long mo15395H(ByteString2 targetBytes);

    /* JADX INFO: renamed from: I0 */
    InputStream mo15398I0();

    /* JADX INFO: renamed from: k */
    boolean mo15427k(long byteCount);

    /* JADX INFO: renamed from: n */
    long mo15430n(ByteString2 bytes);

    /* JADX INFO: renamed from: p */
    String mo15432p(long byteCount);

    BufferedSource peek();

    /* JADX INFO: renamed from: q0 */
    int mo15433q0();

    /* JADX INFO: renamed from: r */
    Buffer mo15434r();

    byte readByte();

    /* JADX INFO: renamed from: s */
    ByteString2 mo15435s(long byteCount);

    void skip(long byteCount);

    /* JADX INFO: renamed from: x */
    int mo15440x(Options options);

    /* JADX INFO: renamed from: z0 */
    long mo15441z0();
}
