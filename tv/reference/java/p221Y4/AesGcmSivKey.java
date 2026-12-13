package p221Y4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.t, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmSivKey extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final AesGcmSivParameters f6626a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f6627b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f6628c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f6629d;

    /* JADX INFO: renamed from: Y4.t$b */
    /* JADX INFO: compiled from: AesGcmSivKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesGcmSivParameters f6630a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f6631b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f6632c;

        /* JADX INFO: renamed from: a */
        public AesGcmSivKey m8250a() throws GeneralSecurityException {
            AesGcmSivParameters aesGcmSivParameters = this.f6630a;
            if (aesGcmSivParameters == null || this.f6631b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesGcmSivParameters.m8267b() != this.f6631b.m21874b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f6630a.m8269d() && this.f6632c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f6630a.m8269d() && this.f6632c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesGcmSivKey(this.f6630a, this.f6631b, m8251b(), this.f6632c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m8251b() {
            if (this.f6630a.m8268c() == AesGcmSivParameters.c.f6640d) {
                return Bytes2.m21870a(new byte[0]);
            }
            if (this.f6630a.m8268c() == AesGcmSivParameters.c.f6639c) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f6632c.intValue()).array());
            }
            if (this.f6630a.m8268c() == AesGcmSivParameters.c.f6638b) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f6632c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: " + this.f6630a.m8268c());
        }

        /* JADX INFO: renamed from: c */
        public b m8252c(@Nullable Integer num) {
            this.f6632c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m8253d(SecretBytes secretBytes) {
            this.f6631b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m8254e(AesGcmSivParameters aesGcmSivParameters) {
            this.f6630a = aesGcmSivParameters;
            return this;
        }

        public b() {
            this.f6630a = null;
            this.f6631b = null;
            this.f6632c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m8249a() {
        return new b();
    }

    public AesGcmSivKey(AesGcmSivParameters aesGcmSivParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f6626a = aesGcmSivParameters;
        this.f6627b = secretBytes;
        this.f6628c = bytes2;
        this.f6629d = num;
    }
}
