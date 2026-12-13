package p375m5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p212X4.Aead;
import p212X4.Mac;

/* JADX INFO: renamed from: m5.j, reason: use source file name */
/* JADX INFO: compiled from: EncryptThenAuthenticate.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EncryptThenAuthenticate implements Aead {

    /* JADX INFO: renamed from: a */
    public final IndCpaCipher f18499a;

    /* JADX INFO: renamed from: b */
    public final Mac f18500b;

    /* JADX INFO: renamed from: c */
    public final int f18501c;

    public EncryptThenAuthenticate(IndCpaCipher indCpaCipher, Mac mac, int i9) {
        this.f18499a = indCpaCipher;
        this.f18500b = mac;
        this.f18501c = i9;
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) {
        byte[] bArrMo21502a = this.f18499a.mo21502a(bArr);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        return Bytes.m21535a(bArrMo21502a, this.f18500b.mo7621b(Bytes.m21535a(bArr2, bArrMo21502a, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8))));
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.f18501c;
        if (length < i9) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length - i9);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, bArr.length - this.f18501c, bArr.length);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        this.f18500b.mo7620a(bArrCopyOfRange2, Bytes.m21535a(bArr2, bArrCopyOfRange, Arrays.copyOf(ByteBuffer.allocate(8).putLong(((long) bArr2.length) * 8).array(), 8)));
        return this.f18499a.mo21503b(bArrCopyOfRange);
    }
}
