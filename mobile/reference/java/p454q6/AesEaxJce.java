package p454q6;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p282b6.Aead;
import p344g6.TinkFipsUtil;

/* JADX INFO: renamed from: q6.c, reason: use source file name */
/* JADX INFO: compiled from: AesEaxJce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesEaxJce implements Aead {

    /* JADX INFO: renamed from: e */
    public static final TinkFipsUtil.b f39346e = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<Cipher> f39347f = new a();

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal<Cipher> f39348g = new b();

    /* JADX INFO: renamed from: a */
    public final byte[] f39349a;

    /* JADX INFO: renamed from: b */
    public final byte[] f39350b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f39351c;

    /* JADX INFO: renamed from: d */
    public final int f39352d;

    /* JADX INFO: renamed from: q6.c$a */
    /* JADX INFO: compiled from: AesEaxJce.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f39398b.m37547a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: q6.c$b */
    /* JADX INFO: compiled from: AesEaxJce.java */
    public class b extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f39398b.m37547a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public AesEaxJce(byte[] bArr, int i10) throws GeneralSecurityException {
        if (!f39346e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i10 != 12 && i10 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f39352d = i10;
        Validators.m37575a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f39351c = secretKeySpec;
        Cipher cipher = f39347f.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM37511c = m37511c(cipher.doFinal(new byte[16]));
        this.f39349a = bArrM37511c;
        this.f39350b = m37511c(bArrM37511c);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m37511c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i10 = 0;
        while (i10 < 15) {
            int i11 = i10 + 1;
            bArr2[i10] = (byte) (((bArr[i10] << 1) ^ ((bArr[i11] & 255) >>> 7)) & 255);
            i10 = i11;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m37512f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i10 = 0; i10 < length; i10++) {
            bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
        }
        return bArr3;
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo15557a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i10 = this.f39352d;
        if (length > 2147483631 - i10) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i10 + 16];
        byte[] bArrM37567c = Random2.m37567c(i10);
        System.arraycopy(bArrM37567c, 0, bArr3, 0, this.f39352d);
        Cipher cipher = f39347f.get();
        cipher.init(1, this.f39351c);
        byte[] bArrM37513d = m37513d(cipher, 0, bArrM37567c, 0, bArrM37567c.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM37513d2 = m37513d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = f39348g.get();
        cipher2.init(1, this.f39351c, new IvParameterSpec(bArrM37513d));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f39352d);
        byte[] bArrM37513d3 = m37513d(cipher, 2, bArr3, this.f39352d, bArr.length);
        int length2 = bArr.length + this.f39352d;
        for (int i11 = 0; i11 < 16; i11++) {
            bArr3[length2 + i11] = (byte) ((bArrM37513d2[i11] ^ bArrM37513d[i11]) ^ bArrM37513d3[i11]);
        }
        return bArr3;
    }

    @Override // p282b6.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo15558b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = (bArr.length - this.f39352d) - 16;
        if (length < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = f39347f.get();
        cipher.init(1, this.f39351c);
        byte[] bArrM37513d = m37513d(cipher, 0, bArr, 0, this.f39352d);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArr3 = bArr2;
        byte[] bArrM37513d2 = m37513d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrM37513d3 = m37513d(cipher, 2, bArr, this.f39352d, length);
        int length2 = bArr.length - 16;
        byte b10 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            b10 = (byte) (b10 | (((bArr[length2 + i10] ^ bArrM37513d2[i10]) ^ bArrM37513d[i10]) ^ bArrM37513d3[i10]));
        }
        if (b10 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f39348g.get();
        cipher2.init(1, this.f39351c, new IvParameterSpec(bArrM37513d));
        return cipher2.doFinal(bArr, this.f39352d, length);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m37513d(Cipher cipher, int i10, byte[] bArr, int i11, int i12) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i10;
        if (i12 == 0) {
            return cipher.doFinal(m37512f(bArr2, this.f39349a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i13 = 0;
        while (i12 - i13 > 16) {
            for (int i14 = 0; i14 < 16; i14++) {
                bArrDoFinal[i14] = (byte) (bArrDoFinal[i14] ^ bArr[(i11 + i13) + i14]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i13 += 16;
        }
        return cipher.doFinal(m37512f(bArrDoFinal, m37514e(Arrays.copyOfRange(bArr, i13 + i11, i11 + i12))));
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m37514e(byte[] bArr) {
        if (bArr.length == 16) {
            return m37512f(bArr, this.f39349a);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f39350b, 16);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            bArrCopyOf[i10] = (byte) (bArrCopyOf[i10] ^ bArr[i10]);
        }
        bArrCopyOf[bArr.length] = (byte) (bArrCopyOf[bArr.length] ^ 128);
        return bArrCopyOf;
    }
}
