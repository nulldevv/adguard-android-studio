package p465v5;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;
import p395o5.BarcodeFormat;
import p395o5.EncodeHintType;
import p395o5.Writer2;
import p425r5.BitMatrix;

/* JADX INFO: renamed from: v5.o, reason: use source file name */
/* JADX INFO: compiled from: OneDimensionalCodeWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class OneDimensionalCodeWriter implements Writer2 {

    /* JADX INFO: renamed from: a */
    public static final Pattern f21133a = Pattern.compile("[0-9]+");

    /* JADX INFO: renamed from: b */
    public static int m25453b(boolean[] zArr, int i9, int[] iArr, boolean z9) {
        int i10 = 0;
        for (int i11 : iArr) {
            int i12 = 0;
            while (i12 < i11) {
                zArr[i9] = z9;
                i12++;
                i9++;
            }
            i10 += i11;
            z9 = !z9;
        }
        return i10;
    }

    /* JADX INFO: renamed from: c */
    public static void m25454c(String str) {
        if (!f21133a.matcher(str).matches()) {
            throw new IllegalArgumentException("Input should only contain digits 0-9");
        }
    }

    /* JADX INFO: renamed from: h */
    public static BitMatrix m25455h(boolean[] zArr, int i9, int i10, int i11) {
        int length = zArr.length;
        int i12 = i11 + length;
        int iMax = Math.max(i9, i12);
        int iMax2 = Math.max(1, i10);
        int i13 = iMax / i12;
        int i14 = (iMax - (length * i13)) / 2;
        BitMatrix bitMatrix = new BitMatrix(iMax, iMax2);
        int i15 = 0;
        while (i15 < length) {
            if (zArr[i15]) {
                bitMatrix.m23751h(i14, 0, i13, iMax2);
            }
            i15++;
            i14 += i13;
        }
        return bitMatrix;
    }

    @Override // p395o5.Writer2
    /* JADX INFO: renamed from: a */
    public BitMatrix mo22642a(String str, BarcodeFormat barcodeFormat, int i9, int i10, Map<EncodeHintType, ?> map) {
        if (str.isEmpty()) {
            throw new IllegalArgumentException("Found empty contents");
        }
        if (i9 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Negative size is not allowed. Input: " + i9 + 'x' + i10);
        }
        Collection<BarcodeFormat> collectionMo25435g = mo25435g();
        if (collectionMo25435g == null || collectionMo25435g.contains(barcodeFormat)) {
            int iMo25456f = mo25456f();
            if (map != null) {
                EncodeHintType encodeHintType = EncodeHintType.MARGIN;
                if (map.containsKey(encodeHintType)) {
                    iMo25456f = Integer.parseInt(map.get(encodeHintType).toString());
                }
            }
            return m25455h(mo25441e(str, map), i9, i10, iMo25456f);
        }
        throw new IllegalArgumentException("Can only encode " + collectionMo25435g + ", but got " + barcodeFormat);
    }

    /* JADX INFO: renamed from: d */
    public abstract boolean[] mo25434d(String str);

    /* JADX INFO: renamed from: e */
    public boolean[] mo25441e(String str, Map<EncodeHintType, ?> map) {
        return mo25434d(str);
    }

    /* JADX INFO: renamed from: f */
    public int mo25456f() {
        return 10;
    }

    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return null;
    }
}
