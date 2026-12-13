package p221Y4;

import java.util.Objects;

/* JADX INFO: renamed from: Y4.I, reason: use source file name */
/* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class XChaCha20Poly1305Parameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final a f6545a;

    /* JADX INFO: renamed from: Y4.I$a */
    /* JADX INFO: compiled from: XChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f6546b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f6547c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f6548d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f6549a;

        public a(String str) {
            this.f6549a = str;
        }

        public String toString() {
            return this.f6549a;
        }
    }

    public XChaCha20Poly1305Parameters(a aVar) {
        this.f6545a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static XChaCha20Poly1305Parameters m8152a(a aVar) {
        return new XChaCha20Poly1305Parameters(aVar);
    }

    /* JADX INFO: renamed from: b */
    public a m8153b() {
        return this.f6545a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof XChaCha20Poly1305Parameters) && ((XChaCha20Poly1305Parameters) obj).m8153b() == m8153b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f6545a);
    }

    public String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.f6545a + ")";
    }
}
