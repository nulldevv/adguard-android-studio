package p282b6;

/* JADX INFO: renamed from: b6.k, reason: use source file name */
/* JADX INFO: compiled from: KeyStatus.java */
/* JADX INFO: loaded from: classes3.dex */
public final class KeyStatus {

    /* JADX INFO: renamed from: b */
    public static final KeyStatus f14271b = new KeyStatus("ENABLED");

    /* JADX INFO: renamed from: c */
    public static final KeyStatus f14272c = new KeyStatus("DISABLED");

    /* JADX INFO: renamed from: d */
    public static final KeyStatus f14273d = new KeyStatus("DESTROYED");

    /* JADX INFO: renamed from: a */
    public final String f14274a;

    public KeyStatus(String str) {
        this.f14274a = str;
    }

    public String toString() {
        return this.f14274a;
    }
}
