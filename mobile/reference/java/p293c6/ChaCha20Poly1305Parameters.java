package p293c6;

import java.util.Objects;

/* JADX INFO: renamed from: c6.A, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ChaCha20Poly1305Parameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final a f14764a;

    /* JADX INFO: renamed from: c6.A$a */
    /* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f14765b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f14766c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f14767d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f14768a;

        public a(String str) {
            this.f14768a = str;
        }

        public String toString() {
            return this.f14768a;
        }
    }

    public ChaCha20Poly1305Parameters(a aVar) {
        this.f14764a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static ChaCha20Poly1305Parameters m16203a(a aVar) {
        return new ChaCha20Poly1305Parameters(aVar);
    }

    /* JADX INFO: renamed from: b */
    public a m16204b() {
        return this.f14764a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ChaCha20Poly1305Parameters) && ((ChaCha20Poly1305Parameters) obj).m16204b() == m16204b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f14764a);
    }

    public String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f14764a + ")";
    }
}
