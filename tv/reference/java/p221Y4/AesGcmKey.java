package p221Y4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.o, reason: use source file name */
/* JADX INFO: compiled from: AesGcmKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmKey extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final AesGcmParameters f6600a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f6601b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f6602c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f6603d;

    /* JADX INFO: renamed from: Y4.o$b */
    /* JADX INFO: compiled from: AesGcmKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesGcmParameters f6604a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f6605b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f6606c;

        /* JADX INFO: renamed from: a */
        public AesGcmKey m8218a() throws GeneralSecurityException {
            AesGcmParameters aesGcmParameters = this.f6604a;
            if (aesGcmParameters == null || this.f6605b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesGcmParameters.m8235c() != this.f6605b.m21874b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f6604a.m8238f() && this.f6606c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f6604a.m8238f() && this.f6606c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesGcmKey(this.f6604a, this.f6605b, m8219b(), this.f6606c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m8219b() {
            if (this.f6604a.m8237e() == AesGcmParameters.c.f6618d) {
                return Bytes2.m21870a(new byte[0]);
            }
            if (this.f6604a.m8237e() == AesGcmParameters.c.f6617c) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f6606c.intValue()).array());
            }
            if (this.f6604a.m8237e() == AesGcmParameters.c.f6616b) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f6606c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesGcmParameters.Variant: " + this.f6604a.m8237e());
        }

        /* JADX INFO: renamed from: c */
        public b m8220c(@Nullable Integer num) {
            this.f6606c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m8221d(SecretBytes secretBytes) {
            this.f6605b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m8222e(AesGcmParameters aesGcmParameters) {
            this.f6604a = aesGcmParameters;
            return this;
        }

        public b() {
            this.f6604a = null;
            this.f6605b = null;
            this.f6606c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m8217a() {
        return new b();
    }

    public AesGcmKey(AesGcmParameters aesGcmParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f6600a = aesGcmParameters;
        this.f6601b = secretBytes;
        this.f6602c = bytes2;
        this.f6603d = num;
    }
}
