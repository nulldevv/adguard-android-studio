package p453u3;

import com.adguard.mobile.multikit.common.storage.zip.ZipperNative5;
import java.io.IOException;
import java.io.OutputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.g, reason: use source file name */
/* JADX INFO: compiled from: ZipStreamWriteCallback.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0013\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Lu3/g;", "Lcom/adguard/mobile/multikit/common/storage/zip/WriteCallback;", "Ljava/io/OutputStream;", "outputStream", "<init>", "(Ljava/io/OutputStream;)V", "", "data", "", "size", "Lm6/E;", "write", "([BI)V", "", "a", "()J", "Ljava/io/OutputStream;", "b", "J", "totalBytesWritten", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ZipStreamWriteCallback implements ZipperNative5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OutputStream outputStream;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public long totalBytesWritten;

    public ZipStreamWriteCallback(OutputStream outputStream) {
        Intrinsics.m19859f(outputStream, "outputStream");
        this.outputStream = outputStream;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getTotalBytesWritten() {
        return this.totalBytesWritten;
    }

    @Override // com.adguard.mobile.multikit.common.storage.zip.ZipperNative5
    public void write(byte[] data, int size) throws IOException {
        Intrinsics.m19859f(data, "data");
        this.outputStream.write(data, 0, size);
        this.totalBytesWritten += (long) size;
    }
}
