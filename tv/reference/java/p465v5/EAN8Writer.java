package p465v5;

import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;
import p395o5.FormatException;

/* JADX INFO: renamed from: v5.k, reason: use source file name */
/* JADX INFO: compiled from: EAN8Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EAN8Writer extends UPCEANWriter {
    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + UPCEANReader.m25458b(str);
            } catch (FormatException e9) {
                throw new IllegalArgumentException(e9);
            }
        } else {
            if (length != 8) {
                throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got " + length);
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
        boolean[] zArr = new boolean[67];
        int iM25453b = OneDimensionalCodeWriter.m25453b(zArr, 0, UPCEANReader.f21143d, true);
        for (int i9 = 0; i9 <= 3; i9++) {
            iM25453b += OneDimensionalCodeWriter.m25453b(zArr, iM25453b, UPCEANReader.f21146g[Character.digit(str.charAt(i9), 10)], false);
        }
        int iM25453b2 = iM25453b + OneDimensionalCodeWriter.m25453b(zArr, iM25453b, UPCEANReader.f21144e, false);
        for (int i10 = 4; i10 <= 7; i10++) {
            iM25453b2 += OneDimensionalCodeWriter.m25453b(zArr, iM25453b2, UPCEANReader.f21146g[Character.digit(str.charAt(i10), 10)], true);
        }
        OneDimensionalCodeWriter.m25453b(zArr, iM25453b2, UPCEANReader.f21143d, true);
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.EAN_8);
    }
}
