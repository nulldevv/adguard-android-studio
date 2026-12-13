package p257Z6;

/* JADX INFO: renamed from: Z6.d, reason: use source file name */
/* JADX INFO: compiled from: Pow2.java */
/* JADX INFO: loaded from: classes3.dex */
public final class Pow2 {
    /* JADX INFO: renamed from: a */
    public static int m14095a(int i10) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i10 - 1));
    }
}
