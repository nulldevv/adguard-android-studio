package p375m5;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.AEADBadTagException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p212X4.Aead;
import p264c5.TinkFipsUtil;

/* JADX INFO: renamed from: m5.c, reason: use source file name */
/* JADX INFO: compiled from: AesEaxJce.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesEaxJce implements Aead {

    /* JADX INFO: renamed from: e */
    public static final TinkFipsUtil.b f18450e = TinkFipsUtil.b.ALGORITHM_NOT_FIPS;

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<Cipher> f18451f = new a();

    /* JADX INFO: renamed from: g */
    public static final ThreadLocal<Cipher> f18452g = new b();

    /* JADX INFO: renamed from: a */
    public final byte[] f18453a;

    /* JADX INFO: renamed from: b */
    public final byte[] f18454b;

    /* JADX INFO: renamed from: c */
    public final SecretKeySpec f18455c;

    /* JADX INFO: renamed from: d */
    public final int f18456d;

    /* JADX INFO: renamed from: m5.c$a */
    /* JADX INFO: compiled from: AesEaxJce.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f18502b.m21542a("AES/ECB/NOPADDING");
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    /* JADX INFO: renamed from: m5.c$b */
    /* JADX INFO: compiled from: AesEaxJce.java */
    public class b extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f18502b.m21542a("AES/CTR/NOPADDING");
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    public AesEaxJce(byte[] bArr, int i9) throws GeneralSecurityException {
        if (!f18450e.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-EAX in FIPS-mode.");
        }
        if (i9 != 12 && i9 != 16) {
            throw new IllegalArgumentException("IV size should be either 12 or 16 bytes");
        }
        this.f18456d = i9;
        Validators.m21570a(bArr.length);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
        this.f18455c = secretKeySpec;
        Cipher cipher = f18451f.get();
        cipher.init(1, secretKeySpec);
        byte[] bArrM21506c = m21506c(cipher.doFinal(new byte[16]));
        this.f18453a = bArrM21506c;
        this.f18454b = m21506c(bArrM21506c);
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m21506c(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i9 = 0;
        while (i9 < 15) {
            int i10 = i9 + 1;
            bArr2[i9] = (byte) (((bArr[i9] << 1) ^ ((bArr[i10] & 255) >>> 7)) & 255);
            i9 = i10;
        }
        bArr2[15] = (byte) (((bArr[0] >> 7) & 135) ^ (bArr[15] << 1));
        return bArr2;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m21507f(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        byte[] bArr3 = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            bArr3[i9] = (byte) (bArr[i9] ^ bArr2[i9]);
        }
        return bArr3;
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: a */
    public byte[] mo7549a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        int i9 = this.f18456d;
        if (length > 2147483631 - i9) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + i9 + 16];
        byte[] bArrM21562c = Random4.m21562c(i9);
        System.arraycopy(bArrM21562c, 0, bArr3, 0, this.f18456d);
        Cipher cipher = f18451f.get();
        cipher.init(1, this.f18455c);
        byte[] bArrM21508d = m21508d(cipher, 0, bArrM21562c, 0, bArrM21562c.length);
        byte[] bArr4 = bArr2 == null ? new byte[0] : bArr2;
        byte[] bArrM21508d2 = m21508d(cipher, 1, bArr4, 0, bArr4.length);
        Cipher cipher2 = f18452g.get();
        cipher2.init(1, this.f18455c, new IvParameterSpec(bArrM21508d));
        cipher2.doFinal(bArr, 0, bArr.length, bArr3, this.f18456d);
        byte[] bArrM21508d3 = m21508d(cipher, 2, bArr3, this.f18456d, bArr.length);
        int length2 = bArr.length + this.f18456d;
        for (int i10 = 0; i10 < 16; i10++) {
            bArr3[length2 + i10] = (byte) ((bArrM21508d2[i10] ^ bArrM21508d[i10]) ^ bArrM21508d3[i10]);
        }
        return bArr3;
    }

    @Override // p212X4.Aead
    /* JADX INFO: renamed from: b */
    public byte[] mo7550b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = (bArr.length - this.f18456d) - 16;
        if (length < 0) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        Cipher cipher = f18451f.get();
        cipher.init(1, this.f18455c);
        byte[] bArrM21508d = m21508d(cipher, 0, bArr, 0, this.f18456d);
        if (bArr2 == null) {
            bArr2 = new byte[0];
        }
        byte[] bArr3 = bArr2;
        byte[] bArrM21508d2 = m21508d(cipher, 1, bArr3, 0, bArr3.length);
        byte[] bArrM21508d3 = m21508d(cipher, 2, bArr, this.f18456d, length);
        int length2 = bArr.length - 16;
        byte b9 = 0;
        for (int i9 = 0; i9 < 16; i9++) {
            b9 = (byte) (b9 | (((bArr[length2 + i9] ^ bArrM21508d2[i9]) ^ bArrM21508d[i9]) ^ bArrM21508d3[i9]));
        }
        if (b9 != 0) {
            throw new AEADBadTagException("tag mismatch");
        }
        Cipher cipher2 = f18452g.get();
        cipher2.init(1, this.f18455c, new IvParameterSpec(bArrM21508d));
        return cipher2.doFinal(bArr, this.f18456d, length);
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m21508d(Cipher cipher, int i9, byte[] bArr, int i10, int i11) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArr2 = new byte[16];
        bArr2[15] = (byte) i9;
        if (i11 == 0) {
            return cipher.doFinal(m21507f(bArr2, this.f18453a));
        }
        byte[] bArrDoFinal = cipher.doFinal(bArr2);
        int i12 = 0;
        while (i11 - i12 > 16) {
            for (int i13 = 0; i13 < 16; i13++) {
                bArrDoFinal[i13] = (byte) (bArrDoFinal[i13] ^ bArr[(i10 + i12) + i13]);
            }
            bArrDoFinal = cipher.doFinal(bArrDoFinal);
            i12 += 16;
        }
        return cipher.doFinal(m21507f(bArrDoFinal, m21509e(Arrays.copyOfRange(bArr, i12 + i10, i10 + i11))));
    }

    /* JADX INFO: renamed from: e */
    public final byte[] m21509e(byte[] bArr) {
        if (bArr.length == 16) {
            return m21507f(bArr, this.f18453a);
        }
        byte[] bArrCopyOf = Arrays.copyOf(this.f18454b, 16);
        for (int i9 = 0; i9 < bArr.length; i9++) {
            bArrCopyOf[i9] = (byte) (bArrCopyOf[i9] ^ bArr[i9]);
        }
        bArrCopyOf[bArr.length] = (byte) (bArrCopyOf[bArr.length] ^ 128);
        return bArrCopyOf;
    }
}
