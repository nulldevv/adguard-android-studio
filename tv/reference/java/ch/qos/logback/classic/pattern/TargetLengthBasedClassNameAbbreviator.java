package ch.qos.logback.classic.pattern;

import java.io.PrintStream;

/* JADX INFO: loaded from: classes.dex */
public class TargetLengthBasedClassNameAbbreviator implements Abbreviator {
    final int targetLength;

    public TargetLengthBasedClassNameAbbreviator(int i9) {
        this.targetLength = i9;
    }

    public static int computeDotIndexes(String str, int[] iArr) {
        int i9 = 0;
        int i10 = 0;
        while (true) {
            int iIndexOf = str.indexOf(46, i9);
            if (iIndexOf == -1 || i10 >= 16) {
                break;
            }
            iArr[i10] = iIndexOf;
            i10++;
            i9 = iIndexOf + 1;
        }
        return i10;
    }

    public static void printArray(String str, int[] iArr) {
        System.out.print(str);
        for (int i9 = 0; i9 < iArr.length; i9++) {
            PrintStream printStream = System.out;
            if (i9 == 0) {
                printStream.print(iArr[i9]);
            } else {
                printStream.print(", " + iArr[i9]);
            }
        }
        System.out.println();
    }

    @Override // ch.qos.logback.classic.pattern.Abbreviator
    public String abbreviate(String str) {
        String strSubstring;
        StringBuilder sb = new StringBuilder(this.targetLength);
        if (str == null) {
            throw new IllegalArgumentException("Class name may not be null");
        }
        if (str.length() < this.targetLength) {
            return str;
        }
        int[] iArr = new int[16];
        int[] iArr2 = new int[17];
        int iComputeDotIndexes = computeDotIndexes(str, iArr);
        if (iComputeDotIndexes == 0) {
            return str;
        }
        computeLengthArray(str, iArr, iArr2, iComputeDotIndexes);
        for (int i9 = 0; i9 <= iComputeDotIndexes; i9++) {
            if (i9 == 0) {
                strSubstring = str.substring(0, iArr2[i9] - 1);
            } else {
                int i10 = iArr[i9 - 1];
                strSubstring = str.substring(i10, iArr2[i9] + i10);
            }
            sb.append(strSubstring);
        }
        return sb.toString();
    }

    public void computeLengthArray(String str, int[] iArr, int[] iArr2, int i9) {
        int length = str.length() - this.targetLength;
        int i10 = 0;
        while (i10 < i9) {
            int i11 = (iArr[i10] - (i10 > 0 ? iArr[i10 - 1] : -1)) - 1;
            int i12 = (length <= 0 || i11 < 1) ? i11 : 1;
            length -= i11 - i12;
            iArr2[i10] = i12 + 1;
            i10++;
        }
        iArr2[i9] = str.length() - iArr[i9 - 1];
    }
}
