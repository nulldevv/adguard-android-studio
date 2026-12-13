package p326h6;

/* JADX INFO: renamed from: h6.d, reason: use source file name */
/* JADX INFO: compiled from: Pow2.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Pow2 {
    /* JADX INFO: renamed from: a */
    public static int m15375a(int i9) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i9 - 1));
    }
}
