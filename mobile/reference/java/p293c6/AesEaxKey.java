package p293c6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: c6.g, reason: use source file name */
/* JADX INFO: compiled from: AesEaxKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesEaxKey extends AeadKey {

    /* JADX INFO: renamed from: a */
    public final AesEaxParameters f14814a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f14815b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f14816c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f14817d;

    /* JADX INFO: renamed from: c6.g$b */
    /* JADX INFO: compiled from: AesEaxKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesEaxParameters f14818a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f14819b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f14820c;

        /* JADX INFO: renamed from: a */
        public AesEaxKey m16282a() throws GeneralSecurityException {
            AesEaxParameters aesEaxParameters = this.f14818a;
            if (aesEaxParameters == null || this.f14819b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesEaxParameters.m16299c() != this.f14819b.m37777b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f14818a.m16302f() && this.f14820c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f14818a.m16302f() && this.f14820c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesEaxKey(this.f14818a, this.f14819b, m16283b(), this.f14820c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m16283b() {
            if (this.f14818a.m16301e() == AesEaxParameters.c.f14832d) {
                return Bytes2.m37773a(new byte[0]);
            }
            if (this.f14818a.m16301e() == AesEaxParameters.c.f14831c) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f14820c.intValue()).array());
            }
            if (this.f14818a.m16301e() == AesEaxParameters.c.f14830b) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f14820c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesEaxParameters.Variant: " + this.f14818a.m16301e());
        }

        /* JADX INFO: renamed from: c */
        public b m16284c(@Nullable Integer num) {
            this.f14820c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m16285d(SecretBytes secretBytes) {
            this.f14819b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m16286e(AesEaxParameters aesEaxParameters) {
            this.f14818a = aesEaxParameters;
            return this;
        }

        public b() {
            this.f14818a = null;
            this.f14819b = null;
            this.f14820c = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m16281a() {
        return new b();
    }

    public AesEaxKey(AesEaxParameters aesEaxParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f14814a = aesEaxParameters;
        this.f14815b = secretBytes;
        this.f14816c = bytes2;
        this.f14817d = num;
    }
}
