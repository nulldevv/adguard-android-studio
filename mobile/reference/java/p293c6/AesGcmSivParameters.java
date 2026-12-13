package p293c6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: c6.v, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmSivParameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final int f14874a;

    /* JADX INFO: renamed from: b */
    public final c f14875b;

    /* JADX INFO: renamed from: c6.v$b */
    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f14876a;

        /* JADX INFO: renamed from: b */
        public c f14877b;

        /* JADX INFO: renamed from: a */
        public AesGcmSivParameters m16366a() throws GeneralSecurityException {
            Integer num = this.f14876a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f14877b != null) {
                return new AesGcmSivParameters(num.intValue(), this.f14877b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m16367b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f14876a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m16368c(c cVar) {
            this.f14877b = cVar;
            return this;
        }

        public b() {
            this.f14876a = null;
            this.f14877b = c.f14880d;
        }
    }

    /* JADX INFO: renamed from: c6.v$c */
    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f14878b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f14879c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f14880d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f14881a;

        public c(String str) {
            this.f14881a = str;
        }

        public String toString() {
            return this.f14881a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m16362a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m16363b() {
        return this.f14874a;
    }

    /* JADX INFO: renamed from: c */
    public c m16364c() {
        return this.f14875b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m16365d() {
        return this.f14875b != c.f14880d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesGcmSivParameters)) {
            return false;
        }
        AesGcmSivParameters aesGcmSivParameters = (AesGcmSivParameters) obj;
        return aesGcmSivParameters.m16363b() == m16363b() && aesGcmSivParameters.m16364c() == m16364c();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14874a), this.f14875b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f14875b + ", " + this.f14874a + "-byte key)";
    }

    public AesGcmSivParameters(int i10, c cVar) {
        this.f14874a = i10;
        this.f14875b = cVar;
    }
}
