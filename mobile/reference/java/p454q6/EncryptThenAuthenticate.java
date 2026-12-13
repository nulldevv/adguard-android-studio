package p454q6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p282b6.Aead;
import p282b6.Mac;

/* JADX INFO: renamed from: q6.j, reason: use source file name */
/* JADX INFO: compiled from: EncryptThenAuthenticate.java */
/* JADX INFO: loaded from: classes3.dex */
public final class EncryptThenAuthenticate implements Aead {

    /* JADX INFO: renamed from: a */
    public final IndCpaCipher f39395a;

    /* JADX INFO: renamed from: b */
    public final Mac f39396b;

    /* JADX INFO: renamed from: c */
    public final int f39397c;

    public EncryptThenAuthenticate(IndCpaCipher indCpaCipher, Mac mac, int i10) {
        this.f39395a = indCpaCipher;
        this.f39396b = mac;
        this.f39397c = i10;
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) {
        byte[] bArrMo37507a = this.f39395a.mo37507a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return Bytes.m37540a(bArrMo37507a, this.f39396b.mo15629b(Bytes.m37540a(bArr2, bArrMo37507a, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f39397c;
        if (length < i10) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i10);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f39397c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f39396b.mo15628a(bArrCopyOfRange2, Bytes.m37540a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f39395a.mo37508b(bArrCopyOfRange);
    }
}
