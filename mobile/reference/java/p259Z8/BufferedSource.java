package p259Z8;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z8.d, reason: use source file name */
/* JADX INFO: compiled from: BufferedSource.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H'¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\tH&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u0018\u0010\rJ\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u0019H&¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0019H&¢\u0006\u0004\b'\u0010%J\u000f\u0010(\u001a\u00020\u0000H&¢\u0006\u0004\b(\u0010)J\u000f\u0010+\u001a\u00020*H&¢\u0006\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b-\u0010\u0005\u0082\u0001\u0002\u0003/ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00060À\u0006\u0001"}, m34209d2 = {"LZ8/d;", "LZ8/s;", "Ljava/nio/channels/ReadableByteChannel;", "LZ8/b;", "t", "()LZ8/b;", "", "I", "()Z", "", "byteCount", "Le7/E;", "L0", "(J)V", "l", "(J)Z", "", "readByte", "()B", "", "r0", "()I", "D0", "()J", "skip", "LZ8/e;", "u", "(J)LZ8/e;", "LZ8/j;", "options", "y", "(LZ8/j;)I", "", "r", "(J)Ljava/lang/String;", "bytes", "G0", "(LZ8/e;)J", "targetBytes", "W", "peek", "()LZ8/d;", "Ljava/io/InputStream;", "o", "()Ljava/io/InputStream;", "G", "buffer", "LZ8/n;", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface BufferedSource extends Source2, ReadableByteChannel {
    /* JADX INFO: renamed from: D0 */
    long mo14109D0();

    /* JADX INFO: renamed from: G */
    Buffer mo14111G();

    /* JADX INFO: renamed from: G0 */
    long mo14112G0(ByteString bytes);

    /* JADX INFO: renamed from: I */
    boolean mo14114I();

    /* JADX INFO: renamed from: L0 */
    void mo14119L0(long byteCount);

    /* JADX INFO: renamed from: W */
    long mo14128W(ByteString targetBytes);

    /* JADX INFO: renamed from: l */
    boolean mo14147l(long byteCount);

    /* JADX INFO: renamed from: o */
    InputStream mo14150o();

    BufferedSource peek();

    /* JADX INFO: renamed from: r */
    String mo14152r(long byteCount);

    /* JADX INFO: renamed from: r0 */
    int mo14153r0();

    byte readByte();

    void skip(long byteCount);

    /* JADX INFO: renamed from: t */
    Buffer mo14155t();

    /* JADX INFO: renamed from: u */
    ByteString mo14157u(long byteCount);

    /* JADX INFO: renamed from: y */
    int mo14161y(Options options);
}
