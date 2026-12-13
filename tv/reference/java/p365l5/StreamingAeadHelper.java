package p365l5;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import p212X4.PrimitiveSet;
import p212X4.StreamingAead;

/* JADX INFO: renamed from: l5.e, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class StreamingAeadHelper implements StreamingAead {

    /* JADX INFO: renamed from: a */
    public PrimitiveSet<StreamingAead> f17553a;

    public StreamingAeadHelper(PrimitiveSet<StreamingAead> primitiveSet) throws GeneralSecurityException {
        if (primitiveSet.m7627e() == null) {
            throw new GeneralSecurityException("Missing primary primitive.");
        }
        this.f17553a = primitiveSet;
    }

    @Override // p212X4.StreamingAead
    /* JADX INFO: renamed from: a */
    public OutputStream mo7666a(OutputStream outputStream, byte[] bArr) {
        return this.f17553a.m7627e().m7643g().mo7666a(outputStream, bArr);
    }

    @Override // p212X4.StreamingAead
    /* JADX INFO: renamed from: b */
    public InputStream mo7667b(InputStream inputStream, byte[] bArr) {
        return new InputStreamDecrypter(this.f17553a, inputStream, bArr);
    }
}
