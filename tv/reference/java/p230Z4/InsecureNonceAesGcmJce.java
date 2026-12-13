package p230Z4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p264c5.TinkFipsUtil;
import p375m5.EngineFactory;
import p375m5.SubtleUtil;
import p375m5.Validators;

/* JADX INFO: renamed from: Z4.b, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
/* JADX INFO: loaded from: classes2.dex */
public final class InsecureNonceAesGcmJce {

    /* JADX INFO: renamed from: c */
    public static final TinkFipsUtil.b f6845c = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<Cipher> f6846d = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f6847a;

    /* JADX INFO: renamed from: b */
    public final boolean f6848b;

    /* JADX INFO: renamed from: Z4.b$a */
    /* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f18502b.m21542a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e9) {
                throw new IllegalStateException(e9);
            }
        }
    }

    public InsecureNonceAesGcmJce(byte[] bArr, boolean z9) throws GeneralSecurityException {
        if (!f6845c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        Validators.m21570a(bArr.length);
        this.f6847a = new SecretKeySpec(bArr, "AES");
        this.f6848b = z9;
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m8455c(byte[] bArr) {
        return m8456d(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static AlgorithmParameterSpec m8456d(byte[] bArr, int i9, int i10) {
        return (!SubtleUtil.m21568b() || SubtleUtil.m21567a() > 19) ? new GCMParameterSpec(128, bArr, i9, i10) : new IvParameterSpec(bArr, i9, i10);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m8457a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        boolean z9 = this.f6848b;
        if (bArr2.length < (z9 ? 28 : 16)) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (z9 && !ByteBuffer.wrap(bArr).equals(ByteBuffer.wrap(bArr2, 0, 12))) {
            throw new GeneralSecurityException("iv does not match prepended iv");
        }
        AlgorithmParameterSpec algorithmParameterSpecM8455c = m8455c(bArr);
        ThreadLocal<Cipher> threadLocal = f6846d;
        threadLocal.get().init(2, this.f6847a, algorithmParameterSpecM8455c);
        if (bArr3 != null && bArr3.length != 0) {
            threadLocal.get().updateAAD(bArr3);
        }
        boolean z10 = this.f6848b;
        return threadLocal.get().doFinal(bArr2, z10 ? 12 : 0, z10 ? bArr2.length - 12 : bArr2.length);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m8458b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr2.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        boolean z9 = this.f6848b;
        byte[] bArr4 = new byte[z9 ? bArr2.length + 28 : bArr2.length + 16];
        if (z9) {
            System.arraycopy(bArr, 0, bArr4, 0, 12);
        }
        AlgorithmParameterSpec algorithmParameterSpecM8455c = m8455c(bArr);
        ThreadLocal<Cipher> threadLocal = f6846d;
        threadLocal.get().init(1, this.f6847a, algorithmParameterSpecM8455c);
        if (bArr3 != null && bArr3.length != 0) {
            threadLocal.get().updateAAD(bArr3);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr2, 0, bArr2.length, bArr4, this.f6848b ? 12 : 0);
        if (iDoFinal == bArr2.length + 16) {
            return bArr4;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr2.length)));
    }
}
