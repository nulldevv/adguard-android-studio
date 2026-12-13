package p311d6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p344g6.TinkFipsUtil;
import p454q6.EngineFactory;
import p454q6.SubtleUtil;
import p454q6.Validators;

/* JADX INFO: renamed from: d6.b, reason: use source file name */
/* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
/* JADX INFO: loaded from: classes3.dex */
public final class InsecureNonceAesGcmJce {

    /* JADX INFO: renamed from: c */
    public static final TinkFipsUtil.b f26758c = TinkFipsUtil.b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<Cipher> f26759d = new a();

    /* JADX INFO: renamed from: a */
    public final SecretKey f26760a;

    /* JADX INFO: renamed from: b */
    public final boolean f26761b;

    /* JADX INFO: renamed from: d6.b$a */
    /* JADX INFO: compiled from: InsecureNonceAesGcmJce.java */
    public class a extends ThreadLocal<Cipher> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cipher initialValue() {
            try {
                return EngineFactory.f39398b.m37547a("AES/GCM/NoPadding");
            } catch (GeneralSecurityException e10) {
                throw new IllegalStateException(e10);
            }
        }
    }

    public InsecureNonceAesGcmJce(byte[] bArr, boolean z9) throws GeneralSecurityException {
        if (!f26758c.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        Validators.m37575a(bArr.length);
        this.f26760a = new SecretKeySpec(bArr, "AES");
        this.f26761b = z9;
    }

    /* JADX INFO: renamed from: c */
    public static AlgorithmParameterSpec m26397c(byte[] bArr) {
        return m26398d(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public static AlgorithmParameterSpec m26398d(byte[] bArr, int i10, int i11) {
        return (!SubtleUtil.m37573b() || SubtleUtil.m37572a() > 19) ? new GCMParameterSpec(128, bArr, i10, i11) : new IvParameterSpec(bArr, i10, i11);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m26399a(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        boolean z9 = this.f26761b;
        if (bArr2.length < (z9 ? 28 : 16)) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (z9 && !ByteBuffer.wrap(bArr).equals(ByteBuffer.wrap(bArr2, 0, 12))) {
            throw new GeneralSecurityException("iv does not match prepended iv");
        }
        AlgorithmParameterSpec algorithmParameterSpecM26397c = m26397c(bArr);
        ThreadLocal<Cipher> threadLocal = f26759d;
        threadLocal.get().init(2, this.f26760a, algorithmParameterSpecM26397c);
        if (bArr3 != null && bArr3.length != 0) {
            threadLocal.get().updateAAD(bArr3);
        }
        boolean z10 = this.f26761b;
        return threadLocal.get().doFinal(bArr2, z10 ? 12 : 0, z10 ? bArr2.length - 12 : bArr2.length);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m26400b(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (bArr.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (bArr2.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        boolean z9 = this.f26761b;
        byte[] bArr4 = new byte[z9 ? bArr2.length + 28 : bArr2.length + 16];
        if (z9) {
            System.arraycopy(bArr, 0, bArr4, 0, 12);
        }
        AlgorithmParameterSpec algorithmParameterSpecM26397c = m26397c(bArr);
        ThreadLocal<Cipher> threadLocal = f26759d;
        threadLocal.get().init(1, this.f26760a, algorithmParameterSpecM26397c);
        if (bArr3 != null && bArr3.length != 0) {
            threadLocal.get().updateAAD(bArr3);
        }
        int iDoFinal = threadLocal.get().doFinal(bArr2, 0, bArr2.length, bArr4, this.f26761b ? 12 : 0);
        if (iDoFinal == bArr2.length + 16) {
            return bArr4;
        }
        throw new GeneralSecurityException(String.format("encryption failed; GCM tag must be %s bytes, but got only %s bytes", 16, Integer.valueOf(iDoFinal - bArr2.length)));
    }
}
