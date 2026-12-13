package p315g5;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;
import p385n5.Bytes2;
import p385n5.SecretBytes;

/* JADX INFO: renamed from: g5.i, reason: use source file name */
/* JADX INFO: compiled from: HmacKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HmacKey extends MacKey {

    /* JADX INFO: renamed from: a */
    public final HmacParameters f13452a;

    /* JADX INFO: renamed from: b */
    public final SecretBytes f13453b;

    /* JADX INFO: renamed from: c */
    public final Bytes2 f13454c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final Integer f13455d;

    /* JADX INFO: renamed from: g5.i$b */
    /* JADX INFO: compiled from: HmacKey.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public HmacParameters f13456a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public SecretBytes f13457b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f13458c;

        /* JADX INFO: renamed from: a */
        public HmacKey m15140a() throws GeneralSecurityException {
            HmacParameters hmacParameters = this.f13456a;
            if (hmacParameters == null || this.f13457b == null) {
                throw new GeneralSecurityException("Cannot build without parameters and/or key material");
            }
            if (hmacParameters.m15160d() != this.f13457b.m21874b()) {
                throw new GeneralSecurityException("Key size mismatch");
            }
            if (this.f13456a.m15163g() && this.f13458c == null) {
                throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
            }
            if (!this.f13456a.m15163g() && this.f13458c != null) {
                throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
            }
            return new HmacKey(this.f13456a, this.f13457b, m15141b(), this.f13458c);
        }

        /* JADX INFO: renamed from: b */
        public final Bytes2 m15141b() {
            if (this.f13456a.m15162f() == HmacParameters.d.f13479e) {
                return Bytes2.m21870a(new byte[0]);
            }
            if (this.f13456a.m15162f() == HmacParameters.d.f13478d || this.f13456a.m15162f() == HmacParameters.d.f13477c) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 0).putInt(this.f13458c.intValue()).array());
            }
            if (this.f13456a.m15162f() == HmacParameters.d.f13476b) {
                return Bytes2.m21870a(ByteBuffer.allocate(5).put((byte) 1).putInt(this.f13458c.intValue()).array());
            }
            throw new IllegalStateException("Unknown HmacParameters.Variant: " + this.f13456a.m15162f());
        }

        /* JADX INFO: renamed from: c */
        public b m15142c(@Nullable Integer num) {
            this.f13458c = num;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m15143d(SecretBytes secretBytes) {
            this.f13457b = secretBytes;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m15144e(HmacParameters hmacParameters) {
            this.f13456a = hmacParameters;
            return this;
        }

        public b() {
            this.f13456a = null;
            this.f13457b = null;
            this.f13458c = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static b m15138c() {
        return new b();
    }

    @Override // p315g5.MacKey
    /* JADX INFO: renamed from: a */
    public Bytes2 mo15101a() {
        return this.f13454c;
    }

    @Override // p315g5.MacKey
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public HmacParameters mo15102b() {
        return this.f13452a;
    }

    public HmacKey(HmacParameters hmacParameters, SecretBytes secretBytes, Bytes2 bytes2, @Nullable Integer num) {
        this.f13452a = hmacParameters;
        this.f13453b = secretBytes;
        this.f13454c = bytes2;
        this.f13455d = num;
    }
}
