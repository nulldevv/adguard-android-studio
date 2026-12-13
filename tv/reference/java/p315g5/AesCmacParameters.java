package p315g5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: g5.d, reason: use source file name */
/* JADX INFO: compiled from: AesCmacParameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class AesCmacParameters extends MacParameters {

    /* JADX INFO: renamed from: a */
    public final int f13433a;

    /* JADX INFO: renamed from: b */
    public final int f13434b;

    /* JADX INFO: renamed from: c */
    public final c f13435c;

    /* JADX INFO: renamed from: g5.d$b */
    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f13436a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f13437b;

        /* JADX INFO: renamed from: c */
        public c f13438c;

        /* JADX INFO: renamed from: a */
        public AesCmacParameters m15127a() throws GeneralSecurityException {
            Integer num = this.f13436a;
            if (num == null) {
                throw new GeneralSecurityException("key size not set");
            }
            if (this.f13437b == null) {
                throw new GeneralSecurityException("tag size not set");
            }
            if (this.f13438c != null) {
                return new AesCmacParameters(num.intValue(), this.f13437b.intValue(), this.f13438c);
            }
            throw new GeneralSecurityException("variant not set");
        }

        /* JADX INFO: renamed from: b */
        public b m15128b(int i9) throws InvalidAlgorithmParameterException {
            if (i9 != 16 && i9 != 32) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit and 256-bit AES keys are supported", Integer.valueOf(i9 * 8)));
            }
            this.f13436a = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m15129c(int i9) throws GeneralSecurityException {
            if (i9 >= 10 && 16 >= i9) {
                this.f13437b = Integer.valueOf(i9);
                return this;
            }
            throw new GeneralSecurityException("Invalid tag size for AesCmacParameters: " + i9);
        }

        /* JADX INFO: renamed from: d */
        public b m15130d(c cVar) {
            this.f13438c = cVar;
            return this;
        }

        public b() {
            this.f13436a = null;
            this.f13437b = null;
            this.f13438c = c.f13442e;
        }
    }

    /* JADX INFO: renamed from: g5.d$c */
    /* JADX INFO: compiled from: AesCmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f13439b = new c("TINK");

        /* JADX INFO: renamed from: c */
        public static final c f13440c = new c("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final c f13441d = new c("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final c f13442e = new c("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f13443a;

        public c(String str) {
            this.f13443a = str;
        }

        public String toString() {
            return this.f13443a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m15121a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m15122b() {
        return this.f13434b;
    }

    /* JADX INFO: renamed from: c */
    public int m15123c() {
        return this.f13433a;
    }

    /* JADX INFO: renamed from: d */
    public int m15124d() {
        c cVar = this.f13435c;
        if (cVar == c.f13442e) {
            return m15122b();
        }
        if (cVar != c.f13439b && cVar != c.f13440c && cVar != c.f13441d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM15122b = m15122b();
        return iM15122b + 5;
    }

    /* JADX INFO: renamed from: e */
    public c m15125e() {
        return this.f13435c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AesCmacParameters)) {
            return false;
        }
        AesCmacParameters aesCmacParameters = (AesCmacParameters) obj;
        return aesCmacParameters.m15123c() == m15123c() && aesCmacParameters.m15124d() == m15124d() && aesCmacParameters.m15125e() == m15125e();
    }

    /* JADX INFO: renamed from: f */
    public boolean m15126f() {
        return this.f13435c != c.f13442e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f13433a), Integer.valueOf(this.f13434b), this.f13435c);
    }

    public String toString() {
        return "AES-CMAC Parameters (variant: " + this.f13435c + ", " + this.f13434b + "-byte tags, and " + this.f13433a + "-byte key)";
    }

    public AesCmacParameters(int i9, int i10, c cVar) {
        this.f13433a = i9;
        this.f13434b = i10;
        this.f13435c = cVar;
    }
}
