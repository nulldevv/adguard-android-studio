package p293c6;

import java.util.Objects;

/* JADX INFO: renamed from: c6.I, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class XChaCha20Poly1305Parameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final a f14785a;

    /* JADX INFO: renamed from: c6.I$a */
    /* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f14786b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f14787c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f14788d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f14789a;

        public a(String str) {
            this.f14789a = str;
        }

        public String toString() {
            return this.f14789a;
        }
    }

    public XChaCha20Poly1305Parameters(a aVar) {
        this.f14785a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static XChaCha20Poly1305Parameters m16248a(a aVar) {
        return new XChaCha20Poly1305Parameters(aVar);
    }

    /* JADX INFO: renamed from: b */
    public a m16249b() {
        return this.f14785a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof XChaCha20Poly1305Parameters) && ((XChaCha20Poly1305Parameters) obj).m16249b() == m16249b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f14785a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f14785a + ")";
    }
}
