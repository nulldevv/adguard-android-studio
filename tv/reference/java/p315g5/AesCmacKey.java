package p315g5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: g5.a, reason: use source file name */
/* JADX INFO: compiled from: AesCmacKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCmacKey extends MacKey {

    /* JADX INFO: renamed from: a */
    public final AesCmacParameters f13424a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f13425b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f13426c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f13427d;

    /* JADX INFO: renamed from: g5.a$b */
    /* JADX INFO: compiled from: AesCmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesCmacParameters f13428a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f13429b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f13430c;

        /* JADX INFO: renamed from: a */
        public AesCmacKey m15104a() throws GeneralSecurityException {
            AesCmacParameters aesCmacParameters = this.f13428a;
            if (aesCmacParameters == null || this.f13429b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesCmacParameters.m15123c() != this.f13429b.m21874b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f13428a.m15126f() && this.f13430c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f13428a.m15126f() && this.f13430c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesCmacKey(this.f13428a, this.f13429b, m15105b(), this.f13430c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m15105b() {
            if (this.f13428a.m15125e() == AesCmacParameters.c.f13442e) {
                return Bytes2.m21870a(new byte[0]);
            }
            if (this.f13428a.m15125e() == AesCmacParameters.c.f13441d || this.f13428a.m15125e() == AesCmacParameters.c.f13440c) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f13430c.intValue()).array());
            }
            if (this.f13428a.m15125e() == AesCmacParameters.c.f13439b) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f13430c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f13428a.m15125e());
        }

        /* JADX INFO: renamed from: c */
        public b m15106c(SecretBytes secretBytes) {
            this.f13429b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m15107d(@Nullable Integer num) {
            this.f13430c = num;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m15108e(AesCmacParameters aesCmacParameters) {
            this.f13428a = aesCmacParameters;
            return this;
        }

        public b() {
            this.f13428a = null;
            this.f13429b = null;
            this.f13430c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m15100c() {
        return new b();
    }

    @Override // p315g5.MacKey
    /* JADX INFO: renamed from: a */
    public Bytes2 mo15101a() {
        return this.f13426c;
    }

    @Override // p315g5.MacKey
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AesCmacParameters mo15102b() {
        return this.f13424a;
    }

    public AesCmacKey(AesCmacParameters aesCmacParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f13424a = aesCmacParameters;
        this.f13425b = secretBytes;
        this.f13426c = bytes2;
        this.f13427d = num;
    }
}
