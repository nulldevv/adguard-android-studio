package p465v5;

/* JADX INFO: renamed from: v5.a, reason: use source file name */
/* JADX INFO: compiled from: CodaBarReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CodaBarReader extends OneDReader {

    /* JADX INFO: renamed from: d */
    public static final char[] f21095d = "0123456789-$:/.+ABCD".toCharArray();

    /* JADX INFO: renamed from: e */
    public static final int[] f21096e = {3, 6, 9, 96, 18, 66, 33, 36, 48, 72, 12, 24, 69, 81, 84, 21, 26, 41, 11, 14};

    /* JADX INFO: renamed from: f */
    public static final char[] f21097f = {'A', 'B', 'C', 'D'};

    /* JADX INFO: renamed from: a */
    public final StringBuilder f21098a = new StringBuilder(20);

    /* JADX INFO: renamed from: b */
    public int[] f21099b = new int[80];

    /* JADX INFO: renamed from: c */
    public int f21100c = 0;

    /* JADX INFO: renamed from: a */
    public static boolean m25433a(char[] cArr, char c9) {
        if (cArr != null) {
            for (char c10 : cArr) {
                if (c10 == c9) {
                    return true;
                }
            }
        }
        return false;
    }
}
