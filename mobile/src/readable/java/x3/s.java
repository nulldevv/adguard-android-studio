package x3;

import java.io.OutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.p;

/** OutputStreamExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"Ljava/io/OutputStream;", "", "data", "Ljava/nio/charset/Charset;", "encoding", "Le7/E;", "a", "(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class s {
    private s() {}

    public static final void a(OutputStream outputStream, String text, Charset encoding) throws java.io.IOException {
        p.g(outputStream, "<this>");
        p.g(encoding, "encoding");
        if (text != null) {
            byte[] bytes = text.getBytes(encoding);
            p.f(bytes, "getBytes(...)");
            outputStream.write(bytes);
        }
    }
}
