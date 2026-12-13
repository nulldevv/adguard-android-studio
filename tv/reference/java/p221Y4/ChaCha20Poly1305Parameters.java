package p221Y4;

import java.util.Objects;

/* JADX INFO: renamed from: Y4.A, reason: use source file name */
/* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ChaCha20Poly1305Parameters extends AeadParameters {

    /* JADX INFO: renamed from: a */
    public final a f6524a;

    /* JADX INFO: renamed from: Y4.A$a */
    /* JADX INFO: compiled from: ChaCha20Poly1305Parameters.java */
    public static final class a {

        /* JADX INFO: renamed from: b */
        public static final a f6525b = new a("TINK");

        /* JADX INFO: renamed from: c */
        public static final a f6526c = new a("CRUNCHY");

        /* JADX INFO: renamed from: d */
        public static final a f6527d = new a("NO_PREFIX");

        /* JADX INFO: renamed from: a */
        public final String f6528a;

        public a(String str) {
            this.f6528a = str;
        }

        public String toString() {
            return this.f6528a;
        }
    }

    public ChaCha20Poly1305Parameters(a aVar) {
        this.f6524a = aVar;
    }

    /* JADX INFO: renamed from: a */
    public static ChaCha20Poly1305Parameters m8107a(a aVar) {
        return new ChaCha20Poly1305Parameters(aVar);
    }

    /* JADX INFO: renamed from: b */
    public a m8108b() {
        return this.f6524a;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ChaCha20Poly1305Parameters) && ((ChaCha20Poly1305Parameters) obj).m8108b() == m8108b();
    }

    public int hashCode() {
        return Objects.hashCode(this.f6524a);
    }

    public String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.f6524a + ")";
    }
}
