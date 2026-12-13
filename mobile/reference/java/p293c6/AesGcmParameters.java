package p293c6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: c6.q, reason: use source file name */
/* JADX INFO: compiled from: AesGcmParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesGcmParameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final int f14848a;

    /* JADX INFO: renamed from: b */
    public final int f14849b;

    /* JADX INFO: renamed from: c */
    public final int f14850c;

    /* JADX INFO: renamed from: d */
    public final c f14851d;

    /* JADX INFO: renamed from: c6.q$b */
    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f14852a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f14853b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Integer f14854c;

        /* JADX INFO: renamed from: d */
        public c f14855d;

        /* JADX INFO: renamed from: a */
        public AesGcmParameters m16335a() throws GeneralSecurityException {
            Integer num = this.f14852a;
            if (num == null) {
                throw new GeneralSecurityException("Key size is not set");
            }
            if (this.f14855d == null) {
                throw new GeneralSecurityException("Variant is not set");
            }
            if (this.f14853b == null) {
                throw new GeneralSecurityException("IV size is not set");
            }
            if (this.f14854c != null) {
                return new AesGcmParameters(num.intValue(), this.f14853b.intValue(), this.f14854c.intValue(), this.f14855d);
            }
            throw new GeneralSecurityException("Tag size is not set");
        }

        /* JADX INFO: renamed from: b */
        public b m16336b(int i10) throws GeneralSecurityException {
            if (i10 <= 0) {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be positive", Integer.valueOf(i10)));
            }
            this.f14853b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m16337c(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 24 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i10)));
            }
            this.f14852a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m16338d(int i10) throws GeneralSecurityException {
            if (i10 != 12 && i10 != 13 && i10 != 14 && i10 != 15 && i10 != 16) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; value must be one of the following: 12, 13, 14, 15 or 16 bytes", Integer.valueOf(i10)));
            }
            this.f14854c = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m16339e(c cVar) {
            this.f14855d = cVar;
            return this;
        }

        public b() {
            this.f14852a = null;
            this.f14853b = null;
            this.f14854c = null;
            this.f14855d = c.f14858d;
        }
    }

    /* JADX INFO: renamed from: c6.q$c */
    /* JADX INFO: compiled from: AesGcmParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f14856b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f14857c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f14858d = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f14859a;

        public c(String str) {
            this.f14859a = str;
        }

        public String toString() {
            return this.f14859a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m16329a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m16330b() {
        return this.f14849b;
    }

    /* JADX INFO: renamed from: c */
    public int m16331c() {
        return this.f14848a;
    }

    /* JADX INFO: renamed from: d */
    public int m16332d() {
        return this.f14850c;
    }

    /* JADX INFO: renamed from: e */
    public c m16333e() {
        return this.f14851d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesGcmParameters)) {
            return false;
        }
        AesGcmParameters aesGcmParameters = (AesGcmParameters) obj;
        return aesGcmParameters.m16331c() == m16331c() && aesGcmParameters.m16330b() == m16330b() && aesGcmParameters.m16332d() == m16332d() && aesGcmParameters.m16333e() == m16333e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m16334f() {
        return this.f14851d != c.f14858d;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f14848a), Integer.valueOf(this.f14849b), Integer.valueOf(this.f14850c), this.f14851d);
    }

    public String toString() {
        return "AesGcm Parameters (variant: " + this.f14851d + ", " + this.f14849b + "-byte IV, " + this.f14850c + "-byte tag, and " + this.f14848a + "-byte key)";
    }

    public AesGcmParameters(int i10, int i11, int i12, c cVar) {
        this.f14848a = i10;
        this.f14849b = i11;
        this.f14850c = i12;
        this.f14851d = cVar;
    }
}
