package p315g5;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import javax.annotation.Nullable;

/* JADX INFO: renamed from: g5.l, reason: use source file name */
/* JADX INFO: compiled from: HmacParameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HmacParameters extends MacParameters {

    /* JADX INFO: renamed from: a */
    public final int f13462a;

    /* JADX INFO: renamed from: b */
    public final int f13463b;

    /* JADX INFO: renamed from: c */
    public final d f13464c;

    /* JADX INFO: renamed from: d */
    public final c f13465d;

    /* JADX INFO: renamed from: g5.l$b */
    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class b {

        /* JADX INFO: renamed from: a */
        @Nullable
        public Integer f13466a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public Integer f13467b;

        /* JADX INFO: renamed from: c */
        public c f13468c;

        /* JADX INFO: renamed from: d */
        public d f13469d;

        /* JADX INFO: renamed from: f */
        public static void m15164f(int i9, c cVar) throws GeneralSecurityException {
            if (i9 < 10) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i9)));
            }
            if (cVar == c.f13470b) {
                if (i9 > 20) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", Integer.valueOf(i9)));
                }
                return;
            }
            if (cVar == c.f13471c) {
                if (i9 > 28) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", Integer.valueOf(i9)));
                }
                return;
            }
            if (cVar == c.f13472d) {
                if (i9 > 32) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", Integer.valueOf(i9)));
                }
            } else if (cVar == c.f13473e) {
                if (i9 > 48) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", Integer.valueOf(i9)));
                }
            } else {
                if (cVar != c.f13474f) {
                    throw new GeneralSecurityException("unknown hash type; must be SHA256, SHA384 or SHA512");
                }
                if (i9 > 64) {
                    throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", Integer.valueOf(i9)));
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public HmacParameters m15165a() throws GeneralSecurityException {
            Integer num = this.f13466a;
            if (num == null) {
                throw new GeneralSecurityException("key size is not set");
            }
            if (this.f13467b == null) {
                throw new GeneralSecurityException("tag size is not set");
            }
            if (this.f13468c == null) {
                throw new GeneralSecurityException("hash type is not set");
            }
            if (this.f13469d == null) {
                throw new GeneralSecurityException("variant is not set");
            }
            if (num.intValue() < 16) {
                throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", this.f13466a));
            }
            m15164f(this.f13467b.intValue(), this.f13468c);
            return new HmacParameters(this.f13466a.intValue(), this.f13467b.intValue(), this.f13469d, this.f13468c);
        }

        /* JADX INFO: renamed from: b */
        public b m15166b(c cVar) {
            this.f13468c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public b m15167c(int i9) {
            this.f13466a = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: d */
        public b m15168d(int i9) {
            this.f13467b = Integer.valueOf(i9);
            return this;
        }

        /* JADX INFO: renamed from: e */
        public b m15169e(d dVar) {
            this.f13469d = dVar;
            return this;
        }

        public b() {
            this.f13466a = null;
            this.f13467b = null;
            this.f13468c = null;
            this.f13469d = d.f13479e;
        }
    }

    /* JADX INFO: renamed from: g5.l$c */
    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class c {

        /* JADX INFO: renamed from: b */
        public static final c f13470b = new c("SHA1");

        /* JADX INFO: renamed from: c */
        public static final c f13471c = new c("SHA224");

        /* JADX INFO: renamed from: d */
        public static final c f13472d = new c("SHA256");

        /* JADX INFO: renamed from: e */
        public static final c f13473e = new c("SHA384");

        /* JADX INFO: renamed from: f */
        public static final c f13474f = new c("SHA512");

        /* JADX INFO: renamed from: a */
        public final String f13475a;

        public c(String str) {
            this.f13475a = str;
        }

        public String toString() {
            return this.f13475a;
        }
    }

    /* JADX INFO: renamed from: g5.l$d */
    /* JADX INFO: compiled from: HmacParameters.java */
    public static final class d {

        /* JADX INFO: renamed from: b */
        public static final d f13476b = new d("TINK");

        /* JADX INFO: renamed from: c */
        public static final d f13477c = new d("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final d f13478d = new d("LEGACY");

        /* JADX INFO: renamed from: e */
        public static final d f13479e = new d("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f13480a;

        public d(String str) {
            this.f13480a = str;
        }

        public String toString() {
            return this.f13480a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m15157a() {
        return new b();
    }

    /* JADX INFO: renamed from: b */
    public int m15158b() {
        return this.f13463b;
    }

    /* JADX INFO: renamed from: c */
    public c m15159c() {
        return this.f13465d;
    }

    /* JADX INFO: renamed from: d */
    public int m15160d() {
        return this.f13462a;
    }

    /* JADX INFO: renamed from: e */
    public int m15161e() {
        d dVar = this.f13464c;
        if (dVar == d.f13479e) {
            return m15158b();
        }
        if (dVar != d.f13476b && dVar != d.f13477c && dVar != d.f13478d) {
            throw new IllegalStateException("Unknown variant");
        }
        int iM15158b = m15158b();
        return iM15158b + 5;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof HmacParameters)) {
            return false;
        }
        HmacParameters hmacParameters = (HmacParameters) obj;
        return hmacParameters.m15160d() == m15160d() && hmacParameters.m15161e() == m15161e() && hmacParameters.m15162f() == m15162f() && hmacParameters.m15159c() == m15159c();
    }

    /* JADX INFO: renamed from: f */
    public d m15162f() {
        return this.f13464c;
    }

    /* JADX INFO: renamed from: g */
    public boolean m15163g() {
        return this.f13464c != d.f13479e;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f13462a), Integer.valueOf(this.f13463b), this.f13464c, this.f13465d);
    }

    public String toString() {
        return "HMAC Parameters (variant: " + this.f13464c + ", hashType: " + this.f13465d + ", " + this.f13463b + "-byte tags, and " + this.f13462a + "-byte key)";
    }

    public HmacParameters(int i9, int i10, d dVar, c cVar) {
        this.f13462a = i9;
        this.f13463b = i10;
        this.f13464c = dVar;
        this.f13465d = cVar;
    }
}
