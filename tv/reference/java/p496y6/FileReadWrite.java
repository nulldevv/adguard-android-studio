package p496y6;

import java.io.ByteArrayOutputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.e, reason: use source file name */
/* JADX INFO: compiled from: FileReadWrite.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"Ly6/e;", "Ljava/io/ByteArrayOutputStream;", "", "size", "<init>", "(I)V", "", "f", "()[B", "buffer", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FileReadWrite extends ByteArrayOutputStream {
    public FileReadWrite(int i9) {
        super(i9);
    }

    /* JADX INFO: renamed from: f */
    public final byte[] m26210f() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        Intrinsics.m19858e(buf, "buf");
        return buf;
    }
}
