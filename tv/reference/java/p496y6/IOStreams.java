package p496y6;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.b, reason: use source file name */
/* JADX INFO: compiled from: IOStreams.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Ljava/io/InputStream;", "Ljava/io/OutputStream;", "out", "", "bufferSize", "", "a", "(Ljava/io/InputStream;Ljava/io/OutputStream;I)J", "", "c", "(Ljava/io/InputStream;)[B", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class IOStreams {
    /* JADX INFO: renamed from: a */
    public static final long m26204a(InputStream inputStream, OutputStream out, int i9) throws IOException {
        Intrinsics.m19859f(inputStream, "<this>");
        Intrinsics.m19859f(out, "out");
        byte[] bArr = new byte[i9];
        int i10 = inputStream.read(bArr);
        long j9 = 0;
        while (i10 >= 0) {
            out.write(bArr, 0, i10);
            j9 += (long) i10;
            i10 = inputStream.read(bArr);
        }
        return j9;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ long m26205b(InputStream inputStream, OutputStream outputStream, int i9, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            i9 = 8192;
        }
        return m26204a(inputStream, outputStream, i9);
    }

    /* JADX INFO: renamed from: c */
    public static final byte[] m26206c(InputStream inputStream) {
        Intrinsics.m19859f(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        m26205b(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        Intrinsics.m19858e(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
