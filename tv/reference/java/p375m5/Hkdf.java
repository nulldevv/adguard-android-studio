package p375m5;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: m5.n, reason: use source file name */
/* JADX INFO: compiled from: Hkdf.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Hkdf {
    /* JADX INFO: renamed from: a */
    public static byte[] m21554a(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, int i9) throws GeneralSecurityException {
        Mac macM21542a = EngineFactory.f18503c.m21542a(str);
        if (i9 > macM21542a.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        if (bArr2 == null || bArr2.length == 0) {
            macM21542a.init(new SecretKeySpec(new byte[macM21542a.getMacLength()], str));
        } else {
            macM21542a.init(new SecretKeySpec(bArr2, str));
        }
        byte[] bArr4 = new byte[i9];
        macM21542a.init(new SecretKeySpec(macM21542a.doFinal(bArr), str));
        byte[] bArrDoFinal = new byte[0];
        int i10 = 1;
        int length = 0;
        while (true) {
            macM21542a.update(bArrDoFinal);
            macM21542a.update(bArr3);
            macM21542a.update((byte) i10);
            bArrDoFinal = macM21542a.doFinal();
            if (bArrDoFinal.length + length >= i9) {
                System.arraycopy(bArrDoFinal, 0, bArr4, length, i9 - length);
                return bArr4;
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i10++;
        }
    }
}
