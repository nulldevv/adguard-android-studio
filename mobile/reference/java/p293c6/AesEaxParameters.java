package p293c6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: c6.i, reason: use source file name */
/* JADX INFO: compiled from: AesEaxParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesEaxParameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final int f14822a;

    /* JADX INFO: renamed from: b */
    public final int f14823b;

    /* JADX INFO: renamed from: c */
    public final int f14824c;

    /* JADX INFO: renamed from: d */
    public final c f14825d;

    /* JADX INFO: renamed from: c6.i$b */
    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f14826a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f14827b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f14828c;

        /* JADX INFO: renamed from: d */
        public c f14829d;

        /* JADX INFO: renamed from: a */
        public AesEaxParameters m16303a() throws GeneralSecurityException {
            Integer num = this.f14826a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f14827b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f14829d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f14828c != null) {
                return new AesEaxParameters(num.intValue(), this.f14827b.intValue(), this.f14828c.intValue(), this.f14829d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m16304b(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f14827b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m16305c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f14826a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m16306d(int i10) throws GeneralSecurityException {
            if (i10 < 0 || i10 > 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be at most 16 bytes", Integer.valueOf(i10)));
            }
            this.f14828c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m16307e(c cVar) {
            this.f14829d = cVar;
            return this;
        }

        public b() {
            this.f14826a = null;
            this.f14827b = null;
            this.f14828c = null;
            this.f14829d = c.f14832d;
        }
    }

    /* JADX INFO: renamed from: c6.i$c */
    /* JADX INFO: compiled from: AesEaxParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f14830b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f14831c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f14832d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f14833a;

        public c(String str) {
            this.f14833a = str;
        }

        public String toString() {
            return this.f14833a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m16297a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m16298b() {
        return this.f14823b;
    }

    /* JADX INFO: renamed from: c */
    public int m16299c() {
        return this.f14822a;
    }

    /* JADX INFO: renamed from: d */
    public int m16300d() {
        return this.f14824c;
    }

    /* JADX INFO: renamed from: e */
    public c m16301e() {
        return this.f14825d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesEaxParameters)) {
            return false;
        }
        AesEaxParameters aesEaxParameters = (AesEaxParameters) obj;
        return aesEaxParameters.m16299c() == m16299c() && aesEaxParameters.m16298b() == m16298b() && aesEaxParameters.m16300d() == m16300d() && aesEaxParameters.m16301e() == m16301e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m16302f() {
        return this.f14825d != c.f14832d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14822a), Integer.valueOf(this.f14823b), Integer.valueOf(this.f14824c), this.f14825d);
    }

    public String toString() {
        return "AesEax Parameters (variant: " + this.f14825d + ", " + this.f14823b + "-byte IV, " + this.f14824c + "-byte tag, and " + this.f14822a + "-byte key)";
    }

    public AesEaxParameters(int i10, int i11, int i12, c cVar) {
        this.f14822a = i10;
        this.f14823b = i11;
        this.f14824c = i12;
        this.f14825d = cVar;
    }
}
