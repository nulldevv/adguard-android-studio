package p221Y4;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p212X4.Aead;
import p212X4.Registry2;
import p355k5.KeyTemplate2;

/* JADX INFO: renamed from: Y4.E, reason: use source file name */
/* JADX INFO: compiled from: KmsEnvelopeAead.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KmsEnvelopeAead implements Aead {

    /* JADX INFO: renamed from: c */
    public static final byte[] f6536c = new byte[0];

    /* JADX INFO: renamed from: a */
    public final KeyTemplate2 f6537a;

    /* JADX INFO: renamed from: b */
    public final Aead f6538b;

    public KmsEnvelopeAead(KeyTemplate2 keyTemplate2, Aead aead) {
        this.f6537a = keyTemplate2;
        this.f6538b = aead;
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) {
        byte[] bArrMo13085h = Registry2.m7658j(this.f6537a).mo13085h();
        return m8132c(this.f6538b.mo7549a(bArrMo13085h, f6536c), ((Aead) Registry2.m7654f(this.f6537a.m19345b0(), bArrMo13085h, Aead.class)).mo7549a(bArr, bArr2));
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i9 = byteBufferWrap.getInt();
            if (i9 <= 0 || i9 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i9];
            byteBufferWrap.get(bArr3, 0, i9);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((Aead) Registry2.m7654f(this.f6537a.m19345b0(), this.f6538b.mo7550b(bArr3, f6536c), Aead.class)).mo7550b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e9) {
            e = e9;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m8132c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }
}
