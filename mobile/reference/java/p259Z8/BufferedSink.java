package p259Z8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.nio.channels.WritableByteChannel;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: Z8.c, reason: use source file name */
/* JADX INFO: compiled from: BufferedSink.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0010H&¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0010H&¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\tH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0000H&¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0001\u0002\u001f ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006!À\u0006\u0001"}, m34209d2 = {"LZ8/c;", "LZ8/r;", "Ljava/nio/channels/WritableByteChannel;", "LZ8/e;", "byteString", "K0", "(LZ8/e;)LZ8/c;", "LZ8/s;", "source", "", "A0", "(LZ8/s;)J", "", TypedValues.Custom.S_STRING, "b0", "(Ljava/lang/String;)LZ8/c;", "", "beginIndex", "endIndex", "i0", "(Ljava/lang/String;II)LZ8/c;", "b", "J", "(I)LZ8/c;", IntegerTokenConverter.CONVERTER_KEY, "H", "v", "C", "(J)LZ8/c;", "w", "()LZ8/c;", "LZ8/b;", "LZ8/m;", "okio"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface BufferedSink extends Sink, WritableByteChannel {
    /* JADX INFO: renamed from: A0 */
    long mo14106A0(Source2 source);

    /* JADX INFO: renamed from: C */
    BufferedSink mo14107C(long v10);

    /* JADX INFO: renamed from: H */
    BufferedSink mo14113H(int i10);

    /* JADX INFO: renamed from: J */
    BufferedSink mo14116J(int b10);

    /* JADX INFO: renamed from: K0 */
    BufferedSink mo14118K0(ByteString byteString);

    /* JADX INFO: renamed from: b0 */
    BufferedSink mo14134b0(String string);

    /* JADX INFO: renamed from: i0 */
    BufferedSink mo14144i0(String string, int beginIndex, int endIndex);

    /* JADX INFO: renamed from: w */
    BufferedSink mo14159w();
}
