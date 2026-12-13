package p221Y4;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: Y4.q, reason: use source file name */
/* JADX INFO: compiled from: AesGcmParameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmParameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final int f6608a;

    /* JADX INFO: renamed from: b */
    public final int f6609b;

    /* JADX INFO: renamed from: c */
    public final int f6610c;

    /* JADX INFO: renamed from: d */
    public final c f6611d;

    /* JADX INFO: renamed from: Y4.q$b */
    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f6612a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f6613b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f6614c;

        /* JADX INFO: renamed from: d */
        public c f6615d;

        /* JADX INFO: renamed from: a */
        public AesGcmParameters m8239a() throws GeneralSecurityException {
            Integer num = this.f6612a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f6615d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f6613b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f6614c != null) {
                return new AesGcmParameters(num.intValue(), this.f6613b.intValue(), this.f6614c.intValue(), this.f6615d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m8240b(int i9) throws GeneralSecurityException {
            if (i9 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i9)));
            }
            this.f6613b = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m8241c(int i9) throws InvalidAlgorithmParameterException {
            if (i9 != 16 && i9 != 24 && i9 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i9)));
            }
            this.f6612a = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m8242d(int i9) throws GeneralSecurityException {
            if (i9 != 12 && i9 != 13 && i9 != 14 && i9 != 15 && i9 != 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes", Integer.valueOf(i9)));
            }
            this.f6614c = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m8243e(c cVar) {
            this.f6615d = cVar;
            return this;
        }

        public b() {
            this.f6612a = null;
            this.f6613b = null;
            this.f6614c = null;
            this.f6615d = c.f6618d;
        }
    }

    /* JADX INFO: renamed from: Y4.q$c */
    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f6616b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f6617c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f6618d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f6619a;

        public c(String str) {
            this.f6619a = str;
        }

        public String toString() {
            return this.f6619a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m8233a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m8234b() {
        return this.f6609b;
    }

    /* JADX INFO: renamed from: c */
    public int m8235c() {
        return this.f6608a;
    }

    /* JADX INFO: renamed from: d */
    public int m8236d() {
        return this.f6610c;
    }

    /* JADX INFO: renamed from: e */
    public c m8237e() {
        return this.f6611d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesGcmParameters)) {
            return false;
        }
        AesGcmParameters aesGcmParameters = (AesGcmParameters) obj;
        return aesGcmParameters.m8235c() == m8235c() && aesGcmParameters.m8234b() == m8234b() && aesGcmParameters.m8236d() == m8236d() && aesGcmParameters.m8237e() == m8237e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m8238f() {
        return this.f6611d != c.f6618d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f6608a), Integer.valueOf(this.f6609b), Integer.valueOf(this.f6610c), this.f6611d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f6611d + ", " + this.f6609b + "-byte IV, " + this.f6610c + "-byte tag, and " + this.f6608a + "-byte key)";
    }

    public AesGcmParameters(int i9, int i10, int i11, c cVar) {
        this.f6608a = i9;
        this.f6609b = i10;
        this.f6610c = i11;
        this.f6611d = cVar;
    }
}
