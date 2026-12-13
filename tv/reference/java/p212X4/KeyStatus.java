package p212X4;

/* JADX INFO: renamed from: X4.k, reason: use source file name */
/* JADX INFO: compiled from: KeyStatus.java */
/* JADX INFO: loaded from: classes2.dex */
public final class KeyStatus {

    /* JADX INFO: renamed from: b */
    public static final KeyStatus f6298b = new KeyStatus("ENABLED");

    /* JADX INFO: renamed from: c */
    public static final KeyStatus f6299c = new KeyStatus("DISABLED");

    /* JADX INFO: renamed from: d */
    public static final KeyStatus f6300d = new KeyStatus("DESTROYED");

    /* JADX INFO: renamed from: a */
    public final String f6301a;

    public KeyStatus(String str) {
        this.f6301a = str;
    }

    public String toString() {
        return this.f6301a;
    }
}
