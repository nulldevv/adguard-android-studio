package p443p6;

import java.io.InputStream;
import java.io.OutputStream;
import java.security.GeneralSecurityException;
import p282b6.PrimitiveSet;
import p282b6.StreamingAead;

/* JADX INFO: renamed from: p6.e, reason: use source file name */
/* JADX INFO: compiled from: StreamingAeadHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class StreamingAeadHelper implements StreamingAead {

    /* JADX INFO: renamed from: a */
    public PrimitiveSet<StreamingAead> f39145a;

    public StreamingAeadHelper(PrimitiveSet<StreamingAead> primitiveSet) throws GeneralSecurityException {
        if (primitiveSet.m15635e() == null) {
            throw new GeneralSecurityException("Missing primary primitive.");
        }
        this.f39145a = primitiveSet;
    }

    @Override // p282b6.StreamingAead
    /* JADX INFO: renamed from: a */
    public OutputStream mo15674a(OutputStream outputStream, byte[] bArr) {
        return this.f39145a.m15635e().m15651g().mo15674a(outputStream, bArr);
    }

    @Override // p282b6.StreamingAead
    /* JADX INFO: renamed from: b */
    public InputStream mo15675b(InputStream inputStream, byte[] bArr) {
        return new InputStreamDecrypter(this.f39145a, inputStream, bArr);
    }
}
