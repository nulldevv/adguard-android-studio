package p465v5;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;

/* JADX INFO: renamed from: v5.b, reason: use source file name */
/* JADX INFO: compiled from: CodaBarWriter.java */
/* JADX INFO: loaded from: classes2.dex */
public final class CodaBarWriter extends OneDimensionalCodeWriter {

    /* JADX INFO: renamed from: b */
    public static final char[] f21101b;

    /* JADX INFO: renamed from: c */
    public static final char[] f21102c = {'T', 'N', '*', 'E'};

    /* JADX INFO: renamed from: d */
    public static final char[] f21103d = {JsonPointer.SEPARATOR, CoreConstants.COLON_CHAR, '+', CoreConstants.DOT};

    /* JADX INFO: renamed from: e */
    public static final char f21104e;

    static {
        char[] cArr = {'A', 'B', 'C', 'D'};
        f21101b = cArr;
        f21104e = cArr[0];
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        int i9;
        if (str.length() < 2) {
            StringBuilder sb = new StringBuilder();
            char c9 = f21104e;
            sb.append(c9);
            sb.append(str);
            sb.append(c9);
            str = sb.toString();
        } else {
            char upperCase = Character.toUpperCase(str.charAt(0));
            char upperCase2 = Character.toUpperCase(str.charAt(str.length() - 1));
            char[] cArr = f21101b;
            boolean zM25433a = CodaBarReader.m25433a(cArr, upperCase);
            boolean zM25433a2 = CodaBarReader.m25433a(cArr, upperCase2);
            char[] cArr2 = f21102c;
            boolean zM25433a3 = CodaBarReader.m25433a(cArr2, upperCase);
            boolean zM25433a4 = CodaBarReader.m25433a(cArr2, upperCase2);
            if (zM25433a) {
                if (!zM25433a2) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
            } else if (!zM25433a3) {
                if (zM25433a2 || zM25433a4) {
                    throw new IllegalArgumentException("Invalid start/end guards: " + str);
                }
                StringBuilder sb2 = new StringBuilder();
                char c10 = f21104e;
                sb2.append(c10);
                sb2.append(str);
                sb2.append(c10);
                str = sb2.toString();
            } else if (!zM25433a4) {
                throw new IllegalArgumentException("Invalid start/end guards: " + str);
            }
        }
        int i10 = 20;
        for (int i11 = 1; i11 < str.length() - 1; i11++) {
            if (Character.isDigit(str.charAt(i11)) || str.charAt(i11) == '-' || str.charAt(i11) == '$') {
                i10 += 9;
            } else {
                if (!CodaBarReader.m25433a(f21103d, str.charAt(i11))) {
                    throw new IllegalArgumentException("Cannot encode : '" + str.charAt(i11) + CoreConstants.SINGLE_QUOTE_CHAR);
                }
                i10 += 10;
            }
        }
        boolean[] zArr = new boolean[i10 + (str.length() - 1)];
        int i12 = 0;
        for (int i13 = 0; i13 < str.length(); i13++) {
            char upperCase3 = Character.toUpperCase(str.charAt(i13));
            if (i13 == 0 || i13 == str.length() - 1) {
                if (upperCase3 == '*') {
                    upperCase3 = 'C';
                } else if (upperCase3 == 'E') {
                    upperCase3 = 'D';
                } else if (upperCase3 == 'N') {
                    upperCase3 = 'B';
                } else if (upperCase3 == 'T') {
                    upperCase3 = 'A';
                }
            }
            int i14 = 0;
            while (true) {
                char[] cArr3 = CodaBarReader.f21095d;
                if (i14 >= cArr3.length) {
                    i9 = 0;
                    break;
                }
                if (upperCase3 == cArr3[i14]) {
                    i9 = CodaBarReader.f21096e[i14];
                    break;
                }
                i14++;
            }
            int i15 = 0;
            int i16 = 0;
            boolean z9 = true;
            while (i15 < 7) {
                zArr[i12] = z9;
                i12++;
                if (((i9 >> (6 - i15)) & 1) == 0 || i16 == 1) {
                    z9 = !z9;
                    i15++;
                    i16 = 0;
                } else {
                    i16++;
                }
            }
            if (i13 < str.length() - 1) {
                zArr[i12] = false;
                i12++;
            }
        }
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.CODABAR);
    }
}
