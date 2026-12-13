package p388k6;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: k6.l, reason: use source file name */
/* JADX INFO: compiled from: HmacParameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class HmacParameters extends MacParameters {

    /* JADX INFO: renamed from: a */
    public final int f36523a;

    /* JADX INFO: renamed from: b */
    public final int f36524b;

    /* JADX INFO: renamed from: c */
    public final d f36525c;

    /* JADX INFO: renamed from: d */
    public final c f36526d;

    /* JADX INFO: renamed from: k6.l$b */
    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f36527a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f36528b;

        /* JADX INFO: renamed from: c */
        public c f36529c;

        /* JADX INFO: renamed from: d */
        public d f36530d;

        /* JADX INFO: renamed from: f */
        public static void m33830f(int i10, c cVar) throws GeneralSecurityException {
            if (i10 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i10)));
            }
            if (cVar == c.f36531b) {
                if (i10 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f36532c) {
                if (i10 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i10)));
                }
                return;
            }
            if (cVar == c.f36533d) {
                if (i10 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i10)));
                }
            } else if (cVar == c.f36534e) {
                if (i10 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i10)));
                }
            } else {
                if (cVar != c.f36535f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i10 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i10)));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public HmacParameters m33831a() throws GeneralSecurityException {
            Integer num = this.f36527a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f36528b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f36529c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f36530d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f36527a));
            }
            m33830f(this.f36528b.intValue(), this.f36529c);
            return new HmacParameters(this.f36527a.intValue(), this.f36528b.intValue(), this.f36530d, this.f36529c);
        }

        /* JADX INFO: renamed from: b */
        public b m33832b(c cVar) {
            this.f36529c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m33833c(int i10) {
            this.f36527a = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m33834d(int i10) {
            this.f36528b = Integer.valueOf(i10);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m33835e(d dVar) {
            this.f36530d = dVar;
            return this;
        }

        public b() {
            this.f36527a = null;
            this.f36528b = null;
            this.f36529c = null;
            this.f36530d = d.f36540e;
        }
    }

    /* JADX INFO: renamed from: k6.l$c */
    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f36531b = new c("SHA1");

        /* JADX INFO: renamed from: c */
        public static final c f36532c = new c("SHA224");

        /* JADX INFO: renamed from: d */
        public static final c f36533d = new c("SHA256");

        /* JADX INFO: renamed from: e */
        public static final c f36534e = new c("SHA384");

        /* JADX INFO: renamed from: f */
        public static final c f36535f = new c("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f36536a;

        public c(String str) {
            this.f36536a = str;
        }

        public String toString() {
            return this.f36536a;
        }
    }

    /* JADX INFO: renamed from: k6.l$d */
    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f36537b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f36538c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final d f36539d = new d("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final d f36540e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f36541a;

        public d(String str) {
            this.f36541a = str;
        }

        public String toString() {
            return this.f36541a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m33823a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m33824b() {
        return this.f36524b;
    }

    /* JADX INFO: renamed from: c */
    public c m33825c() {
        return this.f36526d;
    }

    /* JADX INFO: renamed from: d */
    public int m33826d() {
        return this.f36523a;
    }

    /* JADX INFO: renamed from: e */
    public int m33827e() {
        d dVar = this.f36525c;
        if (dVar == d.f36540e) {
            return m33824b();
        }
        if (dVar != d.f36537b && dVar != d.f36538c && dVar != d.f36539d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM33824b = m33824b();
        return iM33824b + 5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HmacParameters)) {
            return false;
        }
        HmacParameters hmacParameters = (HmacParameters) obj;
        return hmacParameters.m33826d() == m33826d() && hmacParameters.m33827e() == m33827e() && hmacParameters.m33828f() == m33828f() && hmacParameters.m33825c() == m33825c();
    }

    /* JADX INFO: renamed from: f */
    public d m33828f() {
        return this.f36525c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m33829g() {
        return this.f36525c != d.f36540e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f36523a), Integer.valueOf(this.f36524b), this.f36525c, this.f36526d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f36525c + ", hashType: " + this.f36526d + ", " + this.f36524b + "-byte tags, and " + this.f36523a + "-byte key)";
    }

    public HmacParameters(int i10, int i11, d dVar, c cVar) {
        this.f36523a = i10;
        this.f36524b = i11;
        this.f36525c = dVar;
        this.f36526d = cVar;
    }
}
