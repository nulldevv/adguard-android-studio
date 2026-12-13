package p293c6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.t, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmSivKey extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final AesGcmSivParameters f14866a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f14867b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f14868c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f14869d;

    /* JADX INFO: renamed from: c6.t$b */
    /* JADX INFO: compiled from: AesGcmSivKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesGcmSivParameters f14870a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f14871b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f14872c;

        /* JADX INFO: renamed from: a */
        public AesGcmSivKey m16346a() throws GeneralSecurityException {
            AesGcmSivParameters aesGcmSivParameters = this.f14870a;
            if (aesGcmSivParameters == null || this.f14871b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesGcmSivParameters.m16363b() != this.f14871b.m37777b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f14870a.m16365d() && this.f14872c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f14870a.m16365d() && this.f14872c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesGcmSivKey(this.f14870a, this.f14871b, m16347b(), this.f14872c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m16347b() {
            if (this.f14870a.m16364c() == AesGcmSivParameters.c.f14880d) {
                return Bytes2.m37773a(new byte[0]);
            }
            if (this.f14870a.m16364c() == AesGcmSivParameters.c.f14879c) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f14872c.intValue()).array());
            }
            if (this.f14870a.m16364c() == AesGcmSivParameters.c.f14878b) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f14872c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f14870a.m16364c());
        }

        /* JADX INFO: renamed from: c */
        public b m16348c(@Nullable Integer num) {
            this.f14872c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m16349d(SecretBytes secretBytes) {
            this.f14871b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m16350e(AesGcmSivParameters aesGcmSivParameters) {
            this.f14870a = aesGcmSivParameters;
            return this;
        }

        public b() {
            this.f14870a = null;
            this.f14871b = null;
            this.f14872c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m16345a() {
        return new b();
    }

    public AesGcmSivKey(AesGcmSivParameters aesGcmSivParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f14866a = aesGcmSivParameters;
        this.f14867b = secretBytes;
        this.f14868c = bytes2;
        this.f14869d = num;
    }
}
