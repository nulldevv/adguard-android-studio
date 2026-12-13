package p508z8;

import ch.qos.logback.core.CoreConstants;

/* JADX INFO: renamed from: z8.d, reason: use source file name */
/* JADX INFO: compiled from: hexdump.java */
/* JADX INFO: loaded from: classes3.dex */
public class hexdump {

    /* JADX INFO: renamed from: a */
    public static final char[] f22004a = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a */
    public static String m26413a(String str, byte[] bArr) {
        return m26414b(str, bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: b */
    public static String m26414b(String str, byte[] bArr, int i9, int i10) {
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(i10);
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
        int i11 = (80 - length) / 3;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 != 0 && i12 % i11 == 0) {
                stringBuffer.append('\n');
                for (int i13 = 0; i13 < length / 8; i13++) {
                    stringBuffer.append('\t');
                }
            }
            byte b9 = bArr[i12 + i9];
            char[] cArr = f22004a;
            stringBuffer.append(cArr[(b9 & 255) >> 4]);
            stringBuffer.append(cArr[b9 & 15]);
            stringBuffer.append(' ');
        }
        stringBuffer.append('\n');
        return stringBuffer.toString();
    }
}
