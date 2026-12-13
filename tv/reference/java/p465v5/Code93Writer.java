package p465v5;

import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;

/* JADX INFO: renamed from: v5.h, reason: use source file name */
/* JADX INFO: compiled from: Code93Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public class Code93Writer extends OneDimensionalCodeWriter {
    /* JADX INFO: renamed from: i */
    public static int m25450i(boolean[] zArr, int i9, int i10) {
        for (int i11 = 0; i11 < 9; i11++) {
            boolean z9 = true;
            int i12 = i9 + i11;
            if (((1 << (8 - i11)) & i10) == 0) {
                z9 = false;
            }
            zArr[i12] = z9;
        }
        return 9;
    }

    /* JADX INFO: renamed from: j */
    public static int m25451j(String str, int i9) {
        int iIndexOf = 0;
        int i10 = 1;
        for (int length = str.length() - 1; length >= 0; length--) {
            iIndexOf += "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(str.charAt(length)) * i10;
            i10++;
            if (i10 > i9) {
                i10 = 1;
            }
        }
        return iIndexOf % 47;
    }

    /* JADX INFO: renamed from: k */
    public static String m25452k(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(length * 2);
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == 0) {
                sb.append("bU");
            } else if (cCharAt <= 26) {
                sb.append('a');
                sb.append((char) (cCharAt + '@'));
            } else if (cCharAt <= 31) {
                sb.append('b');
                sb.append((char) (cCharAt + '&'));
            } else if (cCharAt == ' ' || cCharAt == '$' || cCharAt == '%' || cCharAt == '+') {
                sb.append(cCharAt);
            } else if (cCharAt <= ',') {
                sb.append('c');
                sb.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb.append(cCharAt);
            } else if (cCharAt == ':') {
                sb.append("cZ");
            } else if (cCharAt <= '?') {
                sb.append('b');
                sb.append((char) (cCharAt + 11));
            } else if (cCharAt == '@') {
                sb.append("bV");
            } else if (cCharAt <= 'Z') {
                sb.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb.append('b');
                sb.append((char) (cCharAt - 16));
            } else if (cCharAt == '`') {
                sb.append("bW");
            } else if (cCharAt <= 'z') {
                sb.append('d');
                sb.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + cCharAt + "'");
                }
                sb.append('b');
                sb.append((char) (cCharAt - '+'));
            }
        }
        return sb.toString();
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        String strM25452k = m25452k(str);
        int length = strM25452k.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long after converting to extended encoding, but got " + length);
        }
        boolean[] zArr = new boolean[((strM25452k.length() + 4) * 9) + 1];
        int iM25450i = m25450i(zArr, 0, Code93Reader.f21123e);
        for (int i9 = 0; i9 < length; i9++) {
            iM25450i += m25450i(zArr, iM25450i, Code93Reader.f21122d["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".indexOf(strM25452k.charAt(i9))]);
        }
        int iM25451j = m25451j(strM25452k, 20);
        int[] iArr = Code93Reader.f21122d;
        int iM25450i2 = iM25450i + m25450i(zArr, iM25450i, iArr[iM25451j]);
        int iM25450i3 = iM25450i2 + m25450i(zArr, iM25450i2, iArr[m25451j(strM25452k + "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%abcd*".charAt(iM25451j), 15)]);
        zArr[iM25450i3 + m25450i(zArr, iM25450i3, Code93Reader.f21123e)] = true;
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.CODE_93);
    }
}
