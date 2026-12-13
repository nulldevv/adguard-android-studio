package p465v5;

import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;
import p395o5.FormatException;

/* JADX INFO: renamed from: v5.j, reason: use source file name */
/* JADX INFO: compiled from: EAN13Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EAN13Writer extends UPCEANWriter {
    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + UPCEANReader.m25458b(str);
            } catch (FormatException e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            if (length != 13) {
                throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got " + length);
            }
            try {
                if (!UPCEANReader.m25457a(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        }
        OneDimensionalCodeWriter.m25454c(str);
        int i9 = EAN13Reader.f21126j[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int iM25453b = OneDimensionalCodeWriter.m25453b(zArr, 0, UPCEANReader.f21143d, true);
        for (int i10 = 1; i10 <= 6; i10++) {
            int iDigit = Character.digit(str.charAt(i10), 10);
            if (((i9 >> (6 - i10)) & 1) == 1) {
                iDigit += 10;
            }
            iM25453b += OneDimensionalCodeWriter.m25453b(zArr, iM25453b, UPCEANReader.f21147h[iDigit], false);
        }
        int iM25453b2 = iM25453b + OneDimensionalCodeWriter.m25453b(zArr, iM25453b, UPCEANReader.f21144e, false);
        for (int i11 = 7; i11 <= 12; i11++) {
            iM25453b2 += OneDimensionalCodeWriter.m25453b(zArr, iM25453b2, UPCEANReader.f21146g[Character.digit(str.charAt(i11), 10)], true);
        }
        OneDimensionalCodeWriter.m25453b(zArr, iM25453b2, UPCEANReader.f21143d, true);
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.EAN_13);
    }
}
