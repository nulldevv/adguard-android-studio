package p221Y4;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: Y4.g, reason: use source file name */
/* JADX INFO: compiled from: AesEaxKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesEaxKey extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final AesEaxParameters f6574a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f6575b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f6576c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f6577d;

    /* JADX INFO: renamed from: Y4.g$b */
    /* JADX INFO: compiled from: AesEaxKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesEaxParameters f6578a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f6579b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f6580c;

        /* JADX INFO: renamed from: a */
        public AesEaxKey m8186a() throws GeneralSecurityException {
            AesEaxParameters aesEaxParameters = this.f6578a;
            if (aesEaxParameters == null || this.f6579b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesEaxParameters.m8203c() != this.f6579b.m21874b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f6578a.m8206f() && this.f6580c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f6578a.m8206f() && this.f6580c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesEaxKey(this.f6578a, this.f6579b, m8187b(), this.f6580c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m8187b() {
            if (this.f6578a.m8205e() == AesEaxParameters.c.f6592d) {
                return Bytes2.m21870a(new byte[0]);
            }
            if (this.f6578a.m8205e() == AesEaxParameters.c.f6591c) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f6580c.intValue()).array());
            }
            if (this.f6578a.m8205e() == AesEaxParameters.c.f6590b) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f6580c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f6578a.m8205e());
        }

        /* JADX INFO: renamed from: c */
        public b m8188c(@Nullable Integer num) {
            this.f6580c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m8189d(SecretBytes secretBytes) {
            this.f6579b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m8190e(AesEaxParameters aesEaxParameters) {
            this.f6578a = aesEaxParameters;
            return this;
        }

        public b() {
            this.f6578a = null;
            this.f6579b = null;
            this.f6580c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m8185a() {
        return new b();
    }

    public AesEaxKey(AesEaxParameters aesEaxParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f6574a = aesEaxParameters;
        this.f6575b = secretBytes;
        this.f6576c = bytes2;
        this.f6577d = num;
    }
}
