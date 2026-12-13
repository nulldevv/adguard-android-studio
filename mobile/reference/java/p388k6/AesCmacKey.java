package p388k6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: k6.a, reason: use source file name */
/* JADX INFO: compiled from: AesCmacKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCmacKey extends MacKey {

    /* JADX INFO: renamed from: a */
    public final AesCmacParameters f36485a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f36486b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f36487c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f36488d;

    /* JADX INFO: renamed from: k6.a$b */
    /* JADX INFO: compiled from: AesCmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public AesCmacParameters f36489a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f36490b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f36491c;

        /* JADX INFO: renamed from: a */
        public AesCmacKey m33770a() throws GeneralSecurityException {
            AesCmacParameters aesCmacParameters = this.f36489a;
            if (aesCmacParameters == null || this.f36490b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (aesCmacParameters.m33789c() != this.f36490b.m37777b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f36489a.m33792f() && this.f36491c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f36489a.m33792f() && this.f36491c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new AesCmacKey(this.f36489a, this.f36490b, m33771b(), this.f36491c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m33771b() {
            if (this.f36489a.m33791e() == AesCmacParameters.c.f36503e) {
                return Bytes2.m37773a(new byte[0]);
            }
            if (this.f36489a.m33791e() == AesCmacParameters.c.f36502d || this.f36489a.m33791e() == AesCmacParameters.c.f36501c) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f36491c.intValue()).array());
            }
            if (this.f36489a.m33791e() == AesCmacParameters.c.f36500b) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f36491c.intValue()).array());
            }
            throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: " + this.f36489a.m33791e());
        }

        /* JADX INFO: renamed from: c */
        public b m33772c(SecretBytes secretBytes) {
            this.f36490b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m33773d(@Nullable Integer num) {
            this.f36491c = num;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m33774e(AesCmacParameters aesCmacParameters) {
            this.f36489a = aesCmacParameters;
            return this;
        }

        public b() {
            this.f36489a = null;
            this.f36490b = null;
            this.f36491c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m33766c() {
        return new b();
    }

    @Override // p388k6.MacKey
    /* JADX INFO: renamed from: a */
    public Bytes2 mo33767a() {
        return this.f36487c;
    }

    @Override // p388k6.MacKey
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public AesCmacParameters mo33768b() {
        return this.f36485a;
    }

    public AesCmacKey(AesCmacParameters aesCmacParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f36485a = aesCmacParameters;
        this.f36486b = secretBytes;
        this.f36487c = bytes2;
        this.f36488d = num;
    }
}
