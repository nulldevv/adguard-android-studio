package p221Y4;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: Y4.i, reason: use source file name */
/* JADX INFO: compiled from: AesEaxParameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesEaxParameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final int f6582a;

    /* JADX INFO: renamed from: b */
    public final int f6583b;

    /* JADX INFO: renamed from: c */
    public final int f6584c;

    /* JADX INFO: renamed from: d */
    public final c f6585d;

    /* JADX INFO: renamed from: Y4.i$b */
    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f6586a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f6587b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f6588c;

        /* JADX INFO: renamed from: d */
        public c f6589d;

        /* JADX INFO: renamed from: a */
        public AesEaxParameters m8207a() throws GeneralSecurityException {
            Integer num = this.f6586a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f6587b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f6589d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f6588c != null) {
                return new AesEaxParameters(num.intValue(), this.f6587b.intValue(), this.f6588c.intValue(), this.f6589d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m8208b(int i9) throws GeneralSecurityException {
            if (i9 != 12 && i9 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i9)));
            }
            this.f6587b = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m8209c(int i9) throws InvalidAlgorithmParameterException {
            if (i9 != 16 && i9 != 24 && i9 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i9)));
            }
            this.f6586a = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m8210d(int i9) throws GeneralSecurityException {
            if (i9 < 0 || i9 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i9)));
            }
            this.f6588c = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m8211e(c cVar) {
            this.f6589d = cVar;
            return this;
        }

        public b() {
            this.f6586a = null;
            this.f6587b = null;
            this.f6588c = null;
            this.f6589d = c.f6592d;
        }
    }

    /* JADX INFO: renamed from: Y4.i$c */
    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f6590b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f6591c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f6592d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f6593a;

        public c(String str) {
            this.f6593a = str;
        }

        public String toString() {
            return this.f6593a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m8201a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m8202b() {
        return this.f6583b;
    }

    /* JADX INFO: renamed from: c */
    public int m8203c() {
        return this.f6582a;
    }

    /* JADX INFO: renamed from: d */
    public int m8204d() {
        return this.f6584c;
    }

    /* JADX INFO: renamed from: e */
    public c m8205e() {
        return this.f6585d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesEaxParameters)) {
            return false;
        }
        AesEaxParameters aesEaxParameters = (AesEaxParameters) obj;
        return aesEaxParameters.m8203c() == m8203c() && aesEaxParameters.m8202b() == m8202b() && aesEaxParameters.m8204d() == m8204d() && aesEaxParameters.m8205e() == m8205e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m8206f() {
        return this.f6585d != c.f6592d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f6582a), Integer.valueOf(this.f6583b), Integer.valueOf(this.f6584c), this.f6585d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.f6585d + ", " + this.f6583b + "-byte IV, " + this.f6584c + "-byte tag, and " + this.f6582a + "-byte key)";
    }

    public AesEaxParameters(int i9, int i10, int i11, c cVar) {
        this.f6582a = i9;
        this.f6583b = i10;
        this.f6584c = i11;
        this.f6585d = cVar;
    }
}
