package p003A2;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.r, reason: use source file name */
/* JADX INFO: compiled from: OutputStreamExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Ljava/io/OutputStream;", "", "data", "Ljava/nio/charset/Charset;", "encoding", "Lm6/E;", "a", "(Ljava/io/OutputStream;Ljava/lang/String;Ljava/nio/charset/Charset;)V", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class OutputStreamExtensions {
    /* JADX INFO: renamed from: a */
    public static final void m101a(OutputStream outputStream, String str, Charset encoding) throws IOException {
        Intrinsics.m19859f(outputStream, "<this>");
        Intrinsics.m19859f(encoding, "encoding");
        if (str != null) {
            byte[] bytes = str.getBytes(encoding);
            Intrinsics.m19858e(bytes, "getBytes(...)");
            outputStream.write(bytes);
        }
    }
}
