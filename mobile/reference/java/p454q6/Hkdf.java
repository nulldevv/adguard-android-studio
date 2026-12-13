package p454q6;

import java.security.GeneralSecurityException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: q6.n, reason: use source file name */
/* JADX INFO: compiled from: Hkdf.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Hkdf {
    /* JADX INFO: renamed from: a */
    public static byte[] m37559a(String str, byte[] bArr, byte[] bArr2, byte[] bArr3, int i10) throws GeneralSecurityException {
        Mac macM37547a = EngineFactory.f39399c.m37547a(str);
        if (i10 > macM37547a.getMacLength() * 255) {
            throw new GeneralSecurityException("size too large");
        }
        if (bArr2 == null || bArr2.length == 0) {
            macM37547a.init(new SecretKeySpec(new byte[macM37547a.getMacLength()], str));
        } else {
            macM37547a.init(new SecretKeySpec(bArr2, str));
        }
        byte[] bArr4 = new byte[i10];
        macM37547a.init(new SecretKeySpec(macM37547a.doFinal(bArr), str));
        byte[] bArrDoFinal = new byte[0];
        int i11 = 1;
        int length = 0;
        while (true) {
            macM37547a.update(bArrDoFinal);
            macM37547a.update(bArr3);
            macM37547a.update((byte) i11);
            bArrDoFinal = macM37547a.doFinal();
            if (bArrDoFinal.length + length >= i10) {
                System.arraycopy(bArrDoFinal, 0, bArr4, length, i10 - length);
                return bArr4;
            }
            System.arraycopy(bArrDoFinal, 0, bArr4, length, bArrDoFinal.length);
            length += bArrDoFinal.length;
            i11++;
        }
    }
}
