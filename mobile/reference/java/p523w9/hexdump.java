package p523w9;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: w9.d, reason: use source file name */
/* JADX INFO: compiled from: hexdump.java */
/* JADX INFO: loaded from: classes3.dex */
public class hexdump {

    /* JADX INFO: renamed from: a */
    public static final char[] f41688a = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a */
    public static String m39723a(String str, byte[] bArr) {
        return m39724b(str, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    public static String m39724b(String str, byte[] bArr, int i10, int i11) {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(i11);
        stringBuffer2.append("b");
        stringBuffer.append(stringBuffer2.toString());
        if (str != null) {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(" (");
            stringBuffer3.append(str);
            stringBuffer3.append(")");
            stringBuffer.append(stringBuffer3.toString());
        }
        stringBuffer.append(CoreConstants.COLON_CHAR);
        int length = (stringBuffer.toString().length() + 8) & (-8);
        stringBuffer.append('\t');
        int i12 = (80 - length) / 3;
        for (int i13 = 0; i13 < i11; i13++) {
            if (i13 != 0 && i13 % i12 == 0) {
                stringBuffer.append('\n');
                for (int i14 = 0; i14 < length / 8; i14++) {
                    stringBuffer.append('\t');
                }
            }
            byte b10 = bArr[i13 + i10];
            char[] cArr = f41688a;
            stringBuffer.append(cArr[(b10 & 255) >> 4]);
            stringBuffer.append(cArr[b10 & 15]);
            stringBuffer.append(' ');
        }
        stringBuffer.append('\n');
        return stringBuffer.toString();
    }
}
