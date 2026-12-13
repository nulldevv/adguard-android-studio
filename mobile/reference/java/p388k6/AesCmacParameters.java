package p388k6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: k6.d, reason: use source file name */
/* JADX INFO: compiled from: AesCmacParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class AesCmacParameters extends MacParameters {

    /* JADX INFO: renamed from: a */
    public final int f36494a;

    /* JADX INFO: renamed from: b */
    public final int f36495b;

    /* JADX INFO: renamed from: c */
    public final c f36496c;

    /* JADX INFO: renamed from: k6.d$b */
    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f36497a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f36498b;

        /* JADX INFO: renamed from: c */
        public c f36499c;

        /* JADX INFO: renamed from: a */
        public AesCmacParameters m33793a() throws GeneralSecurityException {
            Integer num = this.f36497a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f36498b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f36499c != null) {
                return new AesCmacParameters(num.intValue(), this.f36498b.intValue(), this.f36499c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        /* JADX INFO: renamed from: b */
        public b m33794b(int i10) throws InvalidAlgorithmParameterException {
            if (i10 != 16 && i10 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i10 * 8)));
            }
            this.f36497a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m33795c(int i10) throws GeneralSecurityException {
            if (i10 >= 10 && 16 >= i10) {
                this.f36498b = Integer.valueOf(i10);
                return this;
            }
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i10);
        }

        /* JADX INFO: renamed from: d */
        public b m33796d(c cVar) {
            this.f36499c = cVar;
            return this;
        }

        public b() {
            this.f36497a = null;
            this.f36498b = null;
            this.f36499c = c.f36503e;
        }
    }

    /* JADX INFO: renamed from: k6.d$c */
    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f36500b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f36501c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f36502d = new c("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final c f36503e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f36504a;

        public c(String str) {
            this.f36504a = str;
        }

        public String toString() {
            return this.f36504a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m33787a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m33788b() {
        return this.f36495b;
    }

    /* JADX INFO: renamed from: c */
    public int m33789c() {
        return this.f36494a;
    }

    /* JADX INFO: renamed from: d */
    public int m33790d() {
        c cVar = this.f36496c;
        if (cVar == c.f36503e) {
            return m33788b();
        }
        if (cVar != c.f36500b && cVar != c.f36501c && cVar != c.f36502d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM33788b = m33788b();
        return iM33788b + 5;
    }

    /* JADX INFO: renamed from: e */
    public c m33791e() {
        return this.f36496c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesCmacParameters)) {
            return false;
        }
        AesCmacParameters aesCmacParameters = (AesCmacParameters) obj;
        return aesCmacParameters.m33789c() == m33789c() && aesCmacParameters.m33790d() == m33790d() && aesCmacParameters.m33791e() == m33791e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m33792f() {
        return this.f36496c != c.f36503e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f36494a), Integer.valueOf(this.f36495b), this.f36496c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f36496c + ", " + this.f36495b + "-byte tags, and " + this.f36494a + "-byte key)";
    }

    public AesCmacParameters(int i10, int i11, c cVar) {
        this.f36494a = i10;
        this.f36495b = i11;
        this.f36496c = cVar;
    }
}
