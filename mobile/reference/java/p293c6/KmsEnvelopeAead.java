package p293c6;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import p282b6.Aead;
import p282b6.Registry2;
import p432o6.KeyTemplate2;

/* JADX INFO: renamed from: c6.E, reason: use source file name */
/* JADX INFO: compiled from: KmsEnvelopeAead.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KmsEnvelopeAead implements Aead {

    /* JADX INFO: renamed from: c */
    public static final byte[] f14776c = new byte[0];

    /* JADX INFO: renamed from: a */
    public final KeyTemplate2 f14777a;

    /* JADX INFO: renamed from: b */
    public final Aead f14778b;

    public KmsEnvelopeAead(KeyTemplate2 keyTemplate2, Aead aead) {
        this.f14777a = keyTemplate2;
        this.f14778b = aead;
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) {
        byte[] bArrMo25064h = Registry2.m15666j(this.f14777a).mo25064h();
        return m16228c(this.f14778b.mo15557a(bArrMo25064h, f14776c), ((Aead) Registry2.m15662f(this.f14777a.m36379b0(), bArrMo25064h, Aead.class)).mo15557a(bArr, bArr2));
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i10 = byteBufferWrap.getInt();
            if (i10 <= 0 || i10 > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i10];
            byteBufferWrap.get(bArr3, 0, i10);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            return ((Aead) Registry2.m15662f(this.f14777a.m36379b0(), this.f14778b.mo15558b(bArr3, f14776c), Aead.class)).mo15558b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException e10) {
            e = e10;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (NegativeArraySizeException e11) {
            e = e11;
            throw new GeneralSecurityException("invalid ciphertext", e);
        } catch (BufferUnderflowException e12) {
            e = e12;
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m16228c(byte[] bArr, byte[] bArr2) {
        return ByteBuffer.allocate(bArr.length + 4 + bArr2.length).putInt(bArr.length).put(bArr).put(bArr2).array();
    }
}
