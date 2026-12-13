package p375m5;

import java.io.InputStream;
import java.io.OutputStream;
import p212X4.StreamingAead;

/* JADX INFO: renamed from: m5.p, reason: use source file name */
/* JADX INFO: compiled from: NonceBasedStreamingAead.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class NonceBasedStreamingAead implements StreamingAead {
    @Override // p212X4.StreamingAead
    /* JADX INFO: renamed from: a */
    public OutputStream mo7666a(OutputStream outputStream, byte[] bArr) {
        return new StreamingAeadEncryptingStream(this, outputStream, bArr);
    }

    @Override // p212X4.StreamingAead
    /* JADX INFO: renamed from: b */
    public InputStream mo7667b(InputStream inputStream, byte[] bArr) {
        return new StreamingAeadDecryptingStream(this, inputStream, bArr);
    }

    /* JADX INFO: renamed from: c */
    public abstract int mo21484c();

    /* JADX INFO: renamed from: d */
    public abstract int mo21485d();

    /* JADX INFO: renamed from: e */
    public abstract int mo21486e();

    /* JADX INFO: renamed from: f */
    public abstract int mo21487f();

    /* JADX INFO: renamed from: g */
    public abstract StreamSegmentDecrypter mo21488g();

    /* JADX INFO: renamed from: h */
    public abstract StreamSegmentEncrypter mo21489h(byte[] bArr);
}
