package p528x3;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import p455q7.ReadWrite2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x3.m, reason: use source file name */
/* JADX INFO: compiled from: InputStreamExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Ljava/io/InputStream;", "Ljava/nio/charset/Charset;", "encoding", "", "a", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)Ljava/lang/String;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class InputStreamExtensions {
    /* JADX INFO: renamed from: a */
    public static final String m39825a(InputStream inputStream, Charset encoding) {
        Intrinsics3.m34267g(inputStream, "<this>");
        Intrinsics3.m34267g(encoding, "encoding");
        try {
            return ReadWrite2.m37626f(new InputStreamReader(inputStream, encoding));
        } catch (Exception e10) {
            Commons4.m39816a().error("The error occurred while reading the input stream", e10);
            return null;
        }
    }
}
