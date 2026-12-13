package p465v5;

import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: v5.v, reason: use source file name */
/* JADX INFO: compiled from: UPCEReader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class UPCEReader extends UPCEANReader {

    /* JADX INFO: renamed from: j */
    public static final int[] f21151j = {1, 1, 1, 1, 1, 1};

    /* JADX INFO: renamed from: k */
    public static final int[][] f21152k = {new int[]{56, 52, 50, 49, 44, 38, 35, 42, 41, 37}, new int[]{7, 11, 13, 14, 19, 25, 28, 21, 22, 26}};

    /* JADX INFO: renamed from: i */
    public final int[] f21153i = new int[4];

    /* JADX INFO: renamed from: c */
    public static String m25459c(String str) {
        char[] cArr = new char[6];
        str.getChars(1, 7, cArr, 0);
        StringBuilder sb = new StringBuilder(12);
        sb.append(str.charAt(0));
        char c9 = cArr[5];
        switch (c9) {
            case '0':
            case ConstraintLayout.LayoutParams.Table.LAYOUT_EDITOR_ABSOLUTEX /* 49 */:
            case '2':
                sb.append(cArr, 0, 2);
                sb.append(c9);
                sb.append("0000");
                sb.append(cArr, 2, 3);
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_TAG /* 51 */:
                sb.append(cArr, 0, 3);
                sb.append("00000");
                sb.append(cArr, 3, 2);
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_BASELINE_TO_TOP_OF /* 52 */:
                sb.append(cArr, 0, 4);
                sb.append("00000");
                sb.append(cArr[4]);
                break;
            default:
                sb.append(cArr, 0, 5);
                sb.append("0000");
                sb.append(c9);
                break;
        }
        if (str.length() >= 8) {
            sb.append(str.charAt(7));
        }
        return sb.toString();
    }
}
