package p003A2;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import p496y6.ReadWrite2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A2.m, reason: use source file name */
/* JADX INFO: compiled from: InputStreamExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Ljava/io/InputStream;", "Ljava/nio/charset/Charset;", "encoding", "", "a", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class InputStreamExtensions {
    /* JADX INFO: renamed from: a */
    public static final String m95a(InputStream inputStream, Charset encoding) {
        Intrinsics.m19859f(inputStream, "<this>");
        Intrinsics.m19859f(encoding, "encoding");
        try {
            return ReadWrite2.m26251f(new InputStreamReader(inputStream, encoding));
        } catch (Exception e9) {
            Commons.m87a().error("The error occurred while reading the input stream", e9);
            return null;
        }
    }
}
