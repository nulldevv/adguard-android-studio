package p293c6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.o, reason: use source file name */
/* JADX INFO: compiled from: AesGcmKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmKey extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final AesGcmParameters f14840a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f14841b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f14842c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f14843d;

    /* JADX INFO: renamed from: c6.o$b */
    /* JADX INFO: compiled from: AesGcmKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesGcmParameters f14844a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f14845b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f14846c;

        /* JADX INFO: renamed from: a */
        public AesGcmKey m16314a() throws GeneralSecurityException {
            AesGcmParameters aesGcmParameters = this.f14844a;
            if (aesGcmParameters == null || this.f14845b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesGcmParameters.m16331c() != this.f14845b.m37777b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f14844a.m16334f() && this.f14846c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f14844a.m16334f() && this.f14846c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesGcmKey(this.f14844a, this.f14845b, m16315b(), this.f14846c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m16315b() {
            if (this.f14844a.m16333e() == AesGcmParameters.c.f14858d) {
                return Bytes2.m37773a(new byte[0]);
            }
            if (this.f14844a.m16333e() == AesGcmParameters.c.f14857c) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f14846c.intValue()).array());
            }
            if (this.f14844a.m16333e() == AesGcmParameters.c.f14856b) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f14846c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f14844a.m16333e());
        }

        /* JADX INFO: renamed from: c */
        public b m16316c(@Nullable Integer num) {
            this.f14846c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m16317d(SecretBytes secretBytes) {
            this.f14845b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m16318e(AesGcmParameters aesGcmParameters) {
            this.f14844a = aesGcmParameters;
            return this;
        }

        public b() {
            this.f14844a = null;
            this.f14845b = null;
            this.f14846c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m16313a() {
        return new b();
    }

    public AesGcmKey(AesGcmParameters aesGcmParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f14840a = aesGcmParameters;
        this.f14841b = secretBytes;
        this.f14842c = bytes2;
        this.f14843d = num;
    }
}
