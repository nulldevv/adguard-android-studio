package p465v5;

import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;
import p395o5.FormatException;

/* JADX INFO: renamed from: v5.w, reason: use source file name */
/* JADX INFO: compiled from: UPCEWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class UPCEWriter extends UPCEANWriter {
    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + UPCEANReader.m25458b(UPCEReader.m25459c(str));
            } catch (FormatException e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
            }
            try {
                if (!UPCEANReader.m25457a(UPCEReader.m25459c(str))) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        OneDimensionalCodeWriter.m25454c(str);
        int iDigit = Character.digit(str.charAt(0), 10);
        if (iDigit != 0 && iDigit != 1) {
            throw new IllegalArgumentException("Number system must be 0 or 1");
        }
        int i9 = UPCEReader.f21152k[iDigit][Character.digit(str.charAt(7), 10)];
        boolean[] zArr = new boolean[51];
        int iM25453b = OneDimensionalCodeWriter.m25453b(zArr, 0, UPCEANReader.f21143d, true);
        for (int i10 = 1; i10 <= 6; i10++) {
            int iDigit2 = Character.digit(str.charAt(i10), 10);
            if (((i9 >> (6 - i10)) & 1) == 1) {
                iDigit2 += 10;
            }
            iM25453b += OneDimensionalCodeWriter.m25453b(zArr, iM25453b, UPCEANReader.f21147h[iDigit2], false);
        }
        OneDimensionalCodeWriter.m25453b(zArr, iM25453b, UPCEANReader.f21145f, false);
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.UPC_E);
    }
}
