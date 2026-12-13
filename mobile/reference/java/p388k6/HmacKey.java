package p388k6;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p465r6.Bytes2;
import p465r6.SecretBytes;

/* JADX INFO: renamed from: k6.i, reason: use source file name */
/* JADX INFO: compiled from: HmacKey.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HmacKey extends MacKey {

    /* JADX INFO: renamed from: a */
    public final HmacParameters f36513a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f36514b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f36515c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f36516d;

    /* JADX INFO: renamed from: k6.i$b */
    /* JADX INFO: compiled from: HmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public HmacParameters f36517a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f36518b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f36519c;

        /* JADX INFO: renamed from: a */
        public HmacKey m33806a() throws GeneralSecurityException {
            HmacParameters hmacParameters = this.f36517a;
            if (hmacParameters == null || this.f36518b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (hmacParameters.m33826d() != this.f36518b.m37777b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f36517a.m33829g() && this.f36519c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f36517a.m33829g() && this.f36519c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new HmacKey(this.f36517a, this.f36518b, m33807b(), this.f36519c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m33807b() {
            if (this.f36517a.m33828f() == HmacParameters.d.f36540e) {
                return Bytes2.m37773a(new byte[0]);
            }
            if (this.f36517a.m33828f() == HmacParameters.d.f36539d || this.f36517a.m33828f() == HmacParameters.d.f36538c) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f36519c.intValue()).array());
            }
            if (this.f36517a.m33828f() == HmacParameters.d.f36537b) {
                return Bytes2.m37773a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f36519c.intValue()).array());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f36517a.m33828f());
        }

        /* JADX INFO: renamed from: c */
        public b m33808c(@Nullable Integer num) {
            this.f36519c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m33809d(SecretBytes secretBytes) {
            this.f36518b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m33810e(HmacParameters hmacParameters) {
            this.f36517a = hmacParameters;
            return this;
        }

        public b() {
            this.f36517a = null;
            this.f36518b = null;
            this.f36519c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m33804c() {
        return new b();
    }

    @Override // p388k6.MacKey
    /* JADX INFO: renamed from: a */
    public Bytes2 mo33767a() {
        return this.f36515c;
    }

    @Override // p388k6.MacKey
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public HmacParameters mo33768b() {
        return this.f36513a;
    }

    public HmacKey(HmacParameters hmacParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f36513a = hmacParameters;
        this.f36514b = secretBytes;
        this.f36515c = bytes2;
        this.f36516d = num;
    }
}
