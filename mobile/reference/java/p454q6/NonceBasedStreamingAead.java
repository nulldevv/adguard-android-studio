package p454q6;

import java.io.InputStream;
import java.io.OutputStream;
import p282b6.StreamingAead;

/* JADX INFO: renamed from: q6.p, reason: use source file name */
/* JADX INFO: compiled from: NonceBasedStreamingAead.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class NonceBasedStreamingAead implements StreamingAead {
    @Override // p282b6.StreamingAead
    /* JADX INFO: renamed from: a */
    public OutputStream mo15674a(OutputStream outputStream, byte[] bArr) {
        return new StreamingAeadEncryptingStream(this, outputStream, bArr);
    }

    @Override // p282b6.StreamingAead
    /* JADX INFO: renamed from: b */
    public InputStream mo15675b(InputStream inputStream, byte[] bArr) {
        return new StreamingAeadDecryptingStream(this, inputStream, bArr);
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo37489c();

    /* JADX INFO: renamed from: d */
    public abstract int mo37490d();

    /* JADX INFO: renamed from: e */
    public abstract int mo37491e();

    /* JADX INFO: renamed from: f */
    public abstract int mo37492f();

    /* JADX INFO: renamed from: g */
    public abstract StreamSegmentDecrypter mo37493g();

    /* JADX INFO: renamed from: h */
    public abstract StreamSegmentEncrypter mo37494h(byte[] bArr);
}
