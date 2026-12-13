package p465v5;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.Collection;
import java.util.Collections;
import p395o5.BarcodeFormat;

/* JADX INFO: renamed from: v5.f, reason: use source file name */
/* JADX INFO: compiled from: Code39Writer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Code39Writer extends OneDimensionalCodeWriter {
    /* JADX INFO: renamed from: i */
    public static void m25448i(int i9, int[] iArr) {
        for (int i10 = 0; i10 < 9; i10++) {
            int i11 = 1;
            if (((1 << (8 - i10)) & i9) != 0) {
                i11 = 2;
            }
            iArr[i10] = i11;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX INFO: renamed from: j */
    public static String m25449j(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < length; i9++) {
            char cCharAt = str.charAt(i9);
            if (cCharAt == 0) {
                sb.append("%U");
            } else if (cCharAt == ' ') {
                sb.append(cCharAt);
            } else if (cCharAt == '@') {
                sb.append("%V");
            } else if (cCharAt == '`') {
                sb.append("%W");
            } else if (cCharAt == '-' || cCharAt == '.') {
                sb.append(cCharAt);
            } else if (cCharAt <= 26) {
                sb.append(CoreConstants.DOLLAR);
                sb.append((char) (cCharAt + '@'));
            } else if (cCharAt < ' ') {
                sb.append(CoreConstants.PERCENT_CHAR);
                sb.append((char) (cCharAt + '&'));
            } else if (cCharAt <= ',' || cCharAt == '/' || cCharAt == ':') {
                sb.append(JsonPointer.SEPARATOR);
                sb.append((char) (cCharAt + ' '));
            } else if (cCharAt <= '9') {
                sb.append(cCharAt);
            } else if (cCharAt <= '?') {
                sb.append(CoreConstants.PERCENT_CHAR);
                sb.append((char) (cCharAt + 11));
            } else if (cCharAt <= 'Z') {
                sb.append(cCharAt);
            } else if (cCharAt <= '_') {
                sb.append(CoreConstants.PERCENT_CHAR);
                sb.append((char) (cCharAt - 16));
            } else if (cCharAt <= 'z') {
                sb.append('+');
                sb.append((char) (cCharAt - ' '));
            } else {
                if (cCharAt > 127) {
                    throw new IllegalArgumentException("Requested content contains a non-encodable character: '" + str.charAt(i9) + "'");
                }
                sb.append(CoreConstants.PERCENT_CHAR);
                sb.append((char) (cCharAt - '+'));
            }
        }
        return sb.toString();
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: d */
    public boolean[] mo25434d(String str) {
        int length = str.length();
        if (length > 80) {
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length);
        }
        for (int i9 = 0; i9 < length; i9++) {
            if ("0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i9)) < 0) {
                str = m25449j(str);
                length = str.length();
                if (length <= 80) {
                    break;
                }
                throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got " + length + " (extended full ASCII mode)");
            }
        }
        int[] iArr = new int[9];
        boolean[] zArr = new boolean[(length * 13) + 25];
        m25448i(148, iArr);
        int iM25453b = OneDimensionalCodeWriter.m25453b(zArr, 0, iArr, true);
        int[] iArr2 = {1};
        int iM25453b2 = iM25453b + OneDimensionalCodeWriter.m25453b(zArr, iM25453b, iArr2, false);
        for (int i10 = 0; i10 < length; i10++) {
            m25448i(Code39Reader.f21116e["0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ-. $/+%".indexOf(str.charAt(i10))], iArr);
            int iM25453b3 = iM25453b2 + OneDimensionalCodeWriter.m25453b(zArr, iM25453b2, iArr, true);
            iM25453b2 = iM25453b3 + OneDimensionalCodeWriter.m25453b(zArr, iM25453b3, iArr2, false);
        }
        m25448i(148, iArr);
        OneDimensionalCodeWriter.m25453b(zArr, iM25453b2, iArr, true);
        return zArr;
    }

    @Override // p465v5.OneDimensionalCodeWriter
    /* JADX INFO: renamed from: g */
    public Collection<BarcodeFormat> mo25435g() {
        return Collections.singleton(BarcodeFormat.CODE_39);
    }
}
