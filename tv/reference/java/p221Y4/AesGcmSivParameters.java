package p221Y4;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: Y4.v, reason: use source file name */
/* JADX INFO: compiled from: AesGcmSivParameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesGcmSivParameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final int f6634a;

    /* JADX INFO: renamed from: b */
    public final c f6635b;

    /* JADX INFO: renamed from: Y4.v$b */
    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f6636a;

        /* JADX INFO: renamed from: b */
        public c f6637b;

        /* JADX INFO: renamed from: a */
        public AesGcmSivParameters m8270a() throws GeneralSecurityException {
            Integer num = this.f6636a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f6637b != null) {
                return new AesGcmSivParameters(num.intValue(), this.f6637b);
            }
            throw new GeneralSecurityException("Variant is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m8271b(int i9) throws InvalidAlgorithmParameterException {
            if (i9 != 16 && i9 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i9)));
            }
            this.f6636a = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m8272c(c cVar) {
            this.f6637b = cVar;
            return this;
        }

        public b() {
            this.f6636a = null;
            this.f6637b = c.f6640d;
        }
    }

    /* JADX INFO: renamed from: Y4.v$c */
    /* JADX INFO: compiled from: AesGcmSivParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f6638b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f6639c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f6640d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f6641a;

        public c(String str) {
            this.f6641a = str;
        }

        public String toString() {
            return this.f6641a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m8266a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m8267b() {
        return this.f6634a;
    }

    /* JADX INFO: renamed from: c */
    public c m8268c() {
        return this.f6635b;
    }

    /* JADX INFO: renamed from: d */
    public boolean m8269d() {
        return this.f6635b != c.f6640d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesGcmSivParameters)) {
            return false;
        }
        AesGcmSivParameters aesGcmSivParameters = (AesGcmSivParameters) obj;
        return aesGcmSivParameters.m8267b() == m8267b() && aesGcmSivParameters.m8268c() == m8268c();
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f6634a), this.f6635b);
    }

    public String toString() {
        return "AesGcmSiv Parameters (variant: " + this.f6635b + ", " + this.f6634a + "-byte key)";
    }

    public AesGcmSivParameters(int i9, c cVar) {
        this.f6634a = i9;
        this.f6635b = cVar;
    }
}
