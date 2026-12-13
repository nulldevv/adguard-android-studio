package p465v5;

import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;

/* JADX INFO: renamed from: v5.m, reason: use source file name */
/* JADX INFO: compiled from: ITFWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ITFWriter extends OneDimensionalCodeWriter {

    /* JADX INFO: renamed from: b */
    public static final int[] f21130b = {1, 1, 1, 1};

    /* JADX INFO: renamed from: c */
    public static final int[] f21131c = {3, 1, 1};

    /* JADX INFO: renamed from: d */
    public static final int[][] f21132d = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        int length = str.length();
        if (length % 2 != 0) {
            throw new IllegalArgumentException("The length of the input should be even");
        }
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        OneDimensionalCodeWriter.m25454c(str);
        boolean[] zArr = new boolean[(length * 9) + 9];
        int iM25453b = OneDimensionalCodeWriter.m25453b(zArr, 0, f21130b, true);
        for (int i9 = 0; i9 < length; i9 += 2) {
            int iDigit = Character.digit(str.charAt(i9), 10);
            int iDigit2 = Character.digit(str.charAt(i9 + 1), 10);
            int[] iArr = new int[10];
            for (int i10 = 0; i10 < 5; i10++) {
                int i11 = i10 * 2;
                int[][] iArr2 = f21132d;
                iArr[i11] = iArr2[iDigit][i10];
                iArr[i11 + 1] = iArr2[iDigit2][i10];
            }
            iM25453b += OneDimensionalCodeWriter.m25453b(zArr, iM25453b, iArr, true);
        }
        OneDimensionalCodeWriter.m25453b(zArr, iM25453b, f21131c, true);
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.ITF);
    }
}
